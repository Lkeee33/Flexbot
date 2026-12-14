package com.amazon.lastmile.mobile.http.config;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TypedMap.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u0000*\u0018\b\u0000\u0010\u0001*\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u00020\u0005B\u000f\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u0002H\u0001\"\b\b\u0001\u0010\u0001*\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0003H\u0016¢\u0006\u0002\u0010\u000eJ'\u0010\u000f\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0001\u0010\u0001*\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0003H\u0016¢\u0006\u0002\u0010\u000eR\u0016\u0010\u0006\u001a\u00028\u0000X\u0084\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/TypedMapInternal;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/lastmile/mobile/http/config/TypedKey;", "", "Lcom/amazon/lastmile/mobile/http/config/TypedMap;", "map", "<init>", "(Ljava/util/Map;)V", "getMap", "()Ljava/util/Map;", "Ljava/util/Map;", "get", "key", "(Lcom/amazon/lastmile/mobile/http/config/TypedKey;)Ljava/lang/Object;", "getOrNull", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class TypedMapInternal<T extends Map<TypedKey<?>, ? extends Object>> implements TypedMap {
    private final T map;

    public TypedMapInternal(T map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }

    @Override // com.amazon.lastmile.mobile.http.config.TypedMap
    public <T> T get(TypedKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) MapsKt__MapsKt.getValue(this.map, key);
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.amazon.lastmile.mobile.http.config.TypedMapInternal.get");
        return t2;
    }

    public final T getMap() {
        return this.map;
    }

    @Override // com.amazon.lastmile.mobile.http.config.TypedMap
    public <T> T getOrNull(TypedKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.map.get(key);
    }
}
