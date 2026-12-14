package com.amazon.lastmile.mobile.http.config;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: TypedMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H&¢\u0006\u0002\u0010\u0006J'\u0010\u0007\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H&¢\u0006\u0002\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/TypedMap;", "", "get", ExifInterface.GPS_DIRECTION_TRUE, "key", "Lcom/amazon/lastmile/mobile/http/config/TypedKey;", "(Lcom/amazon/lastmile/mobile/http/config/TypedKey;)Ljava/lang/Object;", "getOrNull", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface TypedMap {
    <T> T get(TypedKey<T> key);

    <T> T getOrNull(TypedKey<T> key);
}
