<template>
  <div class="page-container">
    <el-card>
      <template #header>通知公告</template>
      <ul class="notice-list">
        <li v-for="n in list" :key="n.id" @click="$router.push(`/notice/${n.id}`)">
          <span class="title">{{ n.title }}</span>
          <span class="time">{{ (n.createTime || '').slice(0, 10) }}</span>
        </li>
      </ul>
      <el-empty v-if="!list.length" description="暂无公告" />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const list = ref([])

onMounted(async () => {
  const r = await request.get('/user/notice/list')
  list.value = r.data || []
})
</script>

<style scoped>
.notice-list {
  list-style: none;
}
.notice-list li {
  display: flex;
  justify-content: space-between;
  padding: 14px 4px;
  border-bottom: 1px dashed #eee;
  cursor: pointer;
}
.notice-list li:hover .title {
  color: #8c4a2a;
}
.time {
  color: #999;
  font-size: 13px;
}
</style>
