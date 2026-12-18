package backEnd;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import util.Point2d;

public class TowerLightingAppearanceTest {

	public static void main(String[] args) {
		assertTowerColorWhenLit(true);
		assertTowerColorWhenLit(false);
	}

	private static void assertTowerColorWhenLit(boolean isLit) {
		GameState gameState = new GameState(10, 10);
		Tower tower = new TowerR(gameState, new Point2d(5, 5), gameState.nodeAt(5, 5), 0);
		tower.isLit = isLit;

		BufferedImage image = new BufferedImage(120, 120, BufferedImage.TYPE_INT_ARGB);
		Graphics2D graphics = image.createGraphics();
		tower.paintEntity(graphics, 10, 10, 20);
		graphics.dispose();

		Color renderedColor = new Color(image.getRGB(110, 110), true);
		if(isLit)
			assertTrue(renderedColor.equals(GameState.TOWER_RED), "A lit tower should retain its color");
		else
			assertTrue(renderedColor.getRed() == renderedColor.getGreen()
					&& renderedColor.getGreen() == renderedColor.getBlue(),
					"An unlit tower should render in grayscale");
	}

	private static void assertTrue(boolean condition, String message) {
		if(!condition)
			throw new AssertionError(message);
	}
}