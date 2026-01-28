<template>
	<view class="container">
		<!-- 顶部轮播图 -->
		<view class="banner-container">
			<swiper :autoplay="true" :interval="3000" :duration="500" indicator-dots
				indicator-color="rgba(255,255,255,0.3)" indicator-active-color="#ffffff">
				<swiper-item>
					<view class="banner">
						<image
							src="https://p3-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/2e295abc5bd94a99b04a6534d5f86028.jpg~tplv-a9rns2rl98-24:720:720.image?rcl=202509232002130203870C19DA6D99CB34&rk3s=8e244e95&rrcfp=8a172a1a&x-expires=1759233734&x-signature=nB1jSBUdsauzrLVnFNd2EedBJh4%3D"
							mode="widthFix" class="banner-img" alt="新用户注册奖励翻倍活动"></image>
						<view class="banner-text">新用户注册奖励翻倍</view>
					</view>
				</swiper-item>
				<swiper-item>
					<view class="banner">
						<image src="https://picsum.photos/720/300?random=1" mode="widthFix" class="banner-img"
							alt="周末任务奖励提升活动"></image>
						<view class="banner-text">周末任务奖励提升50%</view>
					</view>
				</swiper-item>
			</swiper>
		</view>

		<!-- 余额信息 -->
		<view class="balance-container">
			<view class="balance-item">
				<text class="balance-label">当前余额</text>
				<text class="balance-amount">¥15.8</text>
			</view>
			<view class="balance-item">
				<text class="balance-label">累计提现</text>
				<text class="balance-amount">¥86.5</text>
			</view>
		</view>

		<!-- 任务分类标签 -->
		<view class="tabs">
			<view v-for="(tab, index) in tabs" :key="index" @click="activeTab = index"
				:class="['tab-item', activeTab === index ? 'tab-active' : '']">
				{{ tab }}
			</view>
		</view>

		<!-- 任务列表 -->
		<view class="task-list">
			<view v-for="(task, index) in filteredTasks" :key="index" class="task-item">
				<view class="task-info">
					<view class="task-title">{{ task.title }}</view>
					<view class="task-desc">{{ task.desc }}</view>
					<view class="task-remaining">剩余: {{ task.remaining }}份</view>
				</view>
				<view class="task-action">
					<view class="task-reward">+¥{{ task.reward }}</view>
					<button class="join-btn" @click="joinTask(task.id)">立即参与</button>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		computed
	} from 'vue';

	// 标签数据
	const tabs = ['全部任务', '简单任务', '高佣任务'];
	const activeTab = ref(0);

	// 任务数据
	const tasks = ref([{
			id: 1,
			title: '注册体验APP',
			desc: '完成注册并体验3分钟',
			reward: 1.5,
			remaining: 128,
			type: 1 // 1:全部, 2:简单, 3:高佣
		},
		{
			id: 2,
			title: '问卷调查',
			desc: '完成5分钟问卷调查',
			reward: 0.8,
			remaining: 56,
			type: 2
		},
		{
			id: 3,
			title: '商品体验评价',
			desc: '购买指定商品并评价',
			reward: 3.0,
			remaining: 23,
			type: 3
		},
		{
			id: 4,
			title: '分享好友',
			desc: '成功邀请3位好友注册',
			reward: 5.0,
			remaining: 89,
			type: 3
		},
		{
			id: 5,
			title: '每日签到',
			desc: '连续签到7天',
			reward: 0.5,
			remaining: 999,
			type: 2
		},
		{
			id: 5,
			title: '每日签到',
			desc: '连续签到7天',
			reward: 0.5,
			remaining: 999,
			type: 2
		},
		{
			id: 5,
			title: '每日签到',
			desc: '连续签到7天',
			reward: 0.5,
			remaining: 999,
			type: 2
		},
		{
			id: 5,
			title: '每日签到',
			desc: '连续签到7天',
			reward: 0.5,
			remaining: 999,
			type: 2
		}
	]);

	// 根据选中的标签筛选任务
	const filteredTasks = computed(() => {
		if (activeTab.value === 0) {
			return tasks.value; // 全部任务
		} else if (activeTab.value === 1) {
			return tasks.value.filter(task => task.type === 2); // 简单任务
		} else {
			return tasks.value.filter(task => task.type === 3); // 高佣任务
		}
	});

	// 参与任务
	const joinTask = (taskId) => {
		// 这里可以添加参与任务的逻辑
		uni.showToast({
			title: '已参与任务',
			icon: 'success'
		});
		console.log('参与任务:', taskId);
	};
