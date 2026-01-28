
import { showToast } from '@/api/public';
import { useXianWanStore } from '@/stores/xianWan'
import { getDeviceInfo } from '@/api/mobileAndroid';
import { xianWanFormMesType } from '@/entities/xianwan';

// #ifdef APP-PLUS
const mittModule = uni.requireNativePlugin('MiitModule');
// #endif


// 获取配置
export const getXianWanFormMes = async () => {
	const store = useXianWanStore()
	let mes = store.xianWanFormMes;
	if (mes.state == 0) {
		store.xianWanFormMes.state = 2
		let formMes = {} as xianWanFormMesType
		// 未获取
		// #ifdef H5
		formMes = { "adtype": "0", "ptype": "2", "alldevices": { "imei": "864259037282891", "imsi": [""], "imsi2": "", "uuid": "864259037282891", "oaid": "", "oaid2": "" }, "page": 1, "androidosv": 23 }
		// #endif
		// #ifdef APP-PLUS
		let Build = plus.android.importClass("android.os.Build");
		// 获取系统信息
		const systemInfo = uni.getSystemInfoSync();
		let getDeviceInfoRes = await getDeviceInfo()
		let sdk_int = Build.VERSION.SDK_INT;
		let deviceid = null
		// 方法二：使用 osName 字段 (更直观)
		switch (systemInfo.platform) {
			case 'android':
				// 安卓
				formMes.ptype = "2"
				if (sdk_int >= 29) {
					deviceid = "0"
				} else {
					deviceid = plus.device.imei;
					let index = deviceid.indexOf(',');
					if (index > 0) {
						deviceid = deviceid.substring(0, index);
					}
				}
				getDeviceInfoRes.alldevices.imei = deviceid
				getDeviceInfoRes.alldevices.oaid = await getOaId()
				formMes.androidosv = Build.VERSION.SDK_INT
				formMes.alldevices = JSON.stringify(getDeviceInfoRes.alldevices)
				break;
			case 'ios':
				// ios
				formMes.ptype = "1"
				let NSUUID = plus.ios.importClass('NSUUID');
				let UIDevice = plus.ios.importClass("UIDevice");
				let currentDevice = UIDevice.currentDevice();
				let identifierForVendor = currentDevice.identifierForVendor().UUIDString();
				let ASIdentifierManager = plus.ios.importClass('ASIdentifierManager');
				let sharedManager = ASIdentifierManager.sharedManager();
				deviceid = sharedManager.advertisingIdentifier().UUIDString();
				formMes.alldevices = JSON.stringify(getDeviceInfoRes.alldevices)
				break;
			default:
				showToast("获取系统类型有误")
				return
		}
		// #endif
		store.xianWanFormMes.mes = formMes
		store.xianWanFormMes.state = 1
	} else if (mes.state == 1) {
		// 已获取
	} else if (mes.state == 2) {
		// 获取中
		await new Promise((resolve) => {
			let id = setInterval(function () {
				// 等待服务列表获取完毕
				if (store.xianWanFormMes.state == 1 || store.xianWanFormMes.state == 3) {
					// 等待完成
					clearInterval(id)
					resolve("");
				}
			}, 100);
		});
	}
	return store.xianWanFormMes.mes;
}

// 获取oaId
function getOaId() : Promise<string> {
	return new Promise((resolve) => {
		mittModule.getAsyncFunc((ret) => {
			var retInfo = "support:" + ret.support +
				"  \nisLimited:" + ret.isLimited +
				"\noaid:" + ret.oaid;
			resolve(ret.oaid);
		});
	});

}