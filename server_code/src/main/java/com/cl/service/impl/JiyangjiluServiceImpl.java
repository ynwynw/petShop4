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


import com.cl.dao.JiyangjiluDao;
import com.cl.entity.JiyangjiluEntity;
import com.cl.service.JiyangjiluService;
import com.cl.entity.view.JiyangjiluView;

@Service("jiyangjiluService")
public class JiyangjiluServiceImpl extends ServiceImpl<JiyangjiluDao, JiyangjiluEntity> implements JiyangjiluService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiyangjiluEntity> page = this.selectPage(
                new Query<JiyangjiluEntity>(params).getPage(),
                new EntityWrapper<JiyangjiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiyangjiluEntity> wrapper) {
		  Page<JiyangjiluView> page =new Query<JiyangjiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiyangjiluView> selectListView(Wrapper<JiyangjiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiyangjiluView selectView(Wrapper<JiyangjiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
