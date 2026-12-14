package com.amazon.lastmile.app.platform.coroutine;

import androidx.exifinterface.media.ExifInterface;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"requireEmit", "", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/MutableSharedFlow;", "value", "(Lkotlinx/coroutines/flow/MutableSharedFlow;Ljava/lang/Object;)V", "scope-last-mile-public.release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SharedFlowKt {
    public static final <T> void requireEmit(MutableSharedFlow<T> mutableSharedFlow, T t2) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        if (!mutableSharedFlow.tryEmit(t2)) {
            throw new IllegalStateException(AesCmacKeyManager$$ExternalSyntheticLambda0.m(t2, "Couldn't emit new value ", " to the shared flow.").toString());
        }
    }
}
