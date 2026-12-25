package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.YuyuechuliEntity;
import com.cl.entity.view.YuyuechuliView;

import com.cl.service.YuyuechuliService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 预约处理
 * 后端接口
 * @author 
 * @email 
 * @date 2024-12-18 18:02:50
 */
@RestController
@RequestMapping("/yuyuechuli")
public class YuyuechuliController {
    @Autowired
    private YuyuechuliService yuyuechuliService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YuyuechuliEntity yuyuechuli,
                                                                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                                                        if(tableName.equals("yonghu")) {
                    yuyuechuli.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                    EntityWrapper<YuyuechuliEntity> ew = new EntityWrapper<YuyuechuliEntity>();
                                                                                                                                                                                                                                                                                                        
        
        
        PageUtils page = yuyuechuliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuechuli), params), params));
        return R.ok().put("data", page);
    }
    
    
    
    
    
    
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YuyuechuliEntity yuyuechuli, 
		HttpServletRequest request){
        EntityWrapper<YuyuechuliEntity> ew = new EntityWrapper<YuyuechuliEntity>();

		PageUtils page = yuyuechuliService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyuechuli), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YuyuechuliEntity yuyuechuli){
       	EntityWrapper<YuyuechuliEntity> ew = new EntityWrapper<YuyuechuliEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuyuechuli, "yuyuechuli")); 
        return R.ok().put("data", yuyuechuliService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YuyuechuliEntity yuyuechuli){
        EntityWrapper< YuyuechuliEntity> ew = new EntityWrapper< YuyuechuliEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuyuechuli, "yuyuechuli")); 
		YuyuechuliView yuyuechuliView =  yuyuechuliService.selectView(ew);
		return R.ok("查询预约处理成功").put("data", yuyuechuliView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YuyuechuliEntity yuyuechuli = yuyuechuliService.selectById(id);
		yuyuechuli = yuyuechuliService.selectView(new EntityWrapper<YuyuechuliEntity>().eq("id", id));
        return R.ok().put("data", yuyuechuli);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YuyuechuliEntity yuyuechuli = yuyuechuliService.selectById(id);
		yuyuechuli = yuyuechuliService.selectView(new EntityWrapper<YuyuechuliEntity>().eq("id", id));
        return R.ok().put("data", yuyuechuli);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YuyuechuliEntity yuyuechuli, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yuyuechuli);
        yuyuechuliService.insert(yuyuechuli);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YuyuechuliEntity yuyuechuli, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yuyuechuli);
        yuyuechuliService.insert(yuyuechuli);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YuyuechuliEntity yuyuechuli, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuyuechuli);
        yuyuechuliService.updateById(yuyuechuli);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yuyuechuliService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
