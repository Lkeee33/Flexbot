package io.ktor.util;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface Attributes {

    /* JADX INFO: compiled from: Attributes.kt */
    public static final class DefaultImpls {
        public static <T> T get(Attributes attributes, AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            T t2 = (T) attributes.getOrNull(key);
            if (t2 != null) {
                return t2;
            }
            throw new IllegalStateException("No instance for key " + key);
        }

        public static <T> T take(Attributes attributes, AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            T t2 = (T) attributes.get(key);
            attributes.remove(key);
            return t2;
        }

        public static <T> T takeOrNull(Attributes attributes, AttributeKey<T> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            T t2 = (T) attributes.getOrNull(key);
            attributes.remove(key);
            return t2;
        }
    }

    <T> T computeIfAbsent(AttributeKey<T> attributeKey, Function0<? extends T> function0);

    boolean contains(AttributeKey<?> attributeKey);

    <T> T get(AttributeKey<T> attributeKey);

    List<AttributeKey<?>> getAllKeys();

    <T> T getOrNull(AttributeKey<T> attributeKey);

    <T> void put(AttributeKey<T> attributeKey, T t2);

    <T> void remove(AttributeKey<T> attributeKey);
}
