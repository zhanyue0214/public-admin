import { carouselChartListType } from "../entities/app";
import { useUserStore } from "@/stores/user";

export const isNull = (e : any) => {
	return e == null || e == undefined || (typeof e == "string" && e == "") ||
		(typeof e == "string" && e == "null") ||
		(typeof e == "string" && e == "undefined");
}

export const isNotNull = (e : any) => {
	let typeofE = typeof e;
	if (typeofE == "string") {
		return e != null && e != undefined && e != '';
	} else if (Array.isArray(e)) {
		return e.length > 0
	} else {
		return e != null && e != undefined;
	}
}

// 校验数组是否非空
export const isNotNullList = (e : any) => {
	if (isNull(e)) {
		return false
	}
	return e.length > 0
}

export const textCheckNull = (e : any) => {
	if (isNull(e)) {
		e = "";
	}
	return e;
}

/**
 * 弹窗提示
 * title	提示内容
 * icon		样式
 * mask		是否开启遮罩层
 */
export const showToast = (title : string, icon ?: 'success' | 'loading' | 'error' | 'none' | 'fail' | 'exception', mask ?: boolean) => {
	if (isNull(icon)) {
		icon = "none";
	}
	uni.showToast({
		icon: icon,
		title: title,
		mask: mask
	})
}

/**
 * 弹窗提示并返回上一页
 */
export const showToastAndNavigateBack = (title : string) => {
	showToast(title, null, true);
	navigateBack(800);
}

// 校验form表单data,清除空值
export const checkFormData = (data : any) => {
	if (isNull(data)) {
		return {};
	}
	let key = Object.keys(data);
	if (key.length > 0) {
		key.forEach(a => {
			let v = data[a];
			if (isNull(v)) {
				delete data[a];
			}
		})
	}
	return data;
}

// 手机号校验
export const chechPhone = (phone : string) => {
	let phone2 = phone;
	let regExp = /^1[3-9]\d{9}$/;
	if (!regExp.test(phone2)) {
		showToast("手机号有误");
		return false;
	}
	return true;
}

/**
 * 身份证校验
 */
export function cehckIdCard(id : string) {
	// 检查是否为18位数字或数字加X结尾
	if (!/^\d{17}[\dX]$/i.test(id)) {
		return false;
	}

	// 将最后一位X替换为10进行计算
	const idWithoutLast = id.substring(0, 17);
	const lastChar = id.substring(17).toUpperCase(); // 大写处理，因为校验码可能是'X'
	const factor = [7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2];
	const checkCode = ['1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'];
	let sum = 0;

	// 计算前17位数字与系数的乘积之和
	for (let i = 0; i < factor.length; i++) {
		sum += parseInt(idWithoutLast[i], 10) * factor[i];
	}

	// 获取余数对应的校验码，并与最后一位校验码对比
	const mod = sum % 11;
	return checkCode[mod] === lastChar;
}

/**
 * 获取当前日期
 */
export const getNowDate = () => {
	const currentDate = new Date();
	const year = currentDate.getFullYear();
	let month : string | number = currentDate.getMonth() + 1; // 月份从0开始，需要加1
	if (month < 10) {
		month = "0" + month;
	}
	let day : string | number = currentDate.getDate();
	if (day < 10) {
		day = "0" + day;
	}
	return year + "-" + month + "-" + day;
}

// /**
//  * 拨打客服电话
//  */
// export const callCustomerService = async () => {
// 	let res = await getConfig();
// 	if (!res.success) {
// 		return;
// 	}
// 	let phone = res.data.phone;
// 	if (isNull(phone)) {
// 		showToast("后台暂未设置客服电话");
// 		return;
// 	}
// 	uni.makePhoneCall({
// 		phoneNumber: phone
// 	})
// }

/**
 * 回退到上一页
 *  ms	延迟的毫秒
 */
export const navigateBack = (ms ?: number) => {
	if (isNull(ms)) {
		ms = 0;
	}
	setTimeout(function () {
		let s = getCurrentPages();
		if (s.length > 1) {
			// 有上一页
			uni.navigateBack();
		} else {
			// 没有上一页
			uni.switchTab({
				url: "/pages/index/index"
			})
		}
	}, ms);
}

