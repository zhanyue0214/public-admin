<script lang="ts" setup>
	import { onMounted } from 'vue';
	import { useOtherStore } from '@/stores/other'
	import { onLaunch } from "@dcloudio/uni-app"
	import { getUserMes } from "@/api/user"
	onLaunch(() => {
		getUserMes();
		// const res = uni.getSystemInfoSync();
		// let otherStore = useOtherStore()
		// otherStore.getConfigMes()
		// let pageMes = 
		// otherStore.pageMes.state = 1
		// otherStore.pageMes.mes = res
		// let safeAreaInsets = res.safeAreaInsets
		// console.log(safeAreaInsets)
		// console.log(res)
	})

	// export default {
	// 	onLaunch: function() {
	// 		console.log('App Launch')
	// 	},
	// 	onShow: function() {
	// 		console.log('App Show')
	// 	},
	// 	onHide: function() {
	// 		console.log('App Hide')
	// 	}
	// }
</script>

<style>
	/*每个页面公共css */
	@import url("static/css/app.css");
	@import url("static/css/iconfont.css");
</style>