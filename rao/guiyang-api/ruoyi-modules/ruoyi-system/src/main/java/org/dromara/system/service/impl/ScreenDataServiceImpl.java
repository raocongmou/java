package org.dromara.system.service.impl;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.system.domain.Datav;
import org.dromara.system.mapper.ScreenDataDao;
import org.dromara.system.service.ScreenDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
@DS("screen")
public class ScreenDataServiceImpl  implements ScreenDataService {

	@Autowired
	private ScreenDataDao screenDataDao;

	@Override
	public List<Datav> getTotalamount() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "totalamount");
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getBuyers() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "buyers");
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getCountry() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "country");
		List<Datav> list = screenDataDao.selectList(queryWrapper);
		Datav d = null;
		for (Datav v:list) {
            String val = ObjectUtil.isEmpty(v.getVal())? "0": Convert.toStr(v.getVal());
            v.setS("1");
            v.setVal(val);
            if ("其他".equals(v.getName())) {
				d = v;
			}
		}
		list.remove(d);
		list = sort(list);
		return first(list,d);
	}

	private List<Datav> first(List<Datav> list, Datav d) {
		List<Datav> dList = new ArrayList<Datav>();
		dList.add(d);
		dList.addAll(list);
		return dList;
	}

	private List<Datav> sort(List<Datav> list) {
		Collections.sort(list, new Comparator<Datav>() {
			public int compare(Datav a1, Datav a2) {
				int io1 = ObjectUtil.isEmpty(a1.getVal())?0: Integer.valueOf(a1.getVal());
                int io2 = ObjectUtil.isEmpty(a2.getVal())?0: Integer.valueOf(a2.getVal());
				return io1 - io2;
			}
		});
		return list;
	}

	@Override
	public List<Datav> getMonthtotalamount(String code) {
        //进口数据
        QueryWrapper<Datav> imqueryWrapper = new QueryWrapper<Datav>();
        imqueryWrapper.eq("type", "monthtotalimpamount");
        imqueryWrapper.orderByAsc("name");
        List<Datav> imlist = screenDataDao.selectList(imqueryWrapper);


        QueryWrapper<Datav> exqueryWrapper = new QueryWrapper<Datav>();
        exqueryWrapper.eq("type", "monthtotalexpamount");
        exqueryWrapper.orderByAsc("name");
		List<Datav> exlist = screenDataDao.selectList(exqueryWrapper);
        for (Datav d:exlist) {
            d.setS("2");
        }
        imlist.addAll(exlist);
//		if ("2".equals(code)) {
//			for (Datav d:list) {
//				d.setName(d.getName()+"/01 00:00:00");
//			}
//		}
		return imlist;
	}

	@Override
	public List<Datav> getProductarea() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "productarea");
		queryWrapper.orderByAsc("sortorder");
		return getList(screenDataDao.selectList(queryWrapper));
	}

	private List<Datav> getList(List<Datav> selectList) {
		Datav v = new Datav();
		v.setType("productarea");
		v.setName("其他");
		int val = 0;
		for (Datav d:selectList.subList(5, selectList.size())) {
			if (!"".equals(d.getVal())) {
				val += Integer.valueOf(d.getVal());
			}

		}
		v.setVal(val+"");
		List<Datav> list = selectList.subList(0, 5);
		list.add(v);
		return list;
	}

	@Override
	public List<Datav> getSupplier() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "supplier");
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getTopclass() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "topclass");
        queryWrapper.orderByDesc("val::NUMERIC");
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getTradeclass(String code) {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "tradeclass");
        queryWrapper.eq("code", code);
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getTransport(String code) {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "transport");
        queryWrapper.eq("name", code);
//		queryWrapper.eq("code", code);
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getYearexportamount() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "yearexportamount");
		return screenDataDao.selectList(queryWrapper);
	}

	@Override
	public List<Datav> getYeartotalamount() {
		QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
		queryWrapper.eq("type", "yeartotalamount");
		return screenDataDao.selectList(queryWrapper);
	}

    @Override
    public List<Datav> getGongsipaiming() {

        //临时
        QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
        queryWrapper.eq("type", "yeartotalamount");
        List<Datav> datavs = screenDataDao.selectList(queryWrapper);
        if (ObjectUtil.isNotEmpty(datavs)){
            Datav datav = datavs.get(0);
            datav.setName("贵阳市外贸发展集团有限公司");

            datav.setVal(NumberUtil.decimalFormat(",###.#", Convert.toDouble(datav.getVal()))+"美元");

        }
        return datavs;
    }

    @Override
    public List<Datav> getTopclassimp() {
        QueryWrapper<Datav> queryWrapper = new QueryWrapper<Datav>();
        queryWrapper.eq("type", "topclass_imp");
        queryWrapper.orderByDesc("val::NUMERIC");
        return screenDataDao.selectList(queryWrapper);
    }

}
