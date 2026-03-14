<template>
  <div class="profile">
    <h2>个人中心</h2>
    
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>基本信息</span>
          </template>
          <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
            <el-form-item label="用户名">
              <el-input v-model="form.username" disabled />
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email" />
            </el-form-item>
            <el-form-item label="电话" prop="phone">
              <el-input v-model="form.phone" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleUpdateProfile">保存</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
      
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>修改密码</span>
          </template>
          <el-form ref="passwordFormRef" :model="passwordForm" :rules="passwordRules" label-width="100px">
            <el-form-item label="原密码" prop="oldPassword">
              <el-input v-model="passwordForm.oldPassword" type="password" />
            </el-form-item>
            <el-form-item label="新密码" prop="newPassword">
              <el-input v-model="passwordForm.newPassword" type="password" />
            </el-form-item>
            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input v-model="passwordForm.confirmPassword" type="password" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleChangePassword">修改密码</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
    </el-row>
    
    <el-card class="profile-card">
      <template #header>
        <span>个人信息</span>
      </template>
      <el-form ref="profileFormRef" :model="profileForm" label-width="100px">
        <el-form-item label="真实姓名">
          <el-input v-model="profileForm.realName" />
        </el-form-item>
        <el-form-item label="公司名称">
          <el-input v-model="profileForm.companyName" />
        </el-form-item>
        <el-form-item label="公司标语">
          <el-input v-model="profileForm.slogan" />
        </el-form-item>
        <el-form-item label="个人介绍">
          <el-input v-model="profileForm.description" type="textarea" :rows="4" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleUpdateProfileInfo">保存</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { getCurrentUser, updateUser, changePassword, getUserProfile, updateUserProfile } from '@/api/user'

const userStore = useUserStore()
const formRef = ref()
const passwordFormRef = ref()
const profileFormRef = ref()

const form = reactive({
  username: '',
  email: '',
  phone: ''
})

const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const profileForm = reactive({
  userId: null,
  realName: '',
  companyName: '',
  slogan: '',
  description: ''
})

const rules = reactive({
  email: [{ type: 'email', message: '请输入有效的邮箱', trigger: 'blur' }],
  phone: [{ pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }]
})

const passwordRules = reactive({
  oldPassword: [{ required: true, message: '请输入原密码', trigger: 'blur' }],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, message: '密码长度至少 6 位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== passwordForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
})

const loadUser = async () => {
  try {
    const res = await getCurrentUser()
    Object.assign(form, res.data)
  } catch (error) {
    console.error(error)
  }
}

const loadProfile = async () => {
  try {
    const res = await getUserProfile(userStore.userInfo.userId)
    if (res.data) {
      Object.assign(profileForm, res.data)
    } else {
      profileForm.userId = userStore.userInfo.userId
    }
  } catch (error) {
    console.error(error)
  }
}

const handleUpdateProfile = async () => {
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await updateUser(userStore.userInfo.userId, form)
        ElMessage.success('更新成功')
      } catch (error) {
        console.error(error)
      }
    }
  })
}

const handleChangePassword = async () => {
  await passwordFormRef.value.validate(async (valid) => {
    if (valid) {
      try {
        await changePassword({
          oldPassword: passwordForm.oldPassword,
          newPassword: passwordForm.newPassword
        })
        ElMessage.success('密码修改成功')
        passwordForm.oldPassword = ''
        passwordForm.newPassword = ''
        passwordForm.confirmPassword = ''
      } catch (error) {
        console.error(error)
      }
    }
  })
}

const handleUpdateProfileInfo = async () => {
  try {
    await updateUserProfile(profileForm)
    ElMessage.success('更新成功')
  } catch (error) {
    console.error(error)
  }
}

onMounted(() => {
  loadUser()
  loadProfile()
})
</script>

<style scoped>
.profile {
  padding: 20px;
}

.profile h2 {
  margin-bottom: 20px;
  color: #303133;
}

.profile-card {
  margin-top: 20px;
}
</style>
