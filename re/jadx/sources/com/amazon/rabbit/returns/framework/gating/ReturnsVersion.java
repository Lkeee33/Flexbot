package com.amazon.rabbit.returns.framework.gating;

import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnsVersion.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "", "versionName", "", "intValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getVersionName", "()Ljava/lang/String;", "getIntValue", "()I", "HOMECOMING_VERSION_V1", "LIGHTHOUSE_VERSION_V1", "HOMECOMING_VERSION_V2", "LIGHTHOUSE_VERSION_V2", "HOMECOMING_VERSION_V3", "LIGHTHOUSE_VERSION_V3", "REVY_BACKHAUL_HOMECOMING_V1", "REVY_BACKHAUL_LIGHTHOUSE_V1", "CRETURNS_VERSION_V2", "CRETURNS_VERSION_V3", "ZAZU_VERSION_V6", "MULTI_TURN_V1", "CONTROL", "Companion", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ReturnsVersion {
    HOMECOMING_VERSION_V1("H1", 3),
    LIGHTHOUSE_VERSION_V1("L1", 3),
    HOMECOMING_VERSION_V2("H2", 4),
    LIGHTHOUSE_VERSION_V2("L2", 4),
    HOMECOMING_VERSION_V3("H3", 11),
    LIGHTHOUSE_VERSION_V3("L3", 11),
    REVY_BACKHAUL_HOMECOMING_V1("RBH1", 11),
    REVY_BACKHAUL_LIGHTHOUSE_V1("RBL1", 11),
    CRETURNS_VERSION_V2("C2", 9),
    CRETURNS_VERSION_V3("C3", 10),
    ZAZU_VERSION_V6("Z6", 10),
    MULTI_TURN_V1("MT1", 0, 2, null),
    CONTROL("C", 0);

    private final int intValue;
    private final String versionName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ReturnsVersion.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion$Companion;", "", "<init>", "()V", "invoke", "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "rawValue", "", "versionIsZazu", "", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "versionIsCReturns", "versionIsRevyBackhaul", "RabbitReturnsFramework-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ReturnsVersion.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReturnsVersion.values().length];
                try {
                    iArr[ReturnsVersion.HOMECOMING_VERSION_V1.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V1.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ReturnsVersion.HOMECOMING_VERSION_V2.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V2.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ReturnsVersion.HOMECOMING_VERSION_V3.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ReturnsVersion.LIGHTHOUSE_VERSION_V3.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ReturnsVersion.REVY_BACKHAUL_HOMECOMING_V1.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ReturnsVersion.REVY_BACKHAUL_LIGHTHOUSE_V1.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ReturnsVersion.ZAZU_VERSION_V6.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ReturnsVersion.CRETURNS_VERSION_V2.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ReturnsVersion.CRETURNS_VERSION_V3.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[ReturnsVersion.MULTI_TURN_V1.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[ReturnsVersion.CONTROL.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReturnsVersion invoke(String rawValue) {
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (ReturnsVersion returnsVersion : ReturnsVersion.values()) {
                if (Intrinsics.areEqual(returnsVersion.getVersionName(), rawValue)) {
                    return returnsVersion;
                }
            }
            return null;
        }

        public final boolean versionIsCReturns(ReturnsVersion returnsVersion) {
            Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
            switch (WhenMappings.$EnumSwitchMapping$0[returnsVersion.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return false;
                case 10:
                case 11:
                    return true;
                case 12:
                case 13:
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final boolean versionIsRevyBackhaul(ReturnsVersion returnsVersion) {
            Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
            int i2 = WhenMappings.$EnumSwitchMapping$0[returnsVersion.ordinal()];
            return i2 == 7 || i2 == 8;
        }

        public final boolean versionIsZazu(ReturnsVersion returnsVersion) {
            Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
            switch (WhenMappings.$EnumSwitchMapping$0[returnsVersion.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    return false;
                case 9:
                case 10:
                case 11:
                    return true;
                case 12:
                case 13:
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    ReturnsVersion(String str, int i2) {
        this.versionName = str;
        this.intValue = i2;
    }

    /* synthetic */ ReturnsVersion(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 12 : i2);
    }

    public static EnumEntries<ReturnsVersion> getEntries() {
        return $ENTRIES;
    }

    public final int getIntValue() {
        return this.intValue;
    }

    public final String getVersionName() {
        return this.versionName;
    }
}
