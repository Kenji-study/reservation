package io.github.kenjistudy.reservation.admin.menu;

public class MenuNotFoundException extends RuntimeException {
	public MenuNotFoundException(long id) {
		super("メニューが見つかりません: id=" + id);
	}
}
