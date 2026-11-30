<template>
  <div class="page-container">
    <el-row :gutter="20">
      <el-col v-for="v in list" :key="v.id" :xs="12" :sm="8" :md="6">
        <el-card class="heritage-card" shadow="hover">
          <div class="cover" :style="{ backgroundImage: `url(${v.cover})` }">
            <div class="play-icon"><el-icon><VideoPlay /></el-icon></div>
          </div>
          <div class="name">{{ v.title }}</div>
          <div class="desc">{{ v.description }}</div>
        </el-card>
      </el-col>
    </el-row>
    <el-empty v-if="!list.length" description="暂无视频" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const list = ref([])

onMounted(async () => {
  const r = await request.get('/user/video/list')
  list.value = r.data || []
})
</script>

<style scoped>
.cover {
  width: 100%;
  height: 160px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.play-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  background: rgba(0, 0, 0, 0.5);
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
}
.name {
  font-weight: bold;
  margin: 10px 0 6px;
}
.desc {
  color: #888;
  font-size: 13px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
</style>
