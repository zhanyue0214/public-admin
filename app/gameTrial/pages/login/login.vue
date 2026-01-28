<template>
	<view class="login">
		<view class="login-main">
			<view class="login-main-title">
				欢迎使用
			</view>
			<view class="login-main-form">
				<input v-model="form.phone" class="login-main-form-single" type="text" placeholder="请输入手机号"
					maxlength="11" />
				<input v-model="form.pwd" class="login-main-form-single" type="text" password placeholder="请输入密码" />
				<input v-if="!isLogin" v-model="ConfirmPwd" class="login-main-form-single" type="text" password
					placeholder="请输入确认密码" />
			</view>
			<view class="login-main-bottom">
				<template v-if="isLogin">
					<view class="login-main-bottom-button" @click="toLogin">
						登 录
					</view>
					<view class="login-main-bottom-label">
						<view class="login-main-bottom-label-single" @click="updateLoginType(false)">
							注册账号
						</view>
					</view>
				</template>
				<template v-else>
					<view class="login-main-bottom-button" @click="toLogin">
						注 册
					</view>
					<view class="login-main-bottom-label">
						<view class="login-main-bottom-label-single" @click="updateLoginType(true)">
							返回登录
						</view>
					</view>
				</template>

			</view>
		</view>
	</view>
</template>

<script lang="ts" setup>
	import { onMounted, ref } from 'vue';
	import { USER_MES } from '@/api/appConst';
	import { checkPhone, isNull, showToast } from '@/api/public';
	import { login, register } from '@/api/login';


	const form = ref({
		phone: "",
		pwd: ""
	})
	const ConfirmPwd = ref("")

	const isLogin = ref(true)

	async function toLogin() {
		if (!checkPhone(form.value.phone)) {
			return false;
		}
		if (isNull(form.value.pwd)) {
			return showToast("密码不能为空")
		}
		let res = null;
		if (isLogin.value) {
			res = await login(form.value)
			if (!res.success) {
				return showToast(res.err)
			}
			showToast("登录成功", null, true)
			uni.switchTab({
				url: "/pages/index/index"
			})
		} else {
			if (form.value.pwd != ConfirmPwd.value) {
				return showToast("两次密码不一致")
			}
			res = await register(form.value)
			if (res) {
				showToast("注册成功，请登录")
				form.value.pwd = ""
				isLogin.value = true
			}
		}
	}

	function updateLoginType(status : boolean) {
		form.value.phone = ""
		form.value.pwd = ""
		ConfirmPwd.value = ""
		isLogin.value = status
	}
</script>

<style lang="less" scoped>
	.login {
		background-color: antiquewhite;
		height: 100vh;
		width: 100vw;
		display: flex;
		align-items: center;
		justify-content: center;

		.login-main {
			background-color: #fff;
			border-radius: var(--borderRadius);
			padding: var(--padding);
			width: 80%;

			.login-main-title {
				text-align: center;
				font-weight: bold;
				font-size: 40rpx;
			}

			.login-main-form {
				.login-main-form-single {
					margin-top: var(--padding2);
					border-bottom: 2rpx solid var(--colorText2);
					padding: var(--padding1) 0;
				}

				.login-main-form-single:first-child {
					margin-top: 0;
				}

			}

			.login-main-bottom {
				margin-top: var(--padding);

				.login-main-bottom-button {
					background-color: var(--color1);
					color: var(--colorText1);
					padding: var(--padding2) 0;
					text-align: center;
					border-radius: var(--borderRadius);
				}

				.login-main-bottom-label {
					display: flex;
					align-items: center;
					justify-content: flex-end;
					margin-top: var(--padding1);
					font-size: var(--fontSizeM);

					.login-main-bottom-label-single {}
				}

			}
		}
	}
</style>