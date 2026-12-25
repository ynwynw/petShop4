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


import com.cl.dao.YuyuechuliDao;
import com.cl.entity.YuyuechuliEntity;
import com.cl.service.YuyuechuliService;
import com.cl.entity.view.YuyuechuliView;

@Service("yuyuechuliService")
public class YuyuechuliServiceImpl extends ServiceImpl<YuyuechuliDao, YuyuechuliEntity> implements YuyuechuliService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YuyuechuliEntity> page = this.selectPage(
                new Query<YuyuechuliEntity>(params).getPage(),
                new EntityWrapper<YuyuechuliEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YuyuechuliEntity> wrapper) {
		  Page<YuyuechuliView> page =new Query<YuyuechuliView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YuyuechuliView> selectListView(Wrapper<YuyuechuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YuyuechuliView selectView(Wrapper<YuyuechuliEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
