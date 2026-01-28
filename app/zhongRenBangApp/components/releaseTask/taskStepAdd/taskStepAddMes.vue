<template>
	<view class="taskStepAddMes">
		<myMask ref="maskRef">
			<template #content>
				<view class="taskStepAdd-main">
					<view class="taskStepAdd-main-header">
						{{title}}
					</view>
					<view class="taskStepAdd-main-center">
						<textarea class="taskStepAdd-main-center-single taskStepAdd-main-center-single1"
							:value="isNull(data.form)?null:data.form.instructions" maxlength="2000"
							placeholder="请填写步骤说明" @input="textChange('instructions',$event)"></textarea>
						<template v-if="isNotNull(data.form)">
							<template v-if="data.form.type==1">
								<textarea class="taskStepAdd-main-center-single taskStepAdd-main-center-single2"
									:value="isNull(data.form)?null:data.form.text" maxlength="2000" placeholder="请填写网址"
									@input="textChange('text',$event)"></textarea>
							</template>
							<template v-else-if="data.form.type==4">
								<textarea class="taskStepAdd-main-center-single taskStepAdd-main-center-single2"
									:value="isNull(data.form)?null:data.form.text" maxlength="2000" placeholder="如:邀请码、钱包地址之类"
									@input="textChange('text',$event)"></textarea>
							</template>
							<template v-else-if="data.form.type==2 || data.form.type==3 || data.form.type==5">
								<view class="taskStepAdd-main-center-single taskStepAdd-main-center-singleFlex"
									@click="chooseImg">
									<view class="taskStepAdd-main-center-singleFlex-left">
										请选择图片
									</view>
									<view class="taskStepAdd-main-center-singleFlex-right iconfont icon-gengduo">
							
									</view>
								</view>
								<view class="taskStepAdd-main-center-single taskStepAdd-main-center-singleContent">
									<view class="taskStepAdd-main-center-singleImg-img" @click="chooseImg">
										<view v-if="isNull(data.form.img)"
											class="taskStepAdd-main-center-singleImg-img-icon iconfont icon-jia1">
							
										</view>
										<view v-else class="taskStepAdd-main-center-singleImg-img-choose">
											<image class="taskStepAdd-main-center-singleImg-img-choose-img"
												:src="data.form.img" mode="scaleToFill"></image>
											<view
												class="taskStepAdd-main-center-singleImg-img-choose-del iconfont icon-guanbi1"
												@click.stop="clearChooseImg">
							
											</view>
										</view>
							
									</view>
								</view>
							</template>
						</template>
					</view>
					<view class="taskStepAdd-main-bottom">
						<view class="taskStepAdd-main-bottom-single taskStepAdd-main-bottom-left" @click="close">
							取消
						</view>
						<view class="taskStepAdd-main-bottom-single taskStepAdd-main-bottom-right" @click="toSave">
							确定
						</view>
					</view>
				</view>
			</template>
		</myMask>
	</view>
</template>

