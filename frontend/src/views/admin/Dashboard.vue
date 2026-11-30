<template>
  <div>
    <el-row :gutter="20">
      <el-col v-for="s in stats" :key="s.label" :xs="12" :sm="8" :md="4">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-num">{{ s.value }}</div>
          <div class="stat-label">{{ s.label }}</div>
          <div v-if="s.pending" class="pending">待处理 {{ s.pending }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :xs="24" :md="12">
        <el-card shadow="hover">
          <template #header>非遗分类分布</template>
          <div ref="categoryRef" class="chart"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :md="12">
        <el-card shadow="hover">
          <template #header>非遗级别分布</template>
          <div ref="levelRef" class="chart"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :xs="24" :md="12">
        <el-card shadow="hover">
          <template #header>浏览量 TOP5 非遗</template>
          <div ref="topRef" class="chart"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :md="12">
        <el-card shadow="hover">
          <template #header>报名状态分布</template>
          <div ref="signupRef" class="chart"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount } from 'vue'
import * as echarts from 'echarts'
import request from '@/utils/request'

const stats = ref([
  { label: '非遗项目', key: 'heritageCount', pending: 0 },
  { label: '资讯', key: 'newsCount', pending: 0 },
  { label: '活动', key: 'activityCount', pending: 0 },
  { label: '报名', key: 'signupCount', pendingKey: 'pendingSignupCount', pending: 0 },
  { label: '评论', key: 'commentCount', pending: 0 },
  { label: '反馈', key: 'feedbackCount', pendingKey: 'pendingFeedbackCount', pending: 0 }
])

const categoryRef = ref()
const levelRef = ref()
const topRef = ref()
const signupRef = ref()
let charts = []

function renderChart(el, option) {
  if (!el) return
  const chart = echarts.init(el)
  chart.setOption(option)
  charts.push(chart)
}

const AXIS = { left: 48, right: 20, top: 20, bottom: 40 }

async function load() {
  const r = await request.get('/admin/stats/dashboard')
  const d = r.data || {}
  stats.value.forEach(s => {
    s.value = d[s.key] || 0
    s.pending = s.pendingKey ? (d[s.pendingKey] || 0) : 0
  })

  renderChart(categoryRef.value, {
    tooltip: { trigger: 'axis' },
    grid: AXIS,
    xAxis: { type: 'category', data: (d.categoryDist || []).map(i => i.name), axisLabel: { rotate: 30, fontSize: 11 } },
    yAxis: { type: 'value', minInterval: 1 },
    series: [{ type: 'bar', data: (d.categoryDist || []).map(i => i.value), itemStyle: { color: '#409eff' }, barMaxWidth: 30 }]
  })

  renderChart(levelRef.value, {
    tooltip: { trigger: 'item' },
    series: [{
      type: 'pie', radius: ['40%', '65%'], data: d.levelDist || [],
      label: { formatter: '{b}: {c}' }
    }]
  })

  renderChart(topRef.value, {
    tooltip: { trigger: 'axis' },
    grid: AXIS,
    xAxis: { type: 'category', data: (d.topHeritage || []).map(i => i.name), axisLabel: { rotate: 20, fontSize: 11 } },
    yAxis: { type: 'value' },
    series: [{ type: 'bar', data: (d.topHeritage || []).map(i => i.value), itemStyle: { color: '#67c23a' }, barMaxWidth: 30 }]
  })

  renderChart(signupRef.value, {
    tooltip: { trigger: 'item' },
    series: [{
      type: 'pie', radius: '62%', data: d.signupDist || [],
      label: { formatter: '{b}: {c}' }
    }]
  })
}

function resize() {
  charts.forEach(c => c.resize())
}

onMounted(() => {
  load()
  window.addEventListener('resize', resize)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', resize)
  charts.forEach(c => c.dispose())
  charts = []
})
</script>

<style scoped>
.stat-card {
  text-align: center;
}
.stat-num {
  font-size: 30px;
  font-weight: bold;
  color: #409eff;
}
.stat-label {
  color: #888;
  margin-top: 6px;
}
.pending {
  margin-top: 6px;
  font-size: 12px;
  color: #e6a23c;
}
.chart {
  width: 100%;
  height: 320px;
}
</style>
