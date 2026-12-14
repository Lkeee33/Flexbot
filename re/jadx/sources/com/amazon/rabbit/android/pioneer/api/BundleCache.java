package com.amazon.rabbit.android.pioneer.api;

import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: BundleCache.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/BundleCache;", "", "snapshot", "Lcom/amazon/rabbit/android/pioneer/api/CachedBundle;", "put", "file", "Ljava/io/File;", "version", "Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "contractVersion", "", "clear", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BundleCache {
    void clear();

    CachedBundle put(File file, BundleVersion version, int contractVersion);

    CachedBundle snapshot();
}
