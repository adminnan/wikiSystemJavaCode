package com.java.wiki4.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.github.pagehelper.PageHelper;
//import com.github.pagehelper.PageInfo;
import com.java.wiki4.domain.User;
import com.java.wiki4.domain.UserExample;
//import com.java.wiki4.exception.BusinessException;
//import com.java.wiki4.exception.BusinessExceptionCode;
import com.java.wiki4.exception.BusinessException;
import com.java.wiki4.exception.BusinessExceptionCode;
import com.java.wiki4.mapper.UserMapper;
//import com.java.wiki4.req.UserLoginReq;
import com.java.wiki4.req.UserLoginReq;
import com.java.wiki4.req.UserQueryReq;
//import com.java.wiki4.req.UserResetPasswordReq;
import com.java.wiki4.req.UserResetPasswordReq;
import com.java.wiki4.req.UserSaveReq;
import com.java.wiki4.resp.PageResp;
//import com.java.wiki4.resp.UserLoginResp;
import com.java.wiki4.resp.UserLoginResp;
import com.java.wiki4.resp.UserQueryResp;
import com.java.wiki4.util.CopyUtil;
import com.java.wiki4.util.SnowFlake;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserService.class);

    @Resource
    private UserMapper userMapper;

    @Resource
    private SnowFlake snowFlake;

    public PageResp<UserQueryResp> list(UserQueryReq req) {
//        UserExample userExample = new UserExample();
//        UserExample.Criteria criteria = userExample.createCriteria();
//        if (!ObjectUtils.isEmpty(req.getLoginName())) {
//            criteria.andLoginNameEqualTo(req.getLoginName());
//        }
        Page <UserQueryResp> page=new Page<>(req.getPageNum(),req.getPageSize());
        IPage<UserQueryResp> ipage = userMapper.selectByExample(page,req);


        LOG.info("总行数：{}", page.getTotal());
        LOG.info("总页数：{}", page.getPages());

        // List<UserResp> respList = new ArrayList<>();
        // for (User user : userList) {
        //     // UserResp userResp = new UserResp();
        //     // BeanUtils.copyProperties(user, userResp);
        //     // 对象复制
        //     UserResp userResp = CopyUtil.copy(user, UserResp.class);
        //
        //     respList.add(userResp);
        // }

        PageResp<UserQueryResp> pageResp=new PageResp<>();
        pageResp.setiPage(ipage);
        return pageResp;
    }

    /**
     * 保存
     */
    public void save(UserSaveReq req) {
        User user = CopyUtil.copy(req, User.class);
        if (ObjectUtils.isEmpty(req.getId())||req.getId()==0) {
            User userDB = selectByLoginName(req.getLoginName());
            if (ObjectUtils.isEmpty(userDB)) {
                // 新增
//                user.setId(snowFlake.nextId());
                userMapper.insert(user);
            } else {
                // 用户名已存在
                throw new BusinessException(BusinessExceptionCode.USER_LOGIN_NAME_EXIST);
            }
        } else {
            // 更新
            user.setLoginName(null);
            user.setPassword(null);
            userMapper.updateByPrimaryKeySelective(user);
        }
    }

    public void delete(Integer id) {
        userMapper.deleteByPrimaryKey(id);
    }

    public User selectByLoginName(String loginName) {
        List<User> userList = userMapper.selectByExample2(loginName);
        if (CollectionUtils.isEmpty(userList)) {
            return null;
        } else {
            return userList.get(0);
        }
    }


    public User selectByLoginName2(String loginName) {
        List<User> userList = userMapper.selectByExample3(loginName);
        if (CollectionUtils.isEmpty(userList)) {
            return null;
        } else {
            return userList.get(0);
        }
    }

    /**
     * 修改密码
     */
    public void resetPassword(UserResetPasswordReq req) {
        User user = CopyUtil.copy(req, User.class);
        userMapper.updateByPrimaryKeySelective2(user);
    }

    /**
     * 登录
     */
    public UserLoginResp login(UserLoginReq req) {
        User userDb = selectByLoginName2(req.getLoginName());
        if(ObjectUtils.isEmpty(userDb)||userDb.getLoginName().equals("")){
            LOG.info("登录名不存在，{ }",req.getLoginName());
//            用户名不存在
            throw new BusinessException(BusinessExceptionCode.LOGIN_USER_ERROR);
        }else{
            if(userDb.getPassword().equals(req.getPassword())){
//                登录成功
                UserLoginResp userLoginResp=CopyUtil.copy(userDb,UserLoginResp.class);
                return userLoginResp;
            }else{
                LOG.info("密码不对，输入密码：{ }，数据库密码：{ }",req.getPassword(),userDb.getPassword());
                //密码不对，登录失败
                throw new BusinessException(BusinessExceptionCode.LOGIN_USER_ERROR);
            }
        }
    }

}
