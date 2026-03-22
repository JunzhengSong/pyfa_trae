<template>
  <el-container class="main-layout">
    <!-- 顶部导航栏 -->
    <el-header height="64px" class="header">
      <div class="header-left">
        <el-button 
          type="text" 
          class="menu-toggle" 
          @click="toggleSidebar"
          :icon="collapsed ? 'el-icon-s-unfold' : 'el-icon-s-fold'"
        ></el-button>
        <div class="logo">
          <h1>个性化培养方案生成系统</h1>
        </div>
      </div>
      <div class="header-right">
        <el-dropdown trigger="click">
          <div class="user-info">
            <span class="user-name">{{ userInfo?.name || '用户' }}</span>
            <el-avatar size="small" class="user-avatar">
              <i class="el-icon-user"></i>
            </el-avatar>
          </div>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item @click="handleLogout">
                <i class="el-icon-switch-button"></i>
                <span>退出登录</span>
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </el-header>

    <el-container class="layout-content">
      <!-- 侧边栏 -->
      <el-aside 
        :width="collapsed ? '64px' : '240px'" 
        class="sidebar"
        :class="{ 'sidebar-collapsed': collapsed }"
      >
        <el-menu
          :collapse="collapsed"
          :default-active="activeMenu"
          class="sidebar-nav"
          router
          :collapse-transition="false"
        >
          <el-menu-item index="/dashboard">
            <template #icon>
              <i class="el-icon-s-home"></i>
            </template>
            <span>首页</span>
          </el-menu-item>
          
          <!-- 课程管理 -->
          <el-sub-menu index="course">
            <template #title>
              <i class="el-icon-document"></i>
              <span>课程管理</span>
            </template>
            <el-menu-item index="/course/search">
              <template #icon>
                <i class="el-icon-search"></i>
              </template>
              <span>课程查询</span>
            </el-menu-item>
            <el-menu-item index="/course/manage">
              <template #icon>
                <i class="el-icon-setting"></i>
              </template>
              <span>课程管理</span>
            </el-menu-item>
            <el-menu-item index="/course/upload">
              <template #icon>
                <i class="el-icon-upload"></i>
              </template>
              <span>上传课程</span>
            </el-menu-item>
            <el-menu-item index="/course/select">
              <template #icon>
                <i class="el-icon-check"></i>
              </template>
              <span>选择课程</span>
            </el-menu-item>
          </el-sub-menu>
          
          <!-- 学生管理 -->
          <el-sub-menu index="student">
            <template #title>
              <i class="el-icon-user"></i>
              <span>学生管理</span>
            </template>
            <el-menu-item index="/student/list">
              <template #icon>
                <i class="el-icon-s-order"></i>
              </template>
              <span>学生列表</span>
            </el-menu-item>
            <el-menu-item index="/student/manage">
              <template #icon>
                <i class="el-icon-plus"></i>
              </template>
              <span>学生信息管理</span>
            </el-menu-item>
          </el-sub-menu>
          
          <!-- 导师管理 -->
          <el-sub-menu index="supervisor">
            <template #title>
              <i class="el-icon-teacher"></i>
              <span>导师管理</span>
            </template>
            <el-menu-item index="/supervisor/list">
              <template #icon>
                <i class="el-icon-s-order"></i>
              </template>
              <span>导师列表</span>
            </el-menu-item>
            <el-menu-item index="/supervisor/manage">
              <template #icon>
                <i class="el-icon-plus"></i>
              </template>
              <span>导师信息管理</span>
            </el-menu-item>
          </el-sub-menu>
          
          <!-- 培养方案管理 -->
          <el-sub-menu index="program">
            <template #title>
              <i class="el-icon-notebook-2"></i>
              <span>培养方案管理</span>
            </template>
            <el-menu-item index="/program/list">
              <template #icon>
                <i class="el-icon-s-order"></i>
              </template>
              <span>培养方案列表</span>
            </el-menu-item>
            <el-menu-item index="/program/generate">
              <template #icon>
                <i class="el-icon-plus"></i>
              </template>
              <span>生成培养方案</span>
            </el-menu-item>
          </el-sub-menu>
          
          <!-- 报告管理 -->
          <el-sub-menu index="report">
            <template #title>
              <i class="el-icon-document"></i>
              <span>报告管理</span>
            </template>
            <el-menu-item index="/report/list">
              <template #icon>
                <i class="el-icon-s-order"></i>
              </template>
              <span>报告列表</span>
            </el-menu-item>
            <el-menu-item index="/report/upload">
              <template #icon>
                <i class="el-icon-upload"></i>
              </template>
              <span>上传报告</span>
            </el-menu-item>
          </el-sub-menu>
        </el-menu>
      </el-aside>

      <!-- 主内容区域 -->
      <el-main class="content">
        <!-- 面包屑导航 -->
        <el-breadcrumb separator="/" class="breadcrumb">
          <el-breadcrumb-item><router-link to="/">首页</router-link></el-breadcrumb-item>
          <el-breadcrumb-item>{{ currentRouteName }}</el-breadcrumb-item>
        </el-breadcrumb>
        <!-- 页面内容 -->
        <router-view></router-view>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '../../store/user'
