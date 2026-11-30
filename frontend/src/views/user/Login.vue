<template>
  <div class="login-page">
    <el-card class="login-card">
      <h2>用户登录</h2>
      <el-form @submit.prevent="submit">
        <el-form-item>
          <el-input v-model="form.username" placeholder="账号" :prefix-icon="User" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="密码" show-password :prefix-icon="Lock" @keyup.enter="submit" />
        </el-form-item>
        <el-button type="primary" style="width: 100%" @click="submit">登录</el-button>
      </el-form>
      <div class="links">
        <el-button text @click="$router.push('/register')">没有账号？去注册</el-button>
        <el-button text @click="$router.push('/admin/login')">管理员入口</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { User, Lock } from '@element-plus/icons-vue'
import request from '@/utils/request'
import { setToken, setUser } from '@/utils/auth'

const router = useRouter()
const form = reactive({ username: '', password: '' })

async function submit() {
  if (!form.username || !form.password) {
    ElMessage.warning('请输入账号和密码')
    return
  }
  const r = await request.post('/user/login', form)
  setToken(r.data.token)
  setUser({ id: r.data.id, username: r.data.username, name: r.data.name, avatar: r.data.avatar, role: 'user' })
  ElMessage.success('登录成功')
  router.push('/home')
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
  width: 380px;
  padding: 10px;
}
h2 {
  text-align: center;
  margin-bottom: 20px;
}
.links {
  display: flex;
  justify-content: space-between;
  margin-top: 10px;
}
</style>
