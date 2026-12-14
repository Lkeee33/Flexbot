package com.amazon.rabbit.activityhub.standingsV3.recordkeeping;

import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RequestRecordStatus.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u0011\u0010\f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/recordkeeping/RequestRecordStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "LOADING", "REQUEST_TIMEOUT", "RECEIVED_SUCCESS", "RECEIVED_FAIL", "isEnabled", "", "()Z", "isLoading", "isReceivedSuccess", "isWaitingRetry", "isReceivedResponse", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RequestRecordStatus {
    ENABLED,
    LOADING,
    REQUEST_TIMEOUT,
    RECEIVED_SUCCESS,
    RECEIVED_FAIL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RequestRecordStatus> getEntries() {
        return $ENTRIES;
    }

    public final boolean isEnabled() {
        return this == ENABLED;
    }

    public final boolean isLoading() {
        return this == LOADING;
    }

    public final boolean isReceivedResponse() {
        return SetsKt__SetsKt.setOf((Object[]) new RequestRecordStatus[]{RECEIVED_SUCCESS, RECEIVED_FAIL}).contains(this);
    }

    public final boolean isReceivedSuccess() {
        return this == RECEIVED_SUCCESS;
    }

    public final boolean isWaitingRetry() {
        return SetsKt__SetsKt.setOf((Object[]) new RequestRecordStatus[]{REQUEST_TIMEOUT, RECEIVED_SUCCESS, RECEIVED_FAIL}).contains(this);
    }
}
