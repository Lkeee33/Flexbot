package com.amazon.driversafety.enforcement.models;

import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.transportercommon.model.TransportationMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyTransportationMode.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/SafetyTransportationMode;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TWO_WHEELER", "FOUR_WHEELER", "UNSUPPORTED", "Companion", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SafetyTransportationMode {
    TWO_WHEELER("TWO_WHEELER"),
    FOUR_WHEELER("FOUR_WHEELER"),
    UNSUPPORTED("UNSUPPORTED");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: SafetyTransportationMode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/SafetyTransportationMode$Companion;", "", "<init>", "()V", "fromMode", "Lcom/amazon/driversafety/enforcement/models/SafetyTransportationMode;", ConfigurationConstants.AttrKeys.mode, "Lcom/amazon/transportercommon/model/TransportationMode;", "fromValue", "value", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: SafetyTransportationMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TransportationMode.values().length];
                try {
                    iArr[TransportationMode.BIKING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TransportationMode.MOTORCYCLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TransportationMode.DRIVING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SafetyTransportationMode fromMode(TransportationMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
            if (i2 == 1 || i2 == 2) {
                return SafetyTransportationMode.TWO_WHEELER;
            }
            return i2 != 3 ? SafetyTransportationMode.UNSUPPORTED : SafetyTransportationMode.FOUR_WHEELER;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            if (r1.equals("four_wheeler") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            if (r1.equals("fourWheeler") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        
            if (r1.equals("FOUR_WHEELER") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        
            return com.amazon.driversafety.enforcement.models.SafetyTransportationMode.FOUR_WHEELER;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
        
            if (r1.equals("TWO_WHEELER") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
        
            return com.amazon.driversafety.enforcement.models.SafetyTransportationMode.TWO_WHEELER;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
        
            if (r1.equals("twoWheeler") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if (r1.equals("two_wheeler") == false) goto L24;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.amazon.driversafety.enforcement.models.SafetyTransportationMode fromValue(java.lang.String r1) {
            /*
                r0 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                int r0 = r1.hashCode()
                switch(r0) {
                    case -1498027499: goto L40;
                    case -1391718641: goto L34;
                    case -168234686: goto L2b;
                    case 650611503: goto L22;
                    case 708622933: goto L18;
                    case 1496204636: goto Le;
                    default: goto Ld;
                }
            Ld:
                goto L48
            Le:
                java.lang.String r0 = "twoWheeler"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L4b
                goto L48
            L18:
                java.lang.String r0 = "two_wheeler"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L4b
                goto L48
            L22:
                java.lang.String r0 = "four_wheeler"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L3d
                goto L48
            L2b:
                java.lang.String r0 = "fourWheeler"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L3d
                goto L48
            L34:
                java.lang.String r0 = "FOUR_WHEELER"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L3d
                goto L48
            L3d:
                com.amazon.driversafety.enforcement.models.SafetyTransportationMode r0 = com.amazon.driversafety.enforcement.models.SafetyTransportationMode.FOUR_WHEELER
                return r0
            L40:
                java.lang.String r0 = "TWO_WHEELER"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L4b
            L48:
                com.amazon.driversafety.enforcement.models.SafetyTransportationMode r0 = com.amazon.driversafety.enforcement.models.SafetyTransportationMode.UNSUPPORTED
                return r0
            L4b:
                com.amazon.driversafety.enforcement.models.SafetyTransportationMode r0 = com.amazon.driversafety.enforcement.models.SafetyTransportationMode.TWO_WHEELER
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.driversafety.enforcement.models.SafetyTransportationMode.Companion.fromValue(java.lang.String):com.amazon.driversafety.enforcement.models.SafetyTransportationMode");
        }
    }

    SafetyTransportationMode(String str) {
        this.value = str;
    }

    public static EnumEntries<SafetyTransportationMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
