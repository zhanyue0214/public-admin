<template>
	<view class="adList">
		<scroll-view scroll-y="true" class="adList-main">
			<view v-if="isNotNull(list)" class="adList-main-list">
				<view class="adList-main-list-single" v-for="item in props.list" :key="item.adid">
					<view class="adList-main-list-single-left">
						<image class="adList-main-list-single-left-img" :src="item.imgurl" mode="scaleToFill"></image>
						<view class="adList-main-list-single-left-mes">
							<view class="adList-main-list-single-left-mes-name">
								<view class="adList-main-list-single-left-mes-name-text">
									{{item.adnamecut}}
								</view>
								<view class="adList-main-list-single-left-mes-name-issue">
									{{item.issue}}
								</view>
							</view>
							<view class="adList-main-list-single-left-mes-label">
								<view
									class="adList-main-list-single-left-mes-label-single adList-main-list-single-left-mes-label-single1"
									v-if="item.newAd">
									新游
								</view>
								<view
									class="adList-main-list-single-left-mes-label-single adList-main-list-single-left-mes-label-single2">
									福利奖
								</view>
							</view>
							<view class="adList-main-list-single-left-mes-intro">
								{{item.intro}}
							</view>
						</view>
					</view>
					<view class="adList-main-list-single-right">
						<view v-if="isNotNull(item.showmoney)" class="adList-main-list-single-right-commission">
							<span class="adList-main-list-single-right-commission-text">{{item.showmoney}}</span>
						</view>
						<view class="adList-main-list-single-right-button" @click="chooseAd(item)">
							{{isNotNull(pageMes.buttonText)?pageMes.buttonText:'3分钟赚取'}}
						</view>
					</view>
				</view>
			</view>
			<listNull v-else />
		</scroll-view>
	</view>
</template>

<script lang="ts" setup>
	import listNull from "@/components/listNull.vue"
	import { onMounted, ref } from 'vue';
	import { tryApiListItemsType } from '@/entities/xianwan';
	import { getPageMes } from '@/api/app';
	import { pageMesType } from '@/entities/app';
	import { isNotNull } from '@/api/public';

	const props = withDefaults(defineProps<{
		list ?: tryApiListItemsType[]
	}>(), {
		list: [],
	})
	const emit = defineEmits(['choose'])

	const pageMes = ref<pageMesType>({})

	onMounted(async () => {
		let res = await getPageMes()
		pageMes.value = res
	})

	function chooseAd(e : tryApiListItemsType) {
		emit('choose', e)
	}
</script>

<style lang="less">
	.adList {
		--iconSize: 120rpx;
		--leftMesWidth: 300rpx;
		width: 100%;
		white-space: nowrap;

		.adList-main {
			width: 100%;
			height: calc(100vh - var(--heightTitle) - var(--heightTabbar) - var(--heightHeader));

			.adList-main-list {
				.adList-main-list-single {
					display: flex;
					align-items: center;
					justify-content: space-between;
					padding: var(--padding2);

					.adList-main-list-single-left {
						display: flex;

						.adList-main-list-single-left-img {
							height: var(--iconSize);
							width: var(--iconSize);
						}

						.adList-main-list-single-left-mes {
							padding-left: var(--padding2);
							min-height: var(--iconSize);
							display: flex;
							flex-direction: column;
							justify-content: space-between;
							max-width: var(--leftMesWidth);

							.adList-main-list-single-left-mes-name {
								display: flex;

								.adList-main-list-single-left-mes-name-text {
									overflow: hidden;
									text-overflow: ellipsis;

									white-space: nowrap;
									font-weight: bold;
								}

								.adList-main-list-single-left-mes-name-issue {
									color: var(--color3);
									background-color: var(--color4);
									padding: 0 var(--padding2);
									font-size: var(--fontSizeM);
									border-radius: 20rpx 0 20rpx 0;
									margin-left: var(--padding1);
								}
							}

							.adList-main-list-single-left-mes-label {
								display: flex;
								flex-wrap: wrap;
								font-size: var(--fontSizeM);
								line-height: var(--fontSizeM);

								.adList-main-list-single-left-mes-label-single {
									color: var(--colorText1);
									margin-left: var(--padding1);
									padding: 4rpx var(--padding1);
									border-radius: 6rpx;
								}

								.adList-main-list-single-left-mes-label-single:first-child {
									margin-left: 0;
								}

								.adList-main-list-single-left-mes-label-single1 {
									background-color: var(--color3);
								}

								.adList-main-list-single-left-mes-label-single2 {
									background-color: var(--color1);
								}
							}

							.adList-main-list-single-left-mes-intro {
								font-size: var(--fontSizeM);
								color: var(--colorText2);
							}

						}

					}

					.adList-main-list-single-right {
						min-height: var(--iconSize);

						.adList-main-list-single-right-commission {
							color: var(--color3);
							text-align: center;

							.adList-main-list-single-right-commission-text {
								font-weight: bold;
								font-size: var(--fontSizeM);
							}
						}

						.adList-main-list-single-right-button {
							background-color: var(--color3);
							color: var(--colorText1);
							padding: var(--padding1) var(--padding2);
							font-size: var(--fontSizeM);
							border-radius: 100rpx;
							margin-top: var(--padding1);
						}
					}

				}
			}

		}
	}
</style>