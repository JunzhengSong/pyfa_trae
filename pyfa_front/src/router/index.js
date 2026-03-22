import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      redirect: '/dashboard'
    },
    {
      path: '/login',
      name: 'Login',
      component: () => import('../views/auth/Login.vue')
    },
    {
      path: '/register',
      name: 'Register',
      component: () => import('../views/auth/Register.vue')
    },
    {
      path: '/',
      name: 'Layout',
      component: () => import('../components/layout/MainLayout.vue'),
      meta: { requiresAuth: true },
      children: [
        {
          path: 'dashboard',
          name: 'Dashboard',
          component: () => import('../views/Dashboard.vue')
        },
        // 课程管理
        {
          path: 'course/search',
          name: 'CourseSearch',
          component: () => import('../views/course/CourseSearch.vue')
        },
        {
          path: 'course/manage',
          name: 'CourseManage',
          component: () => import('../views/course/CourseManage.vue')
        },
        {
          path: 'course/upload',
          name: 'CourseUpload',
          component: () => import('../views/course/CourseUpload.vue')
        },
        {
          path: 'course/select',
          name: 'CourseSelect',
          component: () => import('../views/course/CourseSelect.vue')
        },
        // 学生管理
        {
          path: 'student/list',
          name: 'StudentList',
          component: () => import('../views/student/StudentList.vue')
        },
        {
          path: 'student/manage',
          name: 'StudentManage',
          component: () => import('../views/student/StudentManage.vue')
        },
        // 导师管理
        {
          path: 'supervisor/list',
          name: 'SupervisorList',
          component: () => import('../views/supervisor/SupervisorList.vue')
        },
        {
          path: 'supervisor/manage',
          name: 'SupervisorManage',
          component: () => import('../views/supervisor/SupervisorManage.vue')
        },
        // 培养方案管理
        {
          path: 'program/list',
          name: 'ProgramList',
          component: () => import('../views/program/ProgramList.vue')
        },
        {
          path: 'program/generate',
          name: 'ProgramGenerate',
          component: () => import('../views/program/ProgramGenerate.vue')
        },
        {
          path: 'program/detail/:id',
          name: 'ProgramDetail',
          component: () => import('../views/program/ProgramDetail.vue')
        },
        // 报告管理
        {
          path: 'report/list',
          name: 'ReportList',
          component: () => import('../views/report/ReportList.vue')
        },
        {
          path: 'report/upload',
          name: 'ReportUpload',
          component: () => import('../views/report/ReportUpload.vue')
        }
      ]
    }
  ]
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const requiresAuth = to.matched.some(record => record.meta.requiresAuth)
  const isLoggedIn = localStorage.getItem('userId') !== null

  if (requiresAuth && !isLoggedIn) {
    next('/login')
  } else {
    next()
  }
})

export default router