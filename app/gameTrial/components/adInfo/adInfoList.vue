<template>
	<view class="adInfoList" v-if="labelList.length > 0">
		<view class="adInfoList-header">
			<view class="adInfoList-header-single" :class="labelChooseIndex==index?'adInfoList-header-singleChoose':''"
				v-for="(item,index) in labelList" :key="item.name" @click="updateChoseLabel(index)">
				<view class="adInfoList-header-single-name">
					{{item.name}}
				</view>
				<view class="adInfoList-header-single-money">
					共奖{{item.money}}{{item.unit}}
				</view>
			</view>
		</view>
		<view class="adInfoList-level">
			当前
			<span class="adInfoList-level-text">
				{{labelList[labelChooseIndex].levelCurrent}}关
			</span>
			/ {{labelList[labelChooseIndex].levelNext}}关
		</view>
		<view class="adInfoList-list">
			<view class="adInfoList-list-single" :class="listChooseIndex==index?'adInfoList-list-singleChoose':''"
				v-for="(item,index) in labelList[labelChooseIndex].list" :key="item.num"
				@click="updateChooseList(index)">
				<view class="adInfoList-list-single-num">
					{{item.num}}
				</view>
				<view class="adInfoList-list-single-mes">
					<view class="adInfoList-list-single-mes-name">
						{{item.event}}
					</view>
					<view class="adInfoList-list-single-mes-label" v-if="item.newUserExclusive">
						新用户专享
					</view>
				</view>
				<view class="adInfoList-list-single-money">
					+<span class="adInfoList-list-single-money-text">{{item.money}}</span>{{item.unit}}
				</view>
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { computed, onMounted, ref, watch } from 'vue';
	import { isNotNull, isNull } from '@/api/public';

	const props = withDefaults(defineProps<{
		mes : any,
	}>(), {
		mes: {},
	})

	type labelListType = {
		name : string	// 名称
		money : number	// 总奖金
		unit : string	// 奖金单位
		list : [],	// 奖励列表
		levelCurrent : number	// 当前关卡
		levelNext : number	// 下次奖励关卡
	}
	const labelList = ref<labelListType[]>([])
	const labelChooseIndex = ref(0)
	const listChooseIndex = ref(0)

	onMounted(() => {
		init()
	})

	function init() {
		let labelList2 = [] as labelListType[]
		let awardName = props.mes.awardName
		let awardList = props.mes.awardList
		for (let i = 0; i < awardName.length; i++) {
			let list = awardList['award' + i]
			if (isNotNull(list)) {
				let money = 0
				let levelCurrent = 0
				let levelNext = null
				let unit = null
				for (let j = 0; j < list.length; j++) {
					let awardSingle = list[j]
					let event = awardSingle.event
					if (event.indexOf('-新用户专享') != -1) {
						list[j].event = event.replace('-新用户专享', "")
						list[j].newUserExclusive = true
					}
					money += awardSingle.money
					if (isNull(unit)) {
						unit = awardSingle.unit
					}
					if (awardSingle.progressTypeInt == 1) {
						// 0：未完成 1：已完成 4：待审核
						levelCurrent = awardSingle.num
						if (j == list.length - 1) {
							// 最后一个
							levelNext = awardSingle.num
						} else {
							levelNext = list[j + 1].num
						}
					}
					if (isNull(levelNext)) {
						levelNext = list[0].num
					}
				}
				labelList2.push({
					name: awardName[i],
					money: money,
					unit: unit,
					list: list,
					levelCurrent: levelCurrent,
					levelNext: levelNext
				})
			}
		}
		labelList.value = labelList2
	}

	function updateChoseLabel(index : number) {
		labelChooseIndex.value = index
		listChooseIndex.value = 0
	}

	function updateChooseList(index : number) {
		listChooseIndex.value = index
	}
</script>

<style lang="less" scoped>
	.adInfoList {
		--colorMain: var(--color3);

		.adInfoList-header {
			display: flex;
			align-items: center;
			box-shadow: 0 2rpx 2rpx #ccc;

			.adInfoList-header-single {
				padding: var(--padding1) 0;
				flex: 1;
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
				border-bottom: 4rpx solid transparent;

				.adInfoList-header-single-name {
					color: var(--colorText2);
					font-size: 30rpx;
				}

				.adInfoList-header-single-money {
					color: var(--colorText3);
					font-size: 24rpx;
					margin-top: 4rpx;
				}

			}

			.adInfoList-header-singleChoose {
				border-color: var(--colorMain);
			}
		}

		.adInfoList-level {
			text-align: end;
			color: var(--colorText3);
			padding: var(--padding2);
			font-size: var(--fontSizeM);

			.adInfoList-level-text {
				color: var(--colorMain);
			}
		}

		.adInfoList-list {
			font-size: var(--fontSizeM);
			padding-bottom: var(--padding1);

			.adInfoList-list-single {
				display: flex;
				align-items: center;
				padding: var(--padding2);
				margin: 0 var(--padding2) var(--padding2);
				border-radius: var(--borderRadius);
				box-shadow: 0 0 4rpx var(--colorText3);

				.adInfoList-list-single-num {
					width: calc(var(--fontSizeM) + 10rpx);
					height: calc(var(--fontSizeM) + 10rpx);
					background-color: var(--colorMain);
					color: var(--colorText1);
					text-align: center;
					border-radius: 100rpx;
					border: 4rpx solid var(--color4);
				}

				.adInfoList-list-single-mes {
					flex: 1;
					margin-left: var(--padding1);

					.adInfoList-list-single-mes-name {}

					.adInfoList-list-single-mes-label {
						margin-top: 6rpx;
						color: var(--colorText3);
					}
				}

				.adInfoList-list-single-money {
					color: var(--colorMain);

					.adInfoList-list-single-money-text {
						font-weight: bold;
					}
				}
			}

			.adInfoList-list-singleChoose {
				box-shadow: 0 0 4rpx var(--colorMain);
				background-color: var(--color4);
			}

		}

	}
</style>