<template>
	<div class="barrage-container" ref="containerRef">
		<div v-for="item in barrageItems" :key="item.id" class="barrage-item" :style="getItemStyle(item)">
			<image v-if="isNotNull(item.img)"
				:style="'height: '+imgSize+'px;width: '+imgSize+'px;border-radius:'+imgSize+'px;margin-right: 4px;'"
				class="barrage-item-img" :src="item.img" mode="scaleToFill">
			</image>
			{{ item.text }}
		</div>
	</div>
</template>

<script setup lang="ts">
	import { ref, computed, onMounted, onUnmounted, reactive } from 'vue';
	import { textScrollingListType } from '@/entities/app2';
	import { isNotNull } from '@/api/public';

	interface BarrageItem {
		id : number;
		img : string,
		text : string;
		top : number;
		left : number;
		speed : number;
		lineIndex : number;
		width : number;
		isActive : boolean;
		dataIndex : number; // 在数据源中的索引
	}

	// 组件属性
	interface Props {
		data : textScrollingListType[];
		lineCount ?: number;
		lineHeight ?: number;
		interval ?: number;
		speed ?: number;
		minGap ?: number;
	}

	const props = withDefaults(defineProps<Props>(), {
		lineCount: 2,	// 弹幕行数
		lineHeight: 40,
		interval: 800, // 发射间隔
		speed: 1,	// 滑动速度
		minGap: 60,
	});

	// 图片大小
	const imgSize = ref(14)
	const imgMarginRight = ref(4)
	const containerRef = ref<HTMLElement>();
	const containerWidth = ref(0);
	const containerHeight = ref(0);

	// 弹幕数据
	const barrageItems = reactive<BarrageItem[]>([]);
	let itemIdCounter = 0;

	// 状态管理
	const state = reactive({
		currentDataIndex: 0, // 当前要发射的数据索引
		linePointers: Array(3).fill(0), // 每行的发射指针
		occupiedPositions: Array(3).fill(null).map(() => [] as Array<{ start : number; end : number; id : number }>),
	});

	// 初始化状态
	const initState = () => {
		state.currentDataIndex = 0;
		state.linePointers = Array(props.lineCount).fill(0);
		state.occupiedPositions = Array(props.lineCount).fill(null).map(() => []);
	};

	// 计算弹幕宽度
	const calculateTextWidth = (text : string) : number => {
		if (!containerRef.value) return text.length * 12 + 24 + imgSize.value + imgMarginRight.value;

		const tempElement = document.createElement('span');
		tempElement.style.visibility = 'hidden';
		tempElement.style.position = 'absolute';
		tempElement.style.whiteSpace = 'nowrap';
		tempElement.style.fontSize = '14px';
		tempElement.style.fontFamily = 'inherit';
		tempElement.style.padding = '8px 12px';
		tempElement.textContent = text;
		containerRef.value.appendChild(tempElement);
		const width = tempElement.offsetWidth;
		containerRef.value.removeChild(tempElement);
		return width;
	};

	// 检查位置是否可用
	const isPositionAvailable = (lineIndex : number, startPos : number, width : number) : boolean => {
		const endPos = startPos + width;
		const occupied = state.occupiedPositions[lineIndex];

		for (const occupiedItem of occupied) {
			if (endPos + props.minGap > occupiedItem.start && startPos < occupiedItem.end + props.minGap) {
				return false;
			}
		}

		return true;
	};

	// 更新占用位置
	const updateOccupiedPositions = () => {
		state.occupiedPositions.forEach(line => line.length = 0);

		barrageItems.forEach(item => {
			if (item.isActive) {
				state.occupiedPositions[item.lineIndex].push({
					start: item.left,
					end: item.left + item.width,
					id: item.id
				});
			}
		});
	};

	// 找到可用的行
	const findAvailableLine = (itemWidth : number) : number | null => {
		// 按顺序尝试每一行
		for (let i = 0; i < props.lineCount; i++) {
			const lineIndex = (state.linePointers[i] + i) % props.lineCount;

			const startPos = containerWidth.value;
			if (isPositionAvailable(lineIndex, startPos, itemWidth)) {
				state.linePointers[i] = (state.linePointers[i] + 1) % props.lineCount;
				return lineIndex;
			}
		}

		return null;
	};

	// 发射下一个弹幕
	const launchNextBarrage = () => {
		if (props.data.length === 0 || !containerRef.value) return;

		let single = props.data[state.currentDataIndex]
		const text = single.mes;
		const itemWidth = calculateTextWidth(text);

		const lineIndex = findAvailableLine(itemWidth);
		if (lineIndex === null) return;

		const newItem : BarrageItem = {
			id: itemIdCounter++,
			img: single.img,
			text,
			top: lineIndex * props.lineHeight,
			left: containerWidth.value,
			speed: props.speed,
			lineIndex,
			width: itemWidth,
			isActive: true,
			dataIndex: state.currentDataIndex,
		};

		barrageItems.push(newItem);

		// 移动到下一个数据，如果到末尾则回到开头
		state.currentDataIndex = (state.currentDataIndex + 1) % props.data.length;

		updateOccupiedPositions();
	};

	// 检查是否需要提前开始新一轮
	const shouldStartNewRound = () : boolean => {
		// 如果当前数据索引超过一半，且活跃弹幕较少，可以提前开始新一轮
		const activeCount = barrageItems.filter(item => item.isActive).length;
		const isNearEnd = state.currentDataIndex >= props.data.length * 0.7;
		const hasFewActive = activeCount < props.lineCount;

		return isNearEnd && hasFewActive;
	};

	// 获取弹幕项的样式
	const getItemStyle = (item : BarrageItem) => {
		return {
			top: `${item.top}px`,
			left: `${item.left}px`,
			transform: `translateX(${item.left}px)`,
			opacity: item.isActive ? 1 : 0,
			transition: item.isActive ? `transform linear` : 'opacity 0.3s',
		};
	};

	// 动画循环
	let animationFrameId : number;
	let lastLaunchTime = 0;

	const animate = () => {
		const now = Date.now();

		// 更新弹幕位置
		let needsUpdate = false;
		barrageItems.forEach(item => {
			if (item.isActive) {
				const oldLeft = item.left;
				item.left -= item.speed;

				if (oldLeft !== item.left) {
					needsUpdate = true;
				}

				if (item.left + item.width < 0) {
					item.isActive = false;
					needsUpdate = true;
				}
			}
		});

		if (needsUpdate) {
			updateOccupiedPositions();
		}

		// 发射新弹幕
		if (now - lastLaunchTime > props.interval) {
			// 如果快结束了，自动从头开始
			if (shouldStartNewRound() && state.currentDataIndex !== 0) {
				state.currentDataIndex = 0;
			}

			launchNextBarrage();
			lastLaunchTime = now;
		}

		// 移除不活跃的弹幕
		for (let i = barrageItems.length - 1; i >= 0; i--) {
			if (!barrageItems[i].isActive && barrageItems[i].left + barrageItems[i].width < -200) {
				barrageItems.splice(i, 1);
			}
		}

		animationFrameId = requestAnimationFrame(animate);
	};

	// 初始化弹幕
	const initBarrages = () => {
		// 初始发射前几个弹幕
		const initialCount = Math.min(3, props.data.length);
		for (let i = 0; i < initialCount; i++) {
			setTimeout(() => {
				launchNextBarrage();
			}, i * props.interval);
		}
	};

	// 更新容器尺寸
	const updateContainerSize = () => {
		if (containerRef.value) {
			containerWidth.value = containerRef.value.clientWidth;
			containerHeight.value = containerRef.value.clientHeight;
			initState();
		}
	};

	onMounted(() => {
		updateContainerSize();

		setTimeout(() => {
			initBarrages();
			animate();
		}, 200);

		window.addEventListener('resize', updateContainerSize);
	});

	onUnmounted(() => {
		if (animationFrameId) {
			cancelAnimationFrame(animationFrameId);
		}
		window.removeEventListener('resize', updateContainerSize);
	});
</script>

<style lang="less" scoped>
	.barrage-container {
		position: relative;
		width: 100%;
		height: 120px;
		overflow: hidden;
	}

	.barrage-item {
		position: absolute;
		white-space: nowrap;
		padding: 6px 12px;
		border-radius: 16px;
		font-size: 14px;
		font-weight: 500;
		transition: transform linear, opacity 0.3s;
		will-change: transform;
		background-color: #ffc08c90;
	}
</style>