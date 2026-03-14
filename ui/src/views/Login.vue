<template>
  <div class="login-container">
    <div class="login-box">
      <h1 class="title">展会管理系统</h1>
      <p class="subtitle">欢迎登录</p>
      
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        class="login-form"
      >
        <el-form-item prop="username">
          <el-input
            v-model="form.username"
            placeholder="请输入用户名"
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        
        <el-form-item prop="password">
          <el-input
            v-model="form.password"
            type="password"
            placeholder="请输入密码"
            prefix-icon="Lock"
            size="large"
            show-password
            @keyup.enter="handleLogin"
          />
        </el-form-item>
        
        <el-form-item>
          <el-button
            type="primary"
            size="large"
            :loading="loading"
            class="login-btn"
            @click="handleLogin"
          >
            登录
          </el-button>
        </el-form-item>
        
        <div class="register-link">
          还没有账号？
          <el-link type="primary" @click="showRegister = true">立即注册</el-link>
        </div>
      </el-form>
      
      <div class="demo-accounts">
        <p>测试账号：</p>
        <p>管理员：admin / admin123</p>
        <p>参展商：exhibitor1 / exhibitor123</p>
        <p>客户：customer1 / customer123</p>
      </div>
    </div>
    
    <!-- 注册对话框 -->
    <el-dialog v-model="showRegister" title="用户注册" width="400px">
      <el-form
        ref="registerFormRef"
        :model="registerForm"
        :rules="registerRules"
      >
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="registerForm.password" type="password" />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="registerForm.confirmPassword" type="password" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="registerForm.email" />
        </el-form-item>
        <el-form-item label="角色" prop="role">
          <el-select v-model="registerForm.role" placeholder="请选择角色">
            <el-option label="参展商" value="EXHIBITOR" />
            <el-option label="客户" value="CUSTOMER" />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showRegister = false">取消</el-button>
        <el-button type="primary" @click="handleRegister">注册</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { login, register } from '@/api/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

const formRef = ref()
const registerFormRef = ref()
const loading = ref(false)
const showRegister = ref(false)

const form = reactive({
  username: '',
  password: ''
})

const rules = reactive({
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
})

const registerForm = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  email: '',
  role: 'CUSTOMER'
})

const registerRules = reactive({
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少 6 位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== registerForm.password) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
  email: [{ type: 'email', message: '请输入有效的邮箱地址', trigger: 'blur' }],
  role: [{ required: true, message: '请选择角色', trigger: 'change' }]
})

const handleLogin = async () => {
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      console.log('[Login] 开始登录，用户名:', form.username)
      try {
        console.log('[Login] 调用登录 API...')
        const res = await login(form)
        console.log('[Login] 登录响应:', res)
        console.log('[Login] 响应 data:', res.data)
        
        // 设置 token
        userStore.setToken(res.data.token)
        console.log('[Login] Token 已设置:', res.data.token)
        
        // 设置用户信息
        const userInfo = {
          username: res.data.user.username,
          role: res.data.user.role,
          userId: res.data.user.id
        }
        userStore.setUserInfo(userInfo)
        console.log('[Login] 用户信息已设置:', userInfo)
        
        // 设置菜单
        console.log('[Login] 菜单列表:', res.data.menus)
        userStore.setMenus(res.data.menus)
        console.log('[Login] 菜单已设置，当前菜单:', userStore.menus)
        
        // 打印 localStorage 内容
        console.log('[Login] localStorage 内容:')
        console.log('  - token:', localStorage.getItem('token'))
        console.log('  - userInfo:', localStorage.getItem('userInfo'))
        console.log('  - menus:', localStorage.getItem('menus'))
        
        ElMessage.success('登录成功')
        console.log('[Login] 准备跳转到主页 /')
        router.push('/')
      } catch (error) {
        console.error('[Login] 登录失败:', error)
      } finally {
        loading.value = false
      }
    } else {
      console.log('[Login] 表单验证失败')
    }
  })
}

const handleRegister = async () => {
  await registerFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await register({
          username: registerForm.username,
          password: registerForm.password,
          email: registerForm.email,
          role: registerForm.role
        })
        ElMessage.success('注册成功，请登录')
        showRegister.value = false
      } catch (error) {
        console.error(error)
      }
    }
  })
}
</script>

<style scoped>
.login-container {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-box {
  width: 400px;
  padding: 40px;
  background: #fff;
  border-radius: 10px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.1);
}

.title {
  text-align: center;
  color: #303133;
  margin-bottom: 10px;
}

.subtitle {
  text-align: center;
  color: #909399;
  margin-bottom: 30px;
}

.login-btn {
  width: 100%;
}

.register-link {
  text-align: center;
  margin-top: 10px;
}

.demo-accounts {
  margin-top: 20px;
  padding: 15px;
  background: #f5f7fa;
  border-radius: 5px;
  font-size: 12px;
  color: #606266;
}

.demo-accounts p {
  margin: 5px 0;
}
</style>
