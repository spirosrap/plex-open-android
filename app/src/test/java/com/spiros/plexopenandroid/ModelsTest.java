package com.spiros.plexopenandroid;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public final class ModelsTest {
    @Test
    public void continueCaptionUsesNewestPositionAndRoundsUpMinutes() {
        Models.MediaItem item = new Models.MediaItem();
        item.type = "movie";
        item.duration = 4_200_000L;
        item.viewOffset = 599_000L;
        assertEquals("1h 1m left", item.resumeCaption(0));
        assertEquals("1h left", item.resumeCaption(600_000L));
        assertEquals("2 min left", item.resumeCaption(4_130_000L));
    }

    @Test
    public void nextEpisodeShowsItsCodeWithoutInventingProgress() {
        Models.MediaItem item = new Models.MediaItem();
        item.type = "episode";
        item.parentIndex = 3;
        item.index = 1;
        assertEquals("S03E01", item.resumeCaption(0));
        item.duration = 600_000L;
        item.durationText = "10 min";
        assertEquals("S03E01  \u00b7  10 min", item.resumeCaption(590_000L));
        assertEquals("S03E01  \u00b7  8 min left", item.resumeCaption(120_000L));
    }

    @Test
    public void posterKeepsOfflineSizeAndCollectionCount() {
        Models.MediaItem item = new Models.MediaItem();
        item.year = 2026;
        item.durationText = "2h";
        item.offlineBytes = 1024L;
        assertEquals("2026  \u00b7  2h  \u00b7  1.0 KB", item.posterCaption());
        item.type = "collection";
        item.childCount = 5;
        assertEquals("5 items", item.posterCaption());
    }

    @Test
    public void watchedReplayKeepsItsResumeProgress() {
        Models.MediaItem item = new Models.MediaItem();
        item.duration = 600_000L;
        item.viewOffset = 120_000L;
        item.viewCount = 1;

        assertEquals(120_000L, item.resumeOffset(0L));
        assertEquals(20, item.progressPercent());
        assertTrue(item.metaLine().contains("20% watched"));
    }

    @Test
    public void newerLocalPositionWinsOverPlexPosition() {
        Models.MediaItem item = new Models.MediaItem();
        item.duration = 600_000L;
        item.viewOffset = 120_000L;

        assertEquals(180_000L, item.resumeOffset(180_000L));
        assertEquals(30, item.progressPercent(180_000L));
    }

    @Test
    public void nearCompletionDoesNotCreateAResumeAction() {
        Models.MediaItem item = new Models.MediaItem();
        item.duration = 600_000L;
        item.viewOffset = 580_000L;

        assertEquals(0L, item.resumeOffset(0L));
        assertEquals(0, item.progressPercent());
    }

    @Test
    public void formatsStorageSizesForCompactUi() {
        assertEquals("0 B", Models.formatBytes(0L));
        assertEquals("1.0 KB", Models.formatBytes(1024L));
        assertEquals("10 MB", Models.formatBytes(10L * 1024L * 1024L));
        assertEquals("1.5 GB", Models.formatBytes(3L * 1024L * 1024L * 1024L / 2L));
    }

    @Test
    public void offlineSizeAppearsInMediaMetadata() {
        Models.MediaItem item = new Models.MediaItem();
        item.offlineBytes = 2L * 1024L * 1024L * 1024L;

        assertTrue(item.metaLine().contains("2.0 GB"));
    }
}
