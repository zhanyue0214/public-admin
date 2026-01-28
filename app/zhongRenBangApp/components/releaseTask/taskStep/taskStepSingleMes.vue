<template>
	<view class="taskStepSingleMes">
		<taskStepSingle :index="index + 1" :text="mes.instructions">
			<template #content>
				<view class="taskStepSingleMes-header-mes-main">
					<view v-if="mes.type=='1'">
						<taskStepSingleMes1 :mes="props.mes" @openUrl="openUrl" @copyText="copyText" />
					</view>
					<view v-if="mes.type=='2' || mes.type=='3' || mes.type=='5'">
						<taskStepSingleMes2 :mes="props.mes" @seeImg="seeImg" @saveImg="saveImg"
							@unfinished="unfinished" @chooseImg="chooseImg" />
					</view>
					<view v-if="mes.type=='4'">
						<taskStepSingleMes4 :mes="props.mes" @copyText="copyText" />
					</view>
					<view v-if="mes.type=='6'">
						<taskStepSingleMes6 :type="props.type" :mes="props.mes" @textUpdate="textUpdate" />
					</view>
				</view>
			</template>
		</taskStepSingle>
		<view class="taskStepSingleMes-bottom" v-if="props.type == '0' || props.type ==0">
			<view class="taskStepSingleMes-bottom-single" @click="edit">
				编辑
			</view>
			<view class="taskStepSingleMes-bottom-single" @click="moveUp">
				上移
			</view>
			<view class="taskStepSingleMes-bottom-single" @click="moveDown">
				下移
			</view>
			<view class="taskStepSingleMes-bottom-single" @click="del">
				删除
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import taskStepSingle from "@/components/taskDetail/taskStepSingle.vue"
	import taskStepSingleMes1 from "@/components/releaseTask/taskStep/taskStepSingleMes/taskStepSingleMes1.vue"
	import taskStepSingleMes2 from "@/components/releaseTask/taskStep/taskStepSingleMes/taskStepSingleMes2.vue"
	import taskStepSingleMes4 from "@/components/releaseTask/taskStep/taskStepSingleMes/taskStepSingleMes4.vue"
	import taskStepSingleMes6 from "@/components/releaseTask/taskStep/taskStepSingleMes/taskStepSingleMes6.vue"
	import { isNotNull, jumpH5, showToast } from '@/api/public';
	import { taskStepAddType, taskStepUpdateTextType } from "@/entities/userTask";

	const emit = defineEmits(['chooseImg', 'textUpdate', 'edit', 'moveUp', 'moveDown', 'del'])

	const props = withDefaults(defineProps<{
		index : number,
		mes : taskStepAddType
		// 当前模式
		type : string | number
	}>(), {
		index: null,
		mes: () => {
			return {
				id: null,
				type: null,
				instructions: null
			}
		},
		type: null
	})

	function openUrl() {
		if (!checkType()) {
			return
		}
		console.log("打开链接")
		// jumpH5(props.mes.text)
	}

	/**
	 * 
	 */
	function copyText() {
		if (!checkType()) {
			return
		}
		uni.setClipboardData({
			data: props.mes.text,
			fail() {
				showToast("复制失败")
			}
		})
	}

	function unfinished() {
		if (!checkType()) {
			return
		}
		showToast("该功能未完成")
	}

	function seeImg() {
		uni.previewImage({
			urls: [props.mes.img],
			fail() {
				showToast("预览图片失败")
			}
		})
	}

	function saveImg() {
		if (!checkType()) {
			return
		}
		uni.saveImageToPhotosAlbum({
			filePath: props.mes.img,
			success() {
				showToast("图片保存成功")
			},
			fail(e) {
				showToast("图片保存失败")
			}
		})
	}

	function chooseImg() {
		if (!checkType()) {
			return
		}
		emit('chooseImg', props.index)
	}

	function edit() {
		emit('edit', props.index)
	}

	function moveUp() {
		emit('moveUp', props.index)
	}

	function moveDown() {
		emit('moveDown', props.index)
	}

	function del() {
		emit('del', props.index)
	}

	function textUpdate(newValue : string) {
		emit('textUpdate', {
			index: props.index,
			value: newValue
		} as taskStepUpdateTextType)
	}

	/**
	 * 当前模式校验
	 */
	function checkType() {
		if (isNotNull(props.type)) {
			switch (props.type) {
				case "0":
				case 0:
					// 还未报名
					showToast("发布模式,不支持该操作")
					return false
				case "1":
				case 1:
					// 预览模式
					showToast("预览模式,不支持该操作")
					return false
				case "2":
				case 2:
					// 未报名
					showToast("请报名后再操作")
					return false
				default:
					return true
			}
		}
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");
	@import url("@/static/css/taskStepSingleMes.css");

	.taskStepSingleMes-bottom {
		display: flex;
		align-items: center;
		margin-top: var(--padding1);

		.taskStepSingleMes-bottom-single {
			flex: 1;
			text-align: center;
			border: 1rpx solid var(--color1);
			border-radius: var(--borderRadius);
			color: var(--color1);
			background-color: var(--color2);
			margin: 0 var(--padding);
			padding: var(--padding1) var(--padding2);
			white-space: nowrap;
		}
	}
</style>