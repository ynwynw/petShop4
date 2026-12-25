package com.cl.dao;

import com.cl.entity.ChongwushangchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongwushangchengView;


/**
 * 宠物商城
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface ChongwushangchengDao extends BaseMapper<ChongwushangchengEntity> {
	
	List<ChongwushangchengView> selectListView(@Param("ew") Wrapper<ChongwushangchengEntity> wrapper);

	List<ChongwushangchengView> selectListView(Pagination page,@Param("ew") Wrapper<ChongwushangchengEntity> wrapper);
	
	ChongwushangchengView selectView(@Param("ew") Wrapper<ChongwushangchengEntity> wrapper);


}
