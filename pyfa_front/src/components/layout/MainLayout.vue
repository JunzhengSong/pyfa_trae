<template>
  <div class="main-layout">
    <!-- 顶部导航栏 -->
    <header class="header">
      <div class="header-left">
        <button class="menu-toggle" @click="toggleSidebar">
          <i class="fas fa-bars"></i>
        </button>
        <div class="logo">
          <h1>个性化培养方案生成系统</h1>
        </div>
      </div>
      <div class="header-right">
        <div class="user-info">
          <span class="user-name">{{ userInfo?.name || '用户' }}</span>
          <div class="user-avatar">
            <i class="fas fa-user"></i>
          </div>
        </div>
        <button class="logout-btn" @click="handleLogout">
          <i class="fas fa-sign-out-alt"></i>
          <span>退出</span>
        </button>
      </div>
    </header>

    <div class="layout-content">
      <!-- 侧边栏 -->
      <aside class="sidebar" :class="{ 'sidebar-collapsed': collapsed }">
        <nav class="sidebar-nav">
          <ul>
            <li class="nav-item">
              <router-link to="/dashboard" class="nav-link">
                <i class="fas fa-home"></i>
                <span>首页</span>
              </router-link>
            </li>
            <li class="nav-item">
              <div class="nav-header">
                <i class="fas fa-book"></i>
                <span>课程管理</span>
              </div>
              <ul class="nav-submenu">
                <li>
                  <router-link to="/course/search" class="nav-link">
                    <i class="fas fa-search"></i>
                    <span>课程查询</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/course/manage" class="nav-link">
                    <i class="fas fa-cog"></i>
                    <span>课程管理</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/course/upload" class="nav-link">
                    <i class="fas fa-upload"></i>
                    <span>上传课程</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/course/select" class="nav-link">
                    <i class="fas fa-check-square"></i>
                    <span>选择课程</span>
                  </router-link>
                </li>
              </ul>
            </li>
            <li class="nav-item">
              <div class="nav-header">
                <i class="fas fa-user-graduate"></i>
                <span>学生管理</span>
              </div>
              <ul class="nav-submenu">
                <li>
                  <router-link to="/student/list" class="nav-link">
                    <i class="fas fa-list"></i>
                    <span>学生列表</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/student/manage" class="nav-link">
                    <i class="fas fa-user-plus"></i>
                    <span>学生信息管理</span>
                  </router-link>
                </li>
              </ul>
            </li>
            <li class="nav-item">
              <div class="nav-header">
                <i class="fas fa-chalkboard-teacher"></i>
                <span>导师管理</span>
              </div>
              <ul class="nav-submenu">
                <li>
                  <router-link to="/supervisor/list" class="nav-link">
                    <i class="fas fa-list"></i>
                    <span>导师列表</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/supervisor/manage" class="nav-link">
                    <i class="fas fa-user-plus"></i>
                    <span>导师信息管理</span>
                  </router-link>
                </li>
              </ul>
            </li>
            <li class="nav-item">
              <div class="nav-header">
                <i class="fas fa-clipboard-list"></i>
                <span>培养方案管理</span>
              </div>
              <ul class="nav-submenu">
                <li>
                  <router-link to="/program/list" class="nav-link">
                    <i class="fas fa-list"></i>
                    <span>培养方案列表</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/program/generate" class="nav-link">
                    <i class="fas fa-plus"></i>
                    <span>生成培养方案</span>
                  </router-link>
                </li>
              </ul>
            </li>
            <li class="nav-item">
              <div class="nav-header">
                <i class="fas fa-file-alt"></i>
                <span>报告管理</span>
              </div>
              <ul class="nav-submenu">
                <li>
                  <router-link to="/report/list" class="nav-link">
                    <i class="fas fa-list"></i>
                    <span>报告列表</span>
                  </router-link>
                </li>
                <li>
                  <router-link to="/report/upload" class="nav-link">
                    <i class="fas fa-upload"></i>
                    <span>上传报告</span>
                  </router-link>
                </li>
              </ul>
            </li>
          </ul>
        </nav>
      </aside>

      <!-- 主内容区域 -->
      <main class="content">
        <!-- 面包屑导航 -->
        <div class="breadcrumb">
          <router-link to="/">首页</router-link>
          <span>/</span>
          <span>{{ currentRouteName }}</span>
        </div>
        <!-- 页面内容 -->
        <router-view></router-view>
      </main>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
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
  display: flex;
  flex-direction: column;
  height: 100vh;
  overflow: hidden;
}

/* 顶部导航栏 */
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 64px;
  padding: 0 24px;
  background-color: #1890FF;
  color: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);

  .header-left {
    display: flex;
    align-items: center;

    .menu-toggle {
      background: none;
      border: none;
      color: white;
      font-size: 18px;
      margin-right: 16px;
      cursor: pointer;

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
      margin-right: 24px;

      .user-name {
        margin-right: 8px;
        font-size: 14px;
      }

      .user-avatar {
        width: 32px;
        height: 32px;
        border-radius: 50%;
        background-color: rgba(255, 255, 255, 0.2);
        display: flex;
        justify-content: center;
        align-items: center;
        font-size: 14px;
      }
    }

    .logout-btn {
      display: flex;
      align-items: center;
      background: none;
      border: 1px solid rgba(255, 255, 255, 0.3);
      color: white;
      padding: 6px 12px;
      border-radius: 4px;
      cursor: pointer;
      font-size: 14px;

      i {
        margin-right: 4px;
      }

      &:hover {
        background-color: rgba(255, 255, 255, 0.1);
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
  width: 240px;
  background-color: white;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.1);
  transition: width 0.3s ease;
  overflow-y: auto;

  &.sidebar-collapsed {
    width: 64px;

    .nav-link span,
    .nav-header span {
      display: none;
    }

    .nav-header {
      justify-content: center;
    }
  }

  .sidebar-nav {
    padding: 16px 0;

    ul {
      list-style: none;
      margin: 0;
      padding: 0;

      .nav-item {
        margin-bottom: 8px;

        .nav-header {
          display: flex;
          align-items: center;
          padding: 12px 16px;
          font-size: 14px;
          font-weight: 500;
          color: #666;
          cursor: pointer;

          i {
            margin-right: 8px;
            font-size: 16px;
          }

          &:hover {
            background-color: #f5f5f5;
          }
        }

        .nav-submenu {
          padding-left: 16px;

          li {
            margin-bottom: 4px;

            .nav-link {
              display: flex;
              align-items: center;
              padding: 8px 16px;
              color: #333;
              text-decoration: none;
              font-size: 14px;
              border-radius: 4px;
              margin: 0 8px;

              i {
                margin-right: 8px;
                font-size: 14px;
              }

              &:hover {
                background-color: #f5f5f5;
              }

              &.router-link-active {
                background-color: #e6f7ff;
                color: #1890FF;
              }
            }
          }
        }
      }
    }
  }
}

/* 主内容区域 */
.content {
  flex: 1;
  padding: 24px;
  background-color: #f5f5f5;
  overflow-y: auto;

  /* 面包屑导航 */
  .breadcrumb {
    display: flex;
    align-items: center;
    margin-bottom: 24px;
    font-size: 14px;

    a {
      color: #1890FF;
      text-decoration: none;

      &:hover {
        text-decoration: underline;
      }
    }

    span {
      margin: 0 8px;
      color: #999;
    }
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