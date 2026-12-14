package org.maplibre.android.maps;

/* JADX INFO: loaded from: classes21.dex */
public class NativeMapOptions {
    private final boolean actionJournalEnabled;
    private final long actionJournalLogFileCount;
    private final long actionJournalLogFileSize;
    private final String actionJournalPath;
    private final int actionJournalRenderingReportInterval;
    private final boolean asyncRendererCleanup;
    private final boolean crossSourceCollisions;
    private final boolean fastPFOREnabled;
    private final float pixelRatio;

    public NativeMapOptions(float f2, boolean z2) {
        this.pixelRatio = f2;
        this.crossSourceCollisions = z2;
        this.actionJournalEnabled = false;
        this.actionJournalPath = "";
        this.actionJournalLogFileSize = 0L;
        this.actionJournalLogFileCount = 0L;
        this.actionJournalRenderingReportInterval = 0;
        this.asyncRendererCleanup = false;
        this.fastPFOREnabled = false;
    }

    public NativeMapOptions(MapLibreMapOptions mapLibreMapOptions) {
        this.pixelRatio = mapLibreMapOptions.pixelRatio;
        this.crossSourceCollisions = mapLibreMapOptions.crossSourceCollisions;
        this.actionJournalEnabled = mapLibreMapOptions.actionJournalEnabled;
        this.actionJournalPath = mapLibreMapOptions.actionJournalPath;
        this.actionJournalLogFileSize = mapLibreMapOptions.actionJournalLogFileSize;
        this.actionJournalLogFileCount = mapLibreMapOptions.actionJournalLogFileCount;
        this.actionJournalRenderingReportInterval = mapLibreMapOptions.actionJournalRenderingReportInterval;
        this.asyncRendererCleanup = mapLibreMapOptions.asyncRendererCleanup;
        this.fastPFOREnabled = mapLibreMapOptions.fastPFOREnabled;
    }

    public boolean actionJournalEnabled() {
        return this.actionJournalEnabled;
    }

    public long actionJournalLogFileCount() {
        return this.actionJournalLogFileCount;
    }

    public long actionJournalLogFileSize() {
        return this.actionJournalLogFileSize;
    }

    public String actionJournalPath() {
        return this.actionJournalPath;
    }

    public int actionJournalRenderingReportInterval() {
        return this.actionJournalRenderingReportInterval;
    }

    public boolean asyncRendererCleanup() {
        return this.asyncRendererCleanup;
    }

    public boolean crossSourceCollisions() {
        return this.crossSourceCollisions;
    }

    public boolean fastPFOREnabled() {
        return this.fastPFOREnabled;
    }

    public float pixelRatio() {
        return this.pixelRatio;
    }
}
