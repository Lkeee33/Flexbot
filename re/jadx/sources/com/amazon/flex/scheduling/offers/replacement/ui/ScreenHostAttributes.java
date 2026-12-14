package com.amazon.flex.scheduling.offers.replacement.ui;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ReplacementOfferScreen.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/offers/replacement/ui/ScreenHostAttributes;", "", "heightPx", "", "topInsetPx", "bottomInsetPx", "clampToHalfScreen", "", "<init>", "(IIIZ)V", "getHeightPx", "()I", "getTopInsetPx", "getBottomInsetPx", "getClampToHalfScreen", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScreenHostAttributes {
    public static final int $stable = 0;
    private final int bottomInsetPx;
    private final boolean clampToHalfScreen;
    private final int heightPx;
    private final int topInsetPx;

    public ScreenHostAttributes() {
        this(0, 0, 0, false, 15, null);
    }

    public ScreenHostAttributes(int i2, int i3, int i4, boolean z2) {
        this.heightPx = i2;
        this.topInsetPx = i3;
        this.bottomInsetPx = i4;
        this.clampToHalfScreen = z2;
    }

    public /* synthetic */ ScreenHostAttributes(int i2, int i3, int i4, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) != 0 ? false : z2);
    }

    public static /* synthetic */ ScreenHostAttributes copy$default(ScreenHostAttributes screenHostAttributes, int i2, int i3, int i4, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = screenHostAttributes.heightPx;
        }
        if ((i5 & 2) != 0) {
            i3 = screenHostAttributes.topInsetPx;
        }
        if ((i5 & 4) != 0) {
            i4 = screenHostAttributes.bottomInsetPx;
        }
        if ((i5 & 8) != 0) {
            z2 = screenHostAttributes.clampToHalfScreen;
        }
        return screenHostAttributes.copy(i2, i3, i4, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTopInsetPx() {
        return this.topInsetPx;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBottomInsetPx() {
        return this.bottomInsetPx;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getClampToHalfScreen() {
        return this.clampToHalfScreen;
    }

    public final ScreenHostAttributes copy(int heightPx, int topInsetPx, int bottomInsetPx, boolean clampToHalfScreen) {
        return new ScreenHostAttributes(heightPx, topInsetPx, bottomInsetPx, clampToHalfScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenHostAttributes)) {
            return false;
        }
        ScreenHostAttributes screenHostAttributes = (ScreenHostAttributes) other;
        return this.heightPx == screenHostAttributes.heightPx && this.topInsetPx == screenHostAttributes.topInsetPx && this.bottomInsetPx == screenHostAttributes.bottomInsetPx && this.clampToHalfScreen == screenHostAttributes.clampToHalfScreen;
    }

    public final int getBottomInsetPx() {
        return this.bottomInsetPx;
    }

    public final boolean getClampToHalfScreen() {
        return this.clampToHalfScreen;
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public final int getTopInsetPx() {
        return this.topInsetPx;
    }

    public int hashCode() {
        return Boolean.hashCode(this.clampToHalfScreen) + F$$ExternalSyntheticOutline0.m(this.bottomInsetPx, F$$ExternalSyntheticOutline0.m(this.topInsetPx, Integer.hashCode(this.heightPx) * 31, 31), 31);
    }

    public String toString() {
        int i2 = this.heightPx;
        int i3 = this.topInsetPx;
        int i4 = this.bottomInsetPx;
        boolean z2 = this.clampToHalfScreen;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("ScreenHostAttributes(heightPx=", i2, ", topInsetPx=", i3, ", bottomInsetPx=");
        sbM.append(i4);
        sbM.append(", clampToHalfScreen=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
