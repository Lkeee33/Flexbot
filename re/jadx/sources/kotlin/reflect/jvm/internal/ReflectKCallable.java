package kotlin.reflect.jvm.internal;

import java.util.List;
import kotlin.reflect.KCallable;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.calls.Caller;

/* JADX INFO: compiled from: ReflectKCallable.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ReflectKCallable<R> extends KCallable<R>, KTypeParameterOwnerImpl {
    Object[] getAbsentArguments();

    List<KParameter> getAllParameters();

    Caller<?> getCaller();

    KDeclarationContainerImpl getContainer();

    Caller<?> getDefaultCaller();

    Object getRawBoundReceiver();
}
