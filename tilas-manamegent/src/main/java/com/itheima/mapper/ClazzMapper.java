package com.itheima.mapper;

import com.itheima.pojo.Clazzs;
import com.itheima.pojo.ClazzsQueryParam;
import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClazzMapper {
    public List<Clazzs> list(ClazzsQueryParam claQueryParam);;


    @Options(useGeneratedKeys = true,keyProperty = "id")
    @Insert("insert into clazz(name,room,begin_date," +
            "                       end_date,master_id,subject,create_time,update_time)" +
            "       values(#{name},#{room},#{beginDate},#{endDate}," +
            "              #{masterId},#{subject},#{createTime},#{updateTime})")
    void insertClazz(Clazzs clazzs);


    @Delete("delete from clazz where id = #{id}")
    void deleteClazzById(Integer id);

    @Select("select * from clazz where id = #{id}")
    Clazzs getInfoById(Integer id);

    void updateClazz(Clazzs clazzs);

    @Select("select * from clazz")
    List<Clazzs> alllist();
}
