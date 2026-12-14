package com.microblink.blinkid.core.settings;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/microblink/blinkid/core/settings/AnonymizationMode;", "", "(Ljava/lang/String;I)V", StandardDeliveryMetrics.NONE, "ImageOnly", "ResultFieldsOnly", "FullResult", "blinkid-core_distribute"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AnonymizationMode {
    None,
    ImageOnly,
    ResultFieldsOnly,
    FullResult;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AnonymizationMode> getEntries() {
        return $ENTRIES;
    }
}
