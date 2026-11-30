<template>
  <div class="page-container detail" v-if="heritage">
    <el-card>
      <div class="head">
        <h1>{{ heritage.name }}</h1>
        <div class="tags">
          <el-tag type="warning">{{ heritage.level }}</el-tag>
          <el-tag>{{ heritage.region }}</el-tag>
          <el-tag type="info">{{ heritage.year }} 年列入</el-tag>
          <span class="views">浏览 {{ heritage.views }}</span>
        </div>
      </div>
      <div class="cover" :style="{ backgroundImage: `url(${heritage.cover})` }"></div>
      <div class="desc">{{ heritage.description }}</div>
      <div class="content" v-html="heritage.content"></div>

      <div class="actions">
        <el-button type="danger" :icon="favorited ? 'StarFilled' : 'Star'" @click="toggleFavorite">
          {{ favorited ? '已收藏' : '收藏' }}
        </el-button>
      </div>
    </el-card>

    <el-card style="margin-top: 20px">
      <template #header>评论（{{ comments.length }}）</template>
      <div v-if="user" class="comment-form">
        <el-input v-model="commentText" type="textarea" :rows="3" placeholder="写下你的评论..." />
        <el-button type="primary" style="margin-top: 10px" @click="submitComment">发表评论</el-button>
      </div>
      <el-button v-else type="text" @click="$router.push('/login')">登录后可发表评论</el-button>

      <el-empty v-if="!comments.length" description="暂无评论" />
      <div v-for="c in comments" :key="c.id" class="comment">
        <div class="comment-head">
          <el-avatar :size="32" :src="c.avatar">{{ (c.nickname || '用')[0] }}</el-avatar>
          <span class="nick">{{ c.nickname || c.username }}</span>
          <span class="time">{{ c.createTime }}</span>
        </div>
        <div class="comment-body">{{ c.content }}</div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { getUser } from '@/utils/auth'

const route = useRoute()
const router = useRouter()
const heritage = ref(null)
const comments = ref([])
const favorited = ref(false)
const commentText = ref('')
const user = getUser()

async function load() {
  const r = await request.get(`/user/heritage/${route.params.id}`)
  heritage.value = r.data
  loadComments()
  if (user) loadFavoriteState()
}
async function loadComments() {
  const r = await request.get('/user/comment/list', { params: { heritageId: route.params.id } })
  comments.value = r.data || []
}
async function loadFavoriteState() {
  const r = await request.get('/user/favorite/check', { params: { heritageId: route.params.id } })
  favorited.value = !!r.data
}
async function toggleFavorite() {
  if (!user) {
    router.push('/login')
    return
  }
  if (favorited.value) {
    await request.post('/user/favorite/remove', null, { params: { heritageId: heritage.value.id } })
    favorited.value = false
    ElMessage.success('已取消收藏')
  } else {
    await request.post('/user/favorite/add', null, { params: { heritageId: heritage.value.id } })
    favorited.value = true
    ElMessage.success('收藏成功')
  }
}
async function submitComment() {
  if (!commentText.value.trim()) {
    ElMessage.warning('评论内容不能为空')
    return
  }
  await request.post('/user/comment/add', null, { params: { heritageId: heritage.value.id, content: commentText.value } })
  ElMessage.success('评论成功')
  commentText.value = ''
  loadComments()
}

onMounted(load)
</script>

<style scoped>
.detail h1 {
  margin-bottom: 12px;
}
.tags {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 16px;
}
.views {
  color: #999;
  font-size: 13px;
}
.cover {
  width: 100%;
  height: 320px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 6px;
  margin-bottom: 16px;
}
.desc {
  color: #555;
  line-height: 1.8;
  margin-bottom: 16px;
}
.content {
  line-height: 1.9;
  color: #333;
}
.actions {
  margin-top: 20px;
}
.comment-form {
  margin-bottom: 16px;
}
.comment {
  padding: 12px 0;
  border-bottom: 1px dashed #eee;
}
.comment-head {
  display: flex;
  align-items: center;
  gap: 8px;
}
.nick {
  font-weight: bold;
}
.time {
  color: #999;
  font-size: 12px;
}
.comment-body {
  margin: 8px 0 0 40px;
  color: #444;
}
</style>
