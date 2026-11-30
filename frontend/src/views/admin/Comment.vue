<template>
  <div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="heritageName" label="非遗项目" width="150" />
      <el-table-column prop="nickname" label="用户" width="120" />
      <el-table-column prop="content" label="评论内容" show-overflow-tooltip />
      <el-table-column prop="createTime" label="时间" width="170" />
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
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

async function load() {
  const r = await request.get('/admin/comment/list', { params: { page: page.value, size: size.value } })
  list.value = r.data?.list || []
  total.value = r.data?.total || 0
}
function onPage(p) {
  page.value = p
  load()
}
async function del(row) {
  await ElMessageBox.confirm('确定删除该评论吗？', '提示', { type: 'warning' })
  await request.delete(`/admin/comment/${row.id}`)
  ElMessage.success('删除成功')
  load()
}
onMounted(load)
</script>
