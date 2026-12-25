package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.FankuiyujianyiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.FankuiyujianyiView;


/**
 * 反馈与建议
 *
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
public interface FankuiyujianyiService extends IService<FankuiyujianyiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<FankuiyujianyiView> selectListView(Wrapper<FankuiyujianyiEntity> wrapper);
   	
   	FankuiyujianyiView selectView(@Param("ew") Wrapper<FankuiyujianyiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<FankuiyujianyiEntity> wrapper);
   	
   
}

