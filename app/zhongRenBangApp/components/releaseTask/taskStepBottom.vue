<template>
	<view class="taskStepBottom releaseTask-single-padding">
		<view class="taskStepBottom-rule" @tap="updateRuleStatus">
			<view class="taskStepBottom-rule-icon iconfont "
				:class="ruleStatus?'taskStepBottom-rule-iconChoose icon-xuanzhongduigou':'icon-weixuanzhongkuang'">
			</view>
			<view class="taskStepBottom-rule-text">
				我已阅读、理解并同意
				<view class="taskStepBottom-rule-text-label" @tap="toReleaseRules">
					《发布规则》
				</view>
				的全部内容
			</view>
		</view>
		<view class="taskStepBottom-prompt">
			<view class="taskStepBottom-prompt-single">
				发布提示
			</view>
			<view class="taskStepBottom-prompt-single">
				1、本平台禁止发布黄、赌、毒及政策等一切法律禁止的内容，详细参考《发布规则》，如果有违反将查封账号不退还账户余额，敬请周知;
			</view>
			<view class="taskStepBottom-prompt-single">
				2、悬赏主对自己发布的任务全权负责、禁止发布虚假诱导性内容，如有违反后果自负;
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { ref } from 'vue';
	import { toRule } from '@/api/public';

	const prop = withDefaults(defineProps<{
		ruleStatus : boolean
	}>(), {
		ruleStatus : false
	})

	const emit = defineEmits(['updateRuleStatus'])


	function updateRuleStatus() {
		emit('updateRuleStatus')
	}

	function toReleaseRules() {
		toRule("taskReleaseRules")
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");

	.taskStepBottom {
		background-color: var(--colorBg);
		font-size: var(--fontSizeM);

		.taskStepBottom-rule {
			display: flex;
			align-items: center;
			flex-wrap: wrap;

			white-space: normal;
			/* 允许文本换行 */
			word-wrap: break-word;
			/* 或者 overflow-wrap: break-word; */
			word-break: break-word;
			/* 在需要时拆分单词 */
			// background-color: antiquewhite;


			.taskStepBottom-rule-icon {
				font-size: var(--fontSize2);
			}

			.taskStepBottom-rule-iconChoose {
				color: var(--color1);
			}

			.taskStepBottom-rule-text {
				display: flex;
				margin-left: var(--padding1);

				// flex-wrap: wrap;
				.taskStepBottom-rule-text-label {
					color: var(--color1);
				}
			}
		}

		.taskStepBottom-prompt {
			color: var(--color1);

			.taskStepBottom-prompt-single {
				margin-top: var(--padding2);
			}
		}
	}
</style>