import { logout } from '../../api/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const collapsed = ref(false)
const userInfo = ref({})

// 切换侧边栏
const toggleSidebar = () => {
  collapsed.value = !collapsed.value
}

// 处理退出登录
const handleLogout = async () => {
  try {
    await logout()
    userStore.logout()
    router.push('/login')
  } catch (error) {
    console.error('退出登录失败:', error)
  }
}

// 获取当前路由名称
const currentRouteName = computed(() => {
  const routeMap = {
    '/dashboard': '首页',
    '/course/search': '课程查询',
    '/course/manage': '课程管理',
    '/course/upload': '上传课程',
    '/course/select': '选择课程',
    '/student/list': '学生列表',
    '/student/manage': '学生信息管理',
    '/supervisor/list': '导师列表',
    '/supervisor/manage': '导师信息管理',
    '/program/list': '培养方案列表',
    '/program/generate': '生成培养方案',
    '/program/detail': '培养方案详情',
    '/report/list': '报告列表',
    '/report/upload': '上传报告'
  }
  return routeMap[route.path] || route.name
})

// 激活菜单
const activeMenu = computed(() => {
  return route.path
})

// 组件挂载时获取用户信息
onMounted(() => {
  // 这里可以从API获取用户信息
  userInfo.value = {
    name: '测试用户'
  }
})
</script>

<style scoped lang="scss">
.main-layout {
  height: 100vh;
  overflow: hidden;
}

/* 顶部导航栏 */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 24px;
  background-color: #1890FF;
  color: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

  .header-left {
    display: flex;
    align-items: center;

    .menu-toggle {
      color: white;
      font-size: 18px;
      margin-right: 16px;

      &:hover {
        opacity: 0.8;
      }
    }

    .logo {
      h1 {
        font-size: 18px;
        font-weight: 500;
        margin: 0;
      }
    }
  }

  .header-right {
    display: flex;
    align-items: center;

    .user-info {
      display: flex;
      align-items: center;
      cursor: pointer;

      .user-name {
        margin-right: 8px;
        font-size: 14px;
      }

      .user-avatar {
        background-color: rgba(255, 255, 255, 0.2);
        color: white;
      }
    }
  }
}

/* 布局内容 */
.layout-content {
  display: flex;
  flex: 1;
  overflow: hidden;
}

/* 侧边栏 */
.sidebar {
  background-color: white;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.1);
  transition: width 0.3s ease;
  overflow-y: auto;

  .sidebar-nav {
    height: 100%;

    :deep(.el-menu-item.is-active) {
      background-color: #e6f7ff !important;
      color: #1890FF !important;
    }

    :deep(.el-menu-item:hover) {
      background-color: #f5f5f5 !important;
    }

    :deep(.el-sub-menu__title:hover) {
      background-color: #f5f5f5 !important;
    }
  }
}

/* 主内容区域 */
.content {
  padding: 24px;
  background-color: #f5f5f5;
  overflow-y: auto;

  /* 面包屑导航 */
  .breadcrumb {
    margin-bottom: 24px;
  }
}

/* 响应式设计 */
@media (max-width: 768px) {
  .sidebar {
    position: fixed;
    left: 0;
    top: 64px;
    height: calc(100vh - 64px);
    z-index: 1000;
    transform: translateX(-100%);

    &.sidebar-open {
      transform: translateX(0);
    }
  }

  .content {
    padding: 16px;
  }
}
</style>