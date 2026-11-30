<template>
  <div class="image-upload">
    <el-upload
      :show-file-list="false"
      :http-request="doUpload"
      accept="image/*"
      class="uploader"
    >
      <img v-if="modelValue" :src="modelValue" class="preview" alt="预览" />
      <div v-else class="placeholder">
        <el-icon><Plus /></el-icon>
        <span>上传图片</span>
      </div>
    </el-upload>
    <div v-if="modelValue" class="tips">
      <a :href="modelValue" target="_blank">{{ modelValue }}</a>
      <el-button link type="danger" size="small" @click="clearImg">清除</el-button>
    </div>
  </div>
</template>

<script setup>
import { Plus } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

const props = defineProps({ modelValue: String })
const emit = defineEmits(['update:modelValue'])

async function doUpload(options) {
  const fd = new FormData()
  fd.append('file', options.file)
  const res = await request.post('/admin/upload', fd)
  emit('update:modelValue', res.data)
  ElMessage.success('上传成功')
}

function clearImg() {
  emit('update:modelValue', '')
}
</script>

<style scoped>
.uploader :deep(.el-upload) {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  overflow: hidden;
  display: inline-block;
}
.uploader :deep(.el-upload:hover) {
  border-color: #409eff;
}
.preview {
  width: 160px;
  height: 100px;
  object-fit: cover;
  display: block;
}
.placeholder {
  width: 160px;
  height: 100px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #8c939d;
  font-size: 13px;
  gap: 6px;
}
.tips {
  margin-top: 6px;
  font-size: 12px;
  display: flex;
  align-items: center;
  gap: 8px;
}
.tips a {
  color: #409eff;
  word-break: break-all;
}
</style>
