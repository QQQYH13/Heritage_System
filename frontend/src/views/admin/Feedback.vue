<template>
  <div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="nickname" label="用户" width="120" />
      <el-table-column prop="content" label="反馈内容" show-overflow-tooltip />
      <el-table-column prop="reply" label="回复" show-overflow-tooltip />
      <el-table-column label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'warning'">{{ row.status === 1 ? '已回复' : '未回复' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openReply(row)">{{ row.status === 1 ? '修改回复' : '回复' }}</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      v-if="total > 0"
      background
      layout="prev, pager, next, total"
      :total="total"
      :page-size="size"
      :current-page="page"
      @current-change="onPage"
      style="margin-top: 16px"
    />

    <el-dialog v-model="dialogVisible" title="回复反馈" width="500px">
      <p class="fb-content">{{ current?.content }}</p>
      <el-input v-model="replyText" type="textarea" :rows="4" placeholder="请输入回复内容" />
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">提交回复</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const dialogVisible = ref(false)
const current = ref(null)
const replyText = ref('')

async function load() {
  const r = await request.get('/admin/feedback/list', { params: { page: page.value, size: size.value } })
  list.value = r.data?.list || []
  total.value = r.data?.total || 0
}
function onPage(p) {
  page.value = p
  load()
}
function openReply(row) {
  current.value = row
  replyText.value = row.reply || ''
  dialogVisible.value = true
}
async function submit() {
  if (!replyText.value.trim()) {
    ElMessage.warning('请输入回复内容')
    return
  }
  await request.put(`/admin/feedback/${current.value.id}/reply`, null, { params: { reply: replyText.value } })
  ElMessage.success('回复成功')
  dialogVisible.value = false
  load()
}
onMounted(load)
</script>

<style scoped>
.fb-content {
  background: #f5f5f5;
  padding: 12px;
  border-radius: 4px;
  margin-bottom: 12px;
  line-height: 1.6;
}
</style>
