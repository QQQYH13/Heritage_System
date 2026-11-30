<template>
  <div class="page-container">
    <el-card v-for="a in list" :key="a.id" class="activity-item" shadow="hover">
      <div class="cover" :style="{ backgroundImage: `url(${a.cover})` }"></div>
      <div class="info">
        <div class="title">{{ a.title }}</div>
        <div class="row"><el-icon><Clock /></el-icon>{{ a.startTime }} ~ {{ a.endTime }}</div>
        <div class="row"><el-icon><Location /></el-icon>{{ a.location }}</div>
        <div class="row">名额：{{ a.capacity === 0 ? '不限' : `${a.signupCount}/${a.capacity}` }}</div>
        <el-button type="primary" size="small" @click="$router.push(`/activity/${a.id}`)">查看详情</el-button>
      </div>
    </el-card>
    <el-empty v-if="!list.length" description="暂无活动" />

    <el-pagination
      v-if="total > 0"
      background
      layout="prev, pager, next, total"
      :total="total"
      :page-size="size"
      :current-page="page"
      @current-change="onPage"
      style="margin-top: 20px; justify-content: center"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)

async function load() {
  const r = await request.get('/user/activity/list', { params: { page: page.value, size: size.value } })
  list.value = r.data?.list || []
  total.value = r.data?.total || 0
}
function onPage(p) {
  page.value = p
  load()
}
onMounted(load)
</script>

<style scoped>
.activity-item {
  display: flex;
  gap: 16px;
  margin-bottom: 14px;
}
.cover {
  width: 200px;
  height: 140px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 4px;
  flex-shrink: 0;
}
.info {
  flex: 1;
}
.title {
  font-size: 17px;
  font-weight: bold;
  margin-bottom: 10px;
}
.row {
  display: flex;
  align-items: center;
  gap: 6px;
  color: #666;
  margin-bottom: 6px;
  font-size: 14px;
}
</style>
