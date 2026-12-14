package kotlin.reflect.jvm.internal.types;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;

/* JADX INFO: compiled from: CapturedKType.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class CapturedKTypeConstructor implements CapturedTypeConstructorMarker {
    public final KTypeProjection projection;
    public ArrayList supertypes;

    public CapturedKTypeConstructor(KTypeProjection projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.projection = projection;
    }

    public final String toString() {
        return "CapturedType(" + this.projection + ')';
    }
}
