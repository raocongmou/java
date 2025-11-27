package com.project.ftcsp.dec.server.convert;

import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecListEntity;
import com.project.ftcsp.dec.server.model.json.JsonTxrnDecBean;
import com.project.ftcsp.dec.server.util.BigDecimalUtil;
import com.project.ftcsp.dec.server.util.DateUtil;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 11:34
 * @Description: TODO
 * @Version 1.0
 ***/
public class JsonTxrnDecConvert {

    public static DecJsonTxrnDecHeadEntity convert(JsonTxrnDecBean jsonFtTxrnDecBean) {
        JsonTxrnDecBean.JsonTxrnDecHeadBean head = jsonFtTxrnDecBean.getHead();
        DecJsonTxrnDecHeadEntity entity = convertHead(head);
        List<JsonTxrnDecBean.JsonTxrnDecListBean> list = jsonFtTxrnDecBean.getList();
        entity.setItemDetails(convertList(list));
        return entity;
    }

    private static List<DecJsonTxrnDecListEntity> convertList(List<JsonTxrnDecBean.JsonTxrnDecListBean> list) {
        List<DecJsonTxrnDecListEntity> entities = new ArrayList<>();
        if (!CollectionUtils.isEmpty(list)) {
            for (JsonTxrnDecBean.JsonTxrnDecListBean jsonTxrnDecListBean : list) {
                entities.add(convertListEntity(jsonTxrnDecListBean));
            }
        }

        return entities;
    }

    public static DecJsonTxrnDecListEntity convertListEntity(JsonTxrnDecBean.JsonTxrnDecListBean jsonTxrnDecListBean) {
        if (jsonTxrnDecListBean == null) {
            return null;
        }
        DecJsonTxrnDecListEntity decJsonTxrnDecListEntity = new DecJsonTxrnDecListEntity();
        decJsonTxrnDecListEntity.setCodeS(jsonTxrnDecListBean.getCodeS());
        decJsonTxrnDecListEntity.setCodeT(jsonTxrnDecListBean.getCodeT());
        decJsonTxrnDecListEntity.setDeclPrice(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getDeclPrice()));
        decJsonTxrnDecListEntity.setDeclTotal(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getDeclTotal()));
        decJsonTxrnDecListEntity.setgModel(jsonTxrnDecListBean.getgModel());
        decJsonTxrnDecListEntity.setgName(jsonTxrnDecListBean.getgName());
        decJsonTxrnDecListEntity.setGno(Integer.valueOf(jsonTxrnDecListBean.getgNo()));
        decJsonTxrnDecListEntity.setgQty(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getgQty()));
        decJsonTxrnDecListEntity.setgUnit(jsonTxrnDecListBean.getgUnit());
        decJsonTxrnDecListEntity.setModNum(jsonTxrnDecListBean.getModNum());
        decJsonTxrnDecListEntity.setOriginCountry(jsonTxrnDecListBean.getOriginCountry());
        decJsonTxrnDecListEntity.setQty1(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getQty1()));
        decJsonTxrnDecListEntity.setQty2(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getQty2()));
        decJsonTxrnDecListEntity.setRmbPrice(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getRmbPrice()));
        decJsonTxrnDecListEntity.setSeqNo(jsonTxrnDecListBean.getSeqNo());
        decJsonTxrnDecListEntity.setTradeCurr(jsonTxrnDecListBean.getTradeCurr());
        decJsonTxrnDecListEntity.setUnit1(jsonTxrnDecListBean.getUnit1());
        decJsonTxrnDecListEntity.setUnit2(jsonTxrnDecListBean.getUnit2());
        decJsonTxrnDecListEntity.setUsdPrice(BigDecimalUtil.str2BidDec(jsonTxrnDecListBean.getUsdPrice()));
        return decJsonTxrnDecListEntity;
    }


    public static DecJsonTxrnDecHeadEntity convertHead(JsonTxrnDecBean.JsonTxrnDecHeadBean head) {
        if (head == null) {
            return null;
        }
        DecJsonTxrnDecHeadEntity decJsonTxrnDecHeadEntity = new DecJsonTxrnDecHeadEntity();
        decJsonTxrnDecHeadEntity.setaFlag(head.getaFlag());
        decJsonTxrnDecHeadEntity.setAgentCode(head.getAgentCode());
        decJsonTxrnDecHeadEntity.setAgentName(head.getAgentName());
        decJsonTxrnDecHeadEntity.setBillNo(head.getBillNo());
        decJsonTxrnDecHeadEntity.setContaId(head.getContaId());
        decJsonTxrnDecHeadEntity.setContrNo(head.getContrNo());
        decJsonTxrnDecHeadEntity.setdDate(DateUtil.format(head.getdDate()));
        decJsonTxrnDecHeadEntity.setDeclPort(head.getDeclPort());
        decJsonTxrnDecHeadEntity.setDestinatePort(head.getDestinatePort());
        decJsonTxrnDecHeadEntity.setDistrictCode(head.getDistrictCode());
        decJsonTxrnDecHeadEntity.setEdiNote(head.getEdiNote());
        decJsonTxrnDecHeadEntity.setEntryId(head.getEntryId());
        decJsonTxrnDecHeadEntity.setFeeRate(BigDecimalUtil.str2BidDec(head.getFeeRate()));
        decJsonTxrnDecHeadEntity.setGrossWt(BigDecimalUtil.str2BidDec(head.getGrossWt()));
        decJsonTxrnDecHeadEntity.setIeDate(DateUtil.format(head.getiEDate()));
        decJsonTxrnDecHeadEntity.setIePort(head.getIePort());
        decJsonTxrnDecHeadEntity.setInsurRate(BigDecimalUtil.str2BidDec(head.getInsurRate()));
        decJsonTxrnDecHeadEntity.setModNum(head.getModNum());
        decJsonTxrnDecHeadEntity.setNetWt(BigDecimalUtil.str2BidDec(head.getNetWt()));
        decJsonTxrnDecHeadEntity.setNoteS(head.getNoteS());
        decJsonTxrnDecHeadEntity.setOtherRate(BigDecimalUtil.str2BidDec(head.getOtherRate()));
        decJsonTxrnDecHeadEntity.setOwnerCode(head.getOwnerCode());
        decJsonTxrnDecHeadEntity.setOwnerName(head.getOwnerName());
        decJsonTxrnDecHeadEntity.setPackNo(head.getPackNo());
        decJsonTxrnDecHeadEntity.setPreEntryId(head.getPreEntryId());
        decJsonTxrnDecHeadEntity.setRtxType(head.getRtxType());
        decJsonTxrnDecHeadEntity.setSeqNo(head.getSeqNo());
        decJsonTxrnDecHeadEntity.setStatus(head.getStatus());
        decJsonTxrnDecHeadEntity.setTradeCo(head.getTradeCo());
        decJsonTxrnDecHeadEntity.setTradeCountry(head.getTradeCountry());
        decJsonTxrnDecHeadEntity.setTradeMode(head.getTradeMode());
        decJsonTxrnDecHeadEntity.setTradeName(head.getTradeName());
        decJsonTxrnDecHeadEntity.setTrafMode(head.getTrafMode());
        decJsonTxrnDecHeadEntity.setTrafName(head.getTrafName());
        decJsonTxrnDecHeadEntity.setTransMode(head.getTransMode());
        decJsonTxrnDecHeadEntity.setVoyageNo(head.getVoyageNo());
        decJsonTxrnDecHeadEntity.setWrapType(head.getWrapType());
        decJsonTxrnDecHeadEntity.setModifyDate(DateUtil.getCurrentDate());
        return decJsonTxrnDecHeadEntity;
    }


}
