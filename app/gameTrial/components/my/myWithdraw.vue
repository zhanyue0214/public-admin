<template>
	<view class="myWithdraw">
		<view class="myWithdraw-title">
			<view class="myWithdraw-title-title">
				提现金额
			</view>
			<view class="myWithdraw-title-other" @click="toSeeLog">
				余额明细>
			</view>
		</view>
		<view class="myWithdraw-list">
			<view class="myWithdraw-list-single" :class="chooseId==item.id?'myWithdraw-list-singleChoose':''"
				v-for="item in list" :key="item.id" @click="updateChoose(item)">
				<view class="myWithdraw-list-single-amount">
					{{item.amount}}元
				</view>
				<view class="myWithdraw-list-single-money">
					￥{{item.amount}}
				</view>
				<view class="myWithdraw-list-single-rule">
					{{isNull(item.taskCount) || item.taskCount==0?'无条件提现':'完成'+item.taskCount+'个任务'}}
				</view>
			</view>
		</view>
		<view class="myWithdraw-rule">
			<view class="myWithdraw-rule-single" v-html="withdrawalInstructions">
			</view>
		</view>
		<view class="myWithdraw-button" @click="toWithdrawCheck">
			确认提现
		</view>
		<view v-if="userMes.realNameStatus != null" class="myWithdraw-realName" @click="updateRealName">
			修改实名信息{{userMes.realNameStatus=='0'?'(审核中)':''}}
		</view>
		<myMask ref="myMaskRef" @click="clockMark">
			<template #content>
				<view class="alipayLoginIdMesMain" @click.stop="">
					<view class="alipayLoginIdMesMain-close iconfont icon-guanbi2" @click="clockMark">
					</view>
					<view class="alipayLoginIdMesMain-title">
						实名认证
					</view>
					<view class="alipayLoginIdMesMain-mes">
						<view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								真实姓名
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.realName" type="text" maxlength="250"
									:placeholder="isNotNull(realNameFormOld.realName)?realNameFormOld.realName:'请输入真实姓名'" />
							</view>
						</view>
						<view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								身份证
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.idCard" type="text" maxlength="18"
									:placeholder="isNotNull(realNameFormOld.idCard)?realNameFormOld.idCard:'请输入身份证'" />
							</view>
						</view>
						<view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								手机号
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.phone" type="number" maxlength="11"
									:placeholder="isNotNull(realNameFormOld.phone)?realNameFormOld.phone:'请输入手机号'" />
							</view>
						</view>
						<view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								QQ
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.qq" type="text" maxlength="250"
									:placeholder="isNotNull(realNameFormOld.qq)?realNameFormOld.qq:'请输入QQ号'" />
							</view>
						</view>
						<!-- <view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								微信号
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.weChat" type="text" maxlength="250"
									:placeholder="isNotNull(realNameFormOld.weChat)?realNameFormOld.weChat:'请输入微信号'" />
							</view>
						</view> -->
						<view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								支付宝姓名
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.alipayName" type="text" maxlength="250"
									:placeholder="isNotNull(realNameFormOld.alipayName)?realNameFormOld.alipayName:'请输入支付宝姓名'" />
							</view>
						</view>
						<view class="alipayLoginIdMesMain-mes-single">
							<view class="alipayLoginIdMesMain-mes-single-label">
								支付宝账号
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes">
								<input v-model="realNameForm.alipayLogonId" type="text" maxlength="250"
									:placeholder="isNotNull(realNameFormOld.alipayLogonId)?realNameFormOld.alipayLogonId:'请输入支付宝账号'" />
							</view>
						</view>
						<view class="alipayLoginIdMesMain-mes-single" v-if="isNotNull(userMes.realNameStatus)">
							<view class="alipayLoginIdMesMain-mes-single-label">
								审核状态
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes alipayLoginIdMesMain-mes-single-mes2">
								{{realNameFormOld.statusText}}
							</view>
						</view>
						<view class="alipayLoginIdMesMain-mes-single"
							v-if="isNotNull(realNameFormOld.reasonForRejection)">
							<view class="alipayLoginIdMesMain-mes-single-label">
								驳回理由
							</view>
							<view class="alipayLoginIdMesMain-mes-single-mes alipayLoginIdMesMain-mes-single-mes2">
								{{realNameFormOld.reasonForRejection}}
							</view>
						</view>
					</view>
					<view class="alipayLoginIdMesMain-remark">
						注：请输入收款支付宝账号的真实信息，如果账号与姓名对不上，会导致提现失败。
					</view>
					<view class="alipayLoginIdMesMain-button">
						<view class="alipayLoginIdMesMain-button-single" @click="toWithdrawCheck2">
							保存
						</view>
					</view>
				</view>
			</template>
		</myMask>
	</view>
