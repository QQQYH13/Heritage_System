<template>
  <div class="page-container" v-if="notice">
    <el-card>
      <h1 class="title">{{ notice.title }}</h1>
      <div class="time">发布时间：{{ notice.createTime }}</div>
      <div class="content" v-html="notice.content"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '@/utils/request'

const route = useRoute()
const notice = ref(null)

onMounted(async () => {
  const r = await request.get(`/user/notice/${route.params.id}`)
  notice.value = r.data
})
</script>

<style scoped>
.title {
  margin-bottom: 12px;
}
.time {
  color: #999;
  font-size: 13px;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #eee;
}
.content {
  line-height: 1.9;
}
</style>
