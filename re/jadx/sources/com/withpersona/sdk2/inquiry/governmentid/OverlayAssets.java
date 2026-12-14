package com.withpersona.sdk2.inquiry.governmentid;

import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: IdFrameHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OverlayAssets {
    public final int guideDrawable;
    public final int hintAnimation;

    public OverlayAssets(@RawRes int i2, @DrawableRes int i3) {
        this.hintAnimation = i2;
        this.guideDrawable = i3;
    }

    public static OverlayAssets copy$default(OverlayAssets overlayAssets, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = overlayAssets.hintAnimation;
        }
        if ((i4 & 2) != 0) {
            i3 = overlayAssets.guideDrawable;
        }
        overlayAssets.getClass();
        return new OverlayAssets(i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverlayAssets)) {
            return false;
        }
        OverlayAssets overlayAssets = (OverlayAssets) obj;
        return this.hintAnimation == overlayAssets.hintAnimation && this.guideDrawable == overlayAssets.guideDrawable;
    }

    public final int hashCode() {
        return Integer.hashCode(this.guideDrawable) + (Integer.hashCode(this.hintAnimation) * 31);
    }

    public final String toString() {
        return ExternalValue$$ExternalSyntheticOutline0.m("OverlayAssets(hintAnimation=", this.hintAnimation, ", guideDrawable=", this.guideDrawable, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
