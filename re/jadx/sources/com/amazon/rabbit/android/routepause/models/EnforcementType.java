package com.amazon.rabbit.android.routepause.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EnforcementType.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "", "<init>", "(Ljava/lang/String;I)V", "UNSAFE_EVENT_TYPE", "SEVERE_WEATHER_EVENT_TYPE", "TORNADO_EVENT_TYPE", "DSP_INITIATED_EVENT_TYPE", "DEFAULT_EVENT_TYPE", "Companion", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EnforcementType {
    UNSAFE_EVENT_TYPE,
    SEVERE_WEATHER_EVENT_TYPE,
    TORNADO_EVENT_TYPE,
    DSP_INITIATED_EVENT_TYPE,
    DEFAULT_EVENT_TYPE;

    private static final String DSP_INITIATED = "CORTEX_ROUTE_PAUSE_EVENT";
    private static final String STORM = "STORM";
    private static final String TORNADO = "TORNADO";
    private static final String UNSAFE_DRIVING = "UNSAFE_DRIVER_EVENT";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EnforcementType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/routepause/models/EnforcementType$Companion;", "", "<init>", "()V", "UNSAFE_DRIVING", "", "DSP_INITIATED", EnforcementType.TORNADO, EnforcementType.STORM, "toEnforcementType", "Lcom/amazon/rabbit/android/routepause/models/EnforcementType;", "enforcementName", "RabbitAndroidRoutePause_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final EnforcementType toEnforcementType(String enforcementName) {
            if (enforcementName == null) {
                return EnforcementType.DEFAULT_EVENT_TYPE;
            }
            switch (enforcementName.hashCode()) {
                case -419282123:
                    if (enforcementName.equals(EnforcementType.TORNADO)) {
                        return EnforcementType.TORNADO_EVENT_TYPE;
                    }
                    break;
                case 79233225:
                    if (enforcementName.equals(EnforcementType.STORM)) {
                        return EnforcementType.SEVERE_WEATHER_EVENT_TYPE;
                    }
                    break;
                case 240207325:
                    if (enforcementName.equals("CORTEX_ROUTE_PAUSE_EVENT")) {
                        return EnforcementType.DSP_INITIATED_EVENT_TYPE;
                    }
                    break;
                case 1550329244:
                    if (enforcementName.equals("UNSAFE_DRIVER_EVENT")) {
                        return EnforcementType.UNSAFE_EVENT_TYPE;
                    }
                    break;
            }
            return EnforcementType.DEFAULT_EVENT_TYPE;
        }
    }

    public static EnumEntries<EnforcementType> getEntries() {
        return $ENTRIES;
    }
}
