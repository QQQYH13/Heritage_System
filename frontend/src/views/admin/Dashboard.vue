<template>
  <div>
    <el-row :gutter="20">
      <el-col v-for="s in stats" :key="s.label" :xs="12" :sm="8" :md="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-num">{{ s.value }}</div>
          <div class="stat-label">{{ s.label }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-card style="margin-top: 20px">
      <template #header>欢迎使用非遗文化管理系统后台</template>
      <p style="line-height: 2">
        您可以在左侧菜单管理：非遗项目、分类、轮播图、视频、资讯、公告、活动，以及审核报名、管理评论与反馈。<br />
        系统共包含 13 张数据表，覆盖非遗展示、宣传、活动报名、收藏、评论、意见反馈等完整功能。
      </p>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const stats = ref([
  { label: '非遗项目', value: 0, url: '/admin/heritage/list' },
  { label: '资讯', value: 0, url: '/admin/news/list' },
  { label: '活动', value: 0, url: '/admin/activity/list' },
  { label: '报名', value: 0, url: '/admin/signup/list' },
  { label: '评论', value: 0, url: '/admin/comment/list' },
  { label: '反馈', value: 0, url: '/admin/feedback/list' }
])

onMounted(async () => {
  for (const s of stats.value) {
    const r = await request.get(s.url, { params: { page: 1, size: 1 } })
    s.value = r.data?.total || 0
  }
})
</script>

<style scoped>
.stat-card {
  text-align: center;
}
.stat-num {
  font-size: 30px;
  font-weight: bold;
  color: #409eff;
}
.stat-label {
  color: #888;
  margin-top: 6px;
}
</style>
