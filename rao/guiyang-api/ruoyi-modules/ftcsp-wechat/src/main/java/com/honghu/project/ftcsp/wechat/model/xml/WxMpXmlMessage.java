package com.honghu.project.ftcsp.wechat.model.xml;


import com.honghu.project.ftcsp.wechat.model.xml.util.*;
import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamConverter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.InputStream;
import java.io.Serializable;

/**
 * @Author: wizard
 * @Time: 2019/11/25 13:19
 * @Version: 1.0
 * @E-mail: it.wizard@foxmail.com
 * @remark:
 */

@XStreamAlias("xml")
public class WxMpXmlMessage implements Serializable {

    private static final long serialVersionUID = -3586245291677274914L;
    @XStreamAlias("ToUserName")
    @XStreamConverter(XStreamCDataConverter.class)
    private String toUser;
    @XStreamAlias("FromUserName")
    @XStreamConverter(XStreamCDataConverter.class)
    private String fromUser;
    @XStreamAlias("CreateTime")
    private Long createTime;
    @XStreamAlias("MsgType")
    @XStreamConverter(XStreamCDataConverter.class)
    private String msgType;
    @XStreamAlias("Content")
    @XStreamConverter(XStreamCDataConverter.class)
    private String content;
    @XStreamAlias("MenuId")
    private Long menuId;
    @XStreamAlias("MsgId")
    private Long msgId;
    @XStreamAlias("PicUrl")
    @XStreamConverter(XStreamCDataConverter.class)
    private String picUrl;
    @XStreamAlias("MediaId")
    @XStreamConverter(XStreamCDataConverter.class)
    private String mediaId;
    @XStreamAlias("Format")
    @XStreamConverter(XStreamCDataConverter.class)
    private String format;
    @XStreamAlias("ThumbMediaId")
    @XStreamConverter(XStreamCDataConverter.class)
    private String thumbMediaId;
    @XStreamAlias("Location_X")
    private Double locationX;
    @XStreamAlias("Location_Y")
    private Double locationY;
    @XStreamAlias("Scale")
    private Double scale;
    @XStreamAlias("Label")
    @XStreamConverter(XStreamCDataConverter.class)
    private String label;
    @XStreamAlias("Title")
    @XStreamConverter(XStreamCDataConverter.class)
    private String title;
    @XStreamAlias("Description")
    @XStreamConverter(XStreamCDataConverter.class)
    private String description;
    @XStreamAlias("Url")
    @XStreamConverter(XStreamCDataConverter.class)
    private String url;
    @XStreamAlias("Event")
    @XStreamConverter(XStreamCDataConverter.class)
    private String event;
    @XStreamAlias("EventKey")
    @XStreamConverter(XStreamCDataConverter.class)
    private String eventKey;
    @XStreamAlias("Ticket")
    @XStreamConverter(XStreamCDataConverter.class)
    private String ticket;
    @XStreamAlias("Latitude")
    private Double latitude;
    @XStreamAlias("Longitude")
    private Double longitude;
    @XStreamAlias("Precision")
    private Double precision;
    @XStreamAlias("Recognition")
    @XStreamConverter(XStreamCDataConverter.class)
    private String recognition;
    @XStreamAlias("Status")
    @XStreamConverter(XStreamCDataConverter.class)
    private String status;
    @XStreamAlias("TotalCount")
    private Integer totalCount;
    @XStreamAlias("FilterCount")
    private Integer filterCount;
    @XStreamAlias("SentCount")
    private Integer sentCount;
    @XStreamAlias("ErrorCount")
    private Integer errorCount;
    @XStreamAlias("KfAccount")
    private String kfAccount;
    @XStreamAlias("ToKfAccount")
    private String toKfAccount;
    @XStreamAlias("FromKfAccount")
    private String fromKfAccount;
    @XStreamAlias("CardId")
    @XStreamConverter(XStreamCDataConverter.class)
    private String cardId;
    @XStreamAlias("FriendUserName")
    @XStreamConverter(XStreamCDataConverter.class)
    private String friendUserName;
    @XStreamAlias("IsGiveByFriend")
    private Integer isGiveByFriend;
    @XStreamAlias("UserCardCode")
    @XStreamConverter(XStreamCDataConverter.class)
    private String userCardCode;
    @XStreamAlias("OldUserCardCode")
    @XStreamConverter(XStreamCDataConverter.class)
    private String oldUserCardCode;
    @XStreamAlias("OuterId")
    private Integer outerId;
    @XStreamAlias("IsRestoreMemberCard")
    private String isRestoreMemberCard;
    @XStreamAlias("OuterStr")
    private String outerStr;
    @XStreamAlias("IsReturnBack")
    private String isReturnBack;
    @XStreamAlias("IsChatRoom")
    private String isChatRoom;
    @XStreamAlias("ConsumeSource")
    private String consumeSource;
    @XStreamAlias("LocationName")
    private String locationName;
    @XStreamAlias("StaffOpenId")
    private String staffOpenId;
    @XStreamAlias("VerifyCode")
    private String verifyCode;
    @XStreamAlias("RemarkAmount")
    private String remarkAmount;
    @XStreamAlias("Detail")
    private String detail;
    @XStreamAlias("ModifyBonus")
    private String modifyBonus;
    @XStreamAlias("ModifyBalance")
    private String modifyBalance;
    @XStreamAlias("TransId")
    private String transId;
    @XStreamAlias("LocationId")
    private String locationId;
    @XStreamAlias("Fee")
    private String fee;
    @XStreamAlias("OriginalFee")
    private String originalFee;
    @XStreamAlias("ScanCodeInfo")
    private ScanCodeInfo scanCodeInfo = new ScanCodeInfo();
    @XStreamAlias("SendPicsInfo")
    private SendPicsInfo sendPicsInfo = new SendPicsInfo();
    @XStreamAlias("SendLocationInfo")
    private SendLocationInfo sendLocationInfo = new SendLocationInfo();
    @XStreamAlias("RefuseReason")
    private String refuseReason;
    @XStreamAlias("IsRecommendByFriend")
    private String isRecommendByFriend;
    @XStreamAlias("PayFinishTime")
    private String payFinishTime;
    @XStreamAlias("CreateOrderTime")
    private String createOrderTime;
    @XStreamAlias("Desc")
    private String desc;
    @XStreamAlias("FreeCoinCount")
    private String freeCoinCount;
    @XStreamAlias("PayCoinCount")
    private String payCoinCount;
    @XStreamAlias("RefundFreeCoinCount")
    private String refundFreeCoinCount;
    @XStreamAlias("RefundPayCoinCount")
    private String refundPayCoinCount;
    @XStreamAlias("OrderType")
    private String orderType;
    @XStreamAlias("Memo")
    private String memo;
    @XStreamAlias("ReceiptInfo")
    private String receiptInfo;
    @XStreamAlias("UniqId")
    private String storeUniqId;
    @XStreamAlias("PoiId")
    private String poiId;
    @XStreamAlias("Result")
    private String result;
    @XStreamAlias("msg")
    private String msg;
    @XStreamAlias("ExpiredTime")
    private Long expiredTime;
    @XStreamAlias("FailTime")
    private Long failTime;
    @XStreamAlias("FailReason")
    private String failReason;
    @XStreamAlias("OrderId")
    @XStreamConverter(XStreamCDataConverter.class)
    private String orderId;
    @XStreamAlias("OrderStatus")
    private String orderStatus;
    @XStreamAlias("ProductId")
    @XStreamConverter(XStreamCDataConverter.class)
    private String productId;
    @XStreamAlias("SkuInfo")
    @XStreamConverter(XStreamCDataConverter.class)
    private String skuInfo;
    @XStreamAlias("DeviceType")
    @XStreamConverter(XStreamCDataConverter.class)
    private String deviceType;
    @XStreamAlias("DeviceID")
    @XStreamConverter(XStreamCDataConverter.class)
    private String deviceId;
    @XStreamAlias("OpenID")
    @XStreamConverter(XStreamCDataConverter.class)
    private String openId;
    @XStreamAlias("HardWare")
    private HardWare hardWare = new HardWare();
    @XStreamAlias("OpType")
    private Integer opType;
    @XStreamAlias("DeviceStatus")
    private Integer deviceStatus;