</template>

<script lang="ts" setup>
	import myMask from "@/components/myMask.vue"
	import { onMounted, ref } from 'vue';
	import { getWithdrawalRulesList } from '@/api/app';
	import { withdrawalRulesType } from '@/entities/app';
	import { cehckIdCard, chechPhone, isNotNull, isNull, showToast } from '@/api/public';
	import { getAlipayLoginIdMes, withdrawalRequest } from '@/api/user';
	import { getAlipayLoginIdMesType, userMesType } from '@/entities/user';
	import { realNameFormType } from "@/entities/userRealName";
	import { getRealName, saveRealName } from "@/api/userRealName";

	const alipayLoginIdMesOld = ref<getAlipayLoginIdMesType>({
		initStatus: false,
		alipayLogonId: null,
		realName: null
	})
	const alipayLoginIdMesNew = ref<getAlipayLoginIdMesType>({
		alipayLogonId: null,
		realName: null
	})

	const realNameForm = ref<realNameFormType>({
		realName: null,
		idCard: null,
		phone: null,
		qq: null,
		weChat: null,
		alipayLogonId: null,
		alipayName: null,
	})

	const realNameFormOld = ref<realNameFormType>({
		realName: null,
		idCard: null,
		phone: null,
		qq: null,
		weChat: null,
		alipayLogonId: null,
		alipayName: null,
		reasonForRejection: null,
		status: null
	})
	// 可以为空的字段
	const canNullList = ref(['weChat', 'qq'])

	const props = withDefaults(defineProps<{
		userMes : userMesType
		withdrawalInstructions ?: any
		todayCompleteGameTasks ?: number
	}>(), {
		userMes: () => ({
			userName: null,
			vipStatus: null
		}),
		withdrawalInstructions: null
	})

	const myMaskRef = ref()
	let list = ref<withdrawalRulesType[]>([])
	let chooseId = ref(null)

	onMounted(async () => {
		list.value = await getWithdrawalRulesList()
		let minCountIs0 = null
		for (var i = 0; i < list.value.length; i++) {
			let single = list.value[i]
			let amount = single.amount
			if (single.myTaskCount > 0 && (minCountIs0 == null || amount < minCountIs0)) {
				minCountIs0 = amount
			}
		}
	})

	function updateChoose(e : withdrawalRulesType) {
		if (chooseId.value == e.id) {
			chooseId.value = null
		} else {
			chooseId.value = e.id
		}
	}

	async function updateRealName() {
		realNameFormInit()
		realNameFormOld.value = await getRealName()
		myMaskRef.value.show()
	}

	async function toWithdrawCheck() {
		if (isNull(chooseId.value)) {
			return showToast("请选择提现金额")
		}
		// 财神
		realNameFormInit()
		console.log(props.userMes)
		if (props.userMes.realNameStatus != "1") {
			switch (props.userMes.realNameStatus) {
				case '0':
					showToast("您的实名还在审核中，请晚点再试")
					break;
				case '2':
					showToast("您的实名信息已被驳回，请重新填写")
					break;
				default:
					showToast("请先完成实名认证")
					break;
			}
			realNameFormOld.value = await getRealName()
			myMaskRef.value.show()
		} else {
			// userId
			toWithdraw()
		}
	}

	function realNameFormInit() {
		realNameForm.value = {
			realName: null,
			idCard: null,
			phone: null,
			qq: null,
			weChat: null,
			alipayLogonId: null,
			alipayName: null,
		}
	}

	function clockMark() {
		myMaskRef.value.close()
	}

	async function toWithdrawCheck2() {
		// 财神
		let formV = realNameForm.value
		// 手机号校验
		if (isNotNull(formV.phone) && !chechPhone(formV.phone)) {
			return
		}
		if (isNotNull(formV.idCard) && !cehckIdCard(formV.idCard)) {
			showToast("身份证格式有误")
			return
		}
		let formOldV = realNameFormOld.value
		let keys = Object.keys(formV)
		let canNullListV = canNullList.value
		for (let i = 0; i < keys.length; i++) {
			let key = keys[i]
			if (isNull(formV[key]) && isNull(formOldV[key]) && canNullListV.indexOf(key) == -1) {
				return showToast("请填写完整表单")
			}
		}
		let res = await saveRealName(formV)
		if (!res.success) {
			return
		}
		if (res.msg == '0') {
			// 待审核
			showToast("提交成功，请等待后台审核")
		} else {
			// 无需审核
			showToast("提交成功")
		}
		clockMark()
	}

	async function toWithdraw(data ?: any) {
		// 发起提现申请
		if (isNull(data)) {
			data = {}
		}
		data.id = chooseId.value
		let res = await withdrawalRequest(data)
		if (res) {
			showToast(res.resMes);
		}
		if (res.isFinish && isNotNull(data)) {
			clockMark()
		}
	}

	function toSeeLog() {
		uni.navigateTo({
			url: "/pages/userBalanceLog/userBalanceLog"
		})
	}

	function alipayLoginIdMesChange() {

	}
