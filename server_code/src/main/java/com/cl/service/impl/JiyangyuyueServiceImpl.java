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


import com.cl.dao.JiyangyuyueDao;
import com.cl.entity.JiyangyuyueEntity;
import com.cl.service.JiyangyuyueService;
import com.cl.entity.view.JiyangyuyueView;

@Service("jiyangyuyueService")
public class JiyangyuyueServiceImpl extends ServiceImpl<JiyangyuyueDao, JiyangyuyueEntity> implements JiyangyuyueService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiyangyuyueEntity> page = this.selectPage(
                new Query<JiyangyuyueEntity>(params).getPage(),
                new EntityWrapper<JiyangyuyueEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiyangyuyueEntity> wrapper) {
		  Page<JiyangyuyueView> page =new Query<JiyangyuyueView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiyangyuyueView> selectListView(Wrapper<JiyangyuyueEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiyangyuyueView selectView(Wrapper<JiyangyuyueEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
