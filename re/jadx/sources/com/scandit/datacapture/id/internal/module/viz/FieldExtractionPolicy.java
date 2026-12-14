package com.scandit.datacapture.id.internal.module.viz;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VizBackendExtensions.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/scandit/datacapture/id/internal/module/viz/FieldExtractionPolicy;", "", "(Ljava/lang/String;I)V", "PREFER_VIZ_RESULT", "PREFER_SCANNING_RESULT", "scandit-id-capture"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum FieldExtractionPolicy {
    PREFER_VIZ_RESULT,
    PREFER_SCANNING_RESULT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FieldExtractionPolicy> getEntries() {
        return $ENTRIES;
    }
}
