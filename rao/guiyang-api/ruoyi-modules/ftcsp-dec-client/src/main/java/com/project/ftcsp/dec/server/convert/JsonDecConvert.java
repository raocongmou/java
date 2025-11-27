package com.project.ftcsp.dec.server.convert;

import com.project.ftcsp.dec.server.entity.DecContainerEntity;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecListEntity;
import com.project.ftcsp.dec.server.entity.DecResultEntity;
import com.project.ftcsp.dec.server.model.json.*;
import com.project.ftcsp.dec.server.util.DateUtil;
import com.project.ftcsp.dec.server.util.DoubleUtil;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;


/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:56
 * @Description: JSON 全关单解析
 * @Version 1.0
 ***/
public class JsonDecConvert {


    public static DecHeadEntity convert(JsonDecBean jsonDecBean) {
        JsonDecHeadBean head = jsonDecBean.getHead();
        DecHeadEntity entity = convertHead(head);
        List<JsonDecListBean> list = jsonDecBean.getList();
        entity.setItemDetails(convertList(list));
        List<JsonDecStatusBean> status = jsonDecBean.getStatus();
        entity.setItemResults(convertResultList(status));
        List<JsonDecContainerBean> containers = jsonDecBean.getContainer();
        entity.setItemContainers(convertContainerList(containers));
        return entity;
    }

    private static List<DecContainerEntity> convertContainerList(List<JsonDecContainerBean> containers) {
        List<DecContainerEntity> list = new ArrayList<>();
        if (!CollectionUtils.isEmpty(containers)) {
            containers.forEach(item -> list.add(covertContainerEntity(item)));
        }
        return list;
    }

    private static DecContainerEntity covertContainerEntity(JsonDecContainerBean decContainerBean) {
        if (decContainerBean == null) {
            return null;
        }
        DecContainerEntity decContainerEntity = new DecContainerEntity();
        decContainerEntity.setLclFlag(decContainerBean.getLclFlag());
        decContainerEntity.setContainerMd(decContainerBean.getCntnrModeCodeName());
        decContainerEntity.setContainerId(decContainerBean.getContainerNo());
        decContainerEntity.setContainerMd(decContainerBean.getContainerMdCode());
        decContainerEntity.setGoodsNo(decContainerBean.getGoodsNo());
        decContainerEntity.setSeqNo(decContainerBean.getCusCiqNo());
        decContainerEntity.setContainerWt(DoubleUtil.str2Double(decContainerBean.getContainerWt()));
        return decContainerEntity;
    }

