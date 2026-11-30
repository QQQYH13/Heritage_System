<template>
  <div class="user-layout">
    <header class="header">
      <div class="header-inner">
        <div class="logo" @click="$router.push('/home')">
          <el-icon><Collection /></el-icon>
          <span>非遗文化管理系统</span>
        </div>
        <el-menu mode="horizontal" :default-active="activeMenu" router class="nav" :ellipsis="false">
          <el-menu-item index="/home">首页</el-menu-item>
          <el-menu-item index="/heritage">非遗名录</el-menu-item>
          <el-menu-item index="/news">资讯</el-menu-item>
          <el-menu-item index="/notice">公告</el-menu-item>
          <el-menu-item index="/video">视频</el-menu-item>
          <el-menu-item index="/activity">活动</el-menu-item>
        </el-menu>
        <div class="user-box">
          <template v-if="user">
            <el-dropdown @command="onCommand">
              <span class="user-name">
                <el-avatar :size="30" :src="user.avatar || ''">{{ (user.name || '用')[0] }}</el-avatar>
                <span>{{ user.name || user.username }}</span>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="center">个人中心</el-dropdown-item>
                  <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </template>
          <template v-else>
            <el-button text @click="$router.push('/login')">登录</el-button>
            <el-button type="primary" @click="$router.push('/register')">注册</el-button>
          </template>
        </div>
      </div>
    </header>

    <main class="main">
      <router-view />
    </main>

    <footer class="footer">
      <p>非遗文化管理系统 · 传承中华优秀传统文化</p>
    </footer>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox } from 'element-plus'
import { getUser, clearAuth } from '@/utils/auth'

const route = useRoute()
const router = useRouter()
const user = getUser()

const activeMenu = computed(() => {
  const p = route.path.split('/')[1]
  return '/' + (p || 'home')
})

function onCommand(cmd) {
  if (cmd === 'center') {
    router.push('/user-center')
  } else if (cmd === 'logout') {
    ElMessageBox.confirm('确定退出登录吗？', '提示', { type: 'warning' }).then(() => {
      clearAuth()
      location.reload()
    }).catch(() => {})
  }
}
</script>

<style scoped>
.header {
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  position: sticky;
  top: 0;
  z-index: 100;
}
.header-inner {
  width: 1200px;
  max-width: 100%;
  margin: 0 auto;
  display: flex;
  align-items: center;
  height: 60px;
}
.logo {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 18px;
  font-weight: bold;
  color: #8c4a2a;
  cursor: pointer;
  white-space: nowrap;
}
.nav {
  flex: 1;
  margin-left: 30px;
  border-bottom: none;
}
.user-box {
  display: flex;
  align-items: center;
  gap: 10px;
}
.user-name {
  display: flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  outline: none;
}
.main {
  min-height: calc(100vh - 130px);
}
.footer {
  text-align: center;
  color: #999;
  padding: 20px 0;
  font-size: 13px;
}
</style>
