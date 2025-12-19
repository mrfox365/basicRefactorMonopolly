package edu.sumdu.monopoly;

public class GoCell extends Cell {
	public GoCell() {
		super.setName("Go");
		// setAvailable(false); -- ВИДАЛЕНО, так як це не OwnedCell
	}

	public void playAction() {
	}

	void setName(String name) {
		super.setName(name);
	}
}