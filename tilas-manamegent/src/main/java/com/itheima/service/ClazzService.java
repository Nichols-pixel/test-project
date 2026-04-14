package com.itheima.service;

import com.itheima.pojo.Clazzs;
import com.itheima.pojo.ClazzsQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;


public interface ClazzService {
    PageResult<Clazzs> pagelist(ClazzsQueryParam claQueryParam);

    void insertClazz(Clazzs clazzs);

    void deleteClazzById(Integer id);

    Clazzs getInfoById(Integer id);

    void updateClazz(Clazzs clazzs);

    List<Clazzs> alllist();
}
