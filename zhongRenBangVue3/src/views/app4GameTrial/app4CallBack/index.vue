<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" >
      <el-form-item label="开发者ID" prop="appid">
        <el-input
          v-model="queryParams.appid"
          placeholder="请输入开发者ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="订单编号" prop="ordernum">
        <el-input
          v-model="queryParams.ordernum"
          placeholder="请输入订单编号"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户id" prop="appsign">
        <el-input
          v-model="queryParams.appsign"
          placeholder="请输入用户id"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="用户获得奖励时间" prop="itime">
        <el-date-picker clearable
          v-model="queryParams.itime"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择用户获得奖励时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['app4GameTrial:app4CallBack:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['app4GameTrial:app4CallBack:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['app4GameTrial:app4CallBack:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['app4GameTrial:app4CallBack:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="app4CallBackList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="开发者ID" align="center" prop="appid" />
      <el-table-column label="订单编号" align="center" prop="ordernum" />
      <el-table-column label="任务奖励类型" align="center" prop="adtype" />
      <el-table-column label="广告图片" align="center" prop="adicon" />
      <el-table-column label="用户id" align="center" prop="appsign" />
      <el-table-column label="平台总佣金" align="center" prop="price" />
      <el-table-column label="用户建议佣金" align="center" prop="money" />
      <el-table-column label="用户实际佣金" align="center" prop="commission" />
      <el-table-column label="用户获得奖励时间" align="center" prop="itime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.itime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" />
      <el-table-column label="回调内容" align="center" prop="mes" />
      <el-table-column label="失败原因" align="center" prop="errMes" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['app4GameTrial:app4CallBack:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['app4GameTrial:app4CallBack:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改闲玩回调对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="app4CallBackRef" :model="form" :rules="rules" label-width="auto">
        <el-form-item label="开发者ID" prop="appid">
          <el-input v-model="form.appid" placeholder="请输入开发者ID" />
        </el-form-item>
        <el-form-item label="订单编号" prop="ordernum">
          <el-input v-model="form.ordernum" placeholder="请输入订单编号" />
        </el-form-item>
        <el-form-item label="广告图片" prop="adicon">
          <el-input v-model="form.adicon" placeholder="请输入广告图片" />
        </el-form-item>
        <el-form-item label="用户id" prop="appsign">
          <el-input v-model="form.appsign" placeholder="请输入用户id" />
        </el-form-item>
        <el-form-item label="平台总佣金" prop="price">
          <el-input v-model="form.price" placeholder="请输入平台总佣金" />
        </el-form-item>
        <el-form-item label="用户建议佣金" prop="money">
          <el-input v-model="form.money" placeholder="请输入用户建议佣金" />
        </el-form-item>
        <el-form-item label="用户实际佣金" prop="commission">
          <el-input v-model="form.commission" placeholder="请输入用户实际佣金" />
        </el-form-item>
        <el-form-item label="用户获得奖励时间" prop="itime">
          <el-date-picker clearable
            v-model="form.itime"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择用户获得奖励时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="回调内容" prop="mes">
          <el-input v-model="form.mes" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="失败原因" prop="errMes">
          <el-input v-model="form.errMes" placeholder="请输入失败原因" />
        </el-form-item>
        <el-form-item label="删除" prop="delFlag">
          <el-input v-model="form.delFlag" placeholder="请输入删除" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="App4CallBack">
import { listApp4CallBack, getApp4CallBack, delApp4CallBack, addApp4CallBack, updateApp4CallBack } from "@/api/app4GameTrial/app4CallBack";

const { proxy } = getCurrentInstance();

const app4CallBackList = ref([]);
const open = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const title = ref("");

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    appid: null,
    ordernum: null,
    adtype: null,
    appsign: null,
    itime: null,
    status: null,
  },
  rules: {
    ordernum: [
      { required: true, message: "订单编号不能为空", trigger: "blur" }
    ],
    status: [
      { required: true, message: "状态不能为空", trigger: "change" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询闲玩回调列表 */
function getList() {
  loading.value = true;
  listApp4CallBack(queryParams.value).then(response => {
    app4CallBackList.value = response.rows;
    total.value = response.total;
    loading.value = false;
  });
}

// 取消按钮
function cancel() {
  open.value = false;
  reset();
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    appid: null,
    ordernum: null,
    adtype: null,
    adicon: null,
    appsign: null,
    price: null,
    money: null,
    commission: null,
    itime: null,
    status: null,
    mes: null,
    errMes: null,
    version: null,
    delFlag: null,
    createBy: null,
    createTime: null,
    updateBy: null,
    updateTime: null
  };
  proxy.resetForm("app4CallBackRef");
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef");
  handleQuery();
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
function handleAdd() {
  reset();
  open.value = true;
  title.value = "添加闲玩回调";
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset();
  const _id = row.id || ids.value
  getApp4CallBack(_id).then(response => {
    form.value = response.data;
    open.value = true;
    title.value = "修改闲玩回调";
  });
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["app4CallBackRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateApp4CallBack(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          getList();
        });
      } else {
        addApp4CallBack(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          getList();
        });
      }
    }
  });
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value;
  proxy.$modal.confirm('是否确认删除闲玩回调编号为"' + _ids + '"的数据项？').then(function() {
    return delApp4CallBack(_ids);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {});
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('app4GameTrial/app4CallBack/export', {
    ...queryParams.value
  }, `app4CallBack_${new Date().getTime()}.xlsx`)
}

getList();
</script>
