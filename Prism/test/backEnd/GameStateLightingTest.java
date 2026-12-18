package backEnd;

import util.Point2d;

public class GameStateLightingTest {

	private static final int TOWER_X = 20;
	private static final int TOWER_Y = 10;

	public static void main(String[] args) {
		assertValidWithSingleLightSource();
		assertValidWithCombinedLightSources();
		assertInvalidWhenFootprintHasDarkNodes();
	}

	private static void assertValidWithSingleLightSource() {
		GameState gameState = new GameState(40, 20);
		gameState.lightSources.add(new TestLightSource(TOWER_X, TOWER_Y, Math.sqrt(2)));
		assertTrue(gameState.isValidTowerLocation(TOWER_X, TOWER_Y),
				"A single source should light the full tower footprint");
	}

	private static void assertValidWithCombinedLightSources() {
		GameState gameState = new GameState(40, 20);
		gameState.lightSources.add(new TestLightSource(TOWER_X - 1, TOWER_Y, 1.5));
		gameState.lightSources.add(new TestLightSource(TOWER_X + 1, TOWER_Y, 1.5));
		assertTrue(gameState.isValidTowerLocation(TOWER_X, TOWER_Y),
				"Overlapping sources should jointly light the full tower footprint");
	}

	private static void assertInvalidWhenFootprintHasDarkNodes() {
		GameState gameState = new GameState(40, 20);
		gameState.lightSources.add(new TestLightSource(TOWER_X - 1, TOWER_Y, 1.1));
		gameState.lightSources.add(new TestLightSource(TOWER_X + 1, TOWER_Y, 1.1));
		assertTrue(!gameState.isValidTowerLocation(TOWER_X, TOWER_Y),
				"A dark node in the tower footprint should prevent building");
	}

	private static void assertTrue(boolean condition, String message) {
		if(!condition)
			throw new AssertionError(message);
	}

	private static class TestLightSource implements LightSource {
		private final Point2d location;
		private final double radius;

		private TestLightSource(double x, double y, double radius) {
			this.location = new Point2d(x, y);
			this.radius = radius;
		}

		@Override
		public double lightRadius() {
			return radius;
		}

		@Override
		public Point2d getLocation() {
			return location;
		}
	}
}