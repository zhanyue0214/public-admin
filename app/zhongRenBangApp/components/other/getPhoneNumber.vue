<template>
	<button open-type="getPhoneNumber" @getAuthorize="toGetPhoneNumber">获取手机号</button>
</template>

<script lang="ts" setup>
	import { relPhoneNumber } from '@/api/user';
	import { isNull, showToast } from '@/api/public'


	function toGetPhoneNumber(e) {
		// #ifdef MP-ALIPAY
		my.getPhoneNumber({
			success: (res) => {
				relPhoneNumber(res.response)
			},
			fail: (res) => {
				console.log(res);
			},
		});
		// #endif

	}
</script>

<style>
</style>