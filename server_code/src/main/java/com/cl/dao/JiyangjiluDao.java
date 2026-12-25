package com.cl.dao;

import com.cl.entity.JiyangjiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiyangjiluView;


/**
 * 寄养记录
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface JiyangjiluDao extends BaseMapper<JiyangjiluEntity> {
	
	List<JiyangjiluView> selectListView(@Param("ew") Wrapper<JiyangjiluEntity> wrapper);

	List<JiyangjiluView> selectListView(Pagination page,@Param("ew") Wrapper<JiyangjiluEntity> wrapper);
	
	JiyangjiluView selectView(@Param("ew") Wrapper<JiyangjiluEntity> wrapper);


}
