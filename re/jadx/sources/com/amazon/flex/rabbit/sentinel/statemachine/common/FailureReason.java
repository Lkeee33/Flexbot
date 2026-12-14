package com.amazon.flex.rabbit.sentinel.statemachine.common;

import com.amazon.minerva.client.thirdparty.transport.UploadResult;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.utils.NewsFeedMetrics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: UploadAssetEventSM.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/common/FailureReason;", "", "<init>", "(Ljava/lang/String;I)V", "EXPIRED_URL", NewsFeedMetrics.ERROR_TYPE_INVALID_URL, "NETWORK_ISSUE", UploadResult.SERVER_ERROR, UploadResult.CLIENT_ERROR, "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FailureReason {
    EXPIRED_URL,
    MALFORMED_URL,
    NETWORK_ISSUE,
    SERVER_ERROR,
    CLIENT_ERROR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FailureReason> getEntries() {
        return $ENTRIES;
    }
}
