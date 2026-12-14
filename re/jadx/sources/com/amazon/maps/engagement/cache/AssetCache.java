package com.amazon.maps.engagement.cache;

import android.net.Uri;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.metrics.CorrelationIdMetricsHelper;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: AssetCache.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J&\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH&J\u0014\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0011H&J\b\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/engagement/cache/AssetCache;", "", "initialize", "", "isInitialized", "", "hasSpaceAvailable", CorrelationIdMetricsHelper.ATTRIBUTE_SAVE, "", "key", "inputStream", "Ljava/io/InputStream;", "groupingDirectory", "get", "remove", "removeAll", "capacity", "", MetricsConfigurationConstants.SIZE_KEY, "cacheType", "Lcom/amazon/maps/engagement/cache/AssetCacheType;", "isUriFromCache", "uri", "Landroid/net/Uri;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AssetCache {

    /* JADX INFO: compiled from: AssetCache.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void removeAll$default(AssetCache assetCache, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeAll");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        assetCache.removeAll(str);
    }

    static /* synthetic */ String save$default(AssetCache assetCache, String str, InputStream inputStream, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: save");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return assetCache.save(str, inputStream, str2);
    }

    AssetCacheType cacheType();

    long capacity();

    String get(String key);

    boolean hasSpaceAvailable();

    void initialize();

    boolean isInitialized();

    boolean isUriFromCache(Uri uri);

    void remove(String key);

    void removeAll(String groupingDirectory);

    String save(String key, InputStream inputStream, String groupingDirectory);

    long size();
}
