package com.amazon.rabbit.android.data.ptrs.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportRequestTag.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequestTag;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SPECIAL_HANDLING_HEAVY_BULKY", "AMXL_UNSCHEDULED_CRETURN", "SSD", "SSD_GROCERY", "INTERNAL_LEG", "TIPPABLE", "PRIORITIZED_BUSINESS_HOURS_ADHERENCE", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TransportRequestTag {
    SPECIAL_HANDLING_HEAVY_BULKY("SpecialHandlingHB"),
    AMXL_UNSCHEDULED_CRETURN("UnscheduledReturn"),
    SSD("SSD"),
    SSD_GROCERY("SSD_GROCERY"),
    INTERNAL_LEG("INTERNAL_LEG"),
    TIPPABLE("TIPPABLE"),
    PRIORITIZED_BUSINESS_HOURS_ADHERENCE("PrioritizedBusinessHoursAdherence");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: TransportRequestTag.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequestTag$Companion;", "", "<init>", "()V", "forValues", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequestTag;", "values", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final List<TransportRequestTag> forValues(List<String> values) {
            TransportRequestTag transportRequestTag;
            Intrinsics.checkNotNullParameter(values, "values");
            ArrayList arrayList = new ArrayList();
            for (String str : values) {
                TransportRequestTag[] transportRequestTagArrValues = TransportRequestTag.values();
                int length = transportRequestTagArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        transportRequestTag = null;
                        break;
                    }
                    transportRequestTag = transportRequestTagArrValues[i2];
                    if (Intrinsics.areEqual(transportRequestTag.getValue(), str)) {
                        break;
                    }
                    i2++;
                }
                if (transportRequestTag != null) {
                    arrayList.add(transportRequestTag);
                }
            }
            return arrayList;
        }
    }

    TransportRequestTag(String str) {
        this.value = str;
    }

    @JvmStatic
    public static final List<TransportRequestTag> forValues(List<String> list) {
        return INSTANCE.forValues(list);
    }

    public static EnumEntries<TransportRequestTag> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
