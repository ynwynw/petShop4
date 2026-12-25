package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiyangyuyueEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiyangyuyueView;


/**
 * 宠物寄养预约服务
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface JiyangyuyueService extends IService<JiyangyuyueEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiyangyuyueView> selectListView(Wrapper<JiyangyuyueEntity> wrapper);
   	
   	JiyangyuyueView selectView(@Param("ew") Wrapper<JiyangyuyueEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiyangyuyueEntity> wrapper);
   	
   
}

