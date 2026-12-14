package com.withpersona.sdk2.inquiry.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: InquiryIntentKeys.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/withpersona/sdk2/inquiry/internal/InquiryIntentKeys$Status", "", "Lcom/withpersona/sdk2/inquiry/internal/InquiryIntentKeys$Status;", "<init>", "(Ljava/lang/String;I)V", "INQUIRY_COMPLETE", "INQUIRY_CANCELED", "INQUIRY_ERROR", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum InquiryIntentKeys$Status {
    INQUIRY_COMPLETE,
    INQUIRY_CANCELED,
    INQUIRY_ERROR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<InquiryIntentKeys$Status> getEntries() {
        return $ENTRIES;
    }
}
