package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.common.query.PageQuery;
import com.ruoyi.system.domain.SlReceiptSubmissionRecord;
import com.ruoyi.system.domain.query.BillRecordQueryParam;
import com.ruoyi.system.domain.query.req.BillRecordQuery;
import org.apache.ibatis.annotations.Param;

/**
 * 交票记录统计Mapper接口
 *
 * @author ruoyi
 * @date 2026-01-19
 */
public interface SlReceiptSubmissionRecordMapper
{
    /**
     * 查询交票记录统计
     *
     * @param id 交票记录统计主键
     * @return 交票记录统计
     */
    public SlReceiptSubmissionRecord selectSlReceiptSubmissionRecordById(Long id);

    /**
     * 查询交票记录统计列表
     *
     * @param slReceiptSubmissionRecord 交票记录统计
     * @return 交票记录统计集合
     */
    public List<SlReceiptSubmissionRecord> selectSlReceiptSubmissionRecordList(SlReceiptSubmissionRecord slReceiptSubmissionRecord);

    /**
     * 新增交票记录统计
     *
     * @param slReceiptSubmissionRecord 交票记录统计
     * @return 结果
     */
    public int insertSlReceiptSubmissionRecord(SlReceiptSubmissionRecord slReceiptSubmissionRecord);

    /**
     * 修改交票记录统计
     *
     * @param slReceiptSubmissionRecord 交票记录统计
     * @return 结果
     */
    public int updateSlReceiptSubmissionRecord(SlReceiptSubmissionRecord slReceiptSubmissionRecord);

    /**
     * 删除交票记录统计
     *
     * @param id 交票记录统计主键
     * @return 结果
     */
    public int deleteSlReceiptSubmissionRecordById(Long id);

    /**
     * 批量删除交票记录统计
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlReceiptSubmissionRecordByIds(Long[] ids);

    SlReceiptSubmissionRecord selectById(@Param("id") Long id);

    List<SlReceiptSubmissionRecord> listParams(@Param("params") BillRecordQueryParam queryParam, @Param("page") PageQuery page);

    Long countParams(@Param("params") BillRecordQueryParam queryParam);
}
