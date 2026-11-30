import { createRouter, createWebHashHistory } from 'vue-router'
import { getToken, getUser } from '@/utils/auth'

const routes = [
  { path: '/', redirect: '/home' },
  {
    path: '/',
    component: () => import('@/layouts/UserLayout.vue'),
    children: [
      { path: 'home', name: 'home', component: () => import('@/views/user/Home.vue') },
      { path: 'heritage', name: 'heritage', component: () => import('@/views/user/HeritageList.vue') },
      { path: 'heritage/:id', name: 'heritage-detail', component: () => import('@/views/user/HeritageDetail.vue') },
      { path: 'news', name: 'news', component: () => import('@/views/user/NewsList.vue') },
      { path: 'news/:id', name: 'news-detail', component: () => import('@/views/user/NewsDetail.vue') },
      { path: 'notice', name: 'notice', component: () => import('@/views/user/NoticeList.vue') },
      { path: 'notice/:id', name: 'notice-detail', component: () => import('@/views/user/NoticeDetail.vue') },
      { path: 'video', name: 'video', component: () => import('@/views/user/VideoList.vue') },
      { path: 'activity', name: 'activity', component: () => import('@/views/user/ActivityList.vue') },
      { path: 'activity/:id', name: 'activity-detail', component: () => import('@/views/user/ActivityDetail.vue') },
      { path: 'user-center', name: 'user-center', component: () => import('@/views/user/UserCenter.vue'), meta: { requiresAuth: true } }
    ]
  },
  { path: '/login', name: 'login', component: () => import('@/views/user/Login.vue') },
  { path: '/register', name: 'register', component: () => import('@/views/user/Register.vue') },
  { path: '/admin/login', name: 'admin-login', component: () => import('@/views/admin/Login.vue') },
  {
    path: '/admin',
    component: () => import('@/layouts/AdminLayout.vue'),
    meta: { requiresAdmin: true },
    children: [
      { path: '', redirect: '/admin/dashboard' },
      { path: 'dashboard', name: 'dashboard', component: () => import('@/views/admin/Dashboard.vue') },
      { path: 'heritage', name: 'admin-heritage', component: () => import('@/views/admin/Heritage.vue') },
      { path: 'category', name: 'admin-category', component: () => import('@/views/admin/Category.vue') },
      { path: 'banner', name: 'admin-banner', component: () => import('@/views/admin/Banner.vue') },
      { path: 'video', name: 'admin-video', component: () => import('@/views/admin/Video.vue') },
      { path: 'notice', name: 'admin-notice', component: () => import('@/views/admin/Notice.vue') },
      { path: 'news', name: 'admin-news', component: () => import('@/views/admin/News.vue') },
      { path: 'activity', name: 'admin-activity', component: () => import('@/views/admin/Activity.vue') },
      { path: 'signup', name: 'admin-signup', component: () => import('@/views/admin/Signup.vue') },
      { path: 'comment', name: 'admin-comment', component: () => import('@/views/admin/Comment.vue') },
      { path: 'feedback', name: 'admin-feedback', component: () => import('@/views/admin/Feedback.vue') }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/home' }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = getToken()
  const user = getUser()
  if (to.meta.requiresAdmin) {
    if (!token || !user || user.role !== 'admin') {
      next('/admin/login')
      return
    }
  }
  if (to.meta.requiresAuth && !token) {
    next('/login')
    return
  }
  next()
})

export default router
