<template>
  <div class="page-container">
    <div class="toolbar">
      <el-input v-model="keyword" placeholder="搜索非遗名称" clearable style="width: 260px" @keyup.enter="search" />
      <el-button type="primary" @click="search">搜索</el-button>
    </div>
    <div class="category-tabs">
      <el-button :type="categoryId === null ? 'primary' : ''" round @click="categoryId = null; search()">全部</el-button>
      <el-button v-for="c in categories" :key="c.id" :type="categoryId === c.id ? 'primary' : ''" round @click="categoryId = c.id; search()">{{ c.name }}</el-button>
    </div>

    <el-row :gutter="20">
      <el-col v-for="h in list" :key="h.id" :xs="12" :sm="8" :md="6">
        <el-card class="heritage-card" shadow="hover" @click="$router.push(`/heritage/${h.id}`)">
          <div class="cover" :style="{ backgroundImage: `url(${h.cover})` }"></div>
          <div class="name">{{ h.name }}</div>
          <div class="meta">
            <el-tag size="small" type="warning">{{ h.level }}</el-tag>
            <span>{{ h.region }}</span>
            <span>浏览 {{ h.views }}</span>
          </div>
        </el-card>
      </el-col>
    </el-row>
    <el-empty v-if="!list.length" description="暂无数据" />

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

const categories = ref([])
const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(12)
const keyword = ref('')
const categoryId = ref(null)

async function loadCategories() {
  const r = await request.get('/user/category/list')
  categories.value = r.data || []
}
async function load() {
  const r = await request.get('/user/heritage/list', {
    params: { categoryId: categoryId.value, keyword: keyword.value, page: page.value, size: size.value }
  })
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

onMounted(() => {
  loadCategories()
  load()
})
</script>

<style scoped>
.toolbar {
  display: flex;
  gap: 10px;
  margin-bottom: 16px;
}
.category-tabs {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 20px;
}
.cover {
  width: 100%;
  height: 160px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 4px;
}
.name {
  font-weight: bold;
  margin: 10px 0 6px;
}
.meta {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 12px;
  color: #888;
}
</style>
