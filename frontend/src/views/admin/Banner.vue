<template>
  <div>
    <div class="toolbar">
      <el-button type="primary" @click="openAdd">新增轮播图</el-button>
    </div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="title" label="标题" />
      <el-table-column label="图片" width="120">
        <template #default="{ row }">
          <div class="thumb" :style="{ backgroundImage: `url(${row.image})` }"></div>
        </template>
      </el-table-column>
      <el-table-column prop="heritageId" label="关联非遗ID" width="100" />
      <el-table-column prop="sort" label="排序" width="70" />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '停用' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="del(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑轮播图' : '新增轮播图'" width="460px">
      <el-form label-width="90px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="图片"><ImageUpload v-model="form.image" /></el-form-item>
        <el-form-item label="关联非遗ID"><el-input-number v-model="form.heritageId" :min="0" /></el-form-item>
        <el-form-item label="排序"><el-input-number v-model="form.sort" :min="0" /></el-form-item>
        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :value="1">启用</el-radio>
            <el-radio :value="0">停用</el-radio>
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
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({ id: null, heritageId: 0, title: '', image: '', sort: 0, status: 1 })

async function load() {
  const r = await request.get('/admin/banner/list')
  list.value = r.data || []
}
function openAdd() {
  isEdit.value = false
  Object.assign(form, { id: null, heritageId: 0, title: '', image: '', sort: 0, status: 1 })
  dialogVisible.value = true
}
function openEdit(row) {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}
async function submit() {
  if (!form.title || !form.image) {
    ElMessage.warning('请填写标题和图片地址')
    return
  }
  if (isEdit.value) {
    await request.put('/admin/banner/update', form)
  } else {
    await request.post('/admin/banner/add', form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function del(row) {
  await ElMessageBox.confirm('确定删除该轮播图吗？', '提示', { type: 'warning' })
  await request.delete(`/admin/banner/${row.id}`)
  ElMessage.success('删除成功')
  load()
}
onMounted(load)
</script>

<style scoped>
.toolbar {
  margin-bottom: 16px;
}
.thumb {
  width: 80px;
  height: 45px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 4px;
}
</style>
