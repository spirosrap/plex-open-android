package com.spiros.plexopenandroid;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class Models {
    private Models() {
    }

    static final class MeResponse {
        boolean authenticated;
        boolean authRequired;
        String serverName;
    }

    static final class LoginResponse {
        boolean authenticated;
        String error;
        String message;
    }

    static final class ServerInfo {
        String friendlyName;
        String machineIdentifier;
        String platform;
        String version;
        String updatedAt;
    }

    static final class LibrariesResponse {
        List<Library> libraries = new ArrayList<>();
    }

    static final class BootstrapResponse {
        boolean authenticated;
        boolean authRequired;
        ServerInfo server;
        List<Library> libraries = new ArrayList<>();
        List<String> ratingKeys = new ArrayList<>();
        List<String> queueRatingKeys = new ArrayList<>();
        String selectedLibraryKey;
        BrowseResponse browse;
        String version;
        boolean mediaDeletionEnabled;
    }

    static final class BrowseResponse {
        String library;
        List<Genre> genres = new ArrayList<>();
        LibraryResponse page;
    }

    static final class Library {
        String key;
        String title;
        String type;
        String agent;
        String language;

        String label() {
            return nonEmpty(title, "Library");
        }
    }

    static final class LibraryResponse {
        String library;
        String view;
        int start;
        int limit;
        Integer size;
        Integer totalSize;
        List<String> ratingKeys = new ArrayList<>();
        List<String> queueRatingKeys = new ArrayList<>();
        List<MediaItem> items = new ArrayList<>();
    }

    static final class GenresResponse {
        String library;
        List<Genre> genres = new ArrayList<>();
    }

    static final class Genre {
        String key;
        String title;
    }

    static final class LibraryScanResponse {
        boolean ok;
        boolean scanStarted;
        String sectionKey;
        String libraryTitle;
        Integer plexStatus;
    }

    static final class ItemResponse {
        MediaItem item;
    }

    static final class MediaMatchResponse {
        String ratingKey;
        String type;
        String currentGuid;
        String title;
        Integer year;
        String language;
        String agent;
        List<MediaMatchCandidate> results = new ArrayList<>();
    }

    static final class MediaMatchCandidate {
        String guid;
        String name;
        Integer year;
        String summary;
        String posterUrl;
        boolean posterCanApply;
        String type;
        int rank;
        boolean best;
        boolean current;
    }

    static final class MediaMetadataResponse {
        boolean ok;
        String ratingKey;
        String guid;
        boolean pending;
        MediaItem item;
    }

    static final class MyListResponse {
        boolean ok;
        boolean saved;
        String ratingKey;
        List<String> ratingKeys = new ArrayList<>();
        Integer size;
        Integer totalSize;
        List<MediaItem> items = new ArrayList<>();
        MediaItem item;
    }

    static final class PlayQueueResponse {
        boolean ok;
        boolean queued;
        String ratingKey;
        List<String> queueRatingKeys = new ArrayList<>();
        Integer size;
        Integer totalSize;
        List<MediaItem> items = new ArrayList<>();
        MediaItem item;
    }

    static final class MetadataBatchResponse {
        List<String> ratingKeys = new ArrayList<>();
        List<MediaItem> items = new ArrayList<>();
    }

    static final class EpisodeNeighborsResponse {
        String ratingKey;
        int position;
        int totalSize;
        MediaItem previous;
        MediaItem next;
    }

    static final class IntroMarkerResponse {
        String ratingKey;
        String seasonKey;
        IntroMarker introMarker;
        IntroAnalysis introAnalysis;
    }

    static final class IntroMarker {
        String type;
        long startTimeOffset;
        long endTimeOffset;
        String source;
        Float confidence;
    }

    static final class IntroAnalysis {
        String state;
        String source;
        boolean markerFound;
        String reason;
        Long updatedAt;
    }

    static final class CollectionMembershipResponse {
        boolean ok;
        String ratingKey;
        String librarySectionID;
        int memberCount;
        MediaItem item;
        List<CollectionMembership> collections = new ArrayList<>();
    }

    static final class CollectionMembership {
        String ratingKey;
        String title;
        boolean smart;
        boolean editable;
        boolean member;
        int childCount;
    }

    static final class CollectionActionResponse {
        boolean ok;
        String action;
        String sectionKey;
        String collectionRatingKey;
        String title;
    }

    static final class MediaDeletePlan {
        boolean enabled;
        boolean canDelete;
        String blockReason;
        String ratingKey;
        String type;
        String title;
        String sectionKey;
        int fileCount;
        int folderCount;
        long totalBytes;
        String totalSizeText;
        int hardLinkCopies;
        List<String> files = new ArrayList<>();
        List<String> folders = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        List<MediaDeleteTorrent> torrents = new ArrayList<>();
        String confirmationPhrase;
        String confirmationToken;
    }

    static final class MediaDeleteTorrent {
        String name;
        boolean complete;
        boolean containsOtherFiles;
        int fileCount;
    }

    static final class MediaDeleteResponse {
        boolean ok;
        String ratingKey;
        String type;
        String title;
        int deletedFileCount;
        int deletedFolderCount;
        int prunedDirectoryCount;
        long deletedBytes;
        String deletedSizeText;
        boolean plexRemoved;
        boolean scanStarted;
        List<String> warnings = new ArrayList<>();
    }

    static final class CollectionTag {
        String id;
        String tag;
    }

    static final class ChildrenResponse {
        String parentTitle;
        String parentRatingKey;
        List<MediaItem> items = new ArrayList<>();
    }

    static final class SearchResponse {
        String query;
        List<MediaItem> items = new ArrayList<>();
    }

    static final class SavedPlaybackResponse {
        SavedPlayback savedPlayback;
        MediaItem item;
    }

    static final class PlaybackProgressResponse {
        boolean ok;
        boolean watched;
        boolean progressSaved;
        boolean restarted;
        long timeMs;
        long durationMs;
        String state;
    }

    static final class WatchStateResponse {
        boolean ok;
        boolean watched;
        MediaItem item;
    }

    static final class SubtitleSearchResponse {
        boolean configured;
        String message;
        String error;
        List<SubtitleResult> results = new ArrayList<>();
    }

    static final class SubtitleDownloadResponse {
        boolean ok;
        boolean configured;
        String savedName;
        String sourceName;
        Integer remainingDownloads;
        Subtitle subtitle;
        String message;
        String error;
    }

    static final class MediaItem {
        String ratingKey;
        String key;
        String type;
        String guid;
        String title;
        String sortTitle;
        Integer year;
        String summary;
        String tagline;
        String contentRating;
        Float rating;
        Float audienceRating;
        Long duration;
        String durationText;
        Long viewOffset;
        Long addedAt;
        String addedDate;
        Long updatedAt;
        Integer viewCount;
        Long lastViewedAt;
        String lastViewedDate;
        String originallyAvailableAt;
        String librarySectionID;
        String librarySectionTitle;
        String parentRatingKey;
        String grandparentRatingKey;
        String parentTitle;
        String grandparentTitle;
        Integer index;
        Integer parentIndex;
        Integer leafCount;
        Integer viewedLeafCount;
        Integer childCount;
        String subtype;
        boolean smart;
        String thumb;
        String art;
        String posterUrl;
        String artUrl;
        String partKey;
        String streamUrl;
        String compatibleStreamUrl;
        String downloadOriginalUrl;
        Playback playback;
        SavedPlayback savedPlayback;
        IntroMarker introMarker;
        IntroAnalysis introAnalysis;
        List<Subtitle> subtitles = new ArrayList<>();
        List<CollectionTag> collections = new ArrayList<>();
        MediaDetails media;
        List<Guid> guids = new ArrayList<>();
        String imdb;
        String tmdb;
        String tvdb;
        boolean inMyList;
        boolean inPlayQueue;
        transient Long offlineBytes;

        boolean canOpen() {
            return "show".equals(type) || "season".equals(type) || "collection".equals(type);
        }

        boolean canPlay() {
            return ("movie".equals(type) || "episode".equals(type)) && partKey != null;
        }

        String displayTitle() {
            if ("episode".equals(type)) {
                String code = episodeCode();
                if (grandparentTitle != null && !grandparentTitle.isEmpty()) {
                    return code.isEmpty() ? grandparentTitle + " - " + nonEmpty(title, "Episode") : grandparentTitle + " " + code + " - " + nonEmpty(title, "Episode");
                }
                return code.isEmpty() ? nonEmpty(title, "Episode") : code + " - " + nonEmpty(title, "Episode");
            }
            return nonEmpty(title, "Untitled");
        }

        String cardTitle() {
            if ("episode".equals(type)) {
                String code = episodeCode();
                return code.isEmpty() ? nonEmpty(title, "Episode") : code + " " + nonEmpty(title, "Episode");
            }
            return displayTitle();
        }

        String episodeCode() {
            if (parentIndex == null && index == null) {
                return "";
            }
            String season = parentIndex == null ? "" : String.format(Locale.US, "S%02d", parentIndex);
            String episode = index == null ? "" : String.format(Locale.US, "E%02d", index);
            return season + episode;
        }

        String resumeCaption(long localOffset) {
            long offset = resumeOffset(localOffset);
            String remaining = nonEmpty(durationText, "");
            if (offset > 0 && duration != null && duration > offset) {
                long minutes = (duration - offset + 59_999L) / 60_000L;
                remaining = (minutes < 60 ? minutes + " min"
                        : minutes / 60 + "h" + (minutes % 60 > 0 ? " " + minutes % 60 + "m" : "")) + " left";
            }
            String code = "episode".equals(type) ? episodeCode() : "";
            return code.isEmpty() ? remaining : remaining.isEmpty() ? code : code + "  \u00b7  " + remaining;
        }

        String posterCaption() {
            if ("collection".equals(type)) return metaLine();
            List<String> parts = new ArrayList<>();
            if (year != null) parts.add(year.toString());
            if ("show".equals(type) && leafCount != null && leafCount > 0) {
                parts.add(leafCount + (leafCount == 1 ? " episode" : " episodes"));
            } else if (durationText != null && !durationText.isEmpty()) {
                parts.add(durationText);
            }
            if (offlineBytes != null && offlineBytes > 0L) parts.add(formatBytes(offlineBytes));
            return join(parts, "  \u00b7  ");
        }

        String metaLine() {
            return metaLine(0L);
        }

        String metaLine(long localOffset) {
            List<String> parts = new ArrayList<>();
            if ("collection".equals(type)) {
                int count = childCount == null ? (leafCount == null ? 0 : leafCount) : childCount;
                return count + (count == 1 ? " item" : " items");
            }
            if (year != null) {
                parts.add(String.valueOf(year));
            }
            if (durationText != null && !durationText.isEmpty()) {
                parts.add(durationText);
            }
            if (media != null && media.videoResolution != null && !media.videoResolution.isEmpty()) {
                parts.add(media.videoResolution);
            }
            if (offlineBytes != null && offlineBytes > 0L) {
                parts.add(formatBytes(offlineBytes));
            }
            int progress = progressPercent(localOffset);
            if (progress > 0) {
                parts.add(progress + "% watched");
            } else if (viewCount != null && viewCount > 0) {
                parts.add("Watched");
            }
            return join(parts, "  ");
        }

        int progressPercent() {
            return progressPercent(0L);
        }

        int progressPercent(long localOffset) {
            long offset = resumeOffset(localOffset);
            if (duration == null || duration <= 0 || offset <= 0) {
                return 0;
            }
            return Math.min(99, Math.max(1, Math.round((offset * 100f) / duration)));
        }

        long resumeOffset(long localOffset) {
            long plexOffset = viewOffset == null ? 0L : viewOffset;
            long offset = Math.max(plexOffset, Math.max(0L, localOffset));
            if (offset < 10_000L) {
                return 0L;
            }
            if (duration != null && duration > 0 && duration - offset < 30_000L) {
                return 0L;
            }
            return offset;
        }

        String subtitleQueryTitle() {
            if (media != null && media.file != null && !media.file.isEmpty()) {
                int dot = media.file.lastIndexOf('.');
                return dot > 0 ? media.file.substring(0, dot) : media.file;
            }
            if ("episode".equals(type) && grandparentTitle != null) {
                String code = episodeCode();
                return code.isEmpty() ? grandparentTitle : grandparentTitle + " " + code;
            }
            return nonEmpty(title, "");
        }
    }

    static final class Playback {
        String audioCodec;
        String videoCodec;
        String directStreamUrl;
        String compatibleStreamUrl;
        boolean audioTranscodeRequired;
        String audioTranscodeReason;
    }

    static final class SavedPlayback {
        String id;
        String state;
        boolean ready;
        String streamUrl;
        Long bytes;
        Long updatedAt;
        Long startedAt;
        String message;
        MediaDetails media;
    }

    static final class MediaDetails {
        String partId;
        String partKey;
        String container;
        String videoCodec;
        String audioCodec;
        String videoResolution;
        Integer bitrate;
        String file;
        Long size;
        Long duration;
    }

    static final class Subtitle {
        String id;
        String key;
        String partId;
        String streamId;
        Integer streamIndex;
        String codec;
        String language;
        String languageCode;
        String srclang;
        String title;
        String displayTitle;
        String label;
        @SerializedName("default")
        boolean defaultValue;
        boolean selected;
        boolean forced;
        boolean hearingImpaired;
        boolean external;
        boolean embedded;
        boolean supported;
        String source;
        String subtitleUrl;
        String selectionKey;

        String label() {
            return nonEmpty(label, nonEmpty(displayTitle, nonEmpty(language, "Subtitle")));
        }
    }

    static final class SubtitleResult {
        String id;
        String subtitleId;
        String fileId;
        String fileName;
        String language;
        String languageName;
        String release;
        Integer downloads;
        Float fps;
        Float rating;
        Integer votes;
        boolean hearingImpaired;
        boolean trusted;
        boolean foreignPartsOnly;
        boolean aiTranslated;
        String uploadDate;

        String title() {
            return nonEmpty(release, nonEmpty(fileName, "Subtitle"));
        }

        String meta() {
            List<String> parts = new ArrayList<>();
            parts.add(nonEmpty(languageName, nonEmpty(language, "Language")));
            if (rating != null) {
                parts.add(String.format(Locale.US, "%.1f", rating));
            }
            if (downloads != null) {
                parts.add(downloads + " downloads");
            }
            if (trusted) {
                parts.add("trusted");
            }
            if (hearingImpaired) {
                parts.add("SDH");
            }
            if (aiTranslated) {
                parts.add("AI");
            }
            return join(parts, "  ");
        }
    }

    static final class Guid {
        String id;
        String source;
        String value;
    }

    static String nonEmpty(String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value;
    }

    static String formatBytes(long bytes) {
        long safeBytes = Math.max(0L, bytes);
        if (safeBytes < 1024L) {
            return safeBytes + " B";
        }
        double value = safeBytes;
        String[] units = new String[]{"KB", "MB", "GB", "TB"};
        int unit = -1;
        while (value >= 1024d && unit < units.length - 1) {
            value /= 1024d;
            unit++;
        }
        return value >= 10d
                ? String.format(Locale.US, "%.0f %s", value, units[unit])
                : String.format(Locale.US, "%.1f %s", value, units[unit]);
    }

    static String join(List<String> parts, String separator) {
        StringBuilder builder = new StringBuilder();
        for (String part : parts) {
            if (part == null || part.isEmpty()) {
                continue;
            }
            if (builder.length() > 0) {
                builder.append(separator);
            }
            builder.append(part);
        }
        return builder.toString();
    }
}
