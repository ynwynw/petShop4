package com.cl.dao;

import com.cl.entity.DiscusschongwushangchengEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusschongwushangchengView;


/**
 * 宠物商城评论表
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface DiscusschongwushangchengDao extends BaseMapper<DiscusschongwushangchengEntity> {
	
	List<DiscusschongwushangchengView> selectListView(@Param("ew") Wrapper<DiscusschongwushangchengEntity> wrapper);

	List<DiscusschongwushangchengView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusschongwushangchengEntity> wrapper);
	
	DiscusschongwushangchengView selectView(@Param("ew") Wrapper<DiscusschongwushangchengEntity> wrapper);


}