    public static WxMpXmlMessage fromXml(String xml) {
        xml = xml.replace("</PicList><PicList>", "");
        return (WxMpXmlMessage) XStreamTransformer.fromXml(WxMpXmlMessage.class, xml);
    }

    public static WxMpXmlMessage fromXml(InputStream is) {
        return (WxMpXmlMessage) XStreamTransformer.fromXml(WxMpXmlMessage.class, is);
    }


    public String getMsgType() {
        return this.msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }

    public WxMpXmlMessage() {
    }

    public String getToUser() {
        return this.toUser;
    }

    public String getFromUser() {
        return this.fromUser;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public String getContent() {
        return this.content;
    }

    public Long getMenuId() {
        return this.menuId;
    }

    public Long getMsgId() {
        return this.msgId;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public String getMediaId() {
        return this.mediaId;
    }

    public String getFormat() {
        return this.format;
    }

    public String getThumbMediaId() {
        return this.thumbMediaId;
    }

    public Double getLocationX() {
        return this.locationX;
    }

    public Double getLocationY() {
        return this.locationY;
    }

    public Double getScale() {
        return this.scale;
    }

    public String getLabel() {
        return this.label;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getUrl() {
        return this.url;
    }

    public String getEvent() {
        return this.event;
    }

    public String getEventKey() {
        return this.eventKey;
    }

    public String getTicket() {
        return this.ticket;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public Double getPrecision() {
        return this.precision;
    }

    public String getRecognition() {
        return this.recognition;
    }

    public String getStatus() {
        return this.status;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public Integer getFilterCount() {
        return this.filterCount;
    }

    public Integer getSentCount() {
        return this.sentCount;
    }

    public Integer getErrorCount() {
        return this.errorCount;
    }

    public String getKfAccount() {
        return this.kfAccount;
    }

    public String getToKfAccount() {
        return this.toKfAccount;
    }

    public String getFromKfAccount() {
        return this.fromKfAccount;
    }

    public String getCardId() {
        return this.cardId;
    }

    public String getFriendUserName() {
        return this.friendUserName;
    }

    public Integer getIsGiveByFriend() {
        return this.isGiveByFriend;
    }

    public String getUserCardCode() {
        return this.userCardCode;
    }

    public String getOldUserCardCode() {
        return this.oldUserCardCode;
    }

    public Integer getOuterId() {
        return this.outerId;
    }

    public String getIsRestoreMemberCard() {
        return this.isRestoreMemberCard;
    }

    public String getOuterStr() {
        return this.outerStr;
    }

    public String getIsReturnBack() {
        return this.isReturnBack;
    }

    public String getIsChatRoom() {
        return this.isChatRoom;
    }

    public String getConsumeSource() {
        return this.consumeSource;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public String getStaffOpenId() {
        return this.staffOpenId;
    }

    public String getVerifyCode() {
        return this.verifyCode;
    }

    public String getRemarkAmount() {
        return this.remarkAmount;
    }

    public String getDetail() {
        return this.detail;
    }

    public String getModifyBonus() {
        return this.modifyBonus;
    }

    public String getModifyBalance() {
        return this.modifyBalance;
    }

    public String getTransId() {
        return this.transId;
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getFee() {
        return this.fee;
    }

    public String getOriginalFee() {
        return this.originalFee;
    }

    public ScanCodeInfo getScanCodeInfo() {
        return this.scanCodeInfo;
    }

    public SendPicsInfo getSendPicsInfo() {
        return this.sendPicsInfo;
    }

    public SendLocationInfo getSendLocationInfo() {
        return this.sendLocationInfo;
    }

    public String getRefuseReason() {
        return this.refuseReason;
    }

    public String getIsRecommendByFriend() {
        return this.isRecommendByFriend;
    }

    public String getPayFinishTime() {
        return this.payFinishTime;
    }

    public String getCreateOrderTime() {
        return this.createOrderTime;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getFreeCoinCount() {
        return this.freeCoinCount;
    }

    public String getPayCoinCount() {
        return this.payCoinCount;
    }

    public String getRefundFreeCoinCount() {
        return this.refundFreeCoinCount;
    }

    public String getRefundPayCoinCount() {
        return this.refundPayCoinCount;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public String getMemo() {
        return this.memo;
    }

    public String getReceiptInfo() {
        return this.receiptInfo;
    }

    public String getStoreUniqId() {
        return this.storeUniqId;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public String getResult() {
        return this.result;
    }

    public String getMsg() {
        return this.msg;
    }

    public Long getExpiredTime() {
        return this.expiredTime;
    }

    public Long getFailTime() {
        return this.failTime;
    }

    public String getFailReason() {
        return this.failReason;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getOrderStatus() {
        return this.orderStatus;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getSkuInfo() {
        return this.skuInfo;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getOpenId() {
        return this.openId;
    }

    public HardWare getHardWare() {
        return this.hardWare;
    }

    public Integer getOpType() {
        return this.opType;
    }

    public Integer getDeviceStatus() {
        return this.deviceStatus;
    }

    public void setToUser(String toUser) {
        this.toUser = toUser;
    }

    public void setFromUser(String fromUser) {
        this.fromUser = fromUser;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setMenuId(Long menuId) {
        this.menuId = menuId;
    }

    public void setMsgId(Long msgId) {
        this.msgId = msgId;
    }

    public void setPicUrl(String picUrl) {
        this.picUrl = picUrl;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public void setThumbMediaId(String thumbMediaId) {
        this.thumbMediaId = thumbMediaId;
    }

    public void setLocationX(Double locationX) {
        this.locationX = locationX;
    }

    public void setLocationY(Double locationY) {
        this.locationY = locationY;
    }

    public void setScale(Double scale) {
        this.scale = scale;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public void setEventKey(String eventKey) {
        this.eventKey = eventKey;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public void setPrecision(Double precision) {
        this.precision = precision;
    }

    public void setRecognition(String recognition) {
        this.recognition = recognition;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public void setFilterCount(Integer filterCount) {
        this.filterCount = filterCount;
    }

    public void setSentCount(Integer sentCount) {
        this.sentCount = sentCount;
    }

    public void setErrorCount(Integer errorCount) {
        this.errorCount = errorCount;
    }

    public void setKfAccount(String kfAccount) {
        this.kfAccount = kfAccount;
    }

    public void setToKfAccount(String toKfAccount) {
        this.toKfAccount = toKfAccount;
    }

    public void setFromKfAccount(String fromKfAccount) {
        this.fromKfAccount = fromKfAccount;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public void setFriendUserName(String friendUserName) {
        this.friendUserName = friendUserName;
    }

    public void setIsGiveByFriend(Integer isGiveByFriend) {
        this.isGiveByFriend = isGiveByFriend;
    }

    public void setUserCardCode(String userCardCode) {
        this.userCardCode = userCardCode;
    }

    public void setOldUserCardCode(String oldUserCardCode) {
        this.oldUserCardCode = oldUserCardCode;
    }

    public void setOuterId(Integer outerId) {
        this.outerId = outerId;
    }

    public void setIsRestoreMemberCard(String isRestoreMemberCard) {
        this.isRestoreMemberCard = isRestoreMemberCard;
    }

    public void setOuterStr(String outerStr) {
        this.outerStr = outerStr;
    }

    public void setIsReturnBack(String isReturnBack) {
        this.isReturnBack = isReturnBack;
    }

    public void setIsChatRoom(String isChatRoom) {
        this.isChatRoom = isChatRoom;
    }

    public void setConsumeSource(String consumeSource) {
        this.consumeSource = consumeSource;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public void setStaffOpenId(String staffOpenId) {
        this.staffOpenId = staffOpenId;
    }

    public void setVerifyCode(String verifyCode) {
        this.verifyCode = verifyCode;
    }

    public void setRemarkAmount(String remarkAmount) {
        this.remarkAmount = remarkAmount;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public void setModifyBonus(String modifyBonus) {
        this.modifyBonus = modifyBonus;
    }

    public void setModifyBalance(String modifyBalance) {
        this.modifyBalance = modifyBalance;
    }

    public void setTransId(String transId) {
        this.transId = transId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public void setFee(String fee) {
        this.fee = fee;
    }

    public void setOriginalFee(String originalFee) {
        this.originalFee = originalFee;
    }

    public void setScanCodeInfo(ScanCodeInfo scanCodeInfo) {
        this.scanCodeInfo = scanCodeInfo;
    }

    public void setSendPicsInfo(SendPicsInfo sendPicsInfo) {
        this.sendPicsInfo = sendPicsInfo;
    }

    public void setSendLocationInfo(SendLocationInfo sendLocationInfo) {
        this.sendLocationInfo = sendLocationInfo;
    }

    public void setRefuseReason(String refuseReason) {
        this.refuseReason = refuseReason;
    }

    public void setIsRecommendByFriend(String isRecommendByFriend) {
        this.isRecommendByFriend = isRecommendByFriend;
    }

    public void setPayFinishTime(String payFinishTime) {
        this.payFinishTime = payFinishTime;
    }

    public void setCreateOrderTime(String createOrderTime) {
        this.createOrderTime = createOrderTime;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setFreeCoinCount(String freeCoinCount) {
        this.freeCoinCount = freeCoinCount;
    }

    public void setPayCoinCount(String payCoinCount) {
        this.payCoinCount = payCoinCount;
    }

    public void setRefundFreeCoinCount(String refundFreeCoinCount) {
        this.refundFreeCoinCount = refundFreeCoinCount;
    }

    public void setRefundPayCoinCount(String refundPayCoinCount) {
        this.refundPayCoinCount = refundPayCoinCount;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public void setReceiptInfo(String receiptInfo) {
        this.receiptInfo = receiptInfo;
    }

    public void setStoreUniqId(String storeUniqId) {
        this.storeUniqId = storeUniqId;
    }

    public void setPoiId(String poiId) {
        this.poiId = poiId;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setExpiredTime(Long expiredTime) {
        this.expiredTime = expiredTime;
    }

    public void setFailTime(Long failTime) {
        this.failTime = failTime;
    }

    public void setFailReason(String failReason) {
        this.failReason = failReason;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setSkuInfo(String skuInfo) {
        this.skuInfo = skuInfo;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public void setHardWare(HardWare hardWare) {
        this.hardWare = hardWare;
    }

    public void setOpType(Integer opType) {
        this.opType = opType;
    }

    public void setDeviceStatus(Integer deviceStatus) {
        this.deviceStatus = deviceStatus;
    }



}
