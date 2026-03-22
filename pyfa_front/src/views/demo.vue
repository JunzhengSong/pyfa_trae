<template>
  <div class="demo">
    <el-container class="home-container">
      <!--头部区域-->
      <el-header>
        <div class="system_title">
          <!--<img src="../assets/cug2.png" alt=""  >-->
          <span>个性化培养方案生成系统</span>
        </div>
        <el-button type="info" @click="logout">退出</el-button>
      </el-header>
      <!--页面主体区域-->
      <el-container>
        <!--侧边栏-->
        <el-aside width="200px">
          <el-menu default-active="$route.path" class="el-menu-vertical-demo">
            <el-menu-item index="/class" @click="searchClass">
              <i class="el-icon-menu"></i>
              <span slot="title">课程查询</span>
            </el-menu-item>
            <el-menu-item index="/manageCourse" @click="manageCourse">
              <i class="el-icon-menu"></i>
              <span slot="title">课程管理</span>
            </el-menu-item>
            <el-menu-item index="/uploadExcel" @click="uploadExcel">
              <i class="el-icon-menu"></i>
              <span slot="title">上传课程</span>
            </el-menu-item>
            <el-menu-item index="/allCourse" @click="showCourse">
              <i class="el-icon-menu"></i>
              <span slot="title">选择课程</span>
            </el-menu-item>
            <el-menu-item index="/program" @click="searchProgram">
              <i class="el-icon-menu"></i>
              <span slot="title">培养方案管理</span>
            </el-menu-item>

            


<!-- 
            <el-menu-item index="/pyfa" @click="goPyfa">
              <i class="el-icon-menu"></i>
              <span slot="title">培养方案管理</span>
            </el-menu-item> -->

            <el-menu-item index="/manageStudent" @click="manageStudent">
              <i class="el-icon-menu"></i>
              <span slot="title">学生信息管理</span>
            </el-menu-item>
            <el-menu-item index="/manageSupervisor" @click="manageSupervisor">
              <i class="el-icon-menu"></i>
              <span slot="title">导师信息管理</span>
            </el-menu-item>

            <!-- <el-menu-item index="/settings" @click="goSettings">
              <i class="el-icon-setting"></i>
              <span slot="title">设置</span>
            </el-menu-item> -->

          </el-menu>
          <div class="student-info">
  <div class="title">当前培养方案所属学生</div>
  <div>学生姓名</div>
  <div>{{this.stuInfo[0].stu_name ||''}}</div>
  <div>学生学号</div>
  <div>{{this.stuInfo[0].number||''}}</div>
  <!-- 他为空的时候页面直接不显示了，如何让他不为空的时候再显示？ -->
</div>

        </el-aside>
        <!--右侧主体区域-->
        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>



<script>
import { mapState } from 'vuex';
import { mapGetters } from 'vuex'
export default {
  name: "test",
  computed: {
    ...mapGetters(['pyfaList']),
    ...mapGetters(['stuInfo']),
    ...mapGetters(['statistics'])
  },
  methods: {
    searchClass() {
      this.$router.push("/course").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    },
    manageCourse() {
      this.$router.push("/manageCourse").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    },
    uploadExcel() {
      this.$router.push("/uploadExcel").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    },
    manageStudent() {
      this.$router.push("/manageStudent").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    }, 
    manageSupervisor() {
      this.$router.push("/manageSupervisor").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    }, 
    searchProgram() {
      this.$router.push("/program").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });;
    },
    showCourse() {
      this.$router.push("/allCourse").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    },
    goPyfa() {
      this.$router.push("/pyfa").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
    },
    goSettings() {
      this.$router.push("/settings").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });;
    },
    logout() {
      this.$http.post('/api/user/logout')
      .then(response => {
        // 清空 localStorage 中的 userId 项
localStorage.removeItem('userId');
this.$router.push("/login").catch(err => {
        if (err.name !== 'NavigationDuplicated') {
          throw err
        }
      });
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
    }

  },
  data() {
    return {
      tabPosition: 'left',
      stu_info: 
        {
          stu_name: '',
          team: '',
          major: '',
          supervisor: '',
          id:'',
          number:''
        },
    }
  }
}
</script>



<!--控制样式-->
<style scoped>
.demo {
  height: 100%;
}

.home-container {
  height: 100%;
}

.el-header {
  background-color: #0F73BA;
  display: flex;
  justify-content: space-between;
  padding-left: 0;
  align-items: center;
  color: #F2FAFC;
  font-size: 20px;
  /*> div{*/
  /*  display: flex;*/
  /*  align-items: center;*/
  /*}*/
}

.el-aside {
  background-color: #F2FAFC;
}

.system_title{
  padding-left: 20px;
}

.student-info {
  padding-left: 5px;
  margin-top: 10px;
}

.title {
  font-weight: bold;
  margin-bottom: 5px;
}

</style>