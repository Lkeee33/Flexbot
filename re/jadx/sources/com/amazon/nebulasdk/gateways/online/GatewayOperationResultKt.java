package com.amazon.nebulasdk.gateways.online;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GatewayOperationResult.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0002\b\u0004\u001aT\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0004H\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aX\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\bH\u0080\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;", "Lkotlin/Function1;", ViewProps.TRANSFORM, "map", "(Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;Lkotlin/jvm/functions/Function1;)Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;", "Lkotlin/Function2;", "", "", "onFailure", "getOrElse", "(Lcom/amazon/nebulasdk/gateways/online/GatewayOperationResult;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "NebulaSDK_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GatewayOperationResultKt {
    public static final <R, T extends R> R getOrElse(GatewayOperationResult<? extends T> gatewayOperationResult, Function2<? super String, ? super Throwable, ? extends R> onFailure) {
        Intrinsics.checkNotNullParameter(gatewayOperationResult, "<this>");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (gatewayOperationResult instanceof GatewayOperationResult.Success) {
            return (R) ((GatewayOperationResult.Success) gatewayOperationResult).getOutput();
        }
        if (!(gatewayOperationResult instanceof GatewayOperationResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        GatewayOperationResult.Error error = (GatewayOperationResult.Error) gatewayOperationResult;
        return onFailure.invoke(error.getApiUrl(), error.getException());
    }

    public static final <R, T> GatewayOperationResult<R> map(GatewayOperationResult<? extends T> gatewayOperationResult, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(gatewayOperationResult, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (gatewayOperationResult instanceof GatewayOperationResult.Success) {
            GatewayOperationResult.Success success = (GatewayOperationResult.Success) gatewayOperationResult;
            return new GatewayOperationResult.Success(success.getApiUrl(), transform.invoke((Object) success.getOutput()));
        }
        if (gatewayOperationResult instanceof GatewayOperationResult.Error.GatewayError) {
            GatewayOperationResult.Error.GatewayError gatewayError = (GatewayOperationResult.Error.GatewayError) gatewayOperationResult;
            return new GatewayOperationResult.Error.GatewayError(gatewayError.getApiUrl(), gatewayError.getException());
        }
        if (!(gatewayOperationResult instanceof GatewayOperationResult.Error.NetworkError)) {
            throw new NoWhenBranchMatchedException();
        }
        GatewayOperationResult.Error.NetworkError networkError = (GatewayOperationResult.Error.NetworkError) gatewayOperationResult;
        return new GatewayOperationResult.Error.NetworkError(networkError.getApiUrl(), networkError.getException());
    }
}
