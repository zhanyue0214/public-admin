<template>
	<view class="content">
		<adType :list="adTypeList" :choose="formMes.adtype" @update="updateChoose" />
		<adList :list="adMes.items" @choose="chooseAd" />
	</view>
</template>

<script lang="ts" setup>
	import adType from "@/components/index/adType.vue"
	import adList from "@/components/index/adList.vue"
	import { onLoad, onShow } from "@dcloudio/uni-app"
	import { onMounted, ref, watch } from 'vue';
	import { getSystemType, isNotNull, showToast } from '@/api/public';
	import { getAdType, tryApiAdClick, tryApiAdInfo, tryApiList, myActionAdList } from '@/api/app';
	import { getDeviceInfo } from '@/api/mobileAndroid';
	import { xianWanFormMesType, tryApiAdClickType, tryApiListItemsType, tryApiListType } from '@/entities/xianwan';
	import { labelValueType } from '@/entities/app';
	import { getUserIdOrNull, getUserMes, toCacheLogin } from "@/api/user";
	import { getXianWanFormMes } from "@/api/xianWan";
	import { AD_LINK } from "@/api/appConst";

	const userId = ref("")
	const currentWebview = ref(null)
	const initStatus = ref(false)

	onLoad(() => {
		init()
	})

	onShow(async () => {
		let loginId = await getUserIdOrNull()
		if (loginId != userId.value) {
			// 登录id有变更
			userId.value = loginId
			if (initStatus.value && adTypeList.value.length > 0) {
				updateChoose(adTypeList.value[0].value)
			}
		}
	})

	const formMes = ref<xianWanFormMesType>({
		adtype: null,
		ptype: null,
		alldevices: null,
		page: 1
	})

	const adTypeList = ref<labelValueType[]>([])
	const adMes = ref<tryApiListType>({
		items: []
	})

	async function init() {
		// 获取设备信息
		formMes.value = await getXianWanFormMes()
		adTypeList.value = await getAdType()
		if (adTypeList.value.length > 0) {
			updateChoose(adTypeList.value[0].value)
		}
		initStatus.value = true
	}

	async function getTryApiList() {
		let res = await tryApiList(formMes.value)
		adMes.value = res
	}

	async function getMyActionAdList() {
		let res = await myActionAdList(formMes.value)
		adMes.value = res
	}

	async function chooseAd(e : tryApiListItemsType) {
		let res = await getUserMes()
		if (isNotNull(res.id)) {
			uni.setStorageSync(AD_LINK, e.adlink)
			uni.navigateTo({
				url: "/pages/myWeb/myWeb"
			})
		}


		// let wv = plus.webview.create(e.adlink, "xw", {
		// 	titleNView: {
		// 		backgroundColor: "#0066CC",
		// 		titleColor: '#000000',
		// 		titleText: '闲玩',
		// 		autoBackButton: true,
		// 	}
		// });
		// // wv.appendJsFile('_www/hybrid/html/xianwan.js');


		// // 监听标题栏返回按钮点击事件
		// wv.addEventListener('titleNViewButtonClick', function(e) {
		//     if (e.index === 0) { // 0 表示返回按钮
		//         // 检查是否可以后退
		//         wv.canBack(function(e) {
		//             if (e.canBack) {
		//                 // 可以后退，执行后退操作
		//                 wv.back();
		//             } else {
		//                 // 不能后退，关闭当前WebView
		//                 plus.webview.close(wv);
		//             }
		//         });
		//     }
		// });

		// wv.addEventListener("loaded", (function () { //android 可写外面   ios的js注入必须在页面加载完成后
		// 	console.log("开始注入js");
		// 	wv.appendJsFile('_www/hybrid/html/xianwan.js')
		// 	console.log("注入js完成");
		// }));

		// wv.show();
		// currentWebview.append(wv); //一定要append到当前的页面里！！！才能跟随当前页面一起做动画，一起关闭


		// plus.runtime.openWeb(e.adlink);
		// uni.navigateTo({
		// 	url: "/pages/adInfo/adInfo?adid=" + e.adid
		// })
	}

	function updateChoose(e : string) {
		formMes.value.adtype = e
		formMes.value.page = 1
		if(e == '我参与的'){
			// 我参与的
			getMyActionAdList()
		}else{
			getTryApiList()
		}
	}
</script>

<style>

</style>