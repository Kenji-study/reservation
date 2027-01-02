package io.github.kenjistudy.reservation.menu;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Optional;

@Mapper
public interface MenuMapper {
	List<Menu> findAll();

	Optional<Menu> findById(long id);
}
