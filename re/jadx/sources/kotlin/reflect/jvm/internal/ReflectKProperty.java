package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.KotlinGenericDeclaration;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: ReflectKProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ReflectKProperty<V> extends KotlinGenericDeclaration, KProperty<V>, ReflectKCallable<V> {
    Field getJavaField();

    String getSignature();
}
