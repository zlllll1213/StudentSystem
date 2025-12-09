<template>
  <div class="container">

    <el-card v-if="userRole === 0">
      <div class="header">
        <h2>学生档案管理</h2>
        <div>
          <el-button type="primary" @click="openDialog()">新增档案</el-button>
          <el-button type="info" @click="logout">退出登录</el-button>
        </div>
      </div>

      <el-table :data="tableData" border stripe style="width: 100%; margin-top: 20px">
        <el-table-column prop="studentNumber" label="学号" width="120" />
        <el-table-column prop="name" label="姓名" width="100" />
        <el-table-column prop="gender" label="性别" width="60" />
        <el-table-column prop="college" label="学院" width="150" />
        <el-table-column prop="major" label="专业" width="150" />
        <el-table-column prop="phone" label="电话" width="120" />
        <el-table-column prop="className" label="班级" width="150" />
        <el-table-column prop="createTime" label="入学时间" />
        <el-table-column label="操作" fixed="right" width="150">
          <template #default="scope">
            <el-button type="primary" link @click="openDialog(scope.row)">编辑</el-button>
            <el-button type="danger" link @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <div v-else class="student-profile-box">
      <el-card class="profile-card">
        <template #header>
          <div class="card-header">
            <span>我的个人档案</span>
            <el-button type="primary" link @click="openStudentEdit">编辑资料</el-button>
            <el-button type="danger" text @click="logout">退出登录</el-button>
          </div>
        </template>

        <div class="profile-content">
          <div class="avatar-section">
            <el-avatar :size="100" src="https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png" />
            <h3 style="margin-top: 15px">{{ myInfo.name || '未录入' }}</h3>
            <p style="color: #666; font-size: 14px;">{{ myInfo.college }} - {{ myInfo.major }}</p>
          </div>

          <el-descriptions :column="1" border size="large" style="margin-top: 20px;">
            <el-descriptions-item label="学号">{{ myInfo.studentNumber }}</el-descriptions-item>
            <el-descriptions-item label="班级">{{ myInfo.className || '未录入' }}</el-descriptions-item>
            <el-descriptions-item label="性别">
              <el-tag :type="myInfo.gender === '男' ? '' : 'danger'">{{ myInfo.gender }}</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="年龄">{{ myInfo.age }} 岁</el-descriptions-item>
            <el-descriptions-item label="联系电话">{{ myInfo.phone || '暂无' }}</el-descriptions-item>
            <el-descriptions-item label="电子邮件">{{myInfo.email || '暂无'}}</el-descriptions-item>
            <el-descriptions-item label="家庭住址">{{ myInfo.address || '暂无' }}</el-descriptions-item>
            <el-descriptions-item label="入学时间">{{ myInfo.createTime }}</el-descriptions-item>

          </el-descriptions>
        </div>
      </el-card>
    </div>

    <el-dialog v-model="studentEditVisible" title="修改个人信息" width="500px">
      <el-form :model="studentForm" label-width="80px">
        <el-form-item label="头像">
          <el-upload
              class="avatar-uploader"
              action="http://localhost:8080/file/upload"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
          >
            <img v-if="studentForm.avatar" :src="studentForm.avatar" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>

        <el-form-item label="电话">
          <el-input v-model="studentForm.phone" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="studentForm.email" />
        </el-form-item>
        <el-form-item label="住址">
          <el-input v-model="studentForm.address" type="textarea" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="studentEditVisible = false">取消</el-button>
        <el-button type="primary" @click="saveStudentInfo">保存</el-button>
      </template>
    </el-dialog>

    <el-dialog v-model="dialogVisible" :title="form.id ? '编辑学生信息' : '新增学生档案'" width="600px" @close="resetForm">
      <el-form :model="form" label-width="80px" style="padding: 0 20px;">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="学号"><el-input v-model="form.studentNumber" placeholder="请输入学号" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名"><el-input v-model="form.name" placeholder="请输入姓名" /></el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别">
              <el-select v-model="form.gender" placeholder="请选择">
                <el-option
                    v-for="item in genderOptions"
                    :key="item.id"
                    :label="item.label"
                    :value="item.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年龄"><el-input-number v-model="form.age" :min="1" style="width: 100%" /></el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="所属班级">
          <el-cascader
              v-model="selectedDept"
              :options="deptOptions"
              placeholder="请选择 学院 / 专业 / 班级"
              @change="handleDeptChange"
              style="width: 100%"
          />
        </el-form-item>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别">
              <el-radio-group v-model="form.gender">
                <el-radio label="男">男</el-radio>
                <el-radio label="女">女</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年龄"><el-input-number v-model="form.age" :min="1" style="width: 100%" /></el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="电话"><el-input v-model="form.phone" placeholder="请输入联系电话" /></el-form-item>
        <el-form-item label="住址"><el-input v-model="form.address" type="textarea" placeholder="请输入家庭住址" /></el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveData">保存信息</el-button>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import { ref, onMounted, reactive } from 'vue'
