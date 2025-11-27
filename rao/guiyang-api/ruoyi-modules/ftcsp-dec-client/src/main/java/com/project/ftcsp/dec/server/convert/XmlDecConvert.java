package com.project.ftcsp.dec.server.convert;

import com.project.ftcsp.dec.server.entity.DecContainerEntity;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.entity.DecListEntity;
import com.project.ftcsp.dec.server.model.xml.*;
import com.project.ftcsp.dec.server.util.DateUtil;
import com.project.ftcsp.dec.server.util.DoubleUtil;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 20:24
 * @Description: TODO
 * @Version 1.0
 ***/
public class XmlDecConvert {

    public static DecHeadEntity convert(DecMessage decMessage) {
        DecHeadEntity decHeadEntity = convertHead(decMessage);
        List<DecListItemType> decList = decMessage.getDecLists().getDecList();
        decHeadEntity.setItemDetails(convertList(decList));
        List<DecContainerType> container = decMessage.getDecContainers().getContainer();
        decHeadEntity.setItemContainers(convertContainerList(container));
        return decHeadEntity;
    }

    private static List<DecContainerEntity> convertContainerList(List<DecContainerType> container) {
        List<DecContainerEntity> decContainerEntities = new ArrayList<>();
        if (!CollectionUtils.isEmpty(container)) {
            container.forEach(item -> decContainerEntities.add(convertContainer(item)));
        }
        return decContainerEntities;
    }

    private static DecContainerEntity convertContainer(DecContainerType containerType) {
        DecContainerEntity decContainerEntity = new DecContainerEntity();
        decContainerEntity.setContainerId(containerType.getContainerId());
        decContainerEntity.setContainerMd(containerType.getContainerMd());
        decContainerEntity.setGoodsNo(containerType.getGoodsNo());
        decContainerEntity.setLclFlag(containerType.getLclFlag());
        decContainerEntity.setGoodsContaWt(DoubleUtil.str2Double(containerType.getGoodsContaWt()));
        decContainerEntity.setContainerWt(DoubleUtil.str2Double(containerType.getContainerWt()));
        return decContainerEntity;
    }

    private static List<DecListEntity> convertList(List<DecListItemType> decList) {
        List<DecListEntity> entities = new ArrayList<>();
        if (!CollectionUtils.isEmpty(decList)) {
            decList.forEach(item -> entities.add(convertListEntity(item)));
        }
        return entities;
    }

    private static DecListEntity convertListEntity(DecListItemType decListItemType) {
        DecListEntity decListEntity = new DecListEntity();
        decListEntity.setClassMark(decListItemType.getClassMark());
        decListEntity.setCodeTs(decListItemType.getCodeTS());
        decListEntity.setContrItem(decListItemType.getContrItem());
        decListEntity.setDeclPrice(DoubleUtil.str2Double(decListItemType.getDeclPrice()));
        decListEntity.setDutyMode(decListItemType.getDutyMode());
        decListEntity.setFactor(DoubleUtil.str2Double(decListItemType.getFactor()));
        decListEntity.setgModel(decListItemType.getGModel());
        decListEntity.setgName(decListItemType.getGName());
        decListEntity.setgNo(Integer.valueOf(decListItemType.getGNo()));
        decListEntity.setOriginCountry(decListItemType.getOriginCountry());
        decListEntity.setTradeCurr(decListItemType.getTradeCurr());
        decListEntity.setDeclTotal(DoubleUtil.str2Double(decListItemType.getDeclTotal()));
        decListEntity.setgQty(DoubleUtil.str2Double(decListItemType.getGQty()));
        decListEntity.setFirstQty(DoubleUtil.str2Double(decListItemType.getFirstQty()));
        decListEntity.setSecondQty(DoubleUtil.str2Double(decListItemType.getSecondQty()));
        decListEntity.setgUnit(decListItemType.getGUnit());
        decListEntity.setFirstUnit(decListItemType.getFirstUnit());
        decListEntity.setSecondUnit(decListItemType.getSecondUnit());
        decListEntity.setUseTo(decListItemType.getUseTo());
        decListEntity.setWorkUsd(DoubleUtil.str2Double(decListItemType.getWorkUsd()));
        decListEntity.setExgNo(decListItemType.getExgNo());
        decListEntity.setExgVersion(decListItemType.getExgVersion());
        decListEntity.setDestinationCountry(decListItemType.getDestinationCountry());
        decListEntity.setCiqCode(decListItemType.getCiqCode());
        decListEntity.setDeclGoodsEname(decListItemType.getDeclGoodsEname());
        decListEntity.setOrigPlaceCode(decListItemType.getOrigPlaceCode());
        decListEntity.setPurpose(decListItemType.getPurpose());
        decListEntity.setProdValidDt(decListItemType.getProdValidDt());
        decListEntity.setProdQgp(decListItemType.getProdQgp());
        decListEntity.setGoodsAttr(decListItemType.getGoodsAttr());
        decListEntity.setStuff(decListItemType.getStuff());
        decListEntity.setUnCode(decListItemType.getUncode());
        decListEntity.setDangName(decListItemType.getDangName());
        decListEntity.setDangPackType(decListItemType.getDangPackType());
        decListEntity.setDangPackSpec(decListItemType.getDangPackSpec());
        decListEntity.setEngManEntCnm(decListItemType.getEngManEntCnm());
        decListEntity.setNoDangFlag(decListItemType.getNoDangFlag());
        decListEntity.setDestCode(decListItemType.getDestCode());
//        decListEntity.setGoodsSpec(decListItemType.getGoodsSpec());
//        decListEntity.setGoodsModel(decListItemType.getGoodsModel());
//        decListEntity.setGoodsBrand(decListItemType.getGoodsBrand());
//        decListEntity.setProduceDate(decListItemType.getProduceDate());
//        decListEntity.setProdBatchNo(decListItemType.getProdBatchNo());
        decListEntity.setDistrictCode(decListItemType.getDistrictCode());
        decListEntity.setCiqName(decListItemType.getCiqName());
//        decListEntity.setg(decListItemType.getDecGoodsLimits());
//        decListEntity.setM(decListItemType.getMnufctrRegNo());
        decListEntity.setMnufctrRegName(decListItemType.getMnufctrRegName());
        return decListEntity;
    }


