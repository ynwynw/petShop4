package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YuyuechuliEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuyuechuliView;


/**
 * 预约处理
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface YuyuechuliService extends IService<YuyuechuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YuyuechuliView> selectListView(Wrapper<YuyuechuliEntity> wrapper);
   	
   	YuyuechuliView selectView(@Param("ew") Wrapper<YuyuechuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YuyuechuliEntity> wrapper);
   	
   
}

