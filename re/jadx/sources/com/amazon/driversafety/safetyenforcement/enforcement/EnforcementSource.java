package com.amazon.driversafety.safetyenforcement.enforcement;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementSource.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/EnforcementSource;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "NETRADYNE", "PERPETUA", "NONE", "SAFEGUARD", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EnforcementSource {
    ALL,
    NETRADYNE,
    PERPETUA,
    NONE,
    SAFEGUARD;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EnforcementSource.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/EnforcementSource$Companion;", "", "<init>", "()V", "typeFromTreatment", "Lcom/amazon/driversafety/safetyenforcement/enforcement/EnforcementSource;", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnforcementSource typeFromTreatment(String treatment) {
            Intrinsics.checkNotNullParameter(treatment, "treatment");
            switch (treatment.hashCode()) {
                case 2653:
                    if (treatment.equals("T1")) {
                        return EnforcementSource.PERPETUA;
                    }
                    break;
                case 2654:
                    if (treatment.equals("T2")) {
                        return EnforcementSource.SAFEGUARD;
                    }
                    break;
                case 2655:
                    if (treatment.equals("T3")) {
                        return EnforcementSource.ALL;
                    }
                    break;
            }
            return EnforcementSource.NONE;
        }
    }

    public static EnumEntries<EnforcementSource> getEntries() {
        return $ENTRIES;
    }
}
