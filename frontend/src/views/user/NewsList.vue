<template>
  <div class="page-container">
    <div class="toolbar">
      <el-input v-model="keyword" placeholder="搜索资讯标题" clearable style="width: 260px" @keyup.enter="search" />
      <el-button type="primary" @click="search">搜索</el-button>
    </div>

    <el-card v-for="n in list" :key="n.id" class="news-item" shadow="hover" @click="$router.push(`/news/${n.id}`)">
      <div class="cover" :style="{ backgroundImage: `url(${n.cover})` }"></div>
      <div class="info">
        <div class="title">{{ n.title }}</div>
        <div class="summary">{{ n.summary }}</div>
        <div class="meta">
          <span>{{ n.author }}</span>
          <span>{{ (n.createTime || '').slice(0, 10) }}</span>
          <span>浏览 {{ n.views }}</span>
        </div>
      </div>
    </el-card>
    <el-empty v-if="!list.length" description="暂无资讯" />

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
const keyword = ref('')

async function load() {
  const r = await request.get('/user/news/list', { params: { keyword: keyword.value, page: page.value, size: size.value } })
  list.value = r.data?.list || []
  total.value = r.data?.total || 0
}
function search() {
  page.value = 1
  load()
}
function onPage(p) {
  page.value = p
  load()
}
onMounted(load)
</script>

<style scoped>
.toolbar {
  display: flex;
  gap: 10px;
  margin-bottom: 16px;
}
.news-item {
  display: flex;
  gap: 16px;
  margin-bottom: 14px;
  cursor: pointer;
}
.cover {
  width: 180px;
  height: 120px;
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
  margin-bottom: 8px;
}
.summary {
  color: #777;
  margin-bottom: 12px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
.meta {
  display: flex;
  gap: 16px;
  color: #999;
  font-size: 13px;
}
</style>
