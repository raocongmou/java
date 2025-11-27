package com.project.etp.hongye.vo;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 13:53
 * @Description: TODO
 * @Version 1.0
 ***/
public class PageConditionVo {

    private Long pageSize;
    private Long pageNum;
    private String pageSort;
    private String sortType;




    public PageConditionVo() {
    }

    public String getSortType() {
        return sortType;
    }

    public void setSortType(String sortType) {
        this.sortType = sortType;
    }

    public String getPageSort() {
        return pageSort;
    }

    public void setPageSort(String pageSort) {
        this.pageSort = pageSort;
    }

    public Long getPageSize() {
        return pageSize;
    }

    public void setPageSize(Long pageSize) {
        this.pageSize = pageSize;
    }

    public Long getPageNum() {
        return pageNum;
    }

    public void setPageNum(Long pageNum) {
        this.pageNum = pageNum;
    }

}
