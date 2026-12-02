<template>
  <div>
    <div class="toolbar">
      <el-button type="primary" @click="openAdd">新增视频</el-button>
    </div>
    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="60" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="url" label="视频地址" show-overflow-tooltip />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '上架' : '下架' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="del(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑视频' : '新增视频'" width="460px">
      <el-form label-width="90px">
        <el-form-item label="标题"><el-input v-model="form.title" /></el-form-item>
        <el-form-item label="封面"><ImageUpload v-model="form.cover" /></el-form-item>
        <el-form-item label="视频地址">
          <el-input v-model="form.url" placeholder="支持直链视频(.mp4/.webm)或 B 站视频链接" />
          <el-upload :show-file-list="false" :http-request="doUploadVideo" accept="video/*" style="margin-top: 8px">
            <el-button size="small" type="primary" plain>上传本地视频文件</el-button>
          </el-upload>
          <div class="form-tip">可直接「上传本地视频」，上传后自动填入 /upload/... 地址；也可填外部直链或 B 站视频链接。</div>
        </el-form-item>
        <el-form-item label="描述"><el-input v-model="form.description" type="textarea" /></el-form-item>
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
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = reactive({ id: null, title: '', cover: '', url: '', description: '', status: 1 })

async function load() {
  const r = await request.get('/admin/video/list')
  list.value = r.data || []
}
function openAdd() {
  isEdit.value = false
  Object.assign(form, { id: null, title: '', cover: '', url: '', description: '', status: 1 })
  dialogVisible.value = true
}
function openEdit(row) {
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}
async function doUploadVideo(options) {
  const fd = new FormData()
  fd.append('file', options.file)
  const res = await request.post('/admin/upload', fd, { timeout: 0 })
  form.url = res.data
  ElMessage.success('上传成功，已填入视频地址')
}

async function submit() {
  if (!form.title || !form.url) {
    ElMessage.warning('请填写标题和视频地址')
    return
  }
  if (isEdit.value) {
    await request.put('/admin/video/update', form)
  } else {
    await request.post('/admin/video/add', form)
  }
  ElMessage.success('保存成功')
  dialogVisible.value = false
  load()
}
async function del(row) {
  await ElMessageBox.confirm('确定删除该视频吗？', '提示', { type: 'warning' })
  await request.delete(`/admin/video/${row.id}`)
  ElMessage.success('删除成功')
  load()
}
onMounted(load)
</script>

<style scoped>
.toolbar {
  margin-bottom: 16px;
}
.form-tip {
  font-size: 12px;
  color: #999;
  line-height: 1.5;
  margin-top: 4px;
}
</style>
