<template>
  <div class="page-container" v-if="news">
    <el-card>
      <h1 class="title">{{ news.title }}</h1>
      <div class="meta">
        <span>{{ news.author }}</span>
        <span>{{ news.createTime }}</span>
        <span>浏览 {{ news.views }}</span>
      </div>
      <div class="content" v-html="news.content"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '@/utils/request'

const route = useRoute()
const news = ref(null)

onMounted(async () => {
  const r = await request.get(`/user/news/${route.params.id}`)
  news.value = r.data
})
</script>

<style scoped>
.title {
  margin-bottom: 12px;
}
.meta {
  display: flex;
  gap: 16px;
  color: #999;
  font-size: 13px;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #eee;
}
.content {
  line-height: 1.9;
  color: #333;
}
</style>
