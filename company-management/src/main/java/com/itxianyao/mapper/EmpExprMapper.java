package com.itxianyao.mapper;

import com.itxianyao.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Description:员工经历
 * @Author: xianyao_
 * @Date: 2021/5/31 14:04
 */
@Mapper
public interface EmpExprMapper {
    /**
     * 批量保存员工经历
     * @param exprList
     */
    void insertBatch(List<EmpExpr> exprList);
/**
     * 根据员工id批量删除员工经历
     * @param empids
     */
    void deleteByEmpIds(List<Integer> empIds);
}
