<template>
  <div>
    <div class="toolbar">
      <el-input v-model="keyword" placeholder="搜索名称" clearable style="width: 200px" @keyup.enter="search" />
      <el-select v-model="categoryId" placeholder="选择分类" clearable style="width: 180px" @change="search">
        <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
      </el-select>
      <el-button type="primary" @click="search">搜索</el-button>
      <el-button type="success" @click="openAdd">新增非遗</el-button>
    </div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="name" label="名称" show-overflow-tooltip />
      <el-table-column prop="level" label="级别" width="90" />
      <el-table-column prop="region" label="地区" width="130" />
      <el-table-column prop="views" label="浏览" width="80" />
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

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑非遗项目' : '新增非遗项目'" width="640px">
      <el-form label-width="80px">
        <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
        <el-form-item label="分类">
          <el-select v-model="form.categoryId" style="width: 100%">
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="封面"><ImageUpload v-model="form.cover" /></el-form-item>
        <el-form-item label="图片集"><el-input v-model="form.images" placeholder="多张图片地址，逗号分隔（可上传后粘贴）" /></el-form-item>
        <el-form-item label="简介"><el-input v-model="form.description" type="textarea" :rows="2" /></el-form-item>
        <el-form-item label="详细介绍"><el-input v-model="form.content" type="textarea" :rows="5" /></el-form-item>
        <el-form-item label="级别">
          <el-select v-model="form.level" style="width: 100%">
            <el-option label="国家级" value="国家级" />
            <el-option label="省级" value="省级" />
            <el-option label="市级" value="市级" />
          </el-select>
        </el-form-item>
        <el-form-item label="地区"><el-input v-model="form.region" /></el-form-item>
        <el-form-item label="年份"><el-input v-model="form.year" /></el-form-item>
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
const categoryId = ref(null)
const categories = ref([])
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({
  id: null, categoryId: null, name: '', cover: '', images: '', description: '',
  content: '', level: '国家级', region: '', year: '', status: 1
})

async function loadCategories() {
  const r = await request.get('/admin/category/list')
  categories.value = r.data || []
}
async function load() {
  const r = await request.get('/admin/heritage/list', {
    params: { categoryId: categoryId.value, keyword: keyword.value, page: page.value, size: size.value }
  })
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
    id: null, categoryId: null, name: '', cover: '', images: '', description: '',
    content: '', level: '国家级', region: '', year: '', status: 1
  })
  dialogVisible.value = true
}
function openEdit(row) {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}
async function submit() {
  if (!form.name || !form.categoryId) {
    ElMessage.warning('请填写名称并选择分类')
    return
  }
  if (isEdit.value) {
    await request.put('/admin/heritage/update', form)
  } else {
    await request.post('/admin/heritage/add', form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function toggleStatus(row) {
  await request.put(`/admin/heritage/${row.id}/status`, null, { params: { status: row.status === 1 ? 0 : 1 } })
  ElMessage.success('操作成功')
  load()
}
async function del(row) {
  await ElMessageBox.confirm(`确定删除「${row.name}」吗？`, '提示', { type: 'warning' })
  await request.delete(`/admin/heritage/${row.id}`)
  ElMessage.success('删除成功')
  load()
}
onMounted(() => {
  loadCategories()
  load()
})
</script>

<style scoped>
.toolbar {
  display: flex;
  gap: 10px;
  margin-bottom: 16px;
}
</style>
