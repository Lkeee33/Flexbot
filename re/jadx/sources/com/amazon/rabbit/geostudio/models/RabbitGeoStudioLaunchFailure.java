package com.amazon.rabbit.geostudio.models;

import com.amazon.rabbit.android.util.FinishPickupUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RabbitGeoStudioLaunchFailure.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/geostudio/models/RabbitGeoStudioLaunchFailure;", "", "closeReason", "", "isOffline", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getCloseReason", "()Ljava/lang/String;", "()Z", FinishPickupUtils.ATTRIBUTE_NO_NETWORK, "WEB_CONTENT_ERROR", "TWA_LAUNCH_FAILED", "WEBVIEW_CRASHED", "UNEXPECTED", "RabbitGeoStudioIntegrationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RabbitGeoStudioLaunchFailure {
    NO_NETWORK(FinishPickupUtils.ATTRIBUTE_NO_NETWORK, true),
    WEB_CONTENT_ERROR("WEB_CONTENT_ERROR", true),
    TWA_LAUNCH_FAILED("TWA_LAUNCH_FAILED", false),
    WEBVIEW_CRASHED("WEBVIEW_CRASHED", false),
    UNEXPECTED("UNEXPECTED", false);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String closeReason;
    private final boolean isOffline;

    RabbitGeoStudioLaunchFailure(String str, boolean z2) {
        this.closeReason = str;
        this.isOffline = z2;
    }

    public static EnumEntries<RabbitGeoStudioLaunchFailure> getEntries() {
        return $ENTRIES;
    }

    public final String getCloseReason() {
        return this.closeReason;
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }
}
