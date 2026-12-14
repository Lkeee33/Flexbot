package com.amazon.nebulasdk.core.result;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NebulaResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aR\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/nebulasdk/core/result/NebulaResult;", "Lkotlin/Function1;", "Lcom/amazon/nebulasdk/core/result/NebulaResult$Failure;", "onFailure", "getOrElse", "(Lcom/amazon/nebulasdk/core/result/NebulaResult;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "NebulaSDK_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NebulaResultKt {
    public static final <R, T extends R> R getOrElse(NebulaResult<? extends T> nebulaResult, Function1<? super NebulaResult.Failure, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(nebulaResult, "<this>");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (nebulaResult instanceof NebulaResult.Success) {
            return (R) ((NebulaResult.Success) nebulaResult).getData();
        }
        if (!(nebulaResult instanceof NebulaResult.Failure.Network) && !(nebulaResult instanceof NebulaResult.Failure.Gateway) && !(nebulaResult instanceof NebulaResult.Failure.Other)) {
            throw new NoWhenBranchMatchedException();
        }
        return onFailure.invoke(nebulaResult);
    }
}
