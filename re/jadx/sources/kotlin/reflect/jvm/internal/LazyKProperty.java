package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;

/* JADX INFO: compiled from: LazyKProperty.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class LazyKProperty<V, D extends KProperty<? extends V>> implements KProperty<V> {
    public final Lazy delegate$delegate;

    public LazyKProperty(Function0<? extends D> computeProperty) {
        Intrinsics.checkNotNullParameter(computeProperty, "computeProperty");
        this.delegate$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) computeProperty);
    }

    @Override // kotlin.reflect.KCallable
    public final V call(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return getDelegate().call(Arrays.copyOf(args, args.length));
    }

    @Override // kotlin.reflect.KCallable
    public final V callBy(Map<KParameter, ? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return getDelegate().callBy(args);
    }

    public final boolean equals(Object obj) {
        return Intrinsics.areEqual(getDelegate(), obj);
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public final List<Annotation> getAnnotations() {
        return getDelegate().getAnnotations();
    }

    public final D getDelegate() {
        return (D) this.delegate$delegate.getValue();
    }

    @Override // kotlin.reflect.KCallable
    public final String getName() {
        return getDelegate().getName();
    }

    @Override // kotlin.reflect.KCallable
    public final List<KParameter> getParameters() {
        return getDelegate().getParameters();
    }

    @Override // kotlin.reflect.KCallable
    public final KType getReturnType() {
        return getDelegate().getReturnType();
    }

    @Override // kotlin.reflect.KCallable
    public final List<KTypeParameter> getTypeParameters() {
        return getDelegate().getTypeParameters();
    }

    @Override // kotlin.reflect.KCallable
    public final KVisibility getVisibility() {
        return getDelegate().getVisibility();
    }

    public final int hashCode() {
        return getDelegate().hashCode();
    }

    @Override // kotlin.reflect.KCallable
    public final boolean isAbstract() {
        return getDelegate().isAbstract();
    }

    @Override // kotlin.reflect.KProperty
    public final boolean isConst() {
        return getDelegate().isConst();
    }

    @Override // kotlin.reflect.KCallable
    public final boolean isFinal() {
        return getDelegate().isFinal();
    }

    @Override // kotlin.reflect.KProperty
    public final boolean isLateinit() {
        return getDelegate().isLateinit();
    }

    @Override // kotlin.reflect.KCallable
    public final boolean isOpen() {
        return getDelegate().isOpen();
    }

    @Override // kotlin.reflect.KCallable
    public final boolean isSuspend() {
        return getDelegate().isSuspend();
    }

    public final String toString() {
        return getDelegate().toString();
    }
}
