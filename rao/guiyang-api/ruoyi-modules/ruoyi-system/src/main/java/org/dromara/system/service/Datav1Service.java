package org.dromara.system.service;


import org.dromara.system.domain.Datav1;

import java.util.List;

public interface Datav1Service {

	List<Datav1> getDatav(String type, String category, String dateType, String transportType);

}
