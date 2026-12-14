package com.amazon.android.strictmode;

import android.os.StrictMode;
import com.amazon.rabbit.android.log.RLog;
import java.util.concurrent.Executor;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StrictModeManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Singleton
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/android/strictmode/StrictModeManager;", "", "<init>", "()V", "threadPolicyBuilder", "Landroid/os/StrictMode$ThreadPolicy$Builder;", "vmPolicyBuilder", "Landroid/os/StrictMode$VmPolicy$Builder;", "initialize", "", "addEnforcement", "enforcementType", "Lcom/amazon/android/strictmode/StrictModeManager$EnforcementType;", "addPenalty", "penaltyType", "Lcom/amazon/android/strictmode/StrictModeManager$PenaltyType;", "setOnThreadViolationListener", "executor", "Ljava/util/concurrent/Executor;", "listener", "Landroid/os/StrictMode$OnThreadViolationListener;", "setOnOnVmViolationListener", "Landroid/os/StrictMode$OnVmViolationListener;", "PenaltyType", "EnforcementType", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StrictModeManager {
    private final StrictMode.ThreadPolicy.Builder threadPolicyBuilder = new StrictMode.ThreadPolicy.Builder();
    private final StrictMode.VmPolicy.Builder vmPolicyBuilder = new StrictMode.VmPolicy.Builder();

    /* JADX INFO: compiled from: StrictModeManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/android/strictmode/StrictModeManager$EnforcementType;", "", "<init>", "(Ljava/lang/String;I)V", "LENIENT", "STRICT", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum EnforcementType {
        LENIENT,
        STRICT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnforcementType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: StrictModeManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/android/strictmode/StrictModeManager$PenaltyType;", "", "<init>", "(Ljava/lang/String;I)V", "LOG", "DIALOG", "DEATH_ON_NETWORK", "DROPBOX", "DEATH", "FLASH_SCREEN", "AppQualityStatsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PenaltyType {
        LOG,
        DIALOG,
        DEATH_ON_NETWORK,
        DROPBOX,
        DEATH,
        FLASH_SCREEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PenaltyType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: StrictModeManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnforcementType.values().length];
            try {
                iArr[EnforcementType.LENIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnforcementType.STRICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PenaltyType.values().length];
            try {
                iArr2[PenaltyType.LOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PenaltyType.DIALOG.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PenaltyType.DEATH_ON_NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PenaltyType.DROPBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PenaltyType.DEATH.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PenaltyType.FLASH_SCREEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Inject
    public StrictModeManager() {
    }

    public final void addEnforcement(EnforcementType enforcementType) {
        Intrinsics.checkNotNullParameter(enforcementType, "enforcementType");
        int i2 = WhenMappings.$EnumSwitchMapping$0[enforcementType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.threadPolicyBuilder.detectAll();
            this.vmPolicyBuilder.detectAll();
            return;
        }
        this.threadPolicyBuilder.detectNetwork();
        this.threadPolicyBuilder.detectDiskWrites();
        this.threadPolicyBuilder.detectDiskReads();
        this.vmPolicyBuilder.detectActivityLeaks();
        this.vmPolicyBuilder.detectLeakedRegistrationObjects();
    }

    public final void addPenalty(PenaltyType penaltyType) {
        Intrinsics.checkNotNullParameter(penaltyType, "penaltyType");
        switch (WhenMappings.$EnumSwitchMapping$1[penaltyType.ordinal()]) {
            case 1:
                this.threadPolicyBuilder.penaltyLog();
                this.vmPolicyBuilder.penaltyLog();
                return;
            case 2:
                this.threadPolicyBuilder.penaltyDialog();
                this.vmPolicyBuilder.penaltyLog();
                return;
            case 3:
                this.threadPolicyBuilder.penaltyDeathOnNetwork();
                this.vmPolicyBuilder.penaltyDeath();
                return;
            case 4:
                this.threadPolicyBuilder.penaltyDropBox();
                this.vmPolicyBuilder.penaltyDropBox();
                return;
            case 5:
                this.threadPolicyBuilder.penaltyDeath();
                this.vmPolicyBuilder.penaltyDeath();
                return;
            case 6:
                this.threadPolicyBuilder.penaltyFlashScreen();
                this.vmPolicyBuilder.penaltyLog();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void initialize() {
        RLog.i("StrictModeManager", "Strict mode enabled !", (Throwable) null);
        StrictMode.setThreadPolicy(this.threadPolicyBuilder.build());
        StrictMode.setVmPolicy(this.vmPolicyBuilder.build());
    }

    public final void setOnOnVmViolationListener(Executor executor, StrictMode.OnVmViolationListener listener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.vmPolicyBuilder.penaltyListener(executor, listener);
    }

    public final void setOnThreadViolationListener(Executor executor, StrictMode.OnThreadViolationListener listener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.threadPolicyBuilder.penaltyListener(executor, listener);
    }
}
