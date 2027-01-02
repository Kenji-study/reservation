package io.github.kenjistudy.reservation.admin.menu;

import io.github.kenjistudy.reservation.menu.Menu;
import io.github.kenjistudy.reservation.menu.MenuMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuAdminService {
	private final MenuMapper menuMapper;

	public MenuAdminService(MenuMapper menuMapper) {
		this.menuMapper = menuMapper;
	}

	public List<Menu> findAll() {
		return menuMapper.findAll();
	}

	public Menu findById(long id) {
		return menuMapper.findById(id)
			.orElseThrow(() -> new MenuNotFoundException(id));
	}
}
