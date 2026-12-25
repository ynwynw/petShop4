package com.cl.dao;

import com.cl.entity.ChongwuleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongwuleixingView;


/**
 * 宠物类型
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface ChongwuleixingDao extends BaseMapper<ChongwuleixingEntity> {
	
	List<ChongwuleixingView> selectListView(@Param("ew") Wrapper<ChongwuleixingEntity> wrapper);

	List<ChongwuleixingView> selectListView(Pagination page,@Param("ew") Wrapper<ChongwuleixingEntity> wrapper);
	
	ChongwuleixingView selectView(@Param("ew") Wrapper<ChongwuleixingEntity> wrapper);


}