import request from '@/utils/request'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import {Plus} from "@element-plus/icons-vue";

const router = useRouter()
const tableData = ref([])
const myInfo = ref({})
const dialogVisible = ref(false)
const userRole = ref(1)
const currentUser = ref({})
const genderOptions = ref([]);//性别选项
const deptOptions = ref([]);//学院-专业-班级选项
//级联选择器绑定的数组【学院-专业-班级】
const selectedDept = ref([]);//学院-专业-班级选项
const loadMeta = async () => {
  let  res = await request.get('/meta/dict/gender')
  if(res.code === 200)
    genderOptions.value = res.data.genderOptions
   res = await request.get('/meta/tree')
  if(res.code === 200) {
    deptOptions.value = cleanTree(res.data)
  }
}

const cleanTree = (data) => {
  return data.map(item => {
    return {
      value: item.name,
      label: item.name,
      children: item.children ? cleanTree(item.children) : undefined
    }
  })
}

// 表单数据扩充
const form = reactive({
  id: null,
  studentNumber: '',
  name: '',
  gender: '男',
  age: 18,
  college: '', // 新增
  major: '',   // 新增
  phone: '',   // 新增
  address: '' , // 新增
  className: '' // 新增
})

const loadList = async () => {
  const res = await request.get('/student/list')
  tableData.value = res.data
}

const loadMyInfo = async () => {
  const res = await request.get(`/student/info/${currentUser.value.username}`)
  if(res.code === 200) myInfo.value = res.data
}

onMounted(() => {
  loadMeta()
  const userStr = localStorage.getItem('user')
  if (userStr) {
    const user = JSON.parse(userStr)
    currentUser.value = user
    userRole.value = user.role

    if (userRole.value === 0) loadList()
    else loadMyInfo()
  } else {
    router.push('/login')
  }
})

const logout = () => {
  localStorage.removeItem('user')
  router.push('/login')
}

const openDialog = (row) => {
  if (row) {
    Object.assign(form, row)
    // 回显级联选择器: 把 [学院, 专业, 班级] 拼成数组
    selectedDept.value = [row.college, row.major, row.className]
  } else {
    resetForm()
    selectedDept.value = []
  }
  dialogVisible.value = true
}
// 级联选择器变化时，把值拆分填入 form
const handleDeptChange = (value) => {
  if (value && value.length === 3) {
    form.college = value[0]
    form.major = value[1]
    form.className = value[2]
  }
}


const resetForm = () => {
  form.id = null
  form.studentNumber = ''
  form.name = ''
  form.gender = '男'
  form.age = 18
  form.college = ''
  form.major = ''
  form.phone = ''
  form.address = ''
}

const saveData = async () => {
  if(form.id) await request.put('/student/update', form);
  else await request.post('/student/add', form);
  dialogVisible.value = false;
  loadList();
  ElMessage.success('保存成功')
}

const handleDelete = (id) => {
  ElMessageBox.confirm('确定删除?', '提示', { type: 'warning' }).then(async () => {
    await request.delete(`/student/delete/${id}`)
    loadList()
    ElMessage.success('已删除')
  })
}

const studentEditVisible = ref(false)
const studentForm = reactive({
  id: null,
  phone: '',
  address: '',
  email: '',
  avatar: '',
})

const openStudentEdit = () =>{
  //复制当前个人信息到表单
  Object.assign(studentForm, myInfo.value)
  studentEditVisible.value = true
}

const handleAvatarSuccess = (res) => {
  if(res.code === 200) {
    studentForm.avatar = res.data
    ElMessage.sucess('头像上传成功')
  }else{
    ElMessage.error('上传失败')
  }
}

//保存个人信息
const saveStudentInfo = async () => {
  const res = await request.post('/student/update', studentForm);
  if(res.code === 200){
    ElMessage.success('修改成功')
    studentEditVisible.value = false
    loadMyInfo()
  } else {
    ElMessage.error(res.msg || '修改失败')
  }
}
</script>

<style scoped>
.container { padding: 20px; max-width: 1200px; margin: 0 auto; }
.header { display: flex; justify-content: space-between; align-items: center; }

/* 学生卡片美化 */
.student-profile-box {
  display: flex;
  justify-content: center;
  margin-top: 40px;
}
.profile-card {
  width: 600px;
  border-radius: 12px;
}
.avatar-section {
  text-align: center;
  padding-bottom: 20px;
  border-bottom: 1px solid #eee;
}
.card-header {
  display: flex; justify-content: space-between; align-items: center; font-weight: bold;
}

.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 100px;
  height: 100px;
  text-align: center;
  line-height: 100px;
}

.avatar {
  width: 100px;
  height: 100px;
  display: block;
}
</style>