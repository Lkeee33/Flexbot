package com.scandit.datacapture.core.internal.sdk.ui.hint;

import com.scandit.datacapture.core.internal.module.ui.NativeGuidanceHint;
import com.scandit.datacapture.core.internal.module.ui.NativeHintStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class GuidanceHint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeGuidanceHint f7226a;

    public GuidanceHint(NativeGuidanceHint nativeGuidanceHint) {
        Intrinsics.checkNotNullParameter(nativeGuidanceHint, "native");
        this.f7226a = nativeGuidanceHint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuidanceHint)) {
            return false;
        }
        return Intrinsics.areEqual(this.f7226a, ((GuidanceHint) obj).f7226a);
    }

    public final NativeHintStyle getHintStyle() {
        NativeHintStyle hintStyle = this.f7226a.getHintStyle();
        Intrinsics.checkNotNullExpressionValue(hintStyle, "getHintStyle(...)");
        return hintStyle;
    }

    public final int hashCode() {
        return this.f7226a.hashCode();
    }
}
