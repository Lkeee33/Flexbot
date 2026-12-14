package com.amazon.rabbit.android.dvic.business.photostore;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoHTTPURLNetworking.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoUrlExpiredException;", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "message", "", "<init>", "(Ljava/lang/String;)V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoUrlExpiredException extends GatewayException {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoUrlExpiredException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
