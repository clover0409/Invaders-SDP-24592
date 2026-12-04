package engine;

import static org.junit.jupiter.api.Assertions.*;

import entity.Ship;
import java.awt.image.BufferedImage;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import records.GhostTrack;
import records.RecordsService;
import records.RunMode;
import records.RunRecord;
import records.RunSession;
import screen.GameScreen;

class HudGameplayVerificationTest {
    @TempDir Path dir;

    @Test
    void campaignDrawsGhostAtRightEdgeAndSuppressesItDuringCountdown() throws Exception {
        RecordsService service = new RecordsService(dir.resolve("records.properties"));
        Field coreRecords = Core.class.getDeclaredField("recordsService");
        coreRecords.setAccessible(true);
        Object previous = coreRecords.get(null);
        try {
            GhostTrack ghost = new GhostTrack(GhostTrack.Mode.CAMPAIGN, "best", 500,
                    new int[] { 100, 100 }, new int[] { 0, 500 });
            service.startRun("best");
            assertTrue(service.completeRunWithComparison(new RunRecord("best", 500, 1, 100, 1, RunMode.CAMPAIGN),
                    Optional.of(ghost)).isPresent());
            coreRecords.set(null, service);
            RunSession session = new RunSession("current", RunMode.CAMPAIGN);
            service.startRun("current");
            GameScreen game = new GameScreen(new GameState(1, 0, 3, 0, 0),
                    new GameSettings(1, 1, 1000, 10000), false, 432, 490, 60, session);
            game.initialize();
            Ship ship = (Ship) field(game, "ship").get(game);
            ship.setPositionX(game.getWidth() - ship.getWidth());
            field(game, "inputDelay").set(game, Core.getCooldown(0));
            invokeDraw(game);
            BufferedImage withGhost = buffer();
            Path out = Path.of("out", "ghost-preview");
            Files.createDirectories(out);
            ImageIO.write(withGhost, "png", out.resolve("gameplay-right-edge.png").toFile());
            field(game, "recordsService").set(game, null);
            invokeDraw(game);
            BufferedImage withoutGhost = buffer();
            int x = ship.getPositionX(), y = ship.getPositionY();
            assertArrayEquals(withoutGhost.getRGB(x, y, ship.getWidth(), ship.getHeight(), null, 0, ship.getWidth()),
                    withGhost.getRGB(x, y, ship.getWidth(), ship.getHeight(), null, 0, ship.getWidth()));
            assertFalse(java.util.Arrays.equals(withGhost.getRGB(0, 0, 432, 490, null, 0, 432),
                    withoutGhost.getRGB(0, 0, 432, 490, null, 0, 432)), "ghost must appear during gameplay");
            field(game, "recordsService").set(game, service);
            Cooldown countdown = Core.getCooldown(100000);
            countdown.reset();
            field(game, "inputDelay").set(game, countdown);
            invokeDraw(game);
            BufferedImage countdownWith = buffer();
            ImageIO.write(countdownWith, "png", out.resolve("gameplay-countdown.png").toFile());
            field(game, "recordsService").set(game, null);
            invokeDraw(game);
            BufferedImage countdownWithout = buffer();
            assertArrayEquals(countdownWithout.getRGB(0, 0, 432, 490, null, 0, 432),
                    countdownWith.getRGB(0, 0, 432, 490, null, 0, 432), "countdown must suppress the ghost");
        } finally {
            coreRecords.set(null, previous);
            service.close();
        }
    }

    private static Field field(Object target, String name) throws Exception {
        Class<?> type = target.getClass();
        while (type != null) {
            try { Field f = type.getDeclaredField(name); f.setAccessible(true); return f; }
            catch (NoSuchFieldException e) { type = type.getSuperclass(); }
        }
        throw new NoSuchFieldException(name);
    }

    private static void invokeDraw(GameScreen game) throws Exception {
        Method draw = GameScreen.class.getDeclaredMethod("draw");
        draw.setAccessible(true);
        draw.invoke(game);
    }

    private static BufferedImage buffer() throws Exception {
        Field f = DrawManager.class.getDeclaredField("backBuffer");
        f.setAccessible(true);
        return (BufferedImage) f.get(null);
    }
}

