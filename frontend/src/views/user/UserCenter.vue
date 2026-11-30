<template>
  <div class="page-container">
    <el-card>
      <el-tabs v-model="activeTab">
        <el-tab-pane label="我的收藏" name="favorite">
          <el-row :gutter="20">
            <el-col v-for="f in favorites" :key="f.id" :xs="12" :sm="8" :md="6">
              <el-card class="heritage-card" shadow="hover">
                <div class="cover" :style="{ backgroundImage: `url(${f.cover})` }" @click="$router.push(`/heritage/${f.heritageId}`)"></div>
                <div class="name">{{ f.heritageName }}</div>
                <div class="meta">{{ f.level }} · {{ f.region }}</div>
                <el-button size="small" type="danger" plain @click="removeFavorite(f.heritageId)">取消收藏</el-button>
              </el-card>
            </el-col>
          </el-row>
          <el-empty v-if="!favorites.length" description="暂无收藏" />
        </el-tab-pane>

        <el-tab-pane label="我的报名" name="signup">
          <el-table :data="signups" border>
            <el-table-column prop="activityTitle" label="活动" />
            <el-table-column prop="name" label="姓名" />
            <el-table-column prop="phone" label="电话" />
            <el-table-column label="状态">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : row.status === 2 ? 'danger' : 'warning'">
                  {{ row.status === 1 ? '已通过' : row.status === 2 ? '已拒绝' : '待审核' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="报名时间" />
          </el-table>
          <el-empty v-if="!signups.length" description="暂无报名" />
        </el-tab-pane>

        <el-tab-pane label="意见反馈" name="feedback">
          <div class="feedback-form">
            <el-input v-model="feedbackText" type="textarea" :rows="3" placeholder="写下您的意见或建议..." />
            <el-button type="primary" style="margin-top: 10px" @click="submitFeedback">提交反馈</el-button>
          </div>
          <el-card v-for="f in feedbacks" :key="f.id" class="feedback-item" shadow="never">
            <div class="f-content">{{ f.content }}</div>
            <div class="f-time">{{ f.createTime }}</div>
            <div v-if="f.reply" class="f-reply">管理员回复：{{ f.reply }}</div>
          </el-card>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const activeTab = ref('favorite')
const favorites = ref([])
const signups = ref([])
const feedbacks = ref([])
const feedbackText = ref('')

async function loadFavorites() {
  const r = await request.get('/user/favorite/list')
  favorites.value = r.data || []
}
async function loadSignups() {
  const r = await request.get('/user/activity/my-signups')
  signups.value = r.data || []
}
async function loadFeedbacks() {
  const r = await request.get('/user/feedback/list')
  feedbacks.value = r.data || []
}
async function removeFavorite(heritageId) {
  await request.post('/user/favorite/remove', null, { params: { heritageId } })
  ElMessage.success('已取消收藏')
  loadFavorites()
}
async function submitFeedback() {
  if (!feedbackText.value.trim()) {
    ElMessage.warning('请输入反馈内容')
    return
  }
  await request.post('/user/feedback/add', null, { params: { content: feedbackText.value } })
  ElMessage.success('反馈已提交')
  feedbackText.value = ''
  loadFeedbacks()
}

onMounted(() => {
  loadFavorites()
  loadSignups()
  loadFeedbacks()
})
</script>

<style scoped>
.cover {
  width: 100%;
  height: 140px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 4px;
  cursor: pointer;
}
.name {
  font-weight: bold;
  margin: 10px 0 6px;
}
.meta {
  color: #888;
  font-size: 12px;
  margin-bottom: 10px;
}
.feedback-form {
  margin-bottom: 20px;
}
.feedback-item {
  margin-bottom: 12px;
}
.f-content {
  line-height: 1.7;
}
.f-time {
  color: #999;
  font-size: 12px;
  margin: 6px 0;
}
.f-reply {
  background: #f0f9eb;
  padding: 10px;
  border-radius: 4px;
  color: #529b2e;
  margin-top: 8px;
}
</style>