</script>

<style lang="less">
	.myWithdraw {
		--fontSize1: 30rpx;
		--fontSize2: var(--fontSizeM);

		.myWithdraw-title {
			margin-bottom: var(--padding);
			display: flex;
			align-items: center;
			justify-content: space-between;

			.myWithdraw-title-title {
				font-weight: bold;

				.myWithdraw-title-title-mes {
					color: var(--color3);
					font-size: var(--fontSize1);
				}
			}

			.myWithdraw-title-other {
				font-size: var(--fontSize2);
				color: var(--color1);
			}

		}

		.myWithdraw-list {
			display: grid;

			grid-template-columns: repeat(3, 1fr);
			grid-gap: var(--padding);

			.myWithdraw-list-single {
				padding: var(--padding2);
				border-radius: var(--borderRadius);
				box-shadow: 0 0 10rpx var(--colorText4);
				display: flex;
				flex-direction: column;
				align-items: center;
				font-size: var(--fontSize2);
				overflow: hidden;

				.myWithdraw-list-single-money {
					font-weight: bold;
					margin: 6rpx 0;
				}

				.myWithdraw-rule-single,
				.myWithdraw-list-single-amount,
				.myWithdraw-list-single-rule {
					white-space: nowrap;
					transform: scale(0.8);
				}
			}

			.myWithdraw-list-singleChoose {
				box-shadow: 0 0 10rpx var(--color1);

				.myWithdraw-list-single-money {
					color: var(--color1);
				}
			}
		}

		.myWithdraw-rule {
			margin-top: var(--padding);
			font-size: var(--fontSizeM);

			.myWithdraw-rule-single {
				margin-top: 4rpx;
			}
		}

		.myWithdraw-rule-single,
		.myWithdraw-list-single-amount,
		.myWithdraw-list-single-rule {color: var(--colorText2);
			white-space: pre-line;
		}

		.myWithdraw-button {
			background-color: var(--color1);
			color: var(--colorText1);
			display: flex;
			align-items: center;
			justify-content: center;
			margin-top: var(--padding);
			padding: var(--padding2);
			border-radius: var(--borderRadius);
		}

		.myWithdraw-realName {
			display: flex;
			align-items: center;
			justify-content: flex-end;
			margin-top: var(--padding1);
			color: var(--color3);
			font-size: var(--fontSize2);
		}

		.alipayLoginIdMesMain {
			background-color: #fff;
			width: 80vw;
			display: flex;
			flex-direction: column;
			align-items: center;
			padding: var(--padding);
			border-radius: var(--borderRadius);
			position: relative;

			.alipayLoginIdMesMain-close {
				position: absolute;
				top: var(--padding);
				right: var(--padding);
				color: var(--color3);
			}

			.alipayLoginIdMesMain-title {
				font-weight: bold;
				font-size: var(--fontSize3);
			}

			.alipayLoginIdMesMain-mes {
				// flex: 1;
				margin: var(--padding5) 0;

				.alipayLoginIdMesMain-mes-single {
					display: flex;
					align-items: center;
					margin-bottom: var(--padding);

					.alipayLoginIdMesMain-mes-single-label {
						width: 200rpx;
						text-align: end;
						margin-right: var(--padding1);
					}

					.alipayLoginIdMesMain-mes-single-mes {
						flex: 1;
					}
				}

				.alipayLoginIdMesMain-mes-single:last-child {
					margin-bottom: 0;
				}
			}

			.alipayLoginIdMesMain-remark {
				margin-top: var(--padding1);
				color: var(--colorText3);
				font-size: var(--fontSizeM);
				margin-bottom: var(--padding);
			}

			.alipayLoginIdMesMain-button {
				width: 100%;
				justify-content: center;

				.alipayLoginIdMesMain-button-single {
					background-color: var(--color1);
					color: var(--colorText1);
					width: 100%;
					text-align: center;
					padding: var(--padding1) 0;
					border-radius: var(--borderRadius);
				}
			}
		}

	}
</style>