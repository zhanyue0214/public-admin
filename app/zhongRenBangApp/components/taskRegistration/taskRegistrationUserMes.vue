<template>
	<view class="taskRegistrationUserMes" v-if="mes != null">
		<view class="taskRegistrationUserMes-left">
			<myImg :img="mes.userImg" />
		</view>
		<view class="taskRegistrationUserMes-mes">
			<view class="taskRegistrationUserMes-mes-name">
				{{mes.userName}}
			</view>
			<view class="taskRegistrationUserMes-mes-time">
				<view class="taskRegistrationUserMes-mes-time-single">
					报名时间：{{mes.createTime}}
				</view>
				<view class="taskRegistrationUserMes-mes-time-single">
					提交时间：{{mes.submitTime}}
				</view>
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import myImg from "@/components/my/myImg.vue"
	const props = withDefaults(defineProps<{
		mes : any
	}>(), {
		mes: null
	})
</script>

<style lang="less" scoped>
	.taskRegistrationUserMes {
		display: flex;
		align-items: center;

		.taskRegistrationUserMes-mes {
			margin-left: var(--padding);
			overflow: hidden;
			text-overflow: ellipsis;

			.taskRegistrationUserMes-mes-name {
				white-space: nowrap;
			}

			.taskRegistrationUserMes-mes-time {
				margin-top: 10rpx;

				.taskRegistrationUserMes-mes-time-single {
					color: var(--colorText3);
					font-size: var(--fontSize);
				}
			}
		}
	}
</style>