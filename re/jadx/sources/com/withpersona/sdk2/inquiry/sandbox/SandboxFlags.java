package com.withpersona.sdk2.inquiry.sandbox;

import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxFlags.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sandbox/SandboxFlags;", "", "<init>", "()V", "Companion", "ForcedStatus", "sandbox_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SandboxFlags {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public boolean isSandboxModeEnabled;
    public ForcedStatus debugForcedStatus = ForcedStatus.Passed;
    public boolean simulateGovIdNfc = true;
    public final boolean simulateJpMyNumberNfc = true;

    /* JADX INFO: compiled from: SandboxFlags.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sandbox/SandboxFlags$Companion;", "", "<init>", "()V", "sandbox_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: SandboxFlags.kt */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ForcedStatus.values().length];
                try {
                    iArr[ForcedStatus.Failed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ForcedStatus.Passed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static String toKey(ForcedStatus forcedStatus) {
            Intrinsics.checkNotNullParameter(forcedStatus, "<this>");
            int i2 = WhenMappings.$EnumSwitchMapping$0[forcedStatus.ordinal()];
            if (i2 == 1) {
                return SingpassFlowHandler.STATUS_FAILED;
            }
            if (i2 == 2) {
                return "passed";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: SandboxFlags.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/sandbox/SandboxFlags$ForcedStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Failed", "Passed", "sandbox_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ForcedStatus {
        Failed,
        Passed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ForcedStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SandboxFlags.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForcedStatus.values().length];
            try {
                iArr[ForcedStatus.Failed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ForcedStatus.Passed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public SandboxFlags() {
    }
}