    private static DecHeadEntity convertHead(DecMessage decMessage) {

        DecHeadType decHeadType = decMessage.getDecHead();
        DecHeadEntity decHeadEntity = new DecHeadEntity();
        DecFreeTxtType decFreeTxt = decMessage.getDecFreeTxt();
        if (decFreeTxt != null) {
            String voyNo = decFreeTxt.getVoyNo();
            decHeadEntity.setVoyageNo(voyNo);
        }
        decHeadEntity.setSeqNo(decHeadType.getSeqNo());
        decHeadEntity.setiEFlag(decHeadType.getIEFlag());
        decHeadEntity.setType(decHeadType.getType());
        decHeadEntity.setAgentCode(decHeadType.getAgentCode());
        decHeadEntity.setAgentName(decHeadType.getAgentName());
        decHeadEntity.setApprNo(decHeadType.getApprNo());
        decHeadEntity.setBillNo(decHeadType.getBillNo());
        decHeadEntity.setContrNo(decHeadType.getContrNo());
        decHeadEntity.setCustomMaster(decHeadType.getCustomMaster());
        decHeadEntity.setCutMode(decHeadType.getCutMode());
        decHeadEntity.setDistinatePort(decHeadType.getDistinatePort());
        decHeadEntity.setFeeCurr(decHeadType.getFeeCurr());
        decHeadEntity.setFeeMark(decHeadType.getFeeMark());
        decHeadEntity.setFeeRate(DoubleUtil.str2Double(decHeadType.getFeeRate()));
        decHeadEntity.setGrossWet(DoubleUtil.str2Double(decHeadType.getGrossWet()));
        decHeadEntity.setiEDate(DateUtil.str2Date(decHeadType.getIEDate()));
        decHeadEntity.setiEPort(decHeadType.getIEPort());
//        decHeadEntity.setiEDate(DateUtil.str2Date(decHeadType.getIEDate()));
        decHeadEntity.setInsurCurr(decHeadType.getInsurCurr());
        decHeadEntity.setInsurMark(decHeadType.getInsurMark());
        decHeadEntity.setInsurRate(DoubleUtil.str2Double(decHeadType.getInsurRate()));
        decHeadEntity.setLicenseNo(decHeadType.getLicenseNo());
        decHeadEntity.setManualNo(decHeadType.getManualNo());
        decHeadEntity.setContaCount(Integer.valueOf(decHeadType.getContaCount()));
        decHeadEntity.setNetWt(DoubleUtil.str2Double(decHeadType.getNetWt()));
        decHeadEntity.setNoteS(decHeadType.getNoteS());
        decHeadEntity.setOtherCurr(decHeadType.getOtherCurr());
        decHeadEntity.setOtherMark(decHeadType.getOtherMark());
        decHeadEntity.setOtherRate(DoubleUtil.str2Double(decHeadType.getOtherRate()));
        decHeadEntity.setOwnerCode(decHeadType.getOwnerCode());
        decHeadEntity.setOwnerName(decHeadType.getOwnerName());
        decHeadEntity.setPackNo(Integer.valueOf(decHeadType.getPackNo()));
        decHeadEntity.setTradeCode(decHeadType.getTradeCode());
        decHeadEntity.setTradeCountry(decHeadType.getTradeCountry());
        decHeadEntity.setTradeMode(decHeadType.getTradeMode());
        decHeadEntity.setTradeName(decHeadType.getTradeName());
        decHeadEntity.setTrafMode(decHeadType.getTrafMode());
        decHeadEntity.setTrafName(decHeadType.getTrafName());
        decHeadEntity.setTransMode(decHeadType.getTransMode());
        decHeadEntity.setWrapType(decHeadType.getWrapType());
        decHeadEntity.setEntryId(decHeadType.getEntryId());
        decHeadEntity.setPreEntryId(decHeadType.getPreEntryId());
        decHeadEntity.setEdiId(decHeadType.getEdiId());
        decHeadEntity.setRisk(decHeadType.getRisk());
        decHeadEntity.setCopName(decHeadType.getCopName());
        decHeadEntity.setCopCode(decHeadType.getCopCode());
        decHeadEntity.setEntryType(decHeadType.getEntryType());
        decHeadEntity.setpDate(DateUtil.str2Date(decHeadType.getPDate()));
        decHeadEntity.setTypistNo(decHeadType.getTypistNo());
        decHeadEntity.setInputerName(decHeadType.getInputerName());
        decHeadEntity.setPartenerID(decHeadType.getPartenerID());
        decHeadEntity.setTgdNo(decHeadType.getTgdNo());
        decHeadEntity.setDataSource(decHeadType.getDataSource());
        decHeadEntity.setDeclTrnRel(decHeadType.getDeclTrnRel());
        decHeadEntity.setChkSurety(decHeadType.getChkSurety());
        decHeadEntity.setBillType(decHeadType.getBillType());
        decHeadEntity.setCopCodeScc(decHeadType.getCopCodeScc());
        decHeadEntity.setOwnerCodeScc(decHeadType.getOwnerCodeScc());
        decHeadEntity.setAgentCodeScc(decHeadType.getAgentCodeScc());
        decHeadEntity.setTradeCoScc(decHeadType.getTradeCoScc());
        decHeadEntity.setPromisItems(decHeadType.getPromiseItmes());
        decHeadEntity.setTradeAreaCode(decHeadType.getTradeAreaCode());
        decHeadEntity.setCheckFlow(decHeadType.getCheckFlow());
        decHeadEntity.setTaxAaminMark(decHeadType.getTaxAaminMark());
        decHeadEntity.setMarkNo(decHeadType.getMarkNo());
        decHeadEntity.setDespPortCode(decHeadType.getDespPortCode());
        decHeadEntity.setEntyPortCode(decHeadType.getEntyPortCode());
        decHeadEntity.setGoodsPlace(decHeadType.getGoodsPlace());
        decHeadEntity.setbLNo(decHeadType.getBLNo());
        decHeadEntity.setInspOrgCode(decHeadType.getInspOrgCode());
        decHeadEntity.setSpecDeclFlag(decHeadType.getSpecDeclFlag());
        decHeadEntity.setPurpOrgCode(decHeadType.getPurpOrgCode());
        decHeadEntity.setDespDate(DateUtil.str2Date(decHeadType.getDespDate()));
        decHeadEntity.setCmplDschrgDt(DateUtil.str2Date(decHeadType.getCmplDschrgDt()));
        decHeadEntity.setCorrelationReasonFlag(decHeadType.getCorrelationReasonFlag());
        decHeadEntity.setVsaOrgCode(decHeadType.getVsaOrgCode());
        decHeadEntity.setOrigBoxFlag(decHeadType.getOrigBoxFlag());
        decHeadEntity.setDeclareName(decHeadType.getDeclareName());
        decHeadEntity.setNoOtherPack(decHeadType.getNoOtherPack());
        decHeadEntity.setOrgCode(decHeadType.getOrgCode());
        decHeadEntity.setOverseasConsignorCode(decHeadType.getOverseasConsignorCode());
        decHeadEntity.setOverseasConsignorCname(decHeadType.getOverseasConsignorCname());
        decHeadEntity.setOverseasConsignorEname(decHeadType.getOverseasConsignorEname());
        decHeadEntity.setOverseasConsignorAddr(decHeadType.getOverseasConsignorAddr());
        decHeadEntity.setOverseasConsigneeCode(decHeadType.getOverseasConsigneeCode());
        decHeadEntity.setOverseasConsigneeEname(decHeadType.getOverseasConsigneeEname());
        decHeadEntity.setDomesticConsigneeEname(decHeadType.getDomesticConsigneeEname());
        decHeadEntity.setCorrelationNo(decHeadType.getCorrelationNo());
        decHeadEntity.setEdiRemark2(decHeadType.getEdiRemark2());
        decHeadEntity.setEdiRemark(decHeadType.getEdiRemark());
        decHeadEntity.setTradeCiqCode(decHeadType.getTradeCiqCode());
        decHeadEntity.setOwnerCiqCode(decHeadType.getOwnerCiqCode());
        decHeadEntity.setDeclCiqCode(decHeadType.getDeclCiqCode());
//        decHeadEntity.setContaCount(decHeadType.getContaCount());
        decHeadEntity.setdDate(DateUtil.format(decHeadType.getdDate()));
        return decHeadEntity;

    }
}
