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


import com.cl.dao.DiscussyuyuechuliDao;
import com.cl.entity.DiscussyuyuechuliEntity;
import com.cl.service.DiscussyuyuechuliService;
import com.cl.entity.view.DiscussyuyuechuliView;

@Service("discussyuyuechuliService")
public class DiscussyuyuechuliServiceImpl extends ServiceImpl<DiscussyuyuechuliDao, DiscussyuyuechuliEntity> implements DiscussyuyuechuliService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussyuyuechuliEntity> page = this.selectPage(
                new Query<DiscussyuyuechuliEntity>(params).getPage(),
                new EntityWrapper<DiscussyuyuechuliEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussyuyuechuliEntity> wrapper) {
		  Page<DiscussyuyuechuliView> page =new Query<DiscussyuyuechuliView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussyuyuechuliView> selectListView(Wrapper<DiscussyuyuechuliEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussyuyuechuliView selectView(Wrapper<DiscussyuyuechuliEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
