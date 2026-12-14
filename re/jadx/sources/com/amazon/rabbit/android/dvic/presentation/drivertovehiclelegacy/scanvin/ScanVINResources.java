package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.scanvin;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import com.amazon.rabbit.android.presentation.scan.FullScreenScanFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/scanvin/ScanVINResources;", "", OTPStateMachineConstants.TOOLBAR_TITLE, "", FullScreenScanFragment.OVERLAY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getToolbarTitle$RabbitDriverToVehicle_Android_release", "()Ljava/lang/String;", "getOverlayText$RabbitDriverToVehicle_Android_release", "component1", "component1$RabbitDriverToVehicle_Android_release", "component2", "component2$RabbitDriverToVehicle_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanVINResources {
    public static final int $stable = 0;
    private final String overlayText;
    private final String toolbarTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public ScanVINResources() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ScanVINResources(String toolbarTitle, String overlayText) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(overlayText, "overlayText");
        this.toolbarTitle = toolbarTitle;
        this.overlayText = overlayText;
    }

    public /* synthetic */ ScanVINResources(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "SCAN VIN" : str, (i2 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ ScanVINResources copy$default(ScanVINResources scanVINResources, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanVINResources.toolbarTitle;
        }
        if ((i2 & 2) != 0) {
            str2 = scanVINResources.overlayText;
        }
        return scanVINResources.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    /* JADX INFO: renamed from: component2$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getOverlayText() {
        return this.overlayText;
    }

    public final ScanVINResources copy(String toolbarTitle, String overlayText) {
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(overlayText, "overlayText");
        return new ScanVINResources(toolbarTitle, overlayText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanVINResources)) {
            return false;
        }
        ScanVINResources scanVINResources = (ScanVINResources) other;
        return Intrinsics.areEqual(this.toolbarTitle, scanVINResources.toolbarTitle) && Intrinsics.areEqual(this.overlayText, scanVINResources.overlayText);
    }

    public final String getOverlayText$RabbitDriverToVehicle_Android_release() {
        return this.overlayText;
    }

    public final String getToolbarTitle$RabbitDriverToVehicle_Android_release() {
        return this.toolbarTitle;
    }

    public int hashCode() {
        return this.overlayText.hashCode() + (this.toolbarTitle.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ScanVINResources(toolbarTitle=", this.toolbarTitle, ", overlayText=", this.overlayText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
