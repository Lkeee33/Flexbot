package com.withpersona.sdk2.inquiry.sandbox;

import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SandboxScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SandboxScreen<R> {
    public final Function0<SandboxFlags.ForcedStatus> getCurrentForcedStatus;
    public final R mainScreen;
    public final Function0<Unit> onFabClick;
    public final Function1<Boolean, Unit> onSimulateGovIdNfcChanged;
    public final boolean simulateGovIdNfc;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxScreen(R mainScreen, Function0<Unit> onFabClick, Function0<? extends SandboxFlags.ForcedStatus> getCurrentForcedStatus, boolean z2, Function1<? super Boolean, Unit> onSimulateGovIdNfcChanged) {
        Intrinsics.checkNotNullParameter(mainScreen, "mainScreen");
        Intrinsics.checkNotNullParameter(onFabClick, "onFabClick");
        Intrinsics.checkNotNullParameter(getCurrentForcedStatus, "getCurrentForcedStatus");
        Intrinsics.checkNotNullParameter(onSimulateGovIdNfcChanged, "onSimulateGovIdNfcChanged");
        this.mainScreen = mainScreen;
        this.onFabClick = onFabClick;
        this.getCurrentForcedStatus = getCurrentForcedStatus;
        this.simulateGovIdNfc = z2;
        this.onSimulateGovIdNfcChanged = onSimulateGovIdNfcChanged;
    }

    public static SandboxScreen copy$default(SandboxScreen sandboxScreen, Object mainScreen, Function0 onFabClick, Function0 getCurrentForcedStatus, boolean z2, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mainScreen = sandboxScreen.mainScreen;
        }
        if ((i2 & 2) != 0) {
            onFabClick = sandboxScreen.onFabClick;
        }
        if ((i2 & 4) != 0) {
            getCurrentForcedStatus = sandboxScreen.getCurrentForcedStatus;
        }
        if ((i2 & 8) != 0) {
            z2 = sandboxScreen.simulateGovIdNfc;
        }
        if ((i2 & 16) != 0) {
            function1 = sandboxScreen.onSimulateGovIdNfcChanged;
        }
        Function1 onSimulateGovIdNfcChanged = function1;
        sandboxScreen.getClass();
        Intrinsics.checkNotNullParameter(mainScreen, "mainScreen");
        Intrinsics.checkNotNullParameter(onFabClick, "onFabClick");
        Intrinsics.checkNotNullParameter(getCurrentForcedStatus, "getCurrentForcedStatus");
        Intrinsics.checkNotNullParameter(onSimulateGovIdNfcChanged, "onSimulateGovIdNfcChanged");
        Function0 function0 = getCurrentForcedStatus;
        return new SandboxScreen(mainScreen, onFabClick, function0, z2, onSimulateGovIdNfcChanged);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SandboxScreen)) {
            return false;
        }
        SandboxScreen sandboxScreen = (SandboxScreen) obj;
        return Intrinsics.areEqual(this.mainScreen, sandboxScreen.mainScreen) && Intrinsics.areEqual(this.onFabClick, sandboxScreen.onFabClick) && Intrinsics.areEqual(this.getCurrentForcedStatus, sandboxScreen.getCurrentForcedStatus) && this.simulateGovIdNfc == sandboxScreen.simulateGovIdNfc && Intrinsics.areEqual(this.onSimulateGovIdNfcChanged, sandboxScreen.onSimulateGovIdNfcChanged);
    }

    public final int hashCode() {
        return this.onSimulateGovIdNfcChanged.hashCode() + J$$ExternalSyntheticOutline0.m(GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(this.mainScreen.hashCode() * 31, 31, this.onFabClick), 31, this.getCurrentForcedStatus), 31, this.simulateGovIdNfc);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SandboxScreen(mainScreen=");
        sb.append(this.mainScreen);
        sb.append(", onFabClick=");
        sb.append(this.onFabClick);
        sb.append(", getCurrentForcedStatus=");
        sb.append(this.getCurrentForcedStatus);
        sb.append(", simulateGovIdNfc=");
        sb.append(this.simulateGovIdNfc);
        sb.append(", onSimulateGovIdNfcChanged=");
        return GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(sb, this.onSimulateGovIdNfcChanged, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
