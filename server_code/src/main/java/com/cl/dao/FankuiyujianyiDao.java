package com.cl.dao;

import com.cl.entity.FankuiyujianyiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuiyujianyiView;


/**
 * 反馈与建议
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface FankuiyujianyiDao extends BaseMapper<FankuiyujianyiEntity> {
	
	List<FankuiyujianyiView> selectListView(@Param("ew") Wrapper<FankuiyujianyiEntity> wrapper);

	List<FankuiyujianyiView> selectListView(Pagination page,@Param("ew") Wrapper<FankuiyujianyiEntity> wrapper);
	
	FankuiyujianyiView selectView(@Param("ew") Wrapper<FankuiyujianyiEntity> wrapper);


}
