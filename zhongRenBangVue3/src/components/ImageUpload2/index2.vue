<!-- 自定义图片选择，选中后不自动上传 -->
<template>
  <div class="component-upload-image">
    <el-upload :disabled="disabled" class="avatar-uploader" list-type="picture-card" :auto-upload="false" action="#"
      :show-file-list="false" :on-change="handleUploadSuccess">
      <img class="uploadImg2_img" v-if="formMes.img" :src="formMes.img" />
      <i v-else class="el-icon-plus avatar-uploader-icon"></i>
    </el-upload>

    <!-- 上传提示 -->
    <div class="el-upload__tip" slot="tip" v-if="showTip">
      请上传
      <template v-if="fileSize"> 大小不超过 <b style="color: #f56c6c">{{ fileSize }}MB</b> </template>
      <template v-if="fileType2"> 格式为 <b style="color: #f56c6c">{{ fileType2.join("/") }}</b> </template>
      的文件
    </div>

    <el-dialog :visible.sync="dialogVisible" title="预览" width="800" append-to-body>
      <img :src="dialogImageUrl" style="display: block; max-width: 100%; margin: 0 auto" />
    </el-dialog>
  </div>
</template>

<script>
  import {
    getToken
  } from "@/utils/auth";
  import {
    isExternal
  } from "@/utils/validate";

  export default {
    props: {
      value: String | File,
      // 图片数量限制
      limit: {
        type: Number,
        default: 5,
      },
      // 弹窗开关
      open: Boolean,
      // 大小限制(MB)
      fileSize: {
        type: Number,
        default: 5,
      },
      // 文件类型, 例如['png', 'jpg', 'jpeg']
      fileType: {
        type: Array,
        default: () => [],
      },
      // 是否显示提示
      isShowTip: {
        type: Boolean,
        default: true
      },
      fileName: {
        type: String
      },
      disabled: {
        type: Boolean,
        default: () => false,
      }
    },
    data() {
      return {
        number: 0,
        uploadList: [],
        dialogImageUrl: "",
        dialogVisible: false,
        hideUpload: false,
        baseUrl: process.env.VUE_APP_BASE_API,
        uploadImgUrl: process.env.VUE_APP_BASE_API + "/common/upload", // 上传的图片服务器地址
        headers: {
          Authorization: "Bearer " + getToken(),
        },
        fileList: [],
        formMes: {
          img: null,
          imgFile: null
        }
      };
    },
    watch: {
      open(e) {
        if (e) {
          this.$set(this.formMes, "img", null);
          this.init();
        }
      },
      value: {
        handler() {
          this.init();
        },
        deep: true,
        immediate: true
      }
    },
    computed: {
      // 是否显示提示
      showTip() {
        return this.isShowTip && (this.fileType2 || this.fileSize);
      },
      fileType2() {
        let fileType = this.$props.fileType
        if (this.$publicJs.isNull(fileType) || fileType.length == 0) {
          return ["png", "jpg", "jpeg"];
        } else {
          return fileType
        }
      },
    },
    methods: {
      init() {
        let val = this.$props.value;
        if (typeof val == 'object') {
          // 选中的图片修改
          return;
        }
        if (val == null) {
          // 新增
          this.$set(this.formMes, "img", null);
          return;
        }
        // 编辑
        let src = this.getSrc(val);
        this.$set(this.formMes, "img", src);
      },
      getSrc(src) {
        if (src == null || src == undefined) {
          return;
        }
        if (isExternal(src)) {
          return src;
        }
        return process.env.VUE_APP_BASE_API + src;
      },
      // 上传前loading加载
      handleBeforeUpload(file) {
        let isImg = false;
        if (this.fileType2.length) {
          let fileExtension = "";
          if (file.name.lastIndexOf(".") > -1) {
            fileExtension = file.name.slice(file.name.lastIndexOf(".") + 1);
          }
          isImg = this.fileType2.some(type => {
            if (file.type.indexOf(type) > -1) return true;
            if (fileExtension && fileExtension.indexOf(type) > -1) return true;
            return false;
          });
        } else {
          isImg = file.type.indexOf("image") > -1;
        }

        if (!isImg) {
          this.$modal.msgError(`文件格式不正确, 请上传${this.fileType2.join("/")}图片格式文件!`);
          return false;
        }
        if (this.fileSize) {
          const isLt = file.size / 1024 / 1024 < this.fileSize;
          if (!isLt) {
            this.$modal.msgError(`上传头像图片大小不能超过 ${this.fileSize} MB!`);
            return false;
          }
        }
        this.$modal.loading("正在上传图片，请稍候...");
        this.number++;
      },
      // 文件个数超出
      handleExceed() {
        this.$modal.msgError(`上传文件数量不能超过 ${this.limit} 个!`);
      },
      // 上传成功回调
      handleUploadSuccess(e) {
        if (this.$props.fileType.length == 0 && !this.$publicJs.checkFileIsImg(e, this)) {
          // 不是图片
          return;
        } else {
          let name = e.raw.name;
          if (name.indexOf(".") == -1) {
            this.$modal.msgError(`图片类型有误!`);
            return;
          }
          let names = name.split(".")
          let type = names[names.length - 1]
          if (this.fileType2.indexOf(type) == -1) {
            this.$modal.msgError(`图片类型有误!`);
          }
        }
        this.$set(this.formMes, "img", e.url);
        this.$set(this.formMes, "imgFile", e.raw);
        this.$emit("updateImg", {
          type: this.$props.fileName,
          file: e
        });
      },
      // 删除图片
      handleDelete(file) {
        const findex = this.fileList.map(f => f.name).indexOf(file.name);
        if (findex > -1) {
          this.fileList.splice(findex, 1);
          this.$emit("input", this.listToString(this.fileList));
        }
      },
      // 上传失败
      handleUploadError() {
        this.$modal.msgError("上传图片失败，请重试");
        this.$modal.closeLoading();
      },
      // 上传结束处理
      uploadedSuccessfully() {
        if (this.number > 0 && this.uploadList.length === this.number) {
          this.fileList = this.fileList.concat(this.uploadList);
          this.uploadList = [];
          this.number = 0;
          this.$emit("input", this.listToString(this.fileList));
          this.$modal.closeLoading();
        }
      },
      // 预览
      handlePictureCardPreview(file) {
        this.dialogImageUrl = file.url;
        this.dialogVisible = true;
      },
      // 对象转成指定字符串分隔
      listToString(list, separator) {
        let strs = "";
        separator = separator || ",";
        for (let i in list) {
          if (list[i].url) {
            strs += list[i].url.replace(this.baseUrl, "") + separator;
          }
        }
        return strs != '' ? strs.substr(0, strs.length - 1) : '';
      }
    }
  };
</script>
<style scoped lang="scss">
  // .el-upload--picture-card 控制加号部分
  ::v-deep.hide .el-upload--picture-card {
    display: none;
  }

  // 去掉动画效果
  ::v-deep .el-list-enter-active,
  ::v-deep .el-list-leave-active {
    transition: all 0s;
  }

  ::v-deep .el-list-enter,
  .el-list-leave-active {
    opacity: 0;
    transform: translateY(0);
  }

  .uploadImg2_img {
    height: 100%;
    width: 100%;
  }
</style>
