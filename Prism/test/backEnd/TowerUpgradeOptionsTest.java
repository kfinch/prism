package backEnd;

import java.util.List;

import util.Point2d;

public class TowerUpgradeOptionsTest {

	public static void main(String[] args) {
		assertBaseTowerUpgradeOptions();
		assertMaxTierHasNoUpgradeOptions();
		assertConduitHasNoUpgradeOptions();
	}

	private static void assertBaseTowerUpgradeOptions() {
		GameState gameState = new GameState(20, 20);
		Tower tower = new TowerR(gameState, new Point2d(10, 10), gameState.nodeAt(10, 10), 0);
		List<Tower.UpgradeOption> options = tower.getUpgradeOptions();

		assertTrue(options.size() == 3, "A base tower should offer all three color upgrades");
		assertOption(options.get(0), 'R', "TowerRR", 200);
		assertOption(options.get(1), 'G', "TowerRG", 200);
		assertOption(options.get(2), 'B', "TowerRB", 200);
		assertTrue(options == tower.getUpgradeOptions(), "Upgrade options should be cached for the hovered tower");
	}

	private static void assertMaxTierHasNoUpgradeOptions() {
		GameState gameState = new GameState(20, 20);
		Tower tower = new TowerRRRR(gameState, new Point2d(10, 10), gameState.nodeAt(10, 10), 0);
		assertTrue(tower.getUpgradeOptions().isEmpty(), "A max-tier tower should have no upgrade options");
	}

	private static void assertConduitHasNoUpgradeOptions() {
		GameState gameState = new GameState(20, 20);
		Tower tower = new TowerConduit(gameState, new Point2d(10, 10), gameState.nodeAt(10, 10), 0);
		assertTrue(tower.getUpgradeOptions().isEmpty(), "A conduit should not show color upgrade options");
	}

	private static void assertOption(Tower.UpgradeOption option, char color, String towerId, double cost) {
		assertTrue(option.color == color, "Upgrade color should match the selected color path");
		assertTrue(option.towerId.equals(towerId), "Upgrade should identify the correct target tower");
		assertTrue(!option.towerName.isEmpty(), "Upgrade should include the target tower name");
		assertTrue(option.cost == cost, "Upgrade should show the correct resource cost");
	}

	private static void assertTrue(boolean condition, String message) {
		if(!condition)
			throw new AssertionError(message);
	}
}