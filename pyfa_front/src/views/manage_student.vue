<template>
  <div class="root">

    <div class="stu_area_1">
      <el-input class="stu_input" style="width: 800px" placeholder="搜索学生信息" v-model="input" clearable></el-input>
      <el-button type="primary" @click="searchStudent" class="stu_input_search_button">搜索</el-button>
      <el-button type="primary" @click="addStudent" class="stu_input_search_button">添加学生</el-button>
    </div>


    <div class="stu_table" margin-top="10px">
      <el-table ref="studentTable" :data="studentList" :key="certainKey" border style="width: 100%">
        <el-table-column prop="name" label="姓名" width="100"></el-table-column>
        <el-table-column prop="number" label="学号" width="200"></el-table-column>
        <el-table-column prop="clazz" label="班级" width="100"></el-table-column>
        <el-table-column prop="major" label="专业" width="100"></el-table-column>
        <el-table-column prop="team" label="所在团队" width="100"></el-table-column>
        <el-table-column prop="supervisor" label="责任导师" width="100"></el-table-column>

        <el-table-column label="操作" align="center" width="200">
          <template slot-scope="scope">
            　<el-button type="success" @click="updateStudent(scope.row)">修改</el-button>
            　<el-button type="danger" @click="deleteStudent(scope.row)">删除</el-button>
          </template>
        </el-table-column>

      </el-table>
    </div>
    <div class="stu_area_5">
      <el-dialog :visible.sync="updateStudentDialogVisible" title="更新学生" width="30%" align-center>


        <el-form ref="student" :model="student">
          <el-form-item label="姓名" prop="name" :rules="[{ required: true, message: '请输入姓名', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.name="student.name"></el-input>
          </el-form-item>
          <el-form-item label="学号" prop="number" :rules="[{ required: true, message: '请输入学号', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.number="student.number"></el-input>
          </el-form-item>
          <el-form-item label="班级" prop="clazz" :rules="[{ required: true, message: '请输入班级', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.clazz="student.clazz"></el-input>
          </el-form-item>
          <el-form-item label="专业" prop="major" :rules="[{ required: true, message: '请输入专业', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.major="student.major"></el-input>
          </el-form-item>
          <el-form-item label="所在团队" prop="team">
            <el-input style="width:16em" v-model.team="student.team"></el-input>
          </el-form-item>
          <el-form-item label="责任导师" prop="supervisor">
            <el-input style="width:16em" v-model.supervisor="student.supervisor"></el-input>
          </el-form-item>


        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="cancelUpdate()">Cancel</el-button>
            <el-button type="primary" @click="validateAndUpdate()">Confirm</el-button>
          </span>
        </template>
      </el-dialog>
    </div>

    <div class="stu_area_6">
      <el-dialog :visible.sync="addStudentDialogVisible" title="添加学生" width="30%" align-center>
        <el-form ref="student" :model="student">
          <el-form-item label="姓名" prop="name" :rules="[{ required: true, message: '请输入姓名', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.name="student.name"></el-input>
          </el-form-item>
          <el-form-item label="学号" prop="number" :rules="[{ required: true, message: '请输入学号', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.number="student.number"></el-input>
          </el-form-item>
          <el-form-item label="班级" prop="clazz" :rules="[{ required: true, message: '请输入班级', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.clazz="student.clazz"></el-input>
          </el-form-item>
          <el-form-item label="专业" prop="major" :rules="[{ required: true, message: '请输入专业', trigger: 'blur' }]">
            <el-input style="width:16em" v-model.major="student.major"></el-input>
          </el-form-item>
          <el-form-item label="所在团队" prop="team">
            <el-input style="width:16em" v-model.team="student.team"></el-input>
          </el-form-item>
          <el-form-item label="责任导师" prop="supervisor">
            <el-input style="width:16em" v-model.supervisor="student.supervisor"></el-input>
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
import { MessageBox } from 'element-ui';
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
      addStudentDialogVisible: false,
      updateStudentDialogVisible: false,
      input: '',
      currentCourseId: '',
      currentStudentId: '',
      certainKey: false,
      studentList: [],
      student: {
        id: '',
        number: '',
        name: '',
        clazz: '',
        major: '',
        team: '',
        supervisor: ''
      },
      course: {
        id: '',
        classification: '',
        code: '',
        courseName: '',
        crs: '',
        hrs: '',
        lec: '',
        lab: '',
        lab_res: '',
        dis: '',
        exp: '',
        prerequisite_courses: '',
        crs1: '',
        crs2: '',
        crs3: '',
        crs4: '',
        crs5: '',
        crs6: '',
        crs7: '',
        crs8: '',
        school: '',
        type: '',
        campus: ''
      }
    }
  },
  methods: {
    //添加学生
    addStudent() {
      this.addStudentDialogVisible = true;
      Object.keys(this.student).forEach(key => {
        this.student[key] = '';
      });
    },
    confirmAdd() {
      this.$http.post('/api/student/add', this.student).then(response => {
        if (response.data.code === 201) {
          MessageBox.alert('该学生已存在', '提示', {
            confirmButtonText: '确定'
          });
        }
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });
      this.addStudentDialogVisible = false;
    },
    cancelAdd() {
      this.addStudentDialogVisible = false;
    },
    validateAndAdd() {
    this.$refs.student.validate(valid => {
      if (valid) {
        // 执行添加学生逻辑
        this.confirmAdd();
      } else {
        // 提示字段不能为空
        this.$message.error('请填写所有必填字段');
      }
    });
  },

    //修改学生
    updateStudent(row) { //点击修改按钮
      // this.course.classification=row.classification;
      // 记录当前编辑的课程唯一标识符
      this.currentStudentId = row.id;
      this.student = Object.assign({}, row);
      this.updateStudentDialogVisible = true;
    },
    validateAndUpdate() {
    this.$refs.student.validate(valid => {
      if (valid) {
        // 执行添加学生逻辑
        this.confirmUpdate();
      } else {
        // 提示字段不能为空
        this.$message.error('请填写所有必填字段');
      }
    });
  },
    confirmUpdate() {
      console.log(this.student);
      this.$http.put('/api/student/update', this.student)
        .then(response => {
          console.log(response.data)
          const studentIndex = this.studentList.findIndex(
            student => student.id === this.currentStudentId
          )
          if (studentIndex >= 0) {
            // 利用Vue.set方法，更新课程列表中特定索引处的元素
            Vue.set(this.studentList, studentIndex, response.data.data)
          }


        }).catch(error => {
          console.log(error);
        });
      //发送完put请求，数据库成功后，页面上也该更新
      this.updateStudentDialogVisible = false
    },
    cancelUpdate() {
      this.updateStudentDialogVisible = false
    },
    showConfirmDialog(row) {
      this.$confirm('确认删除该记录吗？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      })
        .then(() => {
          // 用户点击了确定按钮，发送删除请求
          this.deleteStudent(row);
          //清空表格中的这条数据
          // 从studentList中移除对应的数据项
      const index = this.studentList.indexOf(row);
      if (index > -1) {
        this.studentList.splice(index, 1);
      }

      // 清除表格选中状态
      this.$refs.studentTable.clearSelection();
      this.$refs.studentTable.setCurrentRow(null);
      this.$refs.studentTable.$forceUpdate();
        })
        .catch(() => {
          // 用户点击了取消按钮，不执行任何操作
        });
    },
    deleteStudent(row) {
      console.log("删除学生");
      this.$http.delete('/api/student/delete', {
        params: {
          number: row.number
        }
      }).then(response => {
        console.log(response.data)
      }).catch(error => {
        console.log(error);
      });

    },


    //根据姓名查询学生
    searchStudent() {
      this.$http.get('/api/student/list', {
        params: {
          name: this.input,
        }
      }).then(response => {
        console.log(response.data)
        this.studentList = response.data.data;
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
.stu_area_1 {
  display: flex;
  /*justify-content: space-between;*/
  align-items: center;
  padding-bottom: 10px;
}

.stu_input {
  display: flex;
  align-items: center;
  padding-left: 300px;
  padding-right: 10px;
}

.stu_input_search_button {
  display: flex;
  align-items: center;
  /*  为什么对于搜索按钮来说padding是边缘延申多远，而不是远离多远？*/
}



.checkbox1 {
  padding-left: 20px;
}

.area_3 {
  display: flex;
  align-items: center;
  padding-top: 20px;
  padding-left: 200px;
}

.checkbox2 {
  padding-left: 20px;
}

.stu_area_4 {
  padding-top: 20px;
}

.dialog-footer button:first-child {
  margin-right: 10px;
}
</style>