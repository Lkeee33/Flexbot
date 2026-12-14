package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClassifier;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* JADX INFO: compiled from: KTypeAliasImpl.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class KTypeAliasImpl implements KClassifier, TypeConstructorMarker {
    public final FqName fqName;

    public KTypeAliasImpl(FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.fqName = fqName;
    }
}
