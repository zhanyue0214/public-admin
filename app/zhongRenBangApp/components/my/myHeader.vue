<template>
	<view class="myHeader">
		<view class="myHeader-left">
			<myImg :img="userMes.img" @initUserMes="initUserMes" canUpdate />
		</view>
		<view class="myHeader-right">
			<view class="myHeader-right-name">
				<view v-if="!editName" class="myHeader-right-name-text">
					{{userMes.userName}}
				</view>
				<input v-else="editName" class="myHeader-right-name-text" type="text" v-model="userMes.userName" />
				<view class="myHeader-right-name-icon iconfont " :class="editName?'icon-tick':'icon-bianji'"
					@click="toEdit">
				</view>
			</view>
			<view class="myHeader-right-vip">
				{{userMes.vipStatus == '1'?'超级会员':'普通会员'}}
			</view>
			<view class="myHeader-right-userId">
				<view class="myHeader-right-userId-label">
					id:
				</view>
				<view class="myHeader-right-userId-value" @click="copyId">
					{{userMes.id}}
				</view>
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { ref, useAttrs } from "vue";
	import myImg from "@/components/my/myImg.vue"
	import { userMesType } from '@/entities/user';
	import { updateName } from "@/api/user";
	import { copyStr } from "../../api/public";

	const emit = defineEmits(['initUserMes'])

	const props = withDefaults(defineProps<{
		userMes : userMesType
	}>(), {
		userMes: () => ({
			userName: null,
			vipStatus: null
		})
	})

	const editName = ref(false)

	function toEdit() {
		if (editName.value) {
			// 保存
			updateName(props.userMes.userName)
		}
		editName.value = !editName.value
	}

	function copyId() {
		copyStr(props.userMes.id)
	}

	function initUserMes() {
		emit('initUserMes')
	}
</script>

<style lang="less">
	.myHeader {
		--imgSize: 100rpx;
		--rightPadding: var(--padding2);
		display: flex;
		align-items: center;

		.myHeader-right {
			margin-left: var(--rightPadding);
			max-width: calc(100vw - var(--imgSize) - var(--rightPadding));

			.myHeader-right-name {
				display: flex;
				align-items: center;
				font-weight: bold;

				.myHeader-right-name-text {
					max-width: 500rpx;
					white-space: nowrap;
					overflow: hidden;
					text-overflow: ellipsis;
				}

				.myHeader-right-name-icon {
					width: 100rpx;
					color: var(--color1);
					margin-left: var(--padding1);
				}
			}

			.myHeader-right-vip {
				font-size: var(--fontSizeM);
				color: var(--colorText3);
				margin: 4rpx 0;
			}

			.myHeader-right-userId {
				font-size: var(--fontSizeM);
				display: flex;
				align-items: center;

				.myHeader-right-userId-label {
					color: var(--colorText3);
				}

				.myHeader-right-userId-value {
					color: var(--color1);
				}
			}

		}
	}
</style>