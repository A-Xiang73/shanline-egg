package com.ruoyi.system.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import cn.hutool.core.util.IdUtil;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.stream.StreamUtils;
import com.ruoyi.system.domain.page.SummaryPageQuery;
import com.ruoyi.system.domain.query.SummaryQueryParam;
import com.ruoyi.system.domain.query.UserQueryParam;
import com.ruoyi.system.domain.vo.SlSummaryStatisticsVo;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SlSaleDailySummaryMapper;
import com.ruoyi.system.domain.SlSaleDailySummary;
import com.ruoyi.system.service.ISlSaleDailySummaryService;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2026-01-01
 */
@Service
public class SlSaleDailySummaryServiceImpl implements ISlSaleDailySummaryService {
    @Autowired
    private SlSaleDailySummaryMapper slSaleDailySummaryMapper;

    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public SlSaleDailySummary selectSlSaleDailySummaryById(Long id) {
        return slSaleDailySummaryMapper.selectSlSaleDailySummaryById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param slSaleDailySummary 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<SlSaleDailySummary> selectSlSaleDailySummaryList(SlSaleDailySummary slSaleDailySummary) {

        List<SlSaleDailySummary> slSaleDailySummaries = slSaleDailySummaryMapper.selectSlSaleDailySummaryList(slSaleDailySummary);
        return slSaleDailySummaries;
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param slSaleDailySummary 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertSlSaleDailySummary(SlSaleDailySummary slSaleDailySummary) {
        slSaleDailySummary.setCreateTime(DateUtils.getNowDate());
        slSaleDailySummary.setId(IdUtil.getSnowflake().nextId());
        dealCommonSaleDailySummary(slSaleDailySummary);
        return slSaleDailySummaryMapper.insertSlSaleDailySummary(slSaleDailySummary);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param slSaleDailySummary 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateSlSaleDailySummary(SlSaleDailySummary slSaleDailySummary) {
        slSaleDailySummary.setUpdateTime(DateUtils.getNowDate());
        dealCommonSaleDailySummary(slSaleDailySummary);
        return slSaleDailySummaryMapper.updateSlSaleDailySummary(slSaleDailySummary);
    }

    private void dealCommonSaleDailySummary(SlSaleDailySummary slSaleDailySummary) {
        slSaleDailySummary.calculateWeightError();
        if (StringUtils.isEmpty(slSaleDailySummary.getUserName())) {
            Long userId = slSaleDailySummary.getUserId();
            if (userId != null) {
                slSaleDailySummary.setUserName(Optional.ofNullable(sysUserService.selectUserById(userId)).orElseGet(SysUser::new).getNickName());
            }
        }
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlSaleDailySummaryByIds(Long[] ids) {
        return slSaleDailySummaryMapper.deleteSlSaleDailySummaryByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteSlSaleDailySummaryById(Long id) {
        return slSaleDailySummaryMapper.deleteSlSaleDailySummaryById(id);
    }

    @Override
    public SlSummaryStatisticsVo statisticsAmount(SummaryPageQuery query) {
        SummaryQueryParam param = buildSummaryQueryParams(query);
        return slSaleDailySummaryMapper.statisticsAmount(param);
    }

    @Override
    public TableDataInfo<SlSaleDailySummary> pageList(SummaryPageQuery query) {
        SummaryQueryParam summaryQueryParam = buildSummaryQueryParams(query);
        long total = slSaleDailySummaryMapper.countParams(summaryQueryParam);
        if (total <= 0){
            return TableDataInfo.build(null, total);
        }
        List<SlSaleDailySummary> slSaleDailySummaries = slSaleDailySummaryMapper.listParams(summaryQueryParam, query);
        return TableDataInfo.build(slSaleDailySummaries, total);
    }

    private SummaryQueryParam buildSummaryQueryParams(SummaryPageQuery query) {
        SummaryQueryParam summaryQueryParam = new SummaryQueryParam();
        BeanUtils.copyProperties(query, summaryQueryParam);
        if(StringUtils.isNotBlank(query.getNickName())){
            UserQueryParam userQueryParam = new UserQueryParam();
            userQueryParam.setNickName(query.getNickName());
            List<SysUser> sysUsers = sysUserService.listParams(userQueryParam, null);
            Set<Long> userIds = StreamUtils.toSet(sysUsers, SysUser::getUserId);
            summaryQueryParam.setUserIds(userIds);
        }
        return summaryQueryParam;
    }
}
