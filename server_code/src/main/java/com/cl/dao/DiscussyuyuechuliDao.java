package com.cl.dao;

import com.cl.entity.DiscussyuyuechuliEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyuyuechuliView;


/**
 * 预约处理评论表
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface DiscussyuyuechuliDao extends BaseMapper<DiscussyuyuechuliEntity> {
	
	List<DiscussyuyuechuliView> selectListView(@Param("ew") Wrapper<DiscussyuyuechuliEntity> wrapper);

	List<DiscussyuyuechuliView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyuyuechuliEntity> wrapper);
	
	DiscussyuyuechuliView selectView(@Param("ew") Wrapper<DiscussyuyuechuliEntity> wrapper);


}
