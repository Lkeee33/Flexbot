package com.amazon.lastmile.mobile.http.config;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: MutableTypedMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00062\u0006\u0010\u0007\u001a\u0002H\u0003H&¢\u0006\u0002\u0010\bJ'\u0010\t\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/MutableTypedMap;", "Lcom/amazon/lastmile/mobile/http/config/TypedMap;", "put", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "Lcom/amazon/lastmile/mobile/http/config/TypedKey;", "value", "(Lcom/amazon/lastmile/mobile/http/config/TypedKey;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Lcom/amazon/lastmile/mobile/http/config/TypedKey;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MutableTypedMap extends TypedMap {
    <T> T put(TypedKey<T> key, T value);

    <T> T remove(TypedKey<T> key);
}
