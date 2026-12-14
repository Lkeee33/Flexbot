package com.withpersona.sdk2.inquiry.internal.network;

import com.amazon.coral.profiler.ProfilerCategory;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ErrorRequest;", "", "ErrorType", "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ErrorRequest {
    public final Object debugDescription;
    public final ErrorType errorType;

    /* JADX INFO: compiled from: ErrorRequest.kt */
    @JsonClass(generateAdapter = false)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/network/ErrorRequest$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Camera", "Network", "Permissions", "Nfc", ProfilerCategory.OTHER, "inquiry-internal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        Camera,
        Network,
        Permissions,
        Nfc,
        Other;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    public ErrorRequest(ErrorType errorType, Object obj) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.errorType = errorType;
        this.debugDescription = obj;
    }
}
