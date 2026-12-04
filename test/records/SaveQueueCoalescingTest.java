package records;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** Many queued saves must all be reflected on disk after close(), without a save error. */
class SaveQueueCoalescingTest {
    @TempDir Path directory;

    @Test
    void aBurstOfCompletedRunsIsFullyPersistedOnClose() {
        Path profile = directory.resolve("profile.properties");
        RecordsService service = new RecordsService(profile);
        long start = System.nanoTime();
        for (int i = 0; i < 300; i++)
            service.completeRun(new RunRecord("burst-" + i, i, 0, 0, i + 1));
        service.close();
        long millis = (System.nanoTime() - start) / 1_000_000;
        assertNull(service.getSaveError(), "close() drained the queue");
        assertTrue(millis < 10_000, "close() finished within its 10-second limit: " + millis + " ms");

        RecordsService restored = new RecordsService(profile);
        try {
            assertEquals(300, restored.getRecordCount());
            assertEquals(299, restored.getHighestScore(), "the newest snapshot is the one on disk");
        } finally {
            restored.close();
        }
    }
}
