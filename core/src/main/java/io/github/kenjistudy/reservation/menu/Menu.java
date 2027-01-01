package io.github.kenjistudy.reservation.menu;

import java.time.Instant;

public record Menu(long id, String name, String description, int durationMinutes, int price, int displayOrder,
				   boolean published, int version, Instant createdAt, Instant updatedAt) {
}
