package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.dromara.system.domain.Datav1;
import org.dromara.system.mapper.Datav1Dao;
import org.dromara.system.service.Datav1Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class Datav1ServiceImpl implements Datav1Service {

	@Autowired
	private Datav1Dao datav1Dao;

	@Override
	public List<Datav1> getDatav(String type, String category, String dateType, String transportType) {
		QueryWrapper<Datav1> queryWrapper = new QueryWrapper<Datav1>();
		queryWrapper.eq("datalevel", "2");
		queryWrapper.eq("parent_name", type);
		queryWrapper.eq("type", category);
		if (transportType != null) {
			queryWrapper.eq("code", transportType);
		}
		if ("monthtotalamount".equals(category)) {
			queryWrapper.orderByAsc("name");
		}
		queryWrapper.orderByAsc("sortorder");
		List<Datav1> list = datav1Dao.selectList(queryWrapper);
		if ("productarea".equals(category)) {
			list = getList(list);
		}
		if ("monthtotalamount".equals(category)) {
			for (Datav1 d:list) {
				if ("2".equals(dateType)) {
					d.setName(d.getName()+"/01 00:00:00");
				} else {
					d.setName(d.getName()+"/01");
				}
			}
		}
		return list;
	}

	private List<Datav1> getList(List<Datav1> selectList) {
		Datav1 v = new Datav1();
		v.setType("productarea");
		v.setName("其他");
		int val = 0;
		for (Datav1 d:selectList.subList(5, selectList.size())) {
			if (!"".equals(d.getVal())) {
				val += Integer.valueOf(d.getVal());
			}

		}
		v.setVal(val+"");
		List<Datav1> list = selectList.subList(0, 5);
		list.add(v);
		return list;
	}

}
