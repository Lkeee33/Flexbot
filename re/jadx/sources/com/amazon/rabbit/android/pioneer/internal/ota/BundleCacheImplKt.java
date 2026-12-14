package com.amazon.rabbit.android.pioneer.internal.ota;

import com.amazon.rabbit.android.pioneer.api.BundleVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* JADX INFO: compiled from: BundleCacheImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"parseBundleVersion", "Lcom/amazon/rabbit/android/pioneer/api/BundleVersion;", "versionString", "", "versionToString", "version", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BundleCacheImplKt {
    public static final BundleVersion parseBundleVersion(String versionString) {
        Intrinsics.checkNotNullParameter(versionString, "versionString");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(versionString);
        long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
        long j2 = 1000000;
        return new BundleVersion((int) (jLongValue / j2), (int) (jLongValue % j2), 0);
    }

    public static final String versionToString(BundleVersion version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return String.valueOf((((long) version.getMajor()) * ((long) 1000000)) + ((long) version.getMinor()));
    }
}
