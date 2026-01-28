<template>
	<view class="">
		<myMask ref="myMaskRef" showClose>
			<template #content>
				<view class="formMask">
					<scroll-view scroll-y="true" class="formMask-form">
						<view class="formMask-form-single" v-for="item in pageMes.formList" :key="item.id">
							<view class="formMask-form-single-label">
								<view v-if="item.notNull=='1'"
									class="formMask-form-single-label-notNull iconfont icon-asterisk"></view>
								<view class="formMask-form-single-label-text">
									{{item.name}}:
								</view>
							</view>
							<view class="formMask-form-single-input"
								:class="item.valueType=='4'?'':'formMask-form-single-input-borderBottom'">
								<input v-if="item.valueType=='1'" type="text" v-model="form[item.id]"
									:placeholder="'请输入'+item.name" maxlength="2000" />
								<input v-else-if="item.valueType=='2'" type="text" maxlength="18"
									v-model="form[item.id]" :placeholder="'请输入'+item.name" />
								<input v-else-if="item.valueType=='3'" type="number" maxlength="11"
									v-model="form[item.id]" :placeholder="'请输入'+item.name" />
								<view v-else-if="item.valueType=='4'" class="">
									<picker mode="selector" :range="item.selectList"
										@change="selectChange(item,$event)">
										<view v-if="isNull(form[item.id])"
											class="formMask-form-single-input-select formMask-form-single-input-selectNull">
											请选择{{item.name}}</view>
										<view v-else class="formMask-form-single-input-select">{{form[item.id]}}</view>
									</picker>
								</view>
							</view>
						</view>
					</scroll-view>
					<view class="formMask-bottom">
						<view class="formMask-bottom-button" @click="toSubmit">
							{{pageMes.buttonText}}
						</view>
					</view>
				</view>
			</template>
		</myMask>
	</view>
</template>

<script lang="ts" setup>
	import { ref } from "vue";
	import myMask from "@/components/myMask.vue"
	import { pageMesFormListType, pageMesType } from "@/entities/app";
	import { cehckIdCard, checkPhone, isNotNull, isNull, jumpH5, showToast } from "@/api/public";
	import { submit } from "@/api/app";

	const props = withDefaults(defineProps<{
		pageMes ?: pageMesType
	}>(), {
		pageMes: []
	})

	const form = ref({})

	const myMaskRef = ref()

	function show() {
		init()
		myMaskRef.value.show()
	}

	async function toSubmit() {
		let formList = props.pageMes.formList
		for (let i = 0; i < formList.length; i++) {
			if (!submitCheck(formList[i])) {
				return false
			}
		}
		let res = await submit(form.value)
		if (res) {
			myMaskRef.value.close()
			showToast("提交成功")
			// 成功
			if (isNotNull(props.pageMes.jumpH5)) {
				// 跳转
				jumpH5(props.pageMes.jumpH5)
			}
		}
	}

	function submitCheck(formMes : pageMesFormListType) {
		let id = formMes.id
		let value = form.value[id]
		switch (formMes.valueType) {
			case '2':
				// 身份证
				if (isNotNull(value) && !cehckIdCard(value)) {
					showToast("字段“" + formMes.name + "”身份证格式有误");
					return false
				}
				break;
			case '3':
				// 手机号
				if (isNotNull(value) && !checkPhone(value)) {
					return false
				}
				break;
			default:
				break;
		}

		if (formMes.notNull == '1' && isNull(value)) {
			// 必填
			showToast('请输入' + formMes.name)
			return false;
		}
		return true
	}

	function init() {
		form.value = {
			id: props.pageMes.id
		}
		let formList = props.pageMes.formList
		for (let i = 0; i < formList.length; i++) {
			let single = formList[i]
			form.value[single.id] = null
		}
	}

	function selectChange(item : pageMesFormListType, newMes : string) {
		form.value[item.id] = item.selectList[newMes.detail.value]
	}

	defineExpose({ show })
</script>

<style lang="less" scoped>
	.formMask {
		width: 80vw;
		background-color: var(--colorText1);
		padding: var(--padding);
		border-radius: var(--borderRadius);
		margin-bottom: var(--padding);

		.formMask-form {
			max-height: 70vh;
			overflow: auto;

			.formMask-form-single {
				margin-top: var(--padding1);
				display: flex;
				align-items: center;
				justify-content: space-between;
				width: 100%;

				.formMask-form-single-label {
					display: flex;
					align-items: center;
					justify-content: flex-end;
					text-align: end;
					width: 200rpx;
					max-width: 200rpx;
					color: var(--colorText2);
					margin-right: var(--padding2);

					.formMask-form-single-label-notNull {
						color: var(--color2);
						font-size: 20rpx;
					}

					.formMask-form-single-label-text {
						// flex: 1;
						white-space: nowrap;
						overflow: hidden;
						text-overflow: ellipsis;
					}
				}

				.formMask-form-single-input {
					width: calc(100% - 200rpx - var(--padding2));
					padding: var(--padding1) 0;

					.formMask-form-single-input-select {
						white-space: nowrap;
						overflow: hidden;
						text-overflow: ellipsis;
					}

					.formMask-form-single-input-selectNull {
						color: var(--colorText2);
					}
				}

				.formMask-form-single-input-borderBottom {
					border-bottom: 1rpx solid var(--colorText2);
				}
			}

			.formMask-form-single:first-child {
				margin-top: 0;
			}
		}

		.formMask-bottom {
			display: flex;
			align-items: center;
			justify-content: center;

			.formMask-bottom-button {
				margin-top: var(--padding);
				background-color: var(--color1);
				color: var(--colorText1);
				width: 100%;
				padding: var(--padding2) 0;
				text-align: center;
				border-radius: var(--borderRadius);
			}
		}
	}
</style>