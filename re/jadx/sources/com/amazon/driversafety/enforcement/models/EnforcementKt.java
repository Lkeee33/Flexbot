package com.amazon.driversafety.enforcement.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Enforcement.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"pointsForEnforcementTypeAndSeverity", "", "type", "Lcom/amazon/driversafety/enforcement/models/EnforcementType;", "severity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;", "RabbitEnforcementAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EnforcementKt {

    /* JADX INFO: compiled from: Enforcement.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnforcementSeverityLevel.values().length];
            try {
                iArr[EnforcementSeverityLevel.SEVERE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnforcementSeverityLevel.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnforcementType.values().length];
            try {
                iArr2[EnforcementType.SPEEDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnforcementType.HARD_ACCELERATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnforcementType.HARD_BRAKING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnforcementType.HARD_CORNERING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final int pointsForEnforcementTypeAndSeverity(EnforcementType type, EnforcementSeverityLevel severity) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(severity, "severity");
        int i2 = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i2 == 1) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
            if (i3 != 1) {
                return i3 != 2 ? 0 : 2;
            }
            return 6;
        }
        if (i2 == 2) {
            int i4 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
            if (i4 != 1) {
                return i4 != 2 ? 0 : 1;
            }
            return 2;
        }
        if (i2 == 3) {
            int i5 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
            if (i5 != 1) {
                return i5 != 2 ? 0 : 1;
            }
            return 3;
        }
        if (i2 != 4) {
            return 0;
        }
        int i6 = WhenMappings.$EnumSwitchMapping$0[severity.ordinal()];
        if (i6 != 1) {
            return i6 != 2 ? 0 : 1;
        }
        return 3;
    }
}
