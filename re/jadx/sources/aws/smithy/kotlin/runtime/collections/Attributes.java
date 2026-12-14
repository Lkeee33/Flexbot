package aws.smithy.kotlin.runtime.collections;

import java.util.Set;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Attributes {
    boolean contains(AttributeKey<?> attributeKey);

    Set<AttributeKey<?>> getKeys();

    <T> T getOrNull(AttributeKey<T> attributeKey);

    boolean isEmpty();
}
