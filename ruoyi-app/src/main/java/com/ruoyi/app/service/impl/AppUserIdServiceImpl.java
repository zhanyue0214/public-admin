package com.ruoyi.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.domain.AppUserId;
import com.ruoyi.app.mapper.AppUserIdMapper;
import com.ruoyi.app.service.IAppUserIdService;
import com.ruoyi.common.app.AppConst;
import org.springframework.stereotype.Service;

import java.util.Random;

/**
 * 用户id生成Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-19
 */
@Service
public class AppUserIdServiceImpl extends ServiceImpl<AppUserIdMapper, AppUserId> implements IAppUserIdService {


    @Override
    public String createUserId() {
        // 最小长度
        int minLength = 10;
        Random random = new Random();
        // 随机生成字符串长度 (3, 4, 5)
        int strLength = random.nextInt(3) + 3; // (0,1,2) + 3 -> (3,4,5)
        String strMes = this.generateRandomLetterString(random, strLength);
        // 数字长度
        String numberMes = String.valueOf(this.getNumByStr(random, strMes, minLength - strLength));
        int indexStr = 0;
        int indexNum = 0;
        int numLength = numberMes.length();
        StringBuilder result = new StringBuilder();
        int allLength = strLength + numLength;
        for (int i = 0; i < allLength; i++) {
            // 1字符串；0数字
            boolean canAddStr = strLength > indexStr;
            boolean canAddNum = numLength > indexNum;
            if (canAddStr && canAddNum) {
                // 可以加数字或字符串
                if (random.nextInt(2) == 1) {
                    // 字符串
                    result.append(strMes.charAt(indexStr));
                    indexStr++;
                } else {
                    // 数字
                    result.append(numberMes.charAt(indexNum));
                    indexNum++;
                }
            } else if (canAddStr) {
                // 只能加字符串
                result.append(strMes.charAt(indexStr));
                indexStr++;
            } else {
                // 只能加数字
                result.append(numberMes.charAt(indexNum));
                indexNum++;
            }
        }
        return result.toString();
    }

    /**
     * 随机生成3-5位字母
     */
    private String generateRandomLetterString(Random random, int strLength) {
        // 定义字母池
        String letters = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strLength; i++) {
            // 从字母池中随机选择一个字符
            int index = random.nextInt(letters.length());
            sb.append(letters.charAt(index));
        }
        return sb.toString();
    }


    /**
     * 获取指定字母新的id对应的数字
     *
     * @param str       字母
     * @param numLength 最小数字长度
     * @return 新的id对应的数字
     */
    private Long getNumByStr(Random random, String str, int numLength) {
        if (StringUtils.isEmpty(str)) {
            throw new RuntimeException("生成id失败,生成字母失败");
        }
        LambdaQueryWrapper<AppUserId> lamQ = new LambdaQueryWrapper<>();
        lamQ.eq(AppUserId::getTextMes, str);
        lamQ.eq(AppUserId::getDelFlag, AppConst.IS_DEL_FALSE);
        AppUserId appUserId = this.getOne(lamQ);
        boolean b;
        int addNum = random.nextInt(99) + 1;
        if (ObjectUtils.isEmpty(appUserId)) {
            appUserId = new AppUserId();
            appUserId.setTextMes(str);
            long nowNum = this.generateRandomNumber(random, numLength);
            appUserId.setNumberMes(nowNum + addNum);
            b = this.save(appUserId);
        } else {
            appUserId.setNumberMes(appUserId.getNumberMes() + addNum);
            b = this.updateById(appUserId);
        }
        if (!b) {
            throw new RuntimeException("生成id失败");
        }
        return appUserId.getNumberMes();

    }

    /**
     * 生成指定长度的随机数字
     */
    private Long generateRandomNumber(Random random, int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("长度必须大于0");
        }
        StringBuilder sb = new StringBuilder();
        // 前面3位固定为100
        if (length > 3) {
            for (int i = sb.length(); i < 3; i++) {
                if (i == 0) {
                    sb.append(1);
                } else {
                    sb.append(0);
                }
            }
        }
        // 生成剩余位数
        for (int i = sb.length(); i < length; i++) {
            sb.append(random.nextInt(10));
        }
        return Long.parseLong(sb.toString());
    }

}
