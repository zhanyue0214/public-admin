<template>
	<!-- 任务广告：https://opendocs.alipay.com/admedia/0f459c?pathHash=5f434032 -->
	<view class="myAdTesk">
		<!-- 整个任务栏都可被点击，已经完成的任务就不支持再次被点击，保证adBizId一定有值，需要加a:if判断 -->
		<!-- <view a:for="{{ taskList }}">
		  <ad-task-component adBizId="{{item.adBizId}}" key="{{item.adBizId}}" a:if="{{item.adBizId}}">
		    自定义样式内容
		    <view class="taskContainer">
		      <view>
		        <view class="title">
		          {{item.taskTitle}}
		        </view>
		        <view class="subtitle">
		          {{item.taskSubTitle}}
		        </view>
		      </view>
		  
		      <view class="button">
		        {{item.taskClickButtonDescription}}
		      </view>
		      <view a:if="{{item.taskStatus === 'FINISHED'}}" class="button">
		        已完成
		      </view>
		    </view>
		  </ad-task-component>
		</view> -->

		<!-- 仅按钮可被点击 -->
		<view v-for="item in taskUpdateMyTaskList" :key="item.id">
			<indexTaskSingle :mes="item" />
		</view>
		<!-- <view v-for="item in taskList" :key="item.adBizId + 'sa'">
			<view v-if="item.taskStatus != 'FINISHED' && item.adBizId" :key="item.taskTitle">
				<view class="taskContainer">
					<view>
						<view class="title">
							{{item.taskTitle}}
						</view>
						<view class="subtitle">
							{{item.taskSubTitle}}
						</view>
					</view>

					<ad-task-component :adBizId="item.adBizId">
						<view class="button">
							{{item.taskClickButtonDescription}}111
						</view>
					</ad-task-component>
					<view v-if="item.taskStatus === 'FINISHED'" class="button">
						已完成
					</view>
				</view>
			</view>
		</view> -->
	</view>
</template>

<script lang="ts" setup>
	import indexTaskSingle from "@/components/index/indexTask/indexTaskSingle.vue"
	import { onMounted, onUnmounted, ref } from 'vue';
	import { onLoad, onUnload } from "@dcloudio/uni-app"
	import { adTaskType } from "@/entities/ad"
	import { taskType } from "@/entities/task";
	import { isNotNull, isNull, showToast } from '@/api/public';
	import { getAdMes, getAd5Commission } from '@/api/app';
	import { checkAdTask } from "@/api/task";
	import { adIsGame, adTaskUpdateMyTaskMes } from "@/api/ad";


	// #ifdef MP-ALIPAY
	const plugin = requirePlugin('xlightPlugin'); // 插件引入
	// #endif


	const sdk = ref(null)
	const spaceCode = ref(null)
	const taskList = ref<adTaskType[]>([])
	const taskIdList = ref<string[]>([])
	const taskUpdateMyTaskList = ref<taskType[]>([])

	onMounted(async () => {
		// #ifdef MP-ALIPAY
		let res = await getAdMes()
		spaceCode.value = res.ad5SpaceCode
		// 该函数若是不在onLoad中初始化，则一定保证只能调用一次，多次调用将会导致任务回调触发多次
		await initTask();
		// #endif
		// //测试
		// // #ifdef H5
		// adTaskUpdateMyTask(taskList.value)
		// // #endif

	})

	onUnmounted(() => {
		// 在 onUnload 阶段，需要将组件销毁
		if (sdk.value != null) {
			sdk.value.destroy();
		}
	})

	// 任务数据的刷新，加一层try catch，load异常时会抛出错误
	async function refresh() {
		try {
			await sdk.value.load();
		} catch (error) {
			console.log(error);
		}
	}

	async function initTask() {
		sdk.value = plugin.createTaskAd({
			// 参数传入 spaceCode
			adUnitId: spaceCode.value
		});
		// 任务完成调用
		sdk.value.onTaskFinished(async (ad : adTaskType) => {
			// ...可处理任务完成后的逻辑
			let checkRes = await checkAdTask(ad.adBizId, adIsGame(ad.taskTitle, ad.taskSubTitle))
			if (checkRes.isFinish) {
				// 成功,去掉当前任务
				removeByAdBizId(ad.adBizId)
			}
			showToast(checkRes.resMes)
		});
		// 订阅数据更新事件
		sdk.value.onUpdate((list : adTaskType[]) => {
			taskList.value = list
			// 转成适配组件的对象
			adTaskUpdateMyTask(list)
			// item.taskStatus != 'FINISHED' && item.adBizId
			// taskUpdateMyTaskList
		});
		// 任务错误的回调
		sdk.value.onError((error) => {
			// 组件报错时的逻辑处理
			console.log(error);
		});
		// 任务数据的加载，这是一个异步函数，前面一定要加await
		await sdk.value.load();
	}

	/**
	 * ad广告对象属性转成我们内部对象
	 */
	async function adTaskUpdateMyTask(list : adTaskType[]) {
		// 转成适配组件的对象
		let adMes = await getAdMes()
		let ad5Commission = await getAd5Commission()
		let mes = adTaskUpdateMyTaskMes(list, adMes.ad5NotTaskCategoryList, ad5Commission)
		taskIdList.value = mes.idList
		taskUpdateMyTaskList.value = mes.taskList
	}

	/**
	 * 去掉列表中的指定任务，防止列表存在已完成的任务
	 * @param {Object} adBizId
	 */
	function removeByAdBizId(adBizId : string) {
		if (isNull(adBizId)) {
			return
		}
		let index = taskIdList.value.indexOf(adBizId)
		if (index >= 0) {
			taskIdList.value.splice(index, 1)
			taskUpdateMyTaskList.value.splice(index, 1)
		}
	}
</script>

<style lang="less">
	.myAdTesk {
		width: 100%;
	}
</style>