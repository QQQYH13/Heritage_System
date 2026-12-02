<template>
  <div class="page-container">
    <el-row :gutter="20">
      <el-col v-for="v in list" :key="v.id" :xs="12" :sm="8" :md="6">
        <el-card class="heritage-card" shadow="hover">
          <div class="cover" :style="{ backgroundImage: `url(${v.cover})` }" @click="play(v)">
            <div class="play-icon"><el-icon><VideoPlay /></el-icon></div>
          </div>
          <div class="name">{{ v.title }}</div>
          <div class="desc">{{ v.description }}</div>
        </el-card>
      </el-col>
    </el-row>
    <el-empty v-if="!list.length" description="暂无视频" />

    <el-dialog v-model="playerVisible" :title="current.title || '视频播放'" width="720px" destroy-on-close>
      <iframe
        v-if="isBilibili(current.url)"
        :src="bilibiliEmbed(current.url)"
        class="player-frame"
        frameborder="0"
        scrolling="no"
        allowfullscreen
        referrerpolicy="no-referrer"
      ></iframe>
      <video
        v-else-if="current.url"
        :src="current.url"
        controls
        autoplay
        style="width: 100%; border-radius: 6px; background: #000; display: block"
      ></video>
      <div v-if="current.description" class="player-desc">{{ current.description }}</div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const list = ref([])
const playerVisible = ref(false)
const current = ref({})

function play(v) {
  current.value = v
  playerVisible.value = true
}

function isBilibili(url) {
  return /bilibili\.com/i.test(url || '')
}

function bilibiliEmbed(url) {
  const bvid = (url || '').match(/BV[0-9A-Za-z]+/)
  return bvid
    ? `https://player.bilibili.com/player.html?isOutside=true&bvid=${bvid[0]}&page=1&high_quality=1&danmaku=0&autoplay=1`
    : url
}

onMounted(async () => {
  const r = await request.get('/user/video/list')
  list.value = r.data || []
})
</script>

<style scoped>
.cover {
  width: 100%;
  height: 160px;
  background-size: cover;
  background-position: center;
  background-color: #e5e7eb;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
}
.play-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  background: rgba(0, 0, 0, 0.5);
  color: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  transition: transform 0.2s;
}
.cover:hover .play-icon {
  transform: scale(1.1);
  background: rgba(0, 0, 0, 0.65);
}
.name {
  font-weight: bold;
  margin: 10px 0 6px;
}
.desc {
  color: #888;
  font-size: 13px;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}
.player-frame {
  width: 100%;
  height: 405px;
  border-radius: 6px;
  background: #000;
  display: block;
}
.player-desc {
  margin-top: 12px;
  color: #666;
  font-size: 14px;
  line-height: 1.7;
}
</style>
