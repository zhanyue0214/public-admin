package com.ruoyi.app.common.util;

import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import org.apache.commons.io.FileUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 * @author i
 */
public class AppFileUtil {

    /**
     * 上传文件
     *
     * @param file       图片file
     * @param url        指定文件夹后新增的目录 （如项目文件保存地址为：D://test,这里的url为test2,则文件最终保存地址为：D://test/test2/...）
     * @param urlAddDate 文件路径是否新增日期
     * @return 文件保存路径
     */
    public static String uploadFile(MultipartFile file, String url, Boolean urlAddDate) {
        try {
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath();
            if (!StringUtils.isNull(url)) {
                filePath = filePath + "/" + url;
            }
            // 上传并返回新文件名称
            return FileUploadUtils.upload(filePath, file, urlAddDate);
        } catch (Exception e) {
            throw new RuntimeException("保存图片失败:" + e.getMessage());
        }
    }

    /**
     * 上传文件
     *
     * @param file 图片file
     * @param url  指定文件夹后新增的目录 （如项目文件保存地址为：D://test,这里的url为test2,则文件最终保存地址为：D://test/test2/...）
     * @return 文件保存路径
     */
    public static String uploadFile(MultipartFile file, String url) {
        return uploadFile(file, url, false);
    }


    /**
     * 根据src删除文件，如果当前文件夹为空，则将该文件删除，并递归往父级文件判断与删除
     */
    public static void delFileAndParentNullFileBySrc(String url) {
        if (StringUtils.isNull(url)) {
            return;
        }
        url = url.replace("/profile/upload", "/upload");
        String profile = RuoYiConfig.getProfile();
        url = profile + url;
        delFileAndParentNullFileByFile(new File(url));
    }

    public static void delFileAndParentNullFileByFile(File file) {
        // 删除文件，删除文件夹如果非空则删除失败
        if (file.delete()) {
            // 文件为空
            delFileAndParentNullFileByFile(file.getParentFile());
        }
    }


    /**
     * 文件复制
     *
     * @param oldFile 原文件地址（不包含固定前缀）,旧文件需要声明到文件地址：D://.../1.png
     * @param newFile 新文件地址（不包含固定前缀）,目录地址需要声明新的文件名称，不要包含类型：E://.../123(自动会获取旧文件的类型拼接到新文件后面：E://.../123.png)
     */
    public static String copyFile(String oldFile, String newFile) {
        if (StringUtils.isNull(oldFile) || StringUtils.isNull(newFile)) {
            throw new RuntimeException("复制文件失败：文件地址不能为空");
        }
        String profile = RuoYiConfig.getProfile();
        oldFile = oldFile.replace("/profile/upload", "/upload");
        newFile = "/upload/" + newFile;
        oldFile = profile + oldFile;
        File oFile = new File(oldFile);
        // 获取文件后缀
        String fileType = "";
        String name = oFile.getName();
        String[] split = name.split("\\.");
        if (split.length > 1) {
            fileType = split[split.length - 1];
            newFile += "." + fileType;
        }
        File nFile = new File(profile + newFile);
        try {
            FileUtils.copyFile(oFile, nFile);
        } catch (Exception e) {
            throw new RuntimeException("复制文件失败:" + e.getMessage());
        }
        newFile = "/profile" + newFile;
        return newFile;
    }

    public static void delFile(File file) {
        if (!file.exists()) {
            // 文件不存在
            return;
        }
        if (file.isDirectory()) {
            // 文件夹,删除所有子文件
            File[] files = file.listFiles();
            if (files != null && files.length > 0) {
                for (File f : files) {
                    delFile(f);
                }
            }
        }
        // 删除当前文件
        file.delete();
    }

    /**
     * 删除文件夹（与子集文件）（慎用）
     *
     * @param url 删除的文件路径
     */
    public static void delFileAndChildrenFile(String url) {
        if (StringUtils.isEmpty(url) || !url.contains(AppConst.FILE_SAVE_APP)) {
            throw new RuntimeException("删除文件失败:参数异常");
        }
        if (url.indexOf(AppConst.FILE_SAVE_SPLIT) != 0) {
            url = AppConst.FILE_SAVE_SPLIT + url;
        }
        if (url.indexOf("/upload") != 0) {
            if (url.indexOf("/profile/upload") == 0) {
                url = url.replaceFirst("/profile/upload", "/upload");
            } else {
                url = "/upload" + url;
            }
        }
        String[] split = url.split(AppConst.FILE_SAVE_SPLIT);
        if (split.length < 4) {
            throw new RuntimeException("删除文件失败:层级小于3");
        }
        String profile = RuoYiConfig.getProfile();
        url = profile + url;
        delFile(new File(url));
    }


}
