import { adTaskType, adTaskUpdateMyTaskMesType } from "@/entities/ad";
import { isNotNull } from "@/api/public";
import { taskType } from "@/entities/task";

/**
 * 全屏/插屏广告
 * 
 * adUnitId：广告媒体管理平台 广告位信息 的 spaceCode
 * closeFunction：广告关闭触发的方法
 */
export const createInterstitialAd = (adUnitId : string, closeFunction ?: Function) => {
	// #ifdef MP-ALIPAY
	if (isNotNull(adUnitId)) {
		// console.log(adUnitId, isNotNull(adUnitId))
		let interstitialAd = null;
		if (my.canIUse('createInterstitialAd')) {
			interstitialAd = my.createInterstitialAd({
				adUnitId: adUnitId
			});
			interstitialAd.onClose((res : any) => {
				// 广告关闭事件触发
				if (closeFunction != undefined) {
					closeFunction(res)
				}
			})
		}
		// 广告加载和展示
		// load 加载广告
		interstitialAd.load().then(() => {
			// 加载广告完成之后，通过 show 显示广告
			interstitialAd.show().catch((err) => {
				console.log('插屏/全屏广告显示失败', err);
				if (closeFunction != undefined) {
					closeFunction()
				}
			});
		}).catch((err) => {
			console.log('插屏/全屏广告加载失败', err);
			if (closeFunction != undefined) {
				closeFunction()
			}
		});
	} else if (closeFunction != undefined) {
		// 没有上一个广告,且需要返回方法
		closeFunction(null)
	}
	// #endif
}

/**
 * 激励广告
 * 
 */
export const createRewardedAd = (adUnitId : string) => {
	// #ifdef MP-ALIPAY
	if (isNotNull(adUnitId)) {
		const ad = my.createRewardedAd({
			adUnitId: adUnitId
		});
		// let success = false;
		// 广告实例加载完成
		ad.onLoad(() => {
			// success = true;
			// 展示广告
			ad.load().then(() => {
				ad.show().catch(() => {
					console.log("广告展示失败")
				})
			}).catch(() => {
				// 广告请求数据失败
				console.log("广告请求数据失败")
			})
		});
		// 监听错误原因 
		ad.onError(err => {
			// 处理错误
			console.log("错误:" + err)
		})
		// 监听广告完成
		ad.onClose((res) => {
			if (res.isEnded) {
				// 播放结束
				console.log("播放结束")
			} else {
				// 播放中途退出
				console.log("播放中途退出")
			}
		})

		// // 触发广告数据获取和显示
		// // 注意，广告数据获取和显示应该在上面的回调注册完成(onError、onClose)后才调用
		// if (success) {
		// 	ad.load().then(() => {
		// 		ad.show().catch(() => {
		// 			// 广告展示失败
		// 		})
		// 	}).catch(() => {
		// 		// 广告请求数据失败
		// 	})
		// }

	}
	// #endif
}

/**
 * 校验指定任务是否是游戏
 */
export const adIsGame = (title : string, subTitle : string) : boolean => {
	const gameText = "游戏"
	let taskTitle = false
	let taskSubTitle = false
	if (isNotNull(title)) {
		taskTitle = title.indexOf(gameText) != -1
	}
	if (isNotNull(subTitle)) {
		taskSubTitle = subTitle.indexOf(gameText) != -1
	}
	return taskTitle || taskSubTitle;
}

/**
 * 任务广告获取对象转换成自定义对象
 */
export const adTaskUpdateMyTaskMes = (list : adTaskType[], ad5NotTaskCategoryList : string[], adMoney ?: string) : adTaskUpdateMyTaskMesType => {
	// 转成适配组件的对象
	let myTaskList = [] as taskType[]
	let taskIdList2 = []
	// 是否显示游戏
	let showGame = ad5NotTaskCategoryList.indexOf('game') != -1
	for (let i = 0; i < list.length; i++) {
		let single = list[i]
		let taskCategory = single.taskCategory
		// 第一次过滤带游戏字眼
		let isGame = adIsGame(single.taskTitle, single.taskSubTitle)
		if (isGame) {
			// 标题或副标题带‘游戏’
			if (!showGame || taskCategory == 'PageView') {
				// 关闭显示游戏 | 当前为浏览任务
				continue
			}

		}
		// 第二次过滤只展示指定类型任务
		if (ad5NotTaskCategoryList.indexOf(taskCategory) == -1) {
			// 不是指定类型
			continue
		}
		if (single.taskStatus != 'FINISHED' && single.adBizId) {
			let money
			if(isNotNull(adMoney)){
				money = adMoney
			}else{
				money = single.taskRewardAmount
			}
			myTaskList.push({
				id: single.adBizId,
				img: single.adMerchantLogo,
				title: single.taskTitle,
				subTitle: single.taskSubTitle,
				money: money,
				buttonText: '立即参与',
				type: 1,
				isGame: isGame
			})
		}
	}
	// 根据佣金排序（从高到低）
	myTaskList.sort(function (a, b) {
		return parseInt(b.money) - parseInt(a.money); // 如果b.value大于a.value，则返回正数，实现降序
	});
	for (let i = 0; i < myTaskList.length; i++) {
		let single = myTaskList[i]
		taskIdList2.push(single.id)
	}
	return {
		idList: taskIdList2,
		taskList: myTaskList
	}
}