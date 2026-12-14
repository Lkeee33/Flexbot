package aws.smithy.kotlin.runtime.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AttributesKt {
    public static final <E> void appendValue(MutableAttributes mutableAttributes, AttributeKey<List<E>> key, E e2) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        List listEmptyList = (List) mutableAttributes.getOrNull(key);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableAttributes.set(key, CollectionsKt___CollectionsKt.plus((Collection<? extends E>) listEmptyList, e2));
    }

    public static final Attributes attributesOf(Function1<? super AttributesBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AttributesBuilder attributesBuilder = new AttributesBuilder();
        block.invoke(attributesBuilder);
        return attributesBuilder.attributes;
    }

    public static final Attributes emptyAttributes() {
        return EmptyAttributes.INSTANCE;
    }

    public static final <T> T get(Attributes attributes, AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) attributes.getOrNull(key);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalStateException("No instance for " + key);
    }

    public static final boolean isNotEmpty(Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        return !attributes.isEmpty();
    }

    public static final void merge(MutableAttributes mutableAttributes, Attributes other) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Iterator<T> it = other.getKeys().iterator();
        while (it.hasNext()) {
            AttributeKey attributeKey = (AttributeKey) it.next();
            Intrinsics.checkNotNull(attributeKey, "null cannot be cast to non-null type aws.smithy.kotlin.runtime.collections.AttributeKey<kotlin.Any>");
            mutableAttributes.set(attributeKey, get(other, attributeKey));
        }
    }

    public static final MutableAttributes mutableAttributes() {
        return new AttributesImpl();
    }

    public static final MutableAttributes mutableAttributesOf(Function1<? super AttributesBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AttributesBuilder attributesBuilder = new AttributesBuilder();
        block.invoke(attributesBuilder);
        return attributesBuilder.attributes;
    }

    public static final <T> void putIfAbsent(MutableAttributes mutableAttributes, AttributeKey<T> key, T value) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (mutableAttributes.contains(key)) {
            return;
        }
        mutableAttributes.set(key, value);
    }

    public static final <T> void putIfAbsentNotNull(MutableAttributes mutableAttributes, AttributeKey<T> key, T t2) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 != null) {
            putIfAbsent(mutableAttributes, key, t2);
        }
    }

    public static final <T> void setIfValueNotNull(MutableAttributes mutableAttributes, AttributeKey<T> key, T t2) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 != null) {
            mutableAttributes.set(key, t2);
        }
    }

    public static final <T> T take(MutableAttributes mutableAttributes, AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) get(mutableAttributes, key);
        mutableAttributes.remove(key);
        return t2;
    }

    public static final <T> T takeOrNull(MutableAttributes mutableAttributes, AttributeKey<T> key) {
        Intrinsics.checkNotNullParameter(mutableAttributes, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) mutableAttributes.getOrNull(key);
        mutableAttributes.remove(key);
        return t2;
    }

    public static final MutableAttributes toMutableAttributes(Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        return new AttributesImpl(attributes);
    }
}
