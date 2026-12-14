package com.scandit.datacapture.core.internal.sdk.ui.hint;

import com.scandit.datacapture.core.internal.module.ui.NativeToastHint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class ToastHint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NativeToastHint f7237a;

    public ToastHint(NativeToastHint nativeToastHint) {
        Intrinsics.checkNotNullParameter(nativeToastHint, "native");
        this.f7237a = nativeToastHint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToastHint)) {
            return false;
        }
        return Intrinsics.areEqual(this.f7237a, ((ToastHint) obj).f7237a);
    }

    public final int hashCode() {
        return this.f7237a.hashCode();
    }
}
