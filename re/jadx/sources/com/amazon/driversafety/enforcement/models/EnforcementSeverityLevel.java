package com.amazon.driversafety.enforcement.models;

import com.amazon.driversafety.telematics.event.EventSeverity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementSeverity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;", "", "<init>", "(Ljava/lang/String;I)V", "LOW", "MODERATE", "SEVERE", "Companion", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EnforcementSeverityLevel {
    LOW,
    MODERATE,
    SEVERE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EnforcementSeverity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0005¨\u0006\r"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel$Companion;", "", "<init>", "()V", "fromValue", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;", "value", "", "severityLevelFromEventSeverity", "eventSeverity", "Lcom/amazon/driversafety/telematics/event/EventSeverity;", "eventSeverityFromSeverityLevel", "severityLevel", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: EnforcementSeverity.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[EventSeverity.values().length];
                try {
                    iArr[EventSeverity.Low.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EventSeverity.Moderate.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EventSeverity.Severe.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[EnforcementSeverityLevel.values().length];
                try {
                    iArr2[EnforcementSeverityLevel.LOW.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[EnforcementSeverityLevel.MODERATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[EnforcementSeverityLevel.SEVERE.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EventSeverity eventSeverityFromSeverityLevel(EnforcementSeverityLevel severityLevel) {
            int i2 = severityLevel == null ? -1 : WhenMappings.$EnumSwitchMapping$1[severityLevel.ordinal()];
            if (i2 == 1) {
                return EventSeverity.Low;
            }
            if (i2 == 2) {
                return EventSeverity.Moderate;
            }
            if (i2 != 3) {
                return null;
            }
            return EventSeverity.Severe;
        }

        public final EnforcementSeverityLevel fromValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int iHashCode = value.hashCode();
            if (iHashCode != -1852393868) {
                if (iHashCode != 75572) {
                    if (iHashCode == 163769603 && value.equals("MODERATE")) {
                        return EnforcementSeverityLevel.MODERATE;
                    }
                } else if (value.equals("LOW")) {
                    return EnforcementSeverityLevel.LOW;
                }
            } else if (value.equals("SEVERE")) {
                return EnforcementSeverityLevel.SEVERE;
            }
            throw new IllegalArgumentException();
        }

        public final EnforcementSeverityLevel severityLevelFromEventSeverity(EventSeverity eventSeverity) {
            Intrinsics.checkNotNullParameter(eventSeverity, "eventSeverity");
            int i2 = WhenMappings.$EnumSwitchMapping$0[eventSeverity.ordinal()];
            if (i2 == 1) {
                return EnforcementSeverityLevel.LOW;
            }
            if (i2 == 2) {
                return EnforcementSeverityLevel.MODERATE;
            }
            if (i2 == 3) {
                return EnforcementSeverityLevel.SEVERE;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<EnforcementSeverityLevel> getEntries() {
        return $ENTRIES;
    }
}
