package com.amazon.lastmile.mobile.http.config;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MutableTypedMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u00042\u0006\u0010\f\u001a\u0002H\nH\u0016¢\u0006\u0002\u0010\rJ'\u0010\u000e\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0004H\u0016¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/MutableTypedMapInternal;", "Lcom/amazon/lastmile/mobile/http/config/MutableTypedMap;", "Lcom/amazon/lastmile/mobile/http/config/TypedMapInternal;", "", "Lcom/amazon/lastmile/mobile/http/config/TypedKey;", "", "map", "<init>", "(Ljava/util/Map;)V", "put", ExifInterface.GPS_DIRECTION_TRUE, "key", "value", "(Lcom/amazon/lastmile/mobile/http/config/TypedKey;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Lcom/amazon/lastmile/mobile/http/config/TypedKey;)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MutableTypedMapInternal extends TypedMapInternal<Map<TypedKey<?>, Object>> implements MutableTypedMap {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableTypedMapInternal(Map<TypedKey<?>, Object> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // com.amazon.lastmile.mobile.http.config.MutableTypedMap
    public <T> T put(TypedKey<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return (T) getMap().put(key, value);
    }

    @Override // com.amazon.lastmile.mobile.http.config.MutableTypedMap
    public <T> T remove(TypedKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) getMap().remove(key);
    }
}
