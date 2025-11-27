package org.dromara.system.domain.bo;

import lombok.Data;

import java.util.List;

@Data
public class DecSaveMatchBo {

    private List<MatchS> matchS;
    private List<MatchM> matchM;

    @Data
    public static class MatchS {
        private Long pkid;
        private String process;
    }

    @Data
    public static class MatchM {
        private Long pkid;
        private String originSourceProcess;
    }
}
