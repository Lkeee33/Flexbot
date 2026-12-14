package kotlin.reflect.jvm.internal.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;

/* JADX INFO: compiled from: KTypeProjectionAsTypeArgumentMarker.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class KTypeProjectionAsTypeArgumentMarker implements TypeArgumentMarker {
    public final KTypeProjection value;

    public KTypeProjectionAsTypeArgumentMarker(KTypeProjection value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }
}
