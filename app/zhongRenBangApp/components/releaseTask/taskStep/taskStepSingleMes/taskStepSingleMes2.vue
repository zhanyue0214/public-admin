<template>
	<!-- 图文说明 传二维码 -->
	<view class="taskStepSingleMes-header-mes-main-img">
		<view class="taskStepSingleMes-header-mes-main-img-left">
			<image class="taskStepSingleMes-header-mes-main-img-img" :src="mes.img" mode="widthFix" @click="seeImg">
			</image>
			<view v-if="isNotNull(label)" class="taskStepSingleMes-header-mes-main-img-label">
				{{label}}
			</view>
		</view>
		<view v-if="props.mes.type=='3'" class="taskStepSingleMes-header-mes-main-img-right">
			<view class="taskStepSingleMes-header-mes-main-img-right-button">
				<!-- <view class="taskStepSingleMes-header-mes-main-img-right-button-single" @click="unfinished">
					识别二维码
				</view>
				<view class="taskStepSingleMes-header-mes-main-img-right-button-single" @click="unfinished">
					微信扫一扫
				</view> -->
				<view class="taskStepSingleMes-header-mes-main-img-right-button-single" @click="saveImg">
					保存二维码
				</view>
			</view>
		</view>
		<view v-else-if="props.mes.type=='5'" class="taskStepSingleMes-header-mes-main-img-right">
			<view v-if="isNull(props.mes.imgUserPath)" class="chooseAndAddImg">
				<view class="chooseAndAddImg-null" @click="chooseImg">
					<view class="chooseAndAddImg-null-icon iconfont icon-xiangji">

					</view>
					<view class="chooseAndAddImg-null-text">
						添加图片
					</view>
				</view>
			</view>
			<view v-else class="">
				<image class="taskStepSingleMes-header-mes-main-img-img" :src="mes.imgUserPath" mode="widthFix"
					@click="chooseImg">
				</image>
			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { computed } from 'vue';
	import { isNotNull, isNull } from '@/api/public';
	import { taskStepAddType } from '@/entities/userTask';


	const props = withDefaults(defineProps<{
		mes : taskStepAddType
	}>(), {
		mes: () => {
			return {
				id: null,
				type: null,
				instructions: null,
				taskId: null
			}
		}
	})

	const emit = defineEmits(['seeImg', 'saveImg', 'unfinished', 'chooseImg'])

	const label = computed(() => {
		switch (props.mes.type) {
			case "2":
				return "说明图"
			case "3":
				return "二维码"
			case "5":
				return "验证图"
			default:
				return null;
		}
	})

	function seeImg() {
		emit('seeImg')
	}

	function saveImg() {
		emit('saveImg')
	}

	function unfinished() {
		emit('unfinished')
	}

	function chooseImg() {
		emit('chooseImg')
	}
</script>

<style lang="less" scoped>
	@import url("@/static/css/releaseTask.css");
	@import url("@/static/css/taskStepSingleMes.css");

	
</style>