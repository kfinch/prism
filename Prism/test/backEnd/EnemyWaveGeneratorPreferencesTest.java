package backEnd;

public class EnemyWaveGeneratorPreferencesTest {

	public static void main(String[] args) {
		assertEnemyCountPreferenceChangesSpawnCount();
		assertWaveSpacingPreferenceChangesDowntime();
	}

	private static void assertEnemyCountPreferenceChangesSpawnCount() {
		FixedWaveGenerator generator = new FixedWaveGenerator(0.5, 40);
		int spawned = 0;
		while(generator.frameNumber < 70)
			spawned += generator.stepAndSpawn().size();

		assertTrue(spawned == 23, "A 50% enemy count setting should spawn 23 of a 45-enemy wave");
	}

	private static void assertWaveSpacingPreferenceChangesDowntime() {
		FixedWaveGenerator generator = new FixedWaveGenerator(1.0, 40);
		while(generator.frameNumber < 130)
			generator.stepAndSpawn();
		assertTrue(generator.timeSinceWaveStart() == 129, "The next wave should not start before its configured downtime");

		generator.stepAndSpawn();
		assertTrue(generator.timeSinceWaveStart() == 0, "The next wave should start after the configured downtime");
	}

	private static void assertTrue(boolean condition, String message) {
		if(!condition)
			throw new AssertionError(message);
	}

	private static class FixedWaveGenerator extends EnemyWaveGenerator {
		private int waveNumber;

		private FixedWaveGenerator(double enemyCountMultiplier, int waveDowntime) {
			super(90, waveDowntime, DEFAULT_HORDE_DURATION_EXTENSION, DEFAULT_PACK_DURATION_REDUCTION,
				  DEFAULT_ELITE_TIER_BONUS, DEFAULT_ELITE_NUMBER_REDUCTION, enemyCountMultiplier);
		}

		@Override
		public EnemyWave generateNewWave() {
			return new EnemyWave(waveNumber++, new EnemyNibbler(0), WaveModifier.NONE);
		}
	}
}