    private static List<DecResultEntity> convertResultList(List<JsonDecStatusBean> status) {
        List<DecResultEntity> entityList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(status)) {
            status.forEach(item -> entityList.add(convertResultEntity(item)));
        }
        return entityList;
    }

    private static DecResultEntity convertResultEntity(JsonDecStatusBean bean) {
        if (bean == null) {
            return null;
        }
        DecResultEntity decResultEntity = new DecResultEntity();
        decResultEntity.setAgentName(bean.getAgentName());
        decResultEntity.setBillNo(bean.getBillNo());
        decResultEntity.setTradeCo(bean.getTradeCo());
        decResultEntity.setChannel(bean.getChannel());
        decResultEntity.setSeqNo(bean.getCusCiqNo());
        decResultEntity.setEntryId(bean.getEntryId());
        decResultEntity.setNote(bean.getNote());
        decResultEntity.setDeclPort(bean.getCustomMaster());
        decResultEntity.setdDate(DateUtil.formatDateTime(bean.getdDate()));
        decResultEntity.setNoticeDate(DateUtil.formatDateTime(bean.getNoticeDate()));
        decResultEntity.setIeDate(DateUtil.formatDateTime(bean.getiEDate()));
        decResultEntity.setGrossWt(DoubleUtil.str2Double(bean.getGrossWt()));
        decResultEntity.setNetWt(DoubleUtil.str2Double(bean.getNetWt()));
        decResultEntity.setPackNo(Integer.valueOf(bean.getPackNo()));
        return decResultEntity;
    }

    private static List<DecListEntity> convertList(List<JsonDecListBean> list) {
        List<DecListEntity> listEntities = new ArrayList<>();
        if (!CollectionUtils.isEmpty(list)) {
            list.forEach(item -> listEntities.add(convertListEntity(item)));
        }
        return listEntities;
    }

    private static DecListEntity convertListEntity(JsonDecListBean jsonDecListBean) {
        if (jsonDecListBean == null) {
            return null;
        }
        DecListEntity decListEntity = new DecListEntity();
        decListEntity.setEntryId(jsonDecListBean.getEntryId());
        decListEntity.setgNo(Integer.valueOf(jsonDecListBean.getgNo()));
        decListEntity.setCodeTs(jsonDecListBean.getCodeTs());
        decListEntity.setContrItem(jsonDecListBean.getContrItem());
        decListEntity.setDestinationCountry(jsonDecListBean.getDestinationCountry());
        decListEntity.setDistrictCode(jsonDecListBean.getDistrictCode());
        decListEntity.setDutyMode(jsonDecListBean.getDutyMode());
        decListEntity.setgModel(jsonDecListBean.getgModel());
        decListEntity.setgName(jsonDecListBean.getgName());
        decListEntity.setgQty(DoubleUtil.str2Double(jsonDecListBean.getgQty()));
        decListEntity.setgUnit(jsonDecListBean.getgUnit());
        decListEntity.setFirstQty(DoubleUtil.str2Double(jsonDecListBean.getQty1()));
        decListEntity.setFirstUnit(jsonDecListBean.getUnit1());
        decListEntity.setSecondQty(DoubleUtil.str2Double(jsonDecListBean.getQty2()));
        decListEntity.setSecondUnit(jsonDecListBean.getUnit2());
        decListEntity.setDeclPrice(DoubleUtil.str2Double(jsonDecListBean.getDeclPrice()));
        decListEntity.setDeclTotal(DoubleUtil.str2Double(jsonDecListBean.getDeclTotal()));
        decListEntity.setOriginCountry(jsonDecListBean.getCusOriginCountry());
        decListEntity.setGoodsAttr(jsonDecListBean.getGoodsAttr());
        decListEntity.setPurpose(jsonDecListBean.getPurpose());
        decListEntity.setTradeCurr(jsonDecListBean.getTradeCurr());
        return decListEntity;
    }


    private static DecHeadEntity convertHead(JsonDecHeadBean decBean) {
        if (decBean == null) {
            return null;
        }
        DecHeadEntity decHeadEntity = new DecHeadEntity();
        decHeadEntity.setEntryId(decBean.getEntryId());
        decHeadEntity.setAgentCode(decBean.getAgentCode());
        decHeadEntity.setAgentName(decBean.getAgentName());
        decHeadEntity.setAgentCodeScc(decBean.getAgentScc());
        decHeadEntity.setDistinatePort(decBean.getArrivPortCode());
        decHeadEntity.setBillNo(decBean.getBillNo());
        decHeadEntity.setEntyPortCode(decBean.getCiqEntyPortCode());

        //decHeadEntity.setTradeCountry(decBean.getCiqTradeCountryCode());
        decHeadEntity.setTradeCountry(decBean.getCusTradeCountry());

        decHeadEntity.setTrafMode(decBean.getCiqTrafMode());
        decHeadEntity.setContrNo(decBean.getContrNo());
        decHeadEntity.setCustomMaster(decBean.getCustomMaster());
        String ciqIEFlag = decBean.getCusIEFlag();
        decHeadEntity.setOverseasConsignorEname(decBean.getConsignorEname());
        decHeadEntity.setOverseasConsigneeEname(decBean.getConsigneeEname());
        decHeadEntity.setVoyageNo(decBean.getCiqVoyageNo());
        decHeadEntity.setContaCount(Integer.valueOf(decBean.getContaCount()));

        if ("I".equals(ciqIEFlag)) {
            decHeadEntity.setTradeCode(decBean.getRcvgdTradeCode());
            decHeadEntity.setTradeCoScc(decBean.getRcvgdTradeScc());
            decHeadEntity.setTradeName(decBean.getConsigneeCname());
        } else if ("E".equals(ciqIEFlag)) {
            decHeadEntity.setTradeCode(decBean.getCnsnTradeCode());
            decHeadEntity.setTradeCoScc(decBean.getCnsnTradeScc());
            decHeadEntity.setTradeName(decBean.getConsignorCname());
        }
        decHeadEntity.setiEFlag(ciqIEFlag);
        decHeadEntity.setSeqNo(decBean.getCusCiqNo());
        decHeadEntity.setCutMode(decBean.getCutMode());
        decHeadEntity.setTradeAreaCode(decBean.getCusTradeNationCode());
        decHeadEntity.setdDate(DateUtil.format(decBean.getdDate()));
        decHeadEntity.setDespPortCode(decBean.getDespPortCode());
        decHeadEntity.setDistinatePort(decBean.getDistinatePort());
        decHeadEntity.setEdiId(decBean.getEdiId());
        decHeadEntity.setEdiRemark(decBean.getEdiRemark());
        decHeadEntity.setEdiRemark2(decBean.getEdiRemark2());
        decHeadEntity.setEntryType(decBean.getEntryType());
        decHeadEntity.setGoodsPlace(decBean.getGoodsPlace());
        decHeadEntity.setGrossWet(DoubleUtil.str2Double(decBean.getGrossWt()));
        decHeadEntity.setiEDate(DateUtil.format(decBean.getiEDate()));
        decHeadEntity.setiEPort(decBean.getiEPort());
        decHeadEntity.setInputerName(decBean.getInputErName());
        decHeadEntity.setManualNo(decBean.getManualNo());
        decHeadEntity.setMarkNo(decBean.getMarkNo());
        decHeadEntity.setNetWt(DoubleUtil.str2Double(decBean.getNetWt()));
        decHeadEntity.setNoteS(decBean.getNoteS());
        decHeadEntity.setOtherCurr(decBean.getOtherCurr());
        decHeadEntity.setOtherMark(decBean.getOtherMark());
        decHeadEntity.setOtherRate(DoubleUtil.str2Double(decBean.getOtherRate()));
        decHeadEntity.setOwnerCode(decBean.getOwnerCode());
        decHeadEntity.setOwnerName(decBean.getOwnerName());
        decHeadEntity.setOwnerCodeScc(decBean.getOwnerScc());
        decHeadEntity.setPackNo(Integer.valueOf(decBean.getPackNo()));
        decHeadEntity.setPreEntryId(decBean.getPreEntryId());
        decHeadEntity.setPromisItems(decBean.getPromiseItems());
        decHeadEntity.setSpecDeclFlag(decBean.getSpecDeclFlag());
        decHeadEntity.setTradeMode(decBean.getTradeModeCode());
        decHeadEntity.setTrafName(decBean.getTrafName());
        decHeadEntity.setTransMode(decBean.getTransMode());
        decHeadEntity.setTypistNo(decBean.getTypistNo());
        decHeadEntity.setWrapType(decBean.getWrapType());
        decHeadEntity.setOverseasConsignorCname(decBean.getConsignorCname());
        decHeadEntity.setFeeMark(decBean.getFeeMark());
        decHeadEntity.setFeeCurr(decBean.getFeeCurr());
        decHeadEntity.setFeeRate(decBean.getFeeRate());
        decHeadEntity.setInsurMark(decBean.getInsurMark());
        decHeadEntity.setInsurCurr(decBean.getInsurCurr());
        decHeadEntity.setInsurRate(decBean.getInsurRate());
        decHeadEntity.setModifyDate(DateUtil.getCurrentDate());
        return decHeadEntity;

    }
}
