<template>
  <div class="login-container">
    <div class="login-box">
      <div class="login-header">
        <h2 class="title">学生账号注册</h2>
        <p class="sub-title">请验证您的学生档案信息</p>
      </div>

      <el-form :model="form" :rules="rules" ref="formRef" size="large" class="login-form">
        <el-form-item prop="studentNumber">
          <el-input v-model="form.studentNumber" placeholder="请输入学号" prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="name">
          <el-input v-model="form.name" placeholder="请输入真实姓名 (用于验证)" prefix-icon="Postcard" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" placeholder="设置登录密码" prefix-icon="Lock" show-password />
        </el-form-item>
        <el-form-item prop="confirmPassword">
          <el-input v-model="form.confirmPassword" type="password" placeholder="确认密码" prefix-icon="Lock" show-password />
        </el-form-item>

        <el-button type="primary" class="login-btn" :loading="loading" @click="handleRegister" round>
          立即注册
        </el-button>

        <div class="login-footer-link">
          <span @click="router.push('/login')">已有账号？去登录</span>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import request from '@/utils/request'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock, Postcard } from '@element-plus/icons-vue'

const router = useRouter()
const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  studentNumber: '',
  name: '',
  password: '',
  confirmPassword: ''
})

const validatePass2 = (rule, value, callback) => {
  if (value !== form.password) {
    callback(new Error('两次输入密码不一致!'))
  } else {
    callback()
  }
}

const rules = {
  studentNumber: [{ required: true, message: '请输入学号', trigger: 'blur' }],
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  confirmPassword: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    { validator: validatePass2, trigger: 'blur' }
  ]
}

const handleRegister = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const res = await request.post('/user/register', form)
        if(res.code === 200) {
          ElMessage.success('注册成功，快去登录吧！')
          router.push('/login')
        }
      } catch (e) {
        console.error(e)
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped lang="scss">
/* 稍微复用了 Login.vue 的样式，保持风格统一 */
.login-container {
  height: 100vh;
  width: 100%;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}
.login-box {
  width: 420px;
  padding: 40px 35px;
  background: rgba(255, 255, 255, 0.96);
  border-radius: 16px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
  text-align: center;
}
.title { font-size: 24px; color: #333; margin-bottom: 5px; }
.sub-title { font-size: 14px; color: #999; margin-bottom: 30px; }
.login-btn { width: 100%; margin-top: 10px; background: linear-gradient(to right, #667eea, #764ba2); border: none; font-weight: bold; }
.login-footer-link {
  margin-top: 20px;
  font-size: 14px;
  color: #667eea;
  cursor: pointer;
  &:hover { text-decoration: underline; }
}
:deep(.el-input__wrapper) { border-radius: 20px; background-color: #f5f7fa; box-shadow: none; border: 1px solid #dcdfe6; }
</style>