<script lang="ts" setup>
	import { mapListLabelListType } from "@/entities/app";
	import { getTaskStepMes } from "@/api/task";
	import myMask from "@/components/myMask.vue"
	import { onMounted, ref } from 'vue';
	import { isNotNull, isNull, isValidDomain, showToast } from "@/api/public";
	import { taskStepUpdateType } from "@/entities/userTask";

	const emit = defineEmits(['updateMes'])
	const maskRef = ref()
	const title = ref(null)
	// const form = ref<taskStepAddType>()
	let data = ref<taskStepUpdateType>({
		index: null,
		form: null
	})

	let typeMes = ref<mapListLabelListType>({
		list: [],
		labelList: [],
		map: {}
	})

	onMounted(() => {
		typeMes.value = getTaskStepMes()
	})

	function init(typeNum ?: string) {
		data.value.index = null
		data.value.form = {
			type: typeNum,
			taskId: null,
			instructions: null,
			text: null,
			imgFile: null,
			img: null
		}
	}

	function show(typeNum : string) {
		init(typeNum)
		title.value = typeMes.value.map[typeNum]
		maskRef.value.show()
	}

	function edit(e : taskStepUpdateType) {
		data.value = e
		title.value = typeMes.value.map[e.form.type]
		maskRef.value.show()
	}

	function close() {
		maskRef.value.close()
	}

	function toSave() {
		let formV = data.value.form
		if (isNull(formV.instructions)) {
			return showToast("请填写步骤说明")
		}
		switch (formV.type) {
			case "1":
				// 网址
				if (isNull(formV.text)) {
					return showToast("请填写网址")
				}
				// 校验是否为网址
				if (!isValidDomain(formV.text)) {
					return showToast("请输入合法网址")
				}
				break;
			case "2":
			case "3":
			case "5":
				// 图文 二维码 截图
				let img = formV.img
				if (isNull(img)) {
					return showToast("请选择图片")
				}
				break;
			case "4":
				// 复制数据
				if (isNull(formV.text)) {
					return showToast("请填写数据内容")
				}
				break;
			case "6":
				// 收集信息
				break;
			default:
				showToast("参数有误")
				return;
		}
		emit('updateMes', data.value)
		close()
	}

	function textChange(key : string, e : any) {
		data.value.form[key] = e.detail.value
	}

	function chooseImg() {
		uni.chooseImage({
			count: 1,
			success(e) {
				data.value.form.img = e.tempFilePaths[0]
				data.value.form.imgFile = e.tempFiles[0]
				data.value.form.imgUpdate = true
			},
			fail() {
				showToast("选择图片失败")
				return
			}
		})
	}

	function clearChooseImg() {
		data.value.form.img = null
		data.value.form.imgFile = null
	}

	defineExpose({ show, close, edit })
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");

	.taskStepAdd-main {
		background-color: #fff;
		margin: var(--padding5) var(--padding);
		width: calc(100% - var(--padding) - var(--padding));
		border-radius: var(--borderRadius);
		overflow: hidden;

		.taskStepAdd-main-header {
			background-color: var(--color1);
			color: var(--colorText1);
			text-align: center;
			padding: var(--padding);
			font-size: var(--fontSize3);
		}

		.taskStepAdd-main-center {
			--paddingMainSingle: var(--padding2);
			background-color: var(--colorText1);
			padding: var(--padding);

			.taskStepAdd-main-center-single {
				margin-top: var(--padding);
				background-color: var(--colorBg);
				padding: var(--paddingMainSingle);
				border-radius: var(--borderRadius);
				width: calc(100% - var(--paddingMainSingle) - var(--paddingMainSingle));
			}

			.taskStepAdd-main-center-single:first-child {
				margin-top: 0;
			}

			.taskStepAdd-main-center-single1 {
				height: 200rpx;
			}

			.taskStepAdd-main-center-single2 {
				height: 100rpx;
			}

			.taskStepAdd-main-center-singleFlex {
				display: flex;
				align-items: center;
				justify-content: space-between;

				.taskStepAdd-main-center-singleFlex-left {
					color: var(--colorText3);
				}

				.taskStepAdd-main-center-singleFlex-right {}
			}

			.taskStepAdd-main-center-singleContent {
				background-color: transparent;
				display: flex;
				align-items: center;
				justify-content: center;

				.taskStepAdd-main-center-singleImg-img {
					width: 250rpx;
					height: 250rpx;
					display: flex;
					align-items: center;
					justify-content: center;
					background-color: #F4FAF6;
					border: 2rpx solid var(--colorText3);

					.taskStepAdd-main-center-singleImg-img-icon {
						font-size: 100rpx;
						color: var(--colorText3);
					}

					.taskStepAdd-main-center-singleImg-img-choose {
						height: 100%;
						width: 100%;
						position: relative;

						.taskStepAdd-main-center-singleImg-img-choose-img {
							height: 100%;
							width: 100%;
						}

						.taskStepAdd-main-center-singleImg-img-choose-del {
							position: absolute;
							top: 6rpx;
							right: 6rpx;
							font-size: var(--fontSize4);
							color: var(--color3);
						}

					}

				}

			}

		}

		.taskStepAdd-main-bottom {
			display: flex;
			border-top: 1rpx solid var(--colorText4);

			.taskStepAdd-main-bottom-single {
				flex: 1;
				padding: var(--padding);
				text-align: center;
				font-size: var(--fontSize3);
			}

			.taskStepAdd-main-bottom-left {
				border-right: 1rpx solid var(--colorText4);
			}

			.taskStepAdd-main-bottom-right {
				color: var(--color1);
			}
		}

	}
</style>