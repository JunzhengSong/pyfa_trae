<template>
  <div class="root">

    <div class="sup_area_1">
      <el-input class="sup_input" style="width: 800px" placeholder="搜索导师信息" v-model="input" clearable></el-input>
      <el-button type="primary" @click="searchsupervisor" class="input_search_button">搜索</el-button>
      <el-button type="primary" @click="addsupervisor" class="input_search_button">添加导师</el-button>
    </div>


    <div class="sup_table">
      <el-table ref="supervisorTable" :data="supervisorList" :key="certainKey" border style="width:1301px">
        <el-table-column prop="name" label="姓名" width="100"></el-table-column>
        <el-table-column prop="username" label="用户名" width="200"></el-table-column>
        <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
        <el-table-column prop="school" label="学院" width="200"></el-table-column>
        <el-table-column prop="team" label="团队" width="200"></el-table-column>
        <el-table-column prop="number" label="编号" width="200"></el-table-column>
        <el-table-column label="操作" align="center" width="200">
          <template slot-scope="scope">
            　<el-button type="success" @click="updatesupervisor(scope.row)">修改</el-button>
            　<el-button type="danger" @click="showConfirmDialog(scope.row)">删除</el-button>
          </template>
        </el-table-column>

      </el-table>
    </div>
    <div class="sup_area_5">
      <el-dialog :visible.sync="updatesupervisorDialogVisible" title="更新导师信息" width="30%" align-center>


        <el-form ref="supervisor" :model="supervisor">
          <el-form-item label="姓名" prop="name">
            <el-input style="width:16em" v-model.name="supervisor.name"></el-input>
          </el-form-item>
          <el-form-item label="用户名" prop="username">
            <el-input style="width:16em" v-model.username="supervisor.username"></el-input>
          </el-form-item>
          <el-form-item label="邮箱" prop="email">
            <el-input style="width:16em" v-model.email="supervisor.email"></el-input>
          </el-form-item>
          <el-form-item label="学院" prop="school">
            <el-input style="width:16em" v-model.school="supervisor.school"></el-input>
          </el-form-item>
          <el-form-item label="团队" prop="team">
            <el-input style="width:16em" v-model.team="supervisor.team"></el-input>
          </el-form-item>

          <el-form-item label="编号" prop="number">
            <el-input style="width:16em" v-model.number="supervisor.number"></el-input>
          </el-form-item>

        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="cancelUpdate()">Cancel</el-button>
            <el-button type="primary" @click="confirmUpdate()">Confirm</el-button>
          </span>
        </template>
      </el-dialog>
    </div>

    <div class="sup_area_6">
      <el-dialog :visible.sync="addsupervisorDialogVisible" title="添加导师" width="30%" align-center>
        <el-form ref="supervisor" :model="supervisor">
          <el-form-item label="姓名" prop="name" :rules="[{ required: true, message: '请输入姓名', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.name="supervisor.name"></el-input>
          </el-form-item>
          <el-form-item label="用户名" prop="username" :rules="[{ required: true, message: '请输入用户名', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.username="supervisor.username"></el-input>
          </el-form-item>
          <el-form-item label="密码" prop="password" :rules="[{ required: true, message: '请输入密码', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.password="supervisor.password"></el-input>
          </el-form-item>
          <el-form-item label="邮箱" prop="email" :rules="[{ required: true, message: '请输入邮箱', trigger: 'blur' }, { type: 'email', message: '请输入有效的邮箱', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.email="supervisor.email"></el-input>
          </el-form-item>
          <el-form-item label="学院" prop="school">
            <el-input style="width:16em" v-model.school="supervisor.school"></el-input>
          </el-form-item>
          <el-form-item label="团队" prop="team">
            <el-input style="width:16em" v-model.team="supervisor.team"></el-input>
          </el-form-item>

          <el-form-item label="编号" prop="number" :rules="[{ required: true, message: '请输入编号', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.number="supervisor.number"></el-input>
          </el-form-item>

        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="cancelAdd()">Cancel</el-button>
            <el-button type="primary" @click="validateAndAdd()">Confirm</el-button>
          </span>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script>
import { Row } from 'element-ui';
import { ref } from 'vue'
import copyProperties from "../utils/functions.js";
import Vue from 'vue'
import { mapState } from 'vuex';
import { mapGetters } from 'vuex'


