package aws.smithy.kotlin.runtime.collections;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R$\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Laws/smithy/kotlin/runtime/collections/EmptyAttributes;", "Laws/smithy/kotlin/runtime/collections/Attributes;", "<init>", "()V", "", "isEmpty", "Z", "()Z", "", "Laws/smithy/kotlin/runtime/collections/AttributeKey;", "keys", "Ljava/util/Set;", "getKeys", "()Ljava/util/Set;", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EmptyAttributes implements Attributes {
    public static final EmptyAttributes INSTANCE = new EmptyAttributes();
    private static final boolean isEmpty = true;
    private static final Set<AttributeKey<?>> keys = SetsKt__SetsKt.emptySet();

    private EmptyAttributes() {
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final boolean contains(AttributeKey<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return false;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Attributes) && ((Attributes) obj).isEmpty();
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final Set<AttributeKey<?>> getKeys() {
        return keys;
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final <T> T getOrNull(AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final boolean isEmpty() {
        return isEmpty;
    }
}
