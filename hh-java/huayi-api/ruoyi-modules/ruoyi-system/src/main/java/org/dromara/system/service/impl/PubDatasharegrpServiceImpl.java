package org.dromara.system.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import lombok.RequiredArgsConstructor;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.PubDatasharegrp;
import org.dromara.system.domain.PubDatasharegrpm;
import org.dromara.system.domain.VEmp;
import org.dromara.system.domain.bo.PubDatasharegrpBo;
import org.dromara.system.domain.bo.PubDatasharegrpmBo;
import org.dromara.system.domain.vo.PubDatasharegrpVo;
import org.dromara.system.domain.vo.PubDatasharegrpmVo;
import org.dromara.system.mapper.PubDatasharegrpMapper;
import org.dromara.system.service.IPubDatasharegrpService;
import org.dromara.system.service.IPubDatasharegrpmService;
import org.dromara.system.service.VEmpService;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 共享组Service业务层处理
 *
 * @author Xsx
 * @date 2025-08-26+
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class PubDatasharegrpServiceImpl extends ServiceImpl<PubDatasharegrpMapper, PubDatasharegrp> implements IPubDatasharegrpService {

    private final PubDatasharegrpMapper baseMapper;

    private final IPubDatasharegrpmService pubDatasharegrpmService;
    private final CommFuncServiceImpl commFuncService;

    /**
     * 查询共享组
     *
     * @param sharegrpid 主键
     * @return 共享组
     */
    @Override
    public PubDatasharegrpVo queryById(Long sharegrpid){
        return baseMapper.selectVoById(sharegrpid);
    }

    /**
     * 分页查询共享组列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 共享组分页列表
     */
    @Override
    public TableDataInfo<PubDatasharegrpVo> queryPageList(PubDatasharegrpBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PubDatasharegrp> lqw = buildQueryWrapper(bo);
        Page<PubDatasharegrpVo> result = baseMapper.selectVoPageEx(pageQuery.build(), lqw);
        List<PubDatasharegrpVo> listre = result.getRecords();
        //去除字符串属性的前后空格
        CommTools.clearStrBlank(listre);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的共享组列表
     *
     * @param bo 查询条件
     * @return 共享组列表
     */
    @Override
    public List<PubDatasharegrpVo> queryList(PubDatasharegrpBo bo) {
        LambdaQueryWrapper<PubDatasharegrp> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PubDatasharegrp> buildQueryWrapper(PubDatasharegrpBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PubDatasharegrp> lqw = Wrappers.lambdaQuery();
        lqw.eq(bo.getSharegrpid() != null, PubDatasharegrp::getSharegrpid, bo.getSharegrpid());
        lqw.like(StringUtils.isNotBlank(bo.getSharegrpname()), PubDatasharegrp::getSharegrpname, bo.getSharegrpname());
        lqw.eq(StringUtils.isNotBlank(bo.getRemark()), PubDatasharegrp::getRemark, bo.getRemark());
        lqw.eq(StringUtils.isNotBlank(bo.getControl()), PubDatasharegrp::getControl, bo.getControl());
        lqw.eq(StringUtils.isNotBlank(bo.getDeptflag()), PubDatasharegrp::getDeptflag, bo.getDeptflag());
        lqw.eq(bo.getDeptid() != null, PubDatasharegrp::getDeptid, bo.getDeptid());
        return lqw;
    }

    /**
     * 新增共享组
     *
     * @param bo 共享组
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PubDatasharegrpBo bo) {
        PubDatasharegrp add = MapstructUtils.convert(bo, PubDatasharegrp.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setSharegrpid(add.getSharegrpid());
        }
        return flag;
    }

    /**
     * 修改共享组
     *
     * @param bo 共享组
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PubDatasharegrpBo bo) {
        PubDatasharegrp update = MapstructUtils.convert(bo, PubDatasharegrp.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PubDatasharegrp entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除共享组信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        pubDatasharegrpmService.deleteWithValidByIds(ids, false);
        baseMapper.deleteByIds(ids);
        return  true;
    }

    /**
    * 针对sqlserver的批量插入，原mb的批量插入方法不能用
     * @param PubDatasharegrpBos
     * @return
    */
    @Override
    public boolean insertBatch(List<PubDatasharegrpBo> PubDatasharegrpBos) {
        List<PubDatasharegrp> PubDatasharegrps = BeanUtil.copyToList(PubDatasharegrpBos, PubDatasharegrp.class);
        return baseMapper.saveBatchCom(PubDatasharegrps);
    }

    /**
     * 获取共享组列表
     *
     * @param bo
     * @param pageQuery
     * @return
     */
    @Override
    public TableDataInfo<PubDatasharegrpVo> listForgxzu(PubDatasharegrpBo bo, PageQuery pageQuery) {
        TableDataInfo<PubDatasharegrpVo> res = this.queryPageList(bo, pageQuery);
        CommTools.clearStrBlank(res.getRows());
        return res;
    }


    @Autowired
    private VEmpService vempservice;
    /**
     * 根据成员获取关联的共享组信息
     *
     * @return
     */
    @Override
    public TableDataInfo<PubDatasharegrpVo> grouplistForemp(VEmp vemp, PageQuery pageQuery) {
        //查询用户信息
        LambdaQueryWrapper<VEmp> emplqw = Wrappers.lambdaQuery(VEmp.class);
        emplqw.eq(VEmp::getEmployeeid, vemp.getEmployeeid());
        VEmp emp = vempservice.getOne(emplqw,false);

        if (ObjectUtil.isEmpty( emp)){
            throw new ServiceException("用户不存在");
        }

        //查询当前用户关联的共享组信息
        LambdaQueryWrapper<PubDatasharegrp> lqw = Wrappers.lambdaQuery(PubDatasharegrp.class);

        lqw.apply("pub_datasharegrp.sharegrpid IN ( SELECT grpm.sharegrpid FROM pub_datasharegrpm grpm WHERE grpm.sharedmanid = {0} ) ", emp.getEmployeeid());
        lqw.or().apply("pub_datasharegrp.deptid = {0}", emp.getDeptid());

        Page<PubDatasharegrpVo> respage = baseMapper.selectVoPage(pageQuery.build(), lqw);
        CommTools.clearStrBlank(respage.getRecords());
        return TableDataInfo.build(respage);
    }

    /**
     * 添加共享组
     * @param params
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public PubDatasharegrpBo add(JSONObject params) {
        JSONObject pubDatasharegrp = params.getJSONObject("pubDatasharegrp");
        if (ObjectUtil.isEmpty(pubDatasharegrp)){
            throw new ServiceException("共享组信息不能为空");
        }
        PubDatasharegrpBo pubDatasharegrpBo = BeanUtil.toBean(pubDatasharegrp, PubDatasharegrpBo.class);
        pubDatasharegrpBo.setDeptid(0L);
        pubDatasharegrpBo.setDeptflag("0");
        this.insertByBo(pubDatasharegrpBo);


        pubDatasharegrpmService.addBatch(params,pubDatasharegrpBo);


        return pubDatasharegrpBo;
    }

    @Autowired
    private VEmpService vEmpService;
    /**
     * 编辑共享组
     * @param params
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public PubDatasharegrpBo edit(JSONObject params) {
        JSONObject pubDatasharegrp = params.getJSONObject("pubDatasharegrp");
        if (ObjectUtil.isEmpty(pubDatasharegrp)){
            throw new ServiceException("共享组信息不能为空");
        }
        PubDatasharegrpBo pubDatasharegrpBo = BeanUtil.toBean(pubDatasharegrp, PubDatasharegrpBo.class);
        if (ObjectUtil.isNotEmpty(pubDatasharegrpBo.getSharegrpname()) || ObjectUtil.isNotEmpty(pubDatasharegrpBo.getRemark())){
            this.updateByBo(pubDatasharegrpBo);
        }

        pubDatasharegrpmService.edit(params,pubDatasharegrpBo);

        return pubDatasharegrpBo;
    }

    @Override
    public TableDataInfo<PubDatasharegrpmVo> getListByDeptId(PubDatasharegrpVo pubDatasharegrpVo) {
        List<VEmp> vEmpList = vEmpService.getListByDeptId(pubDatasharegrpVo.getDeptid());
        if (ObjectUtil.isEmpty(vEmpList)){
            return TableDataInfo.build();
        }
        List<PubDatasharegrpmVo> pubDatasharegrpmVos = CollUtil.newArrayList();
        CollUtil.map(vEmpList, vEmp -> {
            PubDatasharegrpmVo temp  = new PubDatasharegrpmVo();
            temp.setEmployeeno(vEmp.getEmployeeno());
            temp.setEmployeename(vEmp.getEmployeename());
            temp.setDeptname(vEmp.getDeptname());
            temp.setRemark(pubDatasharegrpVo.getRemark());
            temp.setSharedmanid(Long.valueOf(vEmp.getEmployeeid()));
            temp.setSharegrpid(pubDatasharegrpVo.getSharegrpid());
            temp.setSharegrpname(pubDatasharegrpVo.getSharegrpname());
            pubDatasharegrpmVos.add(temp);
            return vEmp;
        }, true);

        return TableDataInfo.build(pubDatasharegrpmVos);
    }

    /**
     * 根据成员批量添加共享组
     * @param params
     */
    @Override
    public void addGrpToEmp(JSONObject params) {
        JSONObject pubDatasharegrpm = params.getJSONObject("pubDatasharegrpm");
        if (ObjectUtil.isEmpty(pubDatasharegrpm)){
            throw new ServiceException("请选择共享者");
        }
        PubDatasharegrpmBo pubDatasharegrpmBo = BeanUtil.toBean(pubDatasharegrpm, PubDatasharegrpmBo.class);


        //获取共享组信息
        List<Integer> pubDatasharegrp = params.getJSONObject("pubDatasharegrp").getBeanList("insertRecords", Integer.class);
        if (ObjectUtil.isEmpty(pubDatasharegrp)){
            throw new ServiceException("请选择要添加的共享组");
        }

        List<PubDatasharegrpmBo> pubDatasharegrpmBosInsert = new ArrayList<>();

        for(Integer pubDatasharegrpid: pubDatasharegrp){
            PubDatasharegrpmBo temp = new PubDatasharegrpmBo();
            temp.setSharegrpid(Long.valueOf(pubDatasharegrpid));
            temp.setSharedmanid(pubDatasharegrpmBo.getSharedmanid());
            pubDatasharegrpmBosInsert.add( temp);
        }

        pubDatasharegrpmService.insertBatch(pubDatasharegrpmBosInsert);

    }



    /**
     * 根据成员批量修改共享组
     * @param params
     */
    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
    public void editGrpForEmp(JSONObject params) {
        JSONObject pubDatasharegrpm = params.getJSONObject("pubDatasharegrpm");
        if (ObjectUtil.isEmpty(pubDatasharegrpm)){
            throw new ServiceException("请选择共享者");
        }

        PubDatasharegrpmBo pubDatasharegrpmBo = BeanUtil.toBean(pubDatasharegrpm, PubDatasharegrpmBo.class);

        List<Integer> pubDatasharegrpinsert = params.getJSONObject("pubDatasharegrp").getBeanList("insertRecords", Integer.class);
        if (ObjectUtil.isNotEmpty(pubDatasharegrpinsert)){
            List<PubDatasharegrpmBo> pubDatasharegrpmBosInsert = new ArrayList<>();

            for(Integer pubDatasharegrpid: pubDatasharegrpinsert){
                PubDatasharegrpmBo temp = new PubDatasharegrpmBo();
                temp.setSharegrpid(Long.valueOf(pubDatasharegrpid));
                temp.setSharedmanid(pubDatasharegrpmBo.getSharedmanid());
                pubDatasharegrpmBosInsert.add( temp);
            }

            pubDatasharegrpmService.insertBatch(pubDatasharegrpmBosInsert);
        }


        List<Integer> pubDatasharegrpRemove = params.getJSONObject("pubDatasharegrp").getBeanList("removeRecords", Integer.class);


        if (ObjectUtil.isNotEmpty(pubDatasharegrpRemove)){
            LambdaUpdateWrapper<PubDatasharegrpm> luw = Wrappers.lambdaUpdate(PubDatasharegrpm.class);

            luw.eq(PubDatasharegrpm::getSharedmanid, pubDatasharegrpmBo.getSharedmanid());
            luw.in(PubDatasharegrpm::getSharegrpid, pubDatasharegrpRemove);
            Db.remove(luw);
        }



    }


}
