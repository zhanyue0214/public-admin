import { getTryApiListType } from "../entities/xianwan";
import { showToast } from "@/api/public";

/**
 * 获取安卓
 * 1.安卓操作系统版本号
 * 2.安卓imei 或 oaid
 * 来源：文心快码 AI 回答结果
 */
export async function getDeviceInfo() : Promise<getTryApiListType> {
	let res = {
		androidosv: null,
		alldevices: {
			imei: "",
			imsi: "",
			imsi2: "",
			uuid: "",
			oaid: "",
			oaid2: "",
		}
	}
	//Android OAID获取方法介绍
	return new Promise((resolve, reject) => {
		let Build = plus.android.importClass("android.os.Build");
		res.androidosv = Build.VERSION.SDK_INT;
		if (res.androidosv >= 29) {
			plus.device.getOAID({
				success: function (e) {
					res.alldevices.oaid = e.oaid
					// console.log('getOAID success: ' + JSON.stringify(e));
					// that.msa_oaid = e.oaid;
					resolve(res)
				},
				fail: function (e) {
					showToast("获取oaid失败")
					// console.log('getOAID failed: ' + JSON.stringify(e));
					// // that.msa_oaid = ''
					// console.log(e.oaid);
				}
			});
		} else {
			//Android IMEI获取方法介绍
			plus.device.getInfo({
				success: function (e) {
					res.alldevices.imei = e.imei;
					res.alldevices.uuid = e.uuid;
					res.alldevices.imsi = e.imsi;
					resolve(res)
				},
				fail: function (e) {
					showToast("获取imei失败")
					// console.log('getDeviceInfo failed: ' + JSON.stringify(e));
				}
			});
		}
	});
}