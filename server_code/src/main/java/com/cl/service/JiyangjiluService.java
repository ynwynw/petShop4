package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiyangjiluEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiyangjiluView;


/**
 * 寄养记录
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface JiyangjiluService extends IService<JiyangjiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiyangjiluView> selectListView(Wrapper<JiyangjiluEntity> wrapper);
   	
   	JiyangjiluView selectView(@Param("ew") Wrapper<JiyangjiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiyangjiluEntity> wrapper);
   	
   
}

