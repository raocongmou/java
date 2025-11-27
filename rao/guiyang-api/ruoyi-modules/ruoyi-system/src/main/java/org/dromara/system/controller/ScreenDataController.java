package org.dromara.system.controller;

import org.dromara.system.domain.Datav;
import org.dromara.system.domain.Datav1;
import org.dromara.system.service.Datav1Service;
import org.dromara.system.service.ScreenDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.Collections;
import java.util.List;

/**
 * 这是数据大屏
 * @author xsx
 *
 */
@RestController
@RequestMapping("/screen")
public class ScreenDataController {

	@Autowired
	private ScreenDataService screenDataService;

	@Autowired
	private Datav1Service datav1Service;


	@GetMapping("/totalamount")
	public List<Datav> getTotalamount() {
		return screenDataService.getTotalamount();
	}

	@GetMapping("/buyers")
	public List<Datav> getBuyers() {
		return screenDataService.getBuyers();
	}

	@GetMapping("/country")
	public List<Datav> getCountry() {
		List<Datav> country = screenDataService.getCountry();
		Collections.reverse(country);
		return country;
	}

	@GetMapping("/monthtotalamount")
	public List<Datav> getMonthtotalamount(String code) {
		return screenDataService.getMonthtotalamount(code);
	}

	@GetMapping("/productarea")
	public List<Datav> getProductarea() {
		return screenDataService.getProductarea();
	}

	@GetMapping("/supplier")
	public List<Datav> getSupplier() {
		return screenDataService.getSupplier();
	}

	@GetMapping("/topclass")
	public List<Datav> getTopclass() {
		return screenDataService.getTopclass();
	}

    @GetMapping("/topclassimp")
    public List<Datav> getTopclassimp() {
        return screenDataService.getTopclassimp();
    }
	@GetMapping("/tradeclass")
	public List<Datav> getTradeclass(String code) {
		return screenDataService.getTradeclass(code);
	}

	@GetMapping("/transport")
	public List<Datav> getTransport(String name) {
		return screenDataService.getTransport(name);
	}

	@GetMapping("/yearexportamount")
	public List<Datav> getYearexportamount() {
		return screenDataService.getYearexportamount();
	}

	@GetMapping("/yeartotalamount")
	public List<Datav> getYeartotalamount() {
		return screenDataService.getYeartotalamount();
	}

    /**
     * 公司排名
     * @return
     */
    @GetMapping("/gongsipaiming")
    public List<Datav> gongsipaiming() {
		return screenDataService.getGongsipaiming();
	}

	@GetMapping("/datav")
	public List<Datav1> getDatav(
			@RequestParam(name="type",required=true) String type,
			@RequestParam(name="category",required=true) String category,
			@RequestParam(name="dateType",required=false) String dateType,
			@RequestParam(name="transportType",required=false) String transportType) {
		return datav1Service.getDatav(type,category,dateType,transportType);
	}
}
