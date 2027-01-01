package io.github.kenjistudy.reservation.menu;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MenuMapper {
	List<Menu> findAll();
}
