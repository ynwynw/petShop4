package com.cl.dao;

import com.cl.entity.YuyuechuliEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuyuechuliView;


/**
 * 预约处理
 * 
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface YuyuechuliDao extends BaseMapper<YuyuechuliEntity> {
	
	List<YuyuechuliView> selectListView(@Param("ew") Wrapper<YuyuechuliEntity> wrapper);

	List<YuyuechuliView> selectListView(Pagination page,@Param("ew") Wrapper<YuyuechuliEntity> wrapper);
	
	YuyuechuliView selectView(@Param("ew") Wrapper<YuyuechuliEntity> wrapper);


}
