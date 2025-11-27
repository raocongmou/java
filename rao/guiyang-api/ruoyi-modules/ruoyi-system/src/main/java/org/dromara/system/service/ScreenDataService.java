package org.dromara.system.service;

import org.dromara.system.domain.Datav;

import java.util.List;

public interface ScreenDataService {

	List<Datav> getTotalamount();

	List<Datav> getBuyers();

	List<Datav> getCountry();

	List<Datav> getMonthtotalamount(String code);

	List<Datav> getProductarea();

	List<Datav> getSupplier();

	List<Datav> getTopclass();

	List<Datav> getTradeclass(String code);

	List<Datav> getTransport(String code);

	List<Datav> getYearexportamount();

	List<Datav> getYeartotalamount();

    List<Datav> getGongsipaiming();

    List<Datav> getTopclassimp();
}
