<template>
  <div class="login-page">
    <el-card class="login-card">
      <h2>用户注册</h2>
      <el-form label-width="70px">
        <el-form-item label="账号"><el-input v-model="form.username" placeholder="登录账号" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" type="password" show-password placeholder="密码" /></el-form-item>
        <el-form-item label="昵称"><el-input v-model="form.nickname" placeholder="昵称（选填）" /></el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="form.sex">
            <el-radio :value="0">保密</el-radio>
            <el-radio :value="1">男</el-radio>
            <el-radio :value="2">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="电话"><el-input v-model="form.phone" placeholder="联系电话（选填）" /></el-form-item>
        <el-form-item label="邮箱"><el-input v-model="form.email" placeholder="邮箱（选填）" /></el-form-item>
        <el-button type="primary" style="width: 100%" @click="submit">注册</el-button>
      </el-form>
      <div class="links">
        <el-button text @click="$router.push('/login')">已有账号？去登录</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const router = useRouter()
const form = reactive({ username: '', password: '', nickname: '', sex: 0, phone: '', email: '' })

async function submit() {
  if (!form.username || !form.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }
  await request.post('/user/register', form)
  ElMessage.success('注册成功，请登录')
  router.push('/login')
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #8c4a2a 0%, #c0392b 100%);
}
.login-card {
  width: 420px;
  padding: 10px;
}
h2 {
  text-align: center;
  margin-bottom: 20px;
}
.links {
  display: flex;
  justify-content: center;
  margin-top: 10px;
}
</style>
