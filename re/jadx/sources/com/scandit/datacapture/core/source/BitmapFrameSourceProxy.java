package com.scandit.datacapture.core.source;

import com.scandit.datacapture.core.common.async.Callback;
import com.scandit.datacapture.core.internal.sdk.common.async.NativeWrappedFuture;
import com.scandit.datacapture.core.internal.sdk.extensions.NativeExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public interface BitmapFrameSourceProxy {

    public static final class DefaultImpls {
        public static void switchToDesiredState(BitmapFrameSourceProxy bitmapFrameSourceProxy, FrameSourceState desiredState, Callback<? super Boolean> callback) {
            Intrinsics.checkNotNullParameter(desiredState, "desiredState");
            NativeExtensionsKt.andThen(bitmapFrameSourceProxy._switchToDesiredState(desiredState), callback);
        }
    }

    NativeWrappedFuture _switchToDesiredState(FrameSourceState frameSourceState);
}