export default {
  computed: {
    ...mapGetters(['pyfaList']),
    ...mapGetters(['stuInfo']),
    ...mapGetters(['statistics'])
  },
  data() {
    return {
      addsupervisorDialogVisible: false,
      updatesupervisorDialogVisible: false,
      input: '',
      currentCourseId: '',
      currentsupervisorId: '',
      certainKey: false,
      supervisorList: [],
      supervisor: {
        id: '',
        name: '',
        password: '',
        username: '',
        admin: '',
        email: '',
        school:'',
        team:'',
        number:''
      }
    }
  },
  methods: {
    //添加导师
    addsupervisor() {
      this.addsupervisorDialogVisible = true;
      Object.keys(this.supervisor).forEach(key => {
        this.supervisor[key] = '';
      });
    },
    validateAndAdd() {
    this.$refs.supervisor.validate(valid => {
      if (valid) {
        // 执行添加导师逻辑
        this.confirmAdd();
      } else {
        // 提示字段不能为空
        this.$message.error('请填写所有必填字段');
      }
    });
  },
    confirmAdd() {
      this.$http.post('/api/user/add', this.supervisor).then(response => {
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
      this.addsupervisorDialogVisible=false;
    },
    cancelAdd() {
      this.addsupervisorDialogVisible = false;
    },


    //修改导师
    updatesupervisor(row) { //点击修改按钮
      // this.course.classification=row.classification;
      // 记录当前编辑的课程唯一标识符
      this.currentsupervisorId = row.id;
      this.supervisor = Object.assign({}, row);
      this.updatesupervisorDialogVisible = true;
    },
    confirmUpdate() {
      console.log("这里成功了吗？supervisor是啥")
      console.log(this.supervisor);
      this.$http.put('/api/user/update', this.supervisor)
        .then(response => {
          console.log(response.data)
          const supervisorIndex = this.supervisorList.findIndex(
            supervisor => supervisor.id === this.currentsupervisorId
          )
          if (supervisorIndex >= 0) {
            // 利用Vue.set方法，更新课程列表中特定索引处的元素
            Vue.set(this.supervisorList, supervisorIndex, response.data.data)
          }


        }).catch(error => {
          console.log(error);
        });
      //发送完put请求，数据库成功后，页面上也该更新
      this.updatesupervisorDialogVisible = false
    },
    cancelUpdate() {
      this.updatesupervisorDialogVisible = false
    },
    showConfirmDialog(row) {
      this.$confirm('确认删除该记录吗？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      })
        .then(() => {
          // 用户点击了确定按钮，发送删除请求
          this.deleteSupervisor(row);
          //清空表格中的这条数据
          // 从supervisorList中移除对应的数据项
      const index = this.supervisorList.indexOf(row);
      if (index > -1) {
        this.supervisorList.splice(index, 1);
      }

      // 清除表格选中状态
      this.$refs.supervisorTable.clearSelection();
      this.$refs.supervisorTable.setCurrentRow(null);
        })
        .catch(() => {
          // 用户点击了取消按钮，不执行任何操作
        });
    },
    deleteSupervisor(row) {
      console.log("删除导师");
      this.$http.delete('/api/user/delete', {
        params: {
          id: row.id
        }
      }).then(response => {
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
      
    },


    //根据姓名查询导师
    searchsupervisor() {
      this.$http.get('/api/user/list', {
        params: {
          name: this.input,
        }
      }).then(response => {
        console.log(response.data)
        this.supervisorList = response.data.data;
      }).catch(error => {
        console.log(error);
      });
    }
  },

  created() {

  }
}
</script>

<style>
/*.stu_info_search{*/
/*  display: flex;*/
/*  !*justify-content: space-between;*!*/
/*  align-items: center;*/
/*}*/
/*.stu_info_table{*/
/*  align-items: center;*/
/*  padding-top: 30px;*/
/*  padding-left: 100px;*/
/*}*/
.sup_area_1 {
  display: flex;
  padding-top: 10px;
  padding-bottom: 10px;
  /*justify-content: space-between;*/
  align-items: center;
}

.sup_input {
  display: flex;
  align-items: center;
  padding-left: 300px;
  padding-right: 10px;
}

.sup_input_search_button {
  display: flex;
  align-items: center;
  padding-top: 20px;
  /*  为什么对于搜索按钮来说padding是边缘延申多远，而不是远离多远？*/
}



.checkbox1 {
  padding-left: 20px;
}

.sup_area_3 {
  display: flex;
  align-items: center;
  padding-top: 20px;
  padding-left: 200px;
}

.checkbox2 {
  padding-left: 20px;
}

.sup_area_4 {
  padding-top: 20px;
}

.dialog-footer button:first-child {
  margin-right: 10px;
}

.sup_table{
  align-items: center;
  padding-left: 5%;
}
</style>