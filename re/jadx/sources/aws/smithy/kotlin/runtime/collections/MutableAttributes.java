package aws.smithy.kotlin.runtime.collections;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MutableAttributes extends Attributes {
    <T> void remove(AttributeKey<T> attributeKey);

    <T> void set(AttributeKey<T> attributeKey, T t2);
}
