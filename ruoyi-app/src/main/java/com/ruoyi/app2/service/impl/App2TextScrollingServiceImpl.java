package com.ruoyi.app2.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.app.common.util.AppFileUtil;
import com.ruoyi.app.vio.UpdateStatusVio;
import com.ruoyi.app2.domain.App2TextScrolling;
import com.ruoyi.app2.mapper.App2TextScrollingMapper;
import com.ruoyi.app2.po.textScrolling.App2TextScrollingListPo;
import com.ruoyi.app2.service.IApp2ConfigService;
import com.ruoyi.app2.service.IApp2TextScrollingService;
import com.ruoyi.app2.vio.textScrolling.App2TextScrollingAddVio;
import com.ruoyi.app2.vio.textScrolling.App2TextScrollingEditVio;
import com.ruoyi.common.app.AppConst;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 文字滚动Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-22
 */
@Service
public class App2TextScrollingServiceImpl extends ServiceImpl<App2TextScrollingMapper, App2TextScrolling> implements IApp2TextScrollingService {

    @Autowired
    private RedisCache redisCache;
    @Autowired
    private IApp2ConfigService app2ConfigService;


    @Override
    public App2TextScrolling getMesByIdAndSetUrl(Long id) {
        App2TextScrolling mesById = this.getMesById(id);
        if (!StringUtils.isEmpty(mesById.getImg())) {
            mesById.setImg(this.app2ConfigService.getBackUrlByRedis() + mesById.getImg());
        }
        return mesById;
    }

    /**
     * 查询文字滚动列表
     *
     * @param app2TextScrolling 文字滚动
     * @return 文字滚动
     */
    @Override
    public List<App2TextScrolling> selectApp2TextScrollingList(App2TextScrolling app2TextScrolling) {
        return this.getBaseMapper().selectApp2TextScrollingList(app2TextScrolling);
    }

    /**
     * 新增文字滚动
     *
     * @param vio 文字滚动
     * @return 结果
     */
    @Override
    public boolean insertApp2TextScrolling(App2TextScrollingAddVio vio) {
        // 保存图片
        String fileName = AppFileUtil.uploadFile(vio.getImgFile(), AppConst.FILE_SAVE_APP2_TEXT_SCROLLING);
        // 保存数据
        App2TextScrolling newTb = new App2TextScrolling();
        BeanUtils.copyProperties(vio, newTb);
        newTb.setImg(fileName);
        newTb.setCreateTime(DateUtils.getNowDate());
        boolean save = this.save(newTb);
        this.delRedis();
        return save;
    }

    /**
     * 修改文字滚动
     *
     * @param vio 文字滚动
     * @return 结果
     */
    @Override
    public boolean updateApp2TextScrolling(App2TextScrollingEditVio vio) {
        App2TextScrolling mesById = this.getMesById(vio.getId());
        boolean imgUpdate = false;
        String oldImg = mesById.getImg();
        BeanUtils.copyProperties(vio, mesById);
        if (!ObjectUtils.isEmpty(vio.getImgFile())) {
            // 有修改图片
            imgUpdate = true;
            // 保存图片
            mesById.setImg(AppFileUtil.uploadFile(vio.getImgFile(), AppConst.FILE_SAVE_APP2_TEXT_SCROLLING));
        }
        boolean b = this.updateById(mesById);
        if (imgUpdate && !StringUtils.isNull(oldImg)) {
            // 删除旧文件
            AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
        }
        this.delRedis();
        return b;
    }

    /**
     * 根据id获取数据
     *
     * @param id 文字滚动主键
     * @return 文字滚动
     */
    @Override
    public App2TextScrolling getMesById(Long id) {
        if (ObjectUtils.isEmpty(id)) {
            throw new RuntimeException("id不能为空");
        }
        App2TextScrolling byId = this.getById(id);
        if (ObjectUtils.isEmpty(byId)) {
            throw new RuntimeException("未找到对应数据");
        }
        return byId;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteByIds(Long[] ids) {
        if (ObjectUtils.isEmpty(ids)) {
            throw new RuntimeException("id不能为空");
        }
        LambdaQueryWrapper<App2TextScrolling> lamQ = Wrappers.lambdaQuery();
        lamQ.in(App2TextScrolling::getId, Arrays.asList(ids));
        List<App2TextScrolling> list = this.list(lamQ);
        if (CollectionUtils.isEmpty(list)) {
            throw new RuntimeException("未找到对应数据");
        }
        List<String> oldImgList = new ArrayList<>();
        list.forEach(item -> {
            oldImgList.add(item.getImg());
            item.setDelFlag(AppConst.IS_DEL_TRUE);
        });
        boolean b = this.removeBatchByIds(Arrays.asList(ids));
        if (b) {
            for (String oldImg : oldImgList) {
                AppFileUtil.delFileAndParentNullFileBySrc(oldImg);
            }
            this.delRedis();
        }
        return b;
    }

    @Override
    public boolean updateStatus(UpdateStatusVio vio) {
        LambdaUpdateWrapper<App2TextScrolling> lamU = new LambdaUpdateWrapper<>();
        lamU.eq(App2TextScrolling::getId, vio.getId());
        lamU.set(App2TextScrolling::getStatus, vio.getStatus());
        lamU.setSql("version=version+1");
        boolean update = this.update(lamU);
        this.delRedis();
        return update;
    }

    @Override
    public void delRedis() {
        redisCache.deleteObject(AppConst.APP2_REDIS_LIST_TEXT_SCROLLING);
    }

    @Override
    public List<App2TextScrollingListPo> listByRedis() {
        List<App2TextScrollingListPo> pos = redisCache.getCacheObject(AppConst.APP2_REDIS_LIST_TEXT_SCROLLING);
        if (null == pos) {
            LambdaQueryWrapper<App2TextScrolling> lamQ = Wrappers.lambdaQuery();
            lamQ.orderByDesc(App2TextScrolling::getSort);
            lamQ.orderByDesc(App2TextScrolling::getCreateTime);
            lamQ.eq(App2TextScrolling::getStatus, AppConst.STATUS_TRUE);
            // 默认展示30条
            lamQ.last("limit 30");
            List<App2TextScrolling> list = this.list(lamQ);
            pos = new ArrayList<>();
            String baseUrl = this.app2ConfigService.getBackUrlByRedis();
            for (App2TextScrolling app : list) {
                App2TextScrollingListPo po = new App2TextScrollingListPo();
                BeanUtils.copyProperties(app, po);
                if (!StringUtils.isEmpty(po.getImg()) && !po.getImg().startsWith("http")) {
                    po.setImg(baseUrl + po.getImg());
                }
                pos.add(po);
            }
            // 有效期1天
            redisCache.setCacheObject(AppConst.APP2_REDIS_LIST_TEXT_SCROLLING, pos);
        }
        return pos;
    }

}
