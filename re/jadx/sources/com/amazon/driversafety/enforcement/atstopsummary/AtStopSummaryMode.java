package com.amazon.driversafety.enforcement.atstopsummary;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopSummaryMode.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/driversafety/enforcement/atstopsummary/AtStopSummaryMode;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "NETRADYNE", "SAFEGUARD", "ALL", "Companion", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AtStopSummaryMode {
    DISABLED,
    NETRADYNE,
    SAFEGUARD,
    ALL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: AtStopSummaryMode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/enforcement/atstopsummary/AtStopSummaryMode$Companion;", "", "<init>", "()V", "fromWeblabTreatment", "Lcom/amazon/driversafety/enforcement/atstopsummary/AtStopSummaryMode;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final AtStopSummaryMode fromWeblabTreatment(String treatment) {
            Intrinsics.checkNotNullParameter(treatment, "treatment");
            int iHashCode = treatment.hashCode();
            if (iHashCode != 67) {
                switch (iHashCode) {
                    case 2653:
                        if (treatment.equals("T1")) {
                            return AtStopSummaryMode.NETRADYNE;
                        }
                        break;
                    case 2654:
                        if (treatment.equals("T2")) {
                            return AtStopSummaryMode.SAFEGUARD;
                        }
                        break;
                    case 2655:
                        if (treatment.equals("T3")) {
                            return AtStopSummaryMode.ALL;
                        }
                        break;
                }
            } else if (treatment.equals("C")) {
                return AtStopSummaryMode.DISABLED;
            }
            return AtStopSummaryMode.DISABLED;
        }
    }

    public static EnumEntries<AtStopSummaryMode> getEntries() {
        return $ENTRIES;
    }
}
