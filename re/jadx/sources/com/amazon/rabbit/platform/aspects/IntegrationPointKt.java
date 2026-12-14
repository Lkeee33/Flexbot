package com.amazon.rabbit.platform.aspects;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IntegrationPoint.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0086\b¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"parameters", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;", "(Lcom/amazon/rabbit/platform/aspects/IntegrationPointInput;)Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class IntegrationPointKt {
    public static final /* synthetic */ <T> T parameters(IntegrationPointInput<?> integrationPointInput) {
        Intrinsics.checkNotNullParameter(integrationPointInput, "<this>");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        return (T) integrationPointInput.parseParameters(Object.class);
    }
}
