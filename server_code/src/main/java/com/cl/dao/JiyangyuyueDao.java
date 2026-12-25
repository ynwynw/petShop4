package com.cl.dao;

import com.cl.entity.JiyangyuyueEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiyangyuyueView;


/**
 * 宠物寄养预约服务
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface JiyangyuyueDao extends BaseMapper<JiyangyuyueEntity> {
	
	List<JiyangyuyueView> selectListView(@Param("ew") Wrapper<JiyangyuyueEntity> wrapper);

	List<JiyangyuyueView> selectListView(Pagination page,@Param("ew") Wrapper<JiyangyuyueEntity> wrapper);
	
	JiyangyuyueView selectView(@Param("ew") Wrapper<JiyangyuyueEntity> wrapper);


}