</script>

<style scoped>
	@import url("@/static/css/index.css");

	.container {
		background-color: #f5f5f5;
		min-height: 100vh;
	}

	/* 轮播图样式 */
	.banner-container {
		width: 100%;
	}

	.banner {
		position: relative;
		width: 100%;
	}

	.banner-img {
		width: 100%;
		height: auto;
		border-radius: 0 0 16rpx 16rpx;
	}

	.banner-text {
		position: absolute;
		left: 30rpx;
		bottom: 30rpx;
		color: #ffffff;
		font-size: 32rpx;
		font-weight: bold;
		text-shadow: 0 2rpx 4rpx rgba(0, 0, 0, 0.3);
	}

	/* 余额信息样式 */
	.balance-container {
		display: flex;
		justify-content: space-around;
		padding: 30rpx 0;
		background-color: #ffffff;
		margin: 20rpx;
		border-radius: 16rpx;
		box-shadow: 0 2rpx 10rpx rgba(0, 0, 0, 0.05);
	}

	.balance-item {
		text-align: center;
	}

	.balance-label {
		font-size: 28rpx;
		color: #666666;
	}

	.balance-amount {
		display: block;
		font-size: 36rpx;
		font-weight: bold;
		color: var(--color1);
		margin-top: 10rpx;
	}

	/* 标签样式 */
	.tabs {
		display: flex;
		padding: 0 20rpx;
		background-color: #ffffff;
		margin: 0 20rpx;
		border-radius: 16rpx 16rpx 0 0;
	}

	.tab-item {
		flex: 1;
		text-align: center;
		padding: 25rpx 0;
		font-size: 30rpx;
		color: #666666;
		position: relative;
	}

	.tab-active {
		color: #ff5722;
		font-weight: bold;
	}

	.tab-active::after {
		content: '';
		position: absolute;
		bottom: 0;
		left: 50%;
		transform: translateX(-50%);
		width: 60rpx;
		height: 6rpx;
		background-color: #ff5722;
		border-radius: 3rpx;
	}

	/* 任务列表样式 */
	.task-list {
		background-color: #ffffff;
		margin: 0 20rpx 20rpx 20rpx;
		border-radius: 0 0 16rpx 16rpx;
		padding-bottom: 20rpx;
	}

	.task-item {
		display: flex;
		justify-content: space-between;
		align-items: center;
		padding: 25rpx;
		border-bottom: 1px solid #f5f5f5;
	}

	.task-item:last-child {
		border-bottom: none;
	}

	.task-info {
		flex: 1;
	}

	.task-title {
		font-size: 32rpx;
		font-weight: bold;
		color: #333333;
		margin-bottom: 10rpx;
	}

	.task-desc {
		font-size: 26rpx;
		color: #666666;
		margin-bottom: 10rpx;
	}

	.task-remaining {
		font-size: 24rpx;
		color: #999999;
	}

	.task-action {
		display: flex;
		flex-direction: column;
		align-items: flex-end;
	}

	.task-reward {
		font-size: 28rpx;
		color: #ff5722;
		margin-bottom: 15rpx;
		font-weight: bold;
	}

	.join-btn {
		background-color: var(--color1);
		color: #ffffff;
		border-radius: 60rpx;
		padding: 15rpx 30rpx;
		font-size: 26rpx;
		line-height: normal;
	}
</style>