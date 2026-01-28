<template>
	<view class="releaseTaskMesSingle">
		<view class="releaseTaskMesSingle-main">
			<view class="releaseTaskMesSingle-label">
				{{props.label}}
			</view>
			<view class="releaseTaskMesSingle-value">
				<!-- <input v-if="props.myType==1" type="text" :placeholder="props.placeholder" :maxlength="props.maxlength"
					v-model="propValue" @input="inputUpdate"> -->
				<textarea v-if="props.myType==1" class="releaseTaskMesSingle-value-input" auto-height
					:value="props.myValue" :placeholder="props.placeholder" :maxlength="props.maxlength"
					@input="inputUpdate" :show-count="false"></textarea>
				<view v-else-if="props.myType==2">
					<picker mode="selector" :range="taskTimeMes.labelList" @change="pickerChange(taskTimeMes,$event)">
						<view class="releaseTaskMesSingle-value-picker">
							<view>{{isNotNull(props.myValue)?taskTimeMes.map[props.myValue]:''}}</view>
							<slot name="rightPicker"></slot>
						</view>
						<view class="releaseTaskMesSingle-value-bottom" v-if="isNotNull(bottomRemark)">
							{{bottomRemark}}
						</view>
					</picker>
				</view>
				<view v-else-if="props.myType==3">
					<view class="releaseTaskMesSingle-value-radio">
						<view class="releaseTaskMesSingle-value-radio-single" v-for="item in frequencyTypeMes.list"
							:key="item.label" @click="valueUpdate(item.value)">
							<view class="releaseTaskMesSingle-value-radio-single-icon iconfont"
								:class="props.myValue == item.value?'icon-xuanzhong releaseTaskMesSingle-value-radio-single-iconChoose':'icon-weixuanzhong'">

							</view>
							<view class="releaseTaskMesSingle-value-radio-single-mes">
								{{item.label}}
							</view>
						</view>
					</view>
				</view>
				<view v-else-if="props.myType==4">
					<input class="releaseTaskMesSingle-value-input" type="digit" :placeholder="props.placeholder"
						v-model="propValue" @input="inputUpdate" />
				</view>
				<view v-else-if="props.myType==5">
					<input class="releaseTaskMesSingle-value-input" type="number" :placeholder="props.placeholder"
						v-model="propValue" @input="inputUpdate" />
				</view>
			</view>
			<slot name="right"></slot>
		</view>
		<template v-if="props.myType==3 && props.myValue!='1'">
			<view class="releaseTaskMesSingle-main releaseTaskMesSingle-main2">
				<slot name="right"></slot>
			</view>
			<slot name="bottom"></slot>
		</template>

	</view>
</template>

<script lang="ts" setup>
	import { computed, onMounted, ref, watch } from 'vue'
	import { keyValueType, mapListLabelList2Type, mapListLabelListType } from '@/entities/app'
	import { isNotNull, isNull } from '@/api/public'
	import { getTaskTime } from '@/api/task'
	import { getUserTaskFrequencyMes } from '@/api/app'

	let taskTimeMes = ref<mapListLabelListType>({
		map: {},
		list: [],
		labelList: []
	})

	const frequencyTypeMes = ref<mapListLabelList2Type>({
		map: {},
		list: [],
		labelList: []
	})

	const props = withDefaults(defineProps<{
		label : string
		myKey : string
		myType : number
		placeholder ?: string
		maxlength ?: number
		bottomRemark ?: string
		myValue ?: string | number
		min ?: number
	}>(), {

	})

	const propValue = ref(null)

	const singleValue = ref(null)
	const emit = defineEmits(['updateMes'])

	watch(() => props.myValue, (n) => {
		propValue.value = n
	})

	onMounted(() => {
		init()

	})

	async function init() {
		if (props.myType == 2) {
			taskTimeMes.value = getTaskTime()
			// if (isNull(props.myValue) && taskTimeMes.value.list.length > 0) {
			// 	valueUpdate(taskTimeMes.value.list[0].value)
			// }
		} else if (props.myType == 3) {
			let getUserTaskFrequencyMesRes = await getUserTaskFrequencyMes()
			let labelList = []
			let list = getUserTaskFrequencyMesRes.list
			for (let i = 0; i < list.length; i++) {
				labelList.push(list[i].label)
			}
			frequencyTypeMes.value = {
				...getUserTaskFrequencyMesRes,
				labelList: labelList
			}
			if (isNull(props.myValue) && frequencyTypeMes.value.list.length > 0) {
				valueUpdate(frequencyTypeMes.value.list[0].value)
			}
		}
		propValue.value = props.myValue
	}


	function inputUpdate(e : any) {
		if (isNotNull(props.min) && isNotNull(e.detail.value) && e.detail.value < props.min) {
			valueUpdate(props.min + '')
			return
		}
		valueUpdate(e.detail.value)
	}

	function pickerChange(mes : mapListLabelListType, e : any) {
		let list = mes.list
		let single = list[e.detail.value]
		valueUpdate(single.value)
	}

	function valueUpdate(e : string) {
		emit('updateMes', {
			value: e,
			key: props.myKey
		} as keyValueType)
	}
</script>

<style lang="less">
	@import url("@/static/css/releaseTask.css");

	.releaseTaskMesSingle-value-radio {
		display: flex;
		flex-wrap: wrap;

		.releaseTaskMesSingle-value-radio-single {
			display: flex;
			align-items: center;
			margin-right: var(--padding2);

			.releaseTaskMesSingle-value-radio-single-icon {
				margin-right: 4rpx;
			}

			.releaseTaskMesSingle-value-radio-single-iconChoose {
				color: var(--color1);
			}

		}

		.releaseTaskMesSingle-value-radio-single:last-child {
			margin-right: 0;
		}
	}
</style>