package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChongwushangchengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChongwushangchengView;


/**
 * 宠物商城
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface ChongwushangchengService extends IService<ChongwushangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChongwushangchengView> selectListView(Wrapper<ChongwushangchengEntity> wrapper);
   	
   	ChongwushangchengView selectView(@Param("ew") Wrapper<ChongwushangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChongwushangchengEntity> wrapper);
   	
   
}

