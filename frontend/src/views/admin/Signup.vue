<template>
  <div>
    <div class="toolbar">
      <el-select v-model="status" placeholder="审核状态" clearable style="width: 160px" @change="search">
        <el-option label="待审核" :value="0" />
        <el-option label="已通过" :value="1" />
        <el-option label="已拒绝" :value="2" />
      </el-select>
      <el-button type="primary" @click="search">查询</el-button>
    </div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="activityTitle" label="活动" />
      <el-table-column prop="name" label="报名人" width="100" />
      <el-table-column prop="phone" label="电话" width="130" />
      <el-table-column prop="nickname" label="账号" width="100" />
      <el-table-column prop="remark" label="备注" show-overflow-tooltip />
      <el-table-column label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : row.status === 2 ? 'danger' : 'warning'">
            {{ row.status === 1 ? '已通过' : row.status === 2 ? '已拒绝' : '待审核' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <template v-if="row.status === 0">
            <el-button size="small" type="success" @click="review(row, 1)">通过</el-button>
            <el-button size="small" type="danger" @click="review(row, 2)">拒绝</el-button>
          </template>
          <span v-else style="color:#999">已处理</span>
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
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'

const list = ref([])
const total = ref(0)
const page = ref(1)
const size = ref(10)
const status = ref(null)

async function load() {
  const r = await request.get('/admin/signup/list', { params: { status: status.value, page: page.value, size: size.value } })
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
async function review(row, s) {
  const label = s === 1 ? '通过' : '拒绝'
  await ElMessageBox.confirm(`确定${label}该报名吗？`, '提示', { type: 'warning' })
  await request.put(`/admin/signup/${row.id}/review`, null, { params: { status: s } })
  ElMessage.success('操作成功')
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
