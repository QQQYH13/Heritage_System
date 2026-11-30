<template>
  <div>
    <div class="toolbar">
      <el-input v-model="keyword" placeholder="搜索活动标题" clearable style="width: 220px" @keyup.enter="search" />
      <el-button type="primary" @click="search">搜索</el-button>
      <el-button type="success" @click="openAdd">新增活动</el-button>
    </div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="title" label="标题" show-overflow-tooltip />
      <el-table-column prop="location" label="地点" width="140" />
      <el-table-column label="名额" width="100">
        <template #default="{ row }">{{ row.capacity === 0 ? '不限' : `${row.signupCount}/${row.capacity}` }}</template>
      </el-table-column>
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '上架' : '下架' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row)">编辑</el-button>
          <el-button size="small" :type="row.status === 1 ? 'warning' : 'success'" @click="toggleStatus(row)">
            {{ row.status === 1 ? '下架' : '上架' }}
          </el-button>
          <el-button size="small" type="danger" @click="del(row)">删除</el-button>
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

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑活动' : '新增活动'" width="600px">
      <el-form label-width="90px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="封面"><ImageUpload v-model="form.cover" /></el-form-item>
        <el-form-item label="地点"><el-input v-model="form.location" /></el-form-item>
        <el-form-item label="名额上限"><el-input-number v-model="form.capacity" :min="0" />（0 表示不限）</el-form-item>
        <el-form-item label="活动开始"><el-date-picker v-model="form.startTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" /></el-form-item>
        <el-form-item label="活动结束"><el-date-picker v-model="form.endTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" /></el-form-item>
        <el-form-item label="报名开始"><el-date-picker v-model="form.signupStart" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" /></el-form-item>
        <el-form-item label="报名截止"><el-date-picker v-model="form.signupEnd" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" /></el-form-item>
        <el-form-item label="内容"><el-input v-model="form.content" type="textarea" :rows="4" /></el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :value="1">上架</el-radio>
            <el-radio :value="0">下架</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'
import ImageUpload from '@/components/ImageUpload.vue'

const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const keyword = ref('')
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null, title: '', cover: '', content: '', startTime: '', endTime: '',
  signupStart: '', signupEnd: '', location: '', capacity: 0, status: 1
})

async function load() {
  const r = await request.get('/admin/activity/list', { params: { keyword: keyword.value, page: page.value, size: size.value } })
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
function openAdd() {
  isEdit.value = false
  Object.assign(form, {
    id: null, title: '', cover: '', content: '', startTime: '', endTime: '',
    signupStart: '', signupEnd: '', location: '', capacity: 0, status: 1
  })
  dialogVisible.value = true
}
function openEdit(row) {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}
async function submit() {
  if (!form.title) {
    ElMessage.warning('请输入活动标题')
    return
  }
  if (isEdit.value) {
    await request.put('/admin/activity/update', form)
  } else {
    await request.post('/admin/activity/add', form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function toggleStatus(row) {
  await request.put(`/admin/activity/${row.id}/status`, null, { params: { status: row.status === 1 ? 0 : 1 } })
  ElMessage.success('操作成功')
  load()
}
async function del(row) {
  await ElMessageBox.confirm('确定删除该活动吗？', '提示', { type: 'warning' })
  await request.delete(`/admin/activity/${row.id}`)
  ElMessage.success('删除成功')
  load()
}
onMounted(load)
</script>

<style scoped>
.toolbar {
  display: flex;
  gap: 10px;
  margin-bottom: 16px;
}
</style>
