package engine;

import static org.junit.jupiter.api.Assertions.*;

import entity.Ship;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import records.Achievement;
import records.GhostTrack;
import screen.Screen;

class GhostOverlayTest {
    @Test
    void producesPreviewForFourStatesWithoutChangingPlayerPosition() throws Exception {
        DrawManager draw = Core.getDrawManager();
        Screen screen = new Screen(432, 490, 60);
        Ship player = new Ship(180, 460);
        GhostTrack ghost = new GhostTrack(GhostTrack.Mode.CAMPAIGN, "best", 200,
                new int[] { 70, 90, 110 }, new int[] { 0, 50, 100 });
        assertEquals("Ghost +70", DrawManager.ghostScoreLabel(ghost, 100, 120));
        assertEquals("Ghost -50", DrawManager.ghostScoreLabel(ghost, 200, 50));
        assertEquals("Ghost -80 END", DrawManager.ghostScoreLabel(ghost, 300, 120));
        GhostTrack negative = new GhostTrack(GhostTrack.Mode.INFINITE, "negative", -1,
                new int[] { 70 }, new int[] { -1 });
        assertEquals("Ghost +2147483648", DrawManager.ghostScoreLabel(negative, 0, Integer.MAX_VALUE));
        Path dir = Path.of("out", "ghost-preview");
        Files.createDirectories(dir);
        for (int i = 0; i < 4; i++) {
            draw.initDrawing(screen);
            draw.drawScore(screen, 120);
            draw.drawLives(screen, 3, 3);
            draw.drawLevel(screen, 1, 4);
            draw.drawAchievementNotice(screen, Achievement.FIRST_ENEMY);
            draw.drawEntity(player, player.getPositionX(), player.getPositionY());
            BufferedImage buffer = currentBuffer();
            int[] before = buffer.getRGB(0, 0, 432, 490, null, 0, 432);
            if (i == 0) draw.drawGhostReplay(screen, player, ghost, 100, 120);
            if (i == 1) draw.drawGhostReplay(screen, player, ghost, 200, 50);
            if (i == 2) draw.drawGhostReplay(screen, player, ghost, 300, 120);
            if (i == 3) draw.drawGhostReplay(screen, player, null, 0, 120);
            int[] after = buffer.getRGB(0, 0, 432, 490, null, 0, 432);
            if (i == 3) assertArrayEquals(before, after);
            else assertFalse(java.util.Arrays.equals(before, after));
            assertEquals(180, player.getPositionX());
            ImageIO.write(buffer, "png", dir.resolve(new String[] {
                    "ahead.png", "behind.png", "finished.png", "no-ghost.png" }[i]).toFile());
            draw.completeDrawing(screen);
        }
    }

    @Test
    void labelDoesNotCoverThePlayerAtTheRightEdge() throws Exception {
        DrawManager draw = Core.getDrawManager();
        Screen screen = new Screen(432, 490, 60);
        Ship player = new Ship(0, 460);
        player.setPositionX(432 - player.getWidth() - 2);
        GhostTrack ghost = new GhostTrack(GhostTrack.Mode.CAMPAIGN, "edge", 99999,
                new int[] { 10 }, new int[] { 0 });
        draw.initDrawing(screen);
        draw.drawEntity(player, player.getPositionX(), player.getPositionY());
        BufferedImage buffer = currentBuffer();
        int x = player.getPositionX(), y = player.getPositionY();
        int[] before = buffer.getRGB(x, y, player.getWidth(), player.getHeight(), null, 0, player.getWidth());
        draw.drawGhostReplay(screen, player, ghost, 0, 0);
        int[] after = buffer.getRGB(x, y, player.getWidth(), player.getHeight(), null, 0, player.getWidth());
        assertArrayEquals(before, after, "the ghost label must not be drawn over the player ship");
        Path dir = Path.of("out", "ghost-preview");
        Files.createDirectories(dir);
        ImageIO.write(buffer, "png", dir.resolve("right-edge.png").toFile());
        draw.completeDrawing(screen);
    }

    @Test
    void replayFromWiderWindowIsVisibleAtTheCurrentRightEdge() throws Exception {
        DrawManager draw = Core.getDrawManager();
        for (int width : new int[] { 320, 432 }) {
            Screen screen = new Screen(width, 490, 60);
            Ship player = new Ship(20, 460);
            GhostTrack ghost = new GhostTrack(GhostTrack.Mode.CAMPAIGN, "wide-recording", 100,
                    new int[] { 5000 }, new int[] { 50 });
            draw.initDrawing(screen);
            BufferedImage buffer = currentBuffer();
            int x = width - player.getWidth();
            int y = player.getPositionY();
            int[] before = buffer.getRGB(x, y, player.getWidth(), player.getHeight(), null, 0, player.getWidth());
            draw.drawGhostReplay(screen, player, ghost, 0, 0);
            int[] after = buffer.getRGB(x, y, player.getWidth(), player.getHeight(), null, 0, player.getWidth());
            assertFalse(java.util.Arrays.equals(before, after), "ghost should be visible at the right edge");
            draw.completeDrawing(screen);
        }
    }

    @Test
    void centeredOverlaysDoNotCoverRightEdgeGhostLabel() throws Exception {
        DrawManager draw = Core.getDrawManager();
        Screen screen = new Screen(432, 490, 60);
        Ship player = new Ship(0, 460);
        player.setPositionX(screen.getWidth() - player.getWidth());
        GhostTrack ghost = new GhostTrack(GhostTrack.Mode.CAMPAIGN, "edge", 100,
                new int[] { 100 }, new int[] { 50 });
        Path dir = Path.of("out", "ghost-preview");
        Files.createDirectories(dir);
        for (int scene = 0; scene < 3; scene++) {
            draw.initDrawing(screen);
            draw.drawEntity(player, player.getPositionX(), player.getPositionY());
            draw.drawGhostReplay(screen, player, ghost, 0, 120);
            BufferedImage buffer = currentBuffer();
            int[] bottomBefore = buffer.getRGB(0, 400, 432, 90, null, 0, 432);
            if (scene == 0) draw.drawCountDown(screen, "Level 1", 3);
            if (scene == 1) draw.drawSurvivalTimer(screen, 10);
            if (scene == 2) draw.drawPaused(screen);
            int[] bottomAfter = buffer.getRGB(0, 400, 432, 90, null, 0, 432);
            assertArrayEquals(bottomBefore, bottomAfter, "center or top overlay must not cover the ghost label or ship");
            ImageIO.write(buffer, "png", dir.resolve(new String[] {
                    "countdown-composed.png", "timer-composed.png", "pause-composed.png" }[scene]).toFile());
            draw.completeDrawing(screen);
        }
    }

    private static BufferedImage currentBuffer() throws Exception {
        Field field = DrawManager.class.getDeclaredField("backBuffer");
        field.setAccessible(true);
        return (BufferedImage) field.get(null);
    }
}

