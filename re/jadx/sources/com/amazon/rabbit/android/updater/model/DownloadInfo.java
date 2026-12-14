package com.amazon.rabbit.android.updater.model;

/* JADX INFO: loaded from: classes12.dex */
public class DownloadInfo {
    private final boolean mCanSkipUpdate;
    private final String mName;
    private final String mUrl;
    private final String mVersion;

    public DownloadInfo(String str, String str2, String str3, boolean z2) {
        this.mName = str;
        this.mUrl = str2.replaceAll("http:", "https:");
        this.mVersion = str3;
        this.mCanSkipUpdate = z2;
    }

    public String getName() {
        return this.mName;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public boolean isCanSkipUpdate() {
        return this.mCanSkipUpdate;
    }
}
