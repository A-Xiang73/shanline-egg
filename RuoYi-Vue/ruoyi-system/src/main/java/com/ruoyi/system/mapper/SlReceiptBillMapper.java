package com.ruoyi.system.mapper;

import java.util.List;
import java.util.Set;

import com.ruoyi.common.xss.Xss;
import com.ruoyi.system.domain.SlReceiptBill;
import com.ruoyi.system.domain.page.BillPageQuery;
import com.ruoyi.system.domain.query.BillQueryParam;
import com.ruoyi.system.domain.vo.SlReceiptBillStatisticsVo;
import org.apache.ibatis.annotations.Param;

/**
 * 收据单Mapper接口
 * 
 * @author axiang
 * @date 2026-01-11
 */
public interface SlReceiptBillMapper 
{
    /**
     * 查询收据单
     * 
     * @param id 收据单主键
     * @return 收据单
     */
    public SlReceiptBill selectSlReceiptBillById(Long id);

    /**
     * 查询收据单列表
     * 
     * @param slReceiptBill 收据单
     * @return 收据单集合
     */
    public List<SlReceiptBill> selectSlReceiptBillList(SlReceiptBill slReceiptBill);

    /**
     * 新增收据单
     * 
     * @param slReceiptBill 收据单
     * @return 结果
     */
    public int insertSlReceiptBill(SlReceiptBill slReceiptBill);

    /**
     * 修改收据单
     * 
     * @param slReceiptBill 收据单
     * @return 结果
     */
    public int updateSlReceiptBill(SlReceiptBill slReceiptBill);

    /**
     * 删除收据单
     * 
     * @param id 收据单主键
     * @return 结果
     */
    public int deleteSlReceiptBillById(Long id);

    /**
     * 批量删除收据单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSlReceiptBillByIds(Long[] ids);

    List<SlReceiptBill> listParams(@Param("params") BillQueryParam params, @Param("page") BillPageQuery page);

    SlReceiptBillStatisticsVo statisticsAmountAndCount(@Param("params") BillQueryParam params);

    List<SlReceiptBill> selectBatchByIds(@Param("ids") List<Long> ids);

    void updateStatus(@Param("idsSets") Set<Long> idsSets,@Param("statusCode") int statusCode);

    void updateBatch(@Param("list") List<SlReceiptBill> slReceiptBills);

    Long countParams(@Param("params") BillQueryParam params);
}
