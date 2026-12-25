package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChongwuleixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongwuleixingView;


/**
 * 宠物类型
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface ChongwuleixingService extends IService<ChongwuleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChongwuleixingView> selectListView(Wrapper<ChongwuleixingEntity> wrapper);
   	
   	ChongwuleixingView selectView(@Param("ew") Wrapper<ChongwuleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChongwuleixingEntity> wrapper);
   	
   
}

