package edu.sumdu.monopoly;

public abstract class Cell {
	private String name;
	// Поля player/owner та available перенесено в OwnedCell

	public String getName() {
		return name;
	}

	// Завдання вимагає повернути false за замовчуванням
	public boolean isAvailable() {
		return false;
	}

	public abstract void playAction();

	void setName(String name) {
		this.name = name;
	}

	public String toString() {
		return name;
	}

	// Метод getPrice потрібен для загальної логіки, повертає 0
	public int getPrice() {
		return 0;
	}
}