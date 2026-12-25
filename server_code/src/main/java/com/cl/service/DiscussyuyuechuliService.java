package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussyuyuechuliEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyuyuechuliView;


/**
 * 预约处理评论表
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface DiscussyuyuechuliService extends IService<DiscussyuyuechuliEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyuyuechuliView> selectListView(Wrapper<DiscussyuyuechuliEntity> wrapper);
   	
   	DiscussyuyuechuliView selectView(@Param("ew") Wrapper<DiscussyuyuechuliEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyuyuechuliEntity> wrapper);
   	
   
}

