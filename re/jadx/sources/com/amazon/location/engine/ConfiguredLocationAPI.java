package com.amazon.location.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ConfiguredLocationAPI.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/location/engine/ConfiguredLocationAPI;", "", "<init>", "(Ljava/lang/String;I)V", "ANDROID_MANAGER", "FUSED_PROVIDER", "FALLBACK_PROVIDER", "SIMULATED_PROVIDER", "LOCATION_FUSER", "LOCATION_FUSER_FALLBACK", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ConfiguredLocationAPI {
    ANDROID_MANAGER,
    FUSED_PROVIDER,
    FALLBACK_PROVIDER,
    SIMULATED_PROVIDER,
    LOCATION_FUSER,
    LOCATION_FUSER_FALLBACK;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<ConfiguredLocationAPI> getEntries() {
        return $ENTRIES;
    }
}
