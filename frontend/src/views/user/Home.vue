<template>
  <div>
    <el-carousel v-if="banners.length" height="360px" class="banner">
      <el-carousel-item v-for="b in banners" :key="b.id">
        <div class="banner-item" :style="{ backgroundImage: `url(${b.image})` }" @click="b.heritageId && $router.push(`/heritage/${b.heritageId}`)">
          <div class="banner-title">{{ b.title }}</div>
        </div>
      </el-carousel-item>
    </el-carousel>

    <div class="page-container">
      <div class="section-title">非遗分类</div>
      <div class="category-tabs">
        <el-button v-for="c in categories" :key="c.id" :type="c.id === activeCategory ? 'primary' : ''" round @click="activeCategory = c.id; loadHeritage()">{{ c.name }}</el-button>
      </div>

      <div class="section-title">非遗项目</div>
      <el-row :gutter="20">
        <el-col v-for="h in heritageList" :key="h.id" :xs="12" :sm="8" :md="6">
          <el-card class="heritage-card" shadow="hover" @click="$router.push(`/heritage/${h.id}`)">
            <div class="cover" :style="{ backgroundImage: `url(${h.cover})` }"></div>
            <div class="name">{{ h.name }}</div>
            <div class="meta">
              <el-tag size="small" type="warning">{{ h.level }}</el-tag>
              <span class="region">{{ h.region }}</span>
            </div>
          </el-card>
        </el-col>
      </el-row>
      <el-empty v-if="!heritageList.length" description="暂无数据" />

      <div class="section-title">最新资讯</div>
      <ul class="news-list">
        <li v-for="n in newsList" :key="n.id" @click="$router.push(`/news/${n.id}`)">
          <span class="news-title">{{ n.title }}</span>
          <span class="news-time">{{ (n.createTime || '').slice(0, 10) }}</span>
        </li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const banners = ref([])
const categories = ref([])
const heritageList = ref([])
const newsList = ref([])
const activeCategory = ref(null)

async function loadBanners() {
  const r = await request.get('/user/banner/list')
  banners.value = r.data || []
}
async function loadCategories() {
  const r = await request.get('/user/category/list')
  categories.value = r.data || []
}
async function loadHeritage() {
  const r = await request.get('/user/heritage/list', { params: { categoryId: activeCategory.value, page: 1, size: 8 } })
  heritageList.value = r.data?.list || []
}
async function loadNews() {
  const r = await request.get('/user/news/list', { params: { page: 1, size: 6 } })
  newsList.value = r.data?.list || []
}

onMounted(() => {
  loadBanners()
  loadCategories()
  loadHeritage()
  loadNews()
})
</script>

<style scoped>
.banner-item {
  width: 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  display: flex;
  align-items: flex-end;
  cursor: pointer;
}
.banner-title {
  width: 100%;
  padding: 16px;
  background: linear-gradient(transparent, rgba(0, 0, 0, 0.6));
  color: #fff;
  font-size: 22px;
  font-weight: bold;
}
.section-title {
  font-size: 18px;
  font-weight: bold;
  margin: 24px 0 14px;
  padding-left: 10px;
  border-left: 4px solid #8c4a2a;
}
.category-tabs {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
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
.news-list {
  list-style: none;
}
.news-list li {
  display: flex;
  justify-content: space-between;
  padding: 10px 4px;
  border-bottom: 1px dashed #eee;
  cursor: pointer;
}
.news-list li:hover .news-title {
  color: #8c4a2a;
}
.news-time {
  color: #999;
  font-size: 13px;
}
</style>
