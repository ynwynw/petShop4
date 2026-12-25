package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscusschongwushangchengEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscusschongwushangchengView;


/**
 * 宠物商城评论表
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface DiscusschongwushangchengService extends IService<DiscusschongwushangchengEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusschongwushangchengView> selectListView(Wrapper<DiscusschongwushangchengEntity> wrapper);
   	
   	DiscusschongwushangchengView selectView(@Param("ew") Wrapper<DiscusschongwushangchengEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusschongwushangchengEntity> wrapper);
   	
   
}

