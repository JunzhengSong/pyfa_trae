import Vue from 'vue'
import VueRouter from 'vue-router'


Vue.use(VueRouter)


// 创建路由守卫函数
const requireAuth = (to, from, next) => {
  if (localStorage.hasOwnProperty('userId') && localStorage.getItem('userId') !== null) {
    // userId 存在且不为空
    // 用户已登录，放行
    console.log("已登录")
    next();
  } else {
    // userId 不存在或者为空
    // 用户未登录，跳转到登录页面
    next('/login');
  }

};


const routes = [
  {
    path: '/print',
    name: 'print',
    component: () => import('../views/print.vue')
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('../views/login.vue')
  },
  {
    path: '/',
    name: 'demo',
    component: () => import('../views/demo.vue'),
    beforeEnter: requireAuth, // 使用路由守卫进行登录验证
    children: [
      { path: "/course", component: () => import('../views/course_search.vue') },
      { path: "/manageCourse", component: () => import('../views/manage_course.vue') },
      { path: "/uploadExcel", component: () => import('../views/upload_excel.vue') },
      { path: "/manageStudent", component: () => import('../views/manage_student.vue') },
      { path: "/manageSupervisor", component: () => import('../views/manage_supervisor.vue') },
      { path: "/program", component: () => import('../views/manage_program.vue') },
      { path: "/allCourse", component: () => import('../views/show_course.vue') },
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})




export default router
