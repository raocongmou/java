package org.dromara.system.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class IeSettlementsCheckVo {

    /**
     * 显示类型：C确认窗口，W警告
     */
    private String showType;

    /**
     * 消息
     */
    private String msg;

}
