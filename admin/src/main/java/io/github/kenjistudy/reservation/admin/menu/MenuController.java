package io.github.kenjistudy.reservation.admin.menu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/menus")
@Controller
public class MenuController {
	private final MenuAdminService menuAdminService;

	public MenuController(MenuAdminService menuAdminService) {
		this.menuAdminService = menuAdminService;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("menus", menuAdminService.findAll());
		return "menus/list";
	}
}