export const showModal = (title ?: string, content ?: string) => {
	return new Promise<boolean>(async (resolve, reject) => {
		uni.showModal({
			title: title,
			content: content,
			success: function (res) {
				return resolve(res.confirm == true);
			}
		});
	})
}

/**
 * 校验字符串是否是数字
 */
export const isNumeric = (str : any) => {
	return !isNaN(parseFloat(str)) && isFinite(str);
}

/**
 * 菜单按钮点击跳转
 */
export const toJump = (mes : carouselChartListType) => {
	if (isNull(mes) || isNull(mes.jumpType)) {
		return
	}
	switch (mes.jumpType) {
		case "1":
			// h5
			jumpH5(mes.jumpH5)
			break;
		case "2":
			// 小程序
			uni.navigateToMiniProgram({
				appId: mes.jumpAppletAppid,
				path: mes.jumpAppletPath,
				fail(res) {
					// 打开失败
					showToast("跳转失败：" + res)
				}
			})
			break;
		case "3":
			// 任务
			uni.navigateTo({
				url: "/pages/taskDetail/taskDetail?id=" + mes.jumpTaskId
			})
			break;
		case "4":
			uni.navigateTo({
				url: "/pages/myWeb/myWeb?url=" + mes.jumpH5
			})
			break;
		default:
			// 不跳转
			break;
	}
}

/**
 * 打开h5
 */
export const jumpH5 = (url : string) => {
	if (isNull(url)) {
		return
	}
	// #ifdef MP-ALIPAY
	let link = "https://render.alipay.com/p/s/i/?scheme=" + encodeURIComponent("alipays://platformapi/startapp?appId=20000067%26url=") + encodeURIComponent('https:' + url)
	my.ap.navigateToAlipayPage({
		path: link
	})
	// #endif
	// #ifdef H5
	window.open(url, "_blank")
	// #endif
	// #ifndef MP-ALIPAY && H5
	showToast("当前平台暂不支持该功能")
	// #endif
}

/**
 * 复制字符串
 */
export const copyStr = (str : string, showMes ?: string) => {
	uni.setClipboardData({
		data: str,
		success() {
			showToast(isNotNull(showMes) ? showMes : "复制成功")
		}
	});

}

// 获取appId
export const getAppId = () => {
	// #ifdef H5
	return "2021004149632870"
	// #endif
	// #ifndef H5
	const accountInfo = uni.getAccountInfoSync()
	return accountInfo.miniProgram.appId
	// #endif
}

/**
 * 字符串是否为域名
 * @param {Object} str 字符串
 */
export function isValidDomain(str : string) {
	// 更复杂的正则表达式，支持国际化域名和一些特殊情况
	var regex = /^(?![0-9]+$)(?!.*-$)(?!-)[a-zA-Z0-9-]{1,63}(\.[a-zA-Z0-9-]{1,63})*(\.[a-zA-Z]{2,})+$/;
	return regex.test(str);
}



/**
 * 跳转到规则协议说明
 * @param {Object} type 字符串
 */
export function toRule(type : string) {
	uni.navigateTo({
		url: "/pages/myRule/myRule?type=" + type
	})
}

/**
 * 秒转成时间字符串
 */
export function secondsToFullTimeString(seconds : number) {
	const hours = Math.floor(seconds / 3600);
	const minutes = Math.floor((seconds % 3600) / 60);
	const secs = seconds % 60;
	const parts = [];
	if (hours > 0) parts.push(`${hours}时`);
	if (minutes > 0) parts.push(`${minutes}分`);
	if (secs > 0 || parts.length === 0) parts.push(`${secs}秒`);
	return parts.join('');
}

/**
 * 今日游戏任务完成数+1
 */
export function todayCompleteGameTasksCountAdd() {
	const userStore = useUserStore()
	const completeGameTasksMes = userStore.todayCompleteGameTasksMes
	let count = completeGameTasksMes.count
	if (userStore.todayCompleteGameTasksMes.state == 0 || isNull(count)) {
		return
	}
	userStore.todayCompleteGameTasksMes.count = userStore.todayCompleteGameTasksMes.count + 1
}