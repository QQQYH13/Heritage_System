<template>
  <div class="page-container" v-if="activity">
    <el-card>
      <div class="cover" :style="{ backgroundImage: `url(${activity.cover})` }"></div>
      <h1 class="title">{{ activity.title }}</h1>
      <div class="rows">
        <div class="row"><el-icon><Clock /></el-icon>活动时间：{{ activity.startTime }} ~ {{ activity.endTime }}</div>
        <div class="row"><el-icon><Calendar /></el-icon>报名时间：{{ activity.signupStart }} ~ {{ activity.signupEnd }}</div>
        <div class="row"><el-icon><Location /></el-icon>活动地点：{{ activity.location }}</div>
        <div class="row"><el-icon><User /></el-icon>名额：{{ activity.capacity === 0 ? '不限' : `${activity.signupCount}/${activity.capacity}` }}</div>
      </div>
      <div class="content" v-html="activity.content"></div>
      <el-button type="primary" size="large" style="margin-top: 20px" @click="openSignup">立即报名</el-button>
    </el-card>

    <el-dialog v-model="dialogVisible" title="活动报名" width="420px">
      <el-form label-width="70px">
        <el-form-item label="姓名"><el-input v-model="form.name" placeholder="请输入姓名" /></el-form-item>
        <el-form-item label="电话"><el-input v-model="form.phone" placeholder="请输入联系电话" /></el-form-item>
        <el-form-item label="备注"><el-input v-model="form.remark" type="textarea" :rows="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitSignup">提交报名</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'
import { getUser } from '@/utils/auth'

const route = useRoute()
const router = useRouter()
const activity = ref(null)
const dialogVisible = ref(false)
const form = reactive({ name: '', phone: '', remark: '' })

onMounted(async () => {
  const r = await request.get(`/user/activity/${route.params.id}`)
  activity.value = r.data
})

function openSignup() {
  if (!getUser()) {
    router.push('/login')
    return
  }
  dialogVisible.value = true
}

async function submitSignup() {
  if (!form.name || !form.phone) {
    ElMessage.warning('请填写姓名和电话')
    return
  }
  await request.post('/user/activity/signup', null, {
    params: { activityId: activity.value.id, name: form.name, phone: form.phone, remark: form.remark }
  })
  ElMessage.success('报名成功，等待审核')
  dialogVisible.value = false
}
</script>

<style scoped>
.cover {
  width: 100%;
  height: 280px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 6px;
  margin-bottom: 16px;
}
.title {
  margin-bottom: 16px;
}
.rows {
  margin-bottom: 16px;
}
.row {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #555;
  margin-bottom: 8px;
}
.content {
  line-height: 1.9;
}
</style>
