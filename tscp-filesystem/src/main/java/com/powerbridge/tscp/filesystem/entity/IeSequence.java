package com.powerbridge.tscp.filesystem.entity;

import com.baomidou.mybatisplus.annotations.TableName;


/**
 * IE_Sequence
 *
 * @author pb
 *@version 1.0.0 2022-05-30
 */
@TableName("IE_Sequence")
public class IeSequence implements java.io.Serializable {
    /** 版本号 */
    private static final long serialVersionUID = -2734348264931801194L;

    private String sequenceName;
    private Integer sequenceStart;
    private Integer sequenceEnd;
    private Integer sequenceStep;
    private Integer sequenceCurrent;
    private String sequenceCycle;
    private String sequenceflag;
    private String sequenceNote;
    private String tablename1;
    private String pkName;
    private String whereSql;
    private String dataType;

    public String getSequenceName() {
        return sequenceName;
    }

    public void setSequenceName(String sequenceName) {
        this.sequenceName = sequenceName;
    }

    public Integer getSequenceStart() {
        return sequenceStart;
    }

    public void setSequenceStart(Integer sequenceStart) {
        this.sequenceStart = sequenceStart;
    }

    public Integer getSequenceEnd() {
        return sequenceEnd;
    }

    public void setSequenceEnd(Integer sequenceEnd) {
        this.sequenceEnd = sequenceEnd;
    }

    public Integer getSequenceStep() {
        return sequenceStep;
    }

    public void setSequenceStep(Integer sequenceStep) {
        this.sequenceStep = sequenceStep;
    }

    public Integer getSequenceCurrent() {
        return sequenceCurrent;
    }

    public void setSequenceCurrent(Integer sequenceCurrent) {
        this.sequenceCurrent = sequenceCurrent;
    }

    public String getSequenceCycle() {
        return sequenceCycle;
    }

    public void setSequenceCycle(String sequenceCycle) {
        this.sequenceCycle = sequenceCycle;
    }

    public String getSequenceflag() {
        return sequenceflag;
    }

    public void setSequenceflag(String sequenceflag) {
        this.sequenceflag = sequenceflag;
    }

    public String getSequenceNote() {
        return sequenceNote;
    }

    public void setSequenceNote(String sequenceNote) {
        this.sequenceNote = sequenceNote;
    }

    public String getTablename1() {
        return tablename1;
    }

    public void setTablename1(String tablename1) {
        this.tablename1 = tablename1;
    }

    public String getPkName() {
        return pkName;
    }

    public void setPkName(String pkName) {
        this.pkName = pkName;
    }

    public String getWhereSql() {
        return whereSql;
    }

    public void setWhereSql(String whereSql) {
        this.whereSql = whereSql;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }
}
