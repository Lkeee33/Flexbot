package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.KotlinGenericDeclaration;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: ReflectKFunction.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ReflectKFunction extends KotlinGenericDeclaration, KFunction<Object>, ReflectKCallable<Object> {
    String getSignature();

    boolean isPrimaryConstructor();
}
