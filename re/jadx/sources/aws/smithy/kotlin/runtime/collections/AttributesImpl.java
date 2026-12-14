package aws.smithy.kotlin.runtime.collections;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/collections/AttributesImpl;", "Laws/smithy/kotlin/runtime/collections/MutableAttributes;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributesImpl implements MutableAttributes {
    public final LinkedHashMap map;

    public AttributesImpl() {
        this(AttributesKt.emptyAttributes());
    }

    public AttributesImpl(Attributes seed) {
        Intrinsics.checkNotNullParameter(seed, "seed");
        this.map = new LinkedHashMap();
        AttributesKt.merge(this, seed);
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final boolean contains(AttributeKey<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.map.containsKey(key);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Attributes)) {
            return false;
        }
        LinkedHashMap linkedHashMap = this.map;
        Attributes attributes = (Attributes) obj;
        if (linkedHashMap.keySet().size() != attributes.getKeys().size()) {
            return false;
        }
        Set<AttributeKey<?>> setKeySet = linkedHashMap.keySet();
        if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
            return true;
        }
        for (AttributeKey<?> attributeKey : setKeySet) {
            if (!contains(attributeKey)) {
                return false;
            }
            Intrinsics.checkNotNull(attributeKey, "null cannot be cast to non-null type aws.smithy.kotlin.runtime.collections.AttributeKey<kotlin.Any>");
            if (!Intrinsics.areEqual(getOrNull(attributeKey), attributes.getOrNull(attributeKey))) {
                return false;
            }
        }
        return true;
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final Set<AttributeKey<?>> getKeys() {
        return this.map.keySet();
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final <T> T getOrNull(AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.map.get(key);
    }

    public final int hashCode() {
        return this.map.hashCode();
    }

    @Override // aws.smithy.kotlin.runtime.collections.Attributes
    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableAttributes
    public final <T> void remove(AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.map.remove(key);
    }

    @Override // aws.smithy.kotlin.runtime.collections.MutableAttributes
    public final <T> void set(AttributeKey<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.map.put(key, value);
    }

    public final String toString() {
        return this.map.toString();
    }
}
