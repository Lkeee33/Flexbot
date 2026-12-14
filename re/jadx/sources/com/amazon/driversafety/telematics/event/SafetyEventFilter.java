package com.amazon.driversafety.telematics.event;

import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEventFilter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/amazon/driversafety/telematics/event/SafetyEventFilter;", "", "<init>", "(Ljava/lang/String;I)V", StandardDeliveryMetrics.NONE, "All", "NoLocationAcceleration", "NoNoneSpeeding", "LowModerateSevereSpeeding", "ModerateSevereSpeeding", "SevereSpeeding", "Companion", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SafetyEventFilter {
    None,
    All,
    NoLocationAcceleration,
    NoNoneSpeeding,
    LowModerateSevereSpeeding,
    ModerateSevereSpeeding,
    SevereSpeeding;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SafetyEventFilter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/telematics/event/SafetyEventFilter$Companion;", "", "<init>", "()V", "fromWeblabTreatment", "Lcom/amazon/driversafety/telematics/event/SafetyEventFilter;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final SafetyEventFilter fromWeblabTreatment(String treatment) {
            Intrinsics.checkNotNullParameter(treatment, "treatment");
            int iHashCode = treatment.hashCode();
            if (iHashCode != 67) {
                switch (iHashCode) {
                    case 2653:
                        if (treatment.equals("T1")) {
                            return SafetyEventFilter.All;
                        }
                        break;
                    case 2654:
                        if (treatment.equals("T2")) {
                            return SafetyEventFilter.NoLocationAcceleration;
                        }
                        break;
                    case 2655:
                        if (treatment.equals("T3")) {
                            return SafetyEventFilter.NoNoneSpeeding;
                        }
                        break;
                    case 2656:
                        if (treatment.equals("T4")) {
                            return SafetyEventFilter.LowModerateSevereSpeeding;
                        }
                        break;
                    case 2657:
                        if (treatment.equals("T5")) {
                            return SafetyEventFilter.ModerateSevereSpeeding;
                        }
                        break;
                    case 2658:
                        if (treatment.equals(WeblabId.TREATMENT_SIXTH_VARIATION)) {
                            return SafetyEventFilter.SevereSpeeding;
                        }
                        break;
                }
            } else if (treatment.equals("C")) {
                return SafetyEventFilter.None;
            }
            return SafetyEventFilter.None;
        }
    }

    public static EnumEntries<SafetyEventFilter> getEntries() {
        return $ENTRIES;
    }
}
