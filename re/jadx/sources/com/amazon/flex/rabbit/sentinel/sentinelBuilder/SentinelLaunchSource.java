package com.amazon.flex.rabbit.sentinel.sentinelBuilder;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SentinelCache.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/sentinelBuilder/SentinelLaunchSource;", "", "source", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSource", "()Ljava/lang/String;", "INSTANT_OFFERS", "BEFORE_PICK_UP", "DA_ON_DUTY", "DRIVER_OUT_ON_ROAD", "POST_SESSION", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SentinelLaunchSource {
    INSTANT_OFFERS("instant_offers"),
    BEFORE_PICK_UP("before_pickup"),
    DA_ON_DUTY(SentinelCache.SOURCE_DA_ON_DUTY),
    DRIVER_OUT_ON_ROAD(SentinelCache.SOURCE_DA_OUT_ON_ROAD),
    POST_SESSION(SentinelCache.SOURCE_POST_SESSION);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String source;

    SentinelLaunchSource(String str) {
        this.source = str;
    }

    public static EnumEntries<SentinelLaunchSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }
}
