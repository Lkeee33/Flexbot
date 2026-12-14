package com.amazon.lastmile.mobile.http.config;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypedKey.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¨\u0006\u0006"}, d2 = {"TypedKey", "Lcom/amazon/lastmile/mobile/http/config/TypedKey;", ExifInterface.GPS_DIRECTION_TRUE, "", "name", "", "public_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TypedKeyKt {
    public static final /* synthetic */ <T> TypedKey<T> TypedKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.reifiedOperationMarker(6, ExifInterface.GPS_DIRECTION_TRUE);
        return new TypedKey<>(name, null);
    }
}
