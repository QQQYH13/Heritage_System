<template>
  <el-container class="admin-layout">
    <el-aside width="220px">
      <div class="logo">非遗管理系统后台</div>
      <el-menu :default-active="activeMenu" router background-color="#1f2d3d" text-color="#bfcbd9" active-text-color="#409eff">
        <el-menu-item index="/admin/dashboard"><el-icon><Odometer /></el-icon>数据看板</el-menu-item>
        <el-menu-item index="/admin/heritage"><el-icon><Collection /></el-icon>非遗管理</el-menu-item>
        <el-menu-item index="/admin/category"><el-icon><Menu /></el-icon>分类管理</el-menu-item>
        <el-menu-item index="/admin/banner"><el-icon><Picture /></el-icon>轮播图管理</el-menu-item>
        <el-menu-item index="/admin/video"><el-icon><VideoCamera /></el-icon>视频管理</el-menu-item>
        <el-menu-item index="/admin/news"><el-icon><Document /></el-icon>资讯管理</el-menu-item>
        <el-menu-item index="/admin/notice"><el-icon><Bell /></el-icon>公告管理</el-menu-item>
        <el-menu-item index="/admin/activity"><el-icon><Calendar /></el-icon>活动管理</el-menu-item>
        <el-menu-item index="/admin/signup"><el-icon><Checked /></el-icon>报名审核</el-menu-item>
        <el-menu-item index="/admin/comment"><el-icon><ChatDotRound /></el-icon>评论管理</el-menu-item>
        <el-menu-item index="/admin/feedback"><el-icon><Message /></el-icon>反馈管理</el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header class="header">
        <span class="title">{{ pageTitle }}</span>
        <el-dropdown @command="onCommand">
          <span class="admin-name">
            <el-avatar :size="30">{{ (user?.name || '管')[0] }}</el-avatar>
            <span>{{ user?.name || '管理员' }}</span>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="home">回到前台</el-dropdown-item>
              <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </el-header>
      <el-main class="content">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox } from 'element-plus'
import { getUser, clearAuth } from '@/utils/auth'

const route = useRoute()
const router = useRouter()
const user = getUser()

const activeMenu = computed(() => route.path)
const pageTitle = computed(() => route.meta.title || '管理后台')

function onCommand(cmd) {
  if (cmd === 'home') {
    router.push('/home')
  } else if (cmd === 'logout') {
    ElMessageBox.confirm('确定退出登录吗？', '提示', { type: 'warning' }).then(() => {
      clearAuth()
      router.push('/admin/login')
    }).catch(() => {})
  }
}
</script>

<style scoped>
.admin-layout {
  height: 100vh;
}
.el-aside {
  background: #1f2d3d;
}
.logo {
  height: 60px;
  line-height: 60px;
  text-align: center;
  color: #fff;
  font-weight: bold;
  font-size: 16px;
  background: #18222c;
}
.el-menu {
  border-right: none;
}
.header {
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.title {
  font-size: 16px;
  font-weight: bold;
}
.admin-name {
  display: flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  outline: none;
}
.content {
  background: #f5f6f8;
}
</style>
