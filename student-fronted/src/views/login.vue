<template xmlns:el-radio="http://www.w3.org/1999/html">
  <div class="login-container">
    <div class="login-box">
      <div class="login-header">
        <img src="@/assets/logo.png" alt="logo" class="logo-img" v-if="hasLogo"> <h2 class="title">学生信息管理系统</h2>
        <p class="sub-title">欢迎登录，请开始您的管理工作</p>
      </div>
      <el-form-item prop="role" style="margin-bottom: 20px;">
        <el-radio-group  v-model="loginForm.role" class="role-group">
          <el-radio :label ="1">我是学生</el-radio>
          <el-radio :label ="0">我是管理员</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-form :model="loginForm" :rules="rules" ref="loginFormRef" size="large" class="login-form">
        <el-form-item prop="username">
          <el-input
              v-model="loginForm.username"
              placeholder="请输入用户名"
              prefix-icon="User"
              clearable
          />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              prefix-icon="Lock"
              show-password
          />
        </el-form-item>

        <el-form-item prop="captcha">
          <div class="captcha-container">
            <el-input
                v-model="loginForm.captcha"
                placeholder="验证码"
                prefix-icon="Key"
                class="captcha-input"
                @keyup.enter="handleLogin"
            />
            <div class="captcha-img-box" v-loading="captchaLoading" element-loading-background="rgba(240, 242, 245, 0.8)">
              <img
                  v-if="captchaImg"
                  :src="captchaImg"
                  @click="getCaptcha"
                  class="captcha-img"
                  title="看不清？点击刷新"
                  alt="验证码"
              />
            </div>
          </div>
        </el-form-item>

        <el-button type="primary" class="login-btn" :loading="loading" @click="handleLogin" round>
          立即登录
        </el-button>
        <div style="margin-top:15px; text-align:right;">
          <span style="font-size:14px; color:#667eea; cursor: pointer;opacity: 0.8;"@click="router.push('/register')">
            没有账号？去注册
          </span>
        </div>
      </el-form>
    </div>
    <div class="login-footer">
      学生管理系统
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import request from '@/utils/request'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock, Key } from '@element-plus/icons-vue'

const router = useRouter()
const loginFormRef = ref(null)
const loading = ref(false)
const captchaLoading = ref(false) // 验证码加载状态
const captchaImg = ref('')
const hasLogo = ref(true) // 如果你在 assets 里放了 logo.png，把这里改成 true

const loginForm = reactive({
  username: '',
  password: '',
  captcha: '',
  uuid: '',
  role: 1
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  captcha: [{ required: true, message: '请输入验证码', trigger: 'blur' }],
  role:[{required: true, message:'请选择登陆身份', trigger:'change'}],
}

// 获取验证码
const getCaptcha = async () => {
  captchaLoading.value = true
  try {
    const res = await request.get('/captcha')
    if (res.code === 200) {
      captchaImg.value = res.data.image
      loginForm.uuid = res.data.uuid
    }
  } catch (e) {
    ElMessage.error('验证码获取失败，请检查后端服务')
  } finally {
    captchaLoading.value = false
  }
}

const handleLogin = () => {
  loginFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const res = await request.post('/user/login', loginForm)
        localStorage.setItem('user', JSON.stringify(res.data))
        ElMessage.success({ message: '登录成功，欢迎回来！', type: 'success', duration: 2000 })
        router.push('/student')
      } catch (e) {
        getCaptcha()

        loginForm.password = ''
        loginForm.captcha = ''
      } finally {
        loading.value = false
      }
    }
  })
}

onMounted(() => {
  getCaptcha()
})
</script>

<style scoped lang="scss">
/* 使用 scss 预处理器让 CSS 结构更清晰 (Vite 默认支持) */

.role-group {
  width: 100%;
  display: flex;
  justify-content: center;

  :deep(.el-radio){
    margin-right: 30px;
    .el-radio__label{
      font-size: 16px;
      color:#333333;
    }
    &.is-checked .el-radio__label {
      color: #667eea; /* 选中时变成主题色 */
      font-weight: bold;
    }

    .el-radio__inner {
      border-color: #999;
    }

    &.is-checked .el-radio__inner {
      border-color: #667eea;
      background: #667eea;
    }
  }
}

.login-container {
  height: 100vh;
  width: 100%;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;

  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  background-size: cover;
  position: relative;
  overflow: hidden;


}

.login-box {
  width: 420px;
  padding: 50px 35px 30px;

  background: rgba(255, 255, 255, 0.96);
  border-radius: 16px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.2);
  transition: transform 0.3s ease-in-out;

  &:hover {
    // 鼠标悬停时轻微上浮，增加交互感
    transform: translateY(-5px);
  }

  .login-header {
    text-align: center;
    margin-bottom: 40px;

    .logo-img {
      width: 60px;
      height: 60px;
      margin-bottom: 15px;
    }

    .title {
      font-size: 26px;
      font-weight: 600;
      color: #333;
      margin-bottom: 10px;
      letter-spacing: 1px;
    }

    .sub-title {
      font-size: 14px;
      color: #999;
      margin: 0;
    }
  }

  .login-form {
    /* 调整表单项间距 */
    .el-form-item {
      margin-bottom: 25px;
    }

    /* 输入框样式微调，使其更圆润 */
    :deep(.el-input__wrapper) {
      border-radius: 20px;
      box-shadow: none; /* 去掉默认阴影 */
      border: 1px solid #dcdfe6;
      padding-left: 15px;
      transition: all 0.3s;
      background-color: #f5f7fa; // 稍微带点灰底色

      &:hover, &.is-focus {
        border-color: #667eea;
        background-color: #fff;
        box-shadow: 0 0 0 1px #667eea inset !important;
      }
    }
  }
}

/* 验证码区域美化 */
.captcha-container {
  display: flex;
  width: 100%;
  align-items: center;
  justify-content: space-between;

  .captcha-input {
    flex: 1;
    margin-right: 15px;
  }

  .captcha-img-box {
    width: 120px;
    height: 40px;
    border-radius: 20px; // 与输入框保持一致的圆角
    overflow: hidden;
    border: 1px solid #dcdfe6;
    cursor: pointer;
    box-shadow: 0 2px 6px rgba(0,0,0,0.05);
    transition: all 0.3s;
    display: flex;
    align-items: center;
    justify-content: center;

    &:hover {
      border-color: #667eea;
      box-shadow: 0 4px 12px rgba(102, 126, 234, 0.2);
      opacity: 0.9;
    }

    .captcha-img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }
  }
}

.login-btn {
  width: 100%;
  font-size: 16px;
  font-weight: bold;
  letter-spacing: 2px;
  padding: 12px 0;
  margin-top: 10px;
  background: linear-gradient(to right, #667eea, #764ba2); /* 按钮也使用渐变色 */
  border: none;
  transition: all 0.3s;

  &:hover {
    opacity: 0.9;
    transform: scale(1.02); /* 轻微放大 */
    box-shadow: 0 10px 20px rgba(102, 126, 234, 0.3);
  }
}

.login-footer {
  position: absolute;
  bottom: 30px;
  font-size: 13px;
  color: rgba(255, 255, 255, 0.7);
  text-shadow: 0 1px 2px rgba(0,0,0,0.1);
}
</style>