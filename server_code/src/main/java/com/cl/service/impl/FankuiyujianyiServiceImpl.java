package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.FankuiyujianyiDao;
import com.cl.entity.FankuiyujianyiEntity;
import com.cl.service.FankuiyujianyiService;
import com.cl.entity.view.FankuiyujianyiView;

@Service("fankuiyujianyiService")
public class FankuiyujianyiServiceImpl extends ServiceImpl<FankuiyujianyiDao, FankuiyujianyiEntity> implements FankuiyujianyiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<FankuiyujianyiEntity> page = this.selectPage(
                new Query<FankuiyujianyiEntity>(params).getPage(),
                new EntityWrapper<FankuiyujianyiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<FankuiyujianyiEntity> wrapper) {
		  Page<FankuiyujianyiView> page =new Query<FankuiyujianyiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<FankuiyujianyiView> selectListView(Wrapper<FankuiyujianyiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public FankuiyujianyiView selectView(Wrapper<FankuiyujianyiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
