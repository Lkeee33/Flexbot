package io.ktor.utils.io;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: compiled from: ExceptionUtilsJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ExceptionUtilsJvmKt {
    private static final int throwableFields = fieldsCountOrDefault(Throwable.class, -1);
    private static final ReentrantReadWriteLock cacheLock = new ReentrantReadWriteLock();
    private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> exceptionCtors = new WeakHashMap<>();

    private static final Function1<Throwable, Throwable> createConstructor(final Constructor<?> constructor) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        if (length == 0) {
            return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Throwable invoke(Throwable th) {
                    Object objM21538constructorimpl;
                    Throwable e2 = th;
                    Intrinsics.checkNotNullParameter(e2, "e");
                    try {
                        Result.Companion companion = Result.Companion;
                        Object objNewInstance = constructor.newInstance(null);
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                        Throwable th2 = (Throwable) objNewInstance;
                        th2.initCause(e2);
                        objM21538constructorimpl = Result.m21538constructorimpl(th2);
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.Companion;
                        objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th3));
                    }
                    return (Throwable) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
                }
            };
        }
        if (length != 1) {
            if (length == 2 && Intrinsics.areEqual(parameterTypes[0], String.class) && Intrinsics.areEqual(parameterTypes[1], Throwable.class)) {
                return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Throwable invoke(Throwable th) {
                        Object objM21538constructorimpl;
                        Throwable e2 = th;
                        Intrinsics.checkNotNullParameter(e2, "e");
                        try {
                            Result.Companion companion = Result.Companion;
                            Object objNewInstance = constructor.newInstance(e2.getMessage(), e2);
                            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                            objM21538constructorimpl = Result.m21538constructorimpl((Throwable) objNewInstance);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.Companion;
                            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
                            objM21538constructorimpl = null;
                        }
                        return (Throwable) objM21538constructorimpl;
                    }
                };
            }
            return null;
        }
        Class<?> cls = parameterTypes[0];
        if (Intrinsics.areEqual(cls, Throwable.class)) {
            return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Throwable invoke(Throwable th) {
                    Object objM21538constructorimpl;
                    Throwable e2 = th;
                    Intrinsics.checkNotNullParameter(e2, "e");
                    try {
                        Result.Companion companion = Result.Companion;
                        Object objNewInstance = constructor.newInstance(e2);
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                        objM21538constructorimpl = Result.m21538constructorimpl((Throwable) objNewInstance);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.Companion;
                        objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
                        objM21538constructorimpl = null;
                    }
                    return (Throwable) objM21538constructorimpl;
                }
            };
        }
        if (Intrinsics.areEqual(cls, String.class)) {
            return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Throwable invoke(Throwable th) {
                    Object objM21538constructorimpl;
                    Throwable e2 = th;
                    Intrinsics.checkNotNullParameter(e2, "e");
                    try {
                        Result.Companion companion = Result.Companion;
                        Object objNewInstance = constructor.newInstance(e2.getMessage());
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type kotlin.Throwable");
                        Throwable th2 = (Throwable) objNewInstance;
                        th2.initCause(e2);
                        objM21538constructorimpl = Result.m21538constructorimpl(th2);
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.Companion;
                        objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
                        objM21538constructorimpl = null;
                    }
                    return (Throwable) objM21538constructorimpl;
                }
            };
        }
        return null;
    }

    private static final int fieldsCount(Class<?> cls, int i2) {
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "declaredFields");
            int i3 = 0;
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    i3++;
                }
            }
            i2 += i3;
            cls = cls.getSuperclass();
        } while (cls != null);
        return i2;
    }

    public static /* synthetic */ int fieldsCount$default(Class cls, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return fieldsCount(cls, i2);
    }

    private static final int fieldsCountOrDefault(Class<?> cls, int i2) {
        Object objM21538constructorimpl;
        JvmClassMappingKt.getKotlinClass(cls);
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(Integer.valueOf(fieldsCount$default(cls, 0, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = numValueOf;
        }
        return ((Number) objM21538constructorimpl).intValue();
    }

    public static final void printStack(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        th.printStackTrace();
    }

    private static final Function1<Throwable, Throwable> safeCtor(final Function1<? super Throwable, ? extends Throwable> function1) {
        return new Function1<Throwable, Throwable>() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt.safeCtor.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Throwable invoke(Throwable th) {
                Object objM21538constructorimpl;
                Throwable e2 = th;
                Intrinsics.checkNotNullParameter(e2, "e");
                Function1<Throwable, Throwable> function2 = function1;
                try {
                    Result.Companion companion = Result.Companion;
                    objM21538constructorimpl = Result.m21538constructorimpl(function2.invoke(e2));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m21544isFailureimpl(objM21538constructorimpl)) {
                    objM21538constructorimpl = null;
                }
                return (Throwable) objM21538constructorimpl;
            }
        };
    }

    public static final <E extends Throwable> E tryCopyException(E exception, Throwable cause) {
        Object objM21538constructorimpl;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(cause, "cause");
        if (exception instanceof CopyableThrowable) {
            try {
                Result.Companion companion = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(((CopyableThrowable) exception).createCopy());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
            }
            return (E) (Result.m21544isFailureimpl(objM21538constructorimpl) ? null : objM21538constructorimpl);
        }
        ReentrantReadWriteLock reentrantReadWriteLock = cacheLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            Function1<Throwable, Throwable> function1 = exceptionCtors.get(exception.getClass());
            lock.unlock();
            if (function1 != null) {
                return (E) function1.invoke(exception);
            }
            int i2 = 0;
            if (throwableFields != fieldsCountOrDefault(exception.getClass(), 0)) {
                ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
                int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
                for (int i3 = 0; i3 < readHoldCount; i3++) {
                    lock2.unlock();
                }
                ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
                writeLock.lock();
                try {
                    exceptionCtors.put((Class<? extends Throwable>) exception.getClass(), new Function1() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$4$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Throwable it = (Throwable) obj;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return null;
                        }
                    });
                    Unit unit = Unit.INSTANCE;
                    while (i2 < readHoldCount) {
                        lock2.lock();
                        i2++;
                    }
                    return null;
                } finally {
                    while (i2 < readHoldCount) {
                        lock2.lock();
                        i2++;
                    }
                    writeLock.unlock();
                }
            }
            Constructor<?>[] constructors = exception.getClass().getConstructors();
            Intrinsics.checkNotNullExpressionValue(constructors, "exception.javaClass.constructors");
            Function1<Throwable, Throwable> function1CreateConstructor = null;
            for (Constructor constructor : ArraysKt___ArraysKt.sortedWith(constructors, new Comparator() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Constructor) t3).getParameterTypes().length), Integer.valueOf(((Constructor) t2).getParameterTypes().length));
                }
            })) {
                Intrinsics.checkNotNullExpressionValue(constructor, "constructor");
                function1CreateConstructor = createConstructor(constructor);
                if (function1CreateConstructor != null) {
                    break;
                }
            }
            ReentrantReadWriteLock reentrantReadWriteLock2 = cacheLock;
            ReentrantReadWriteLock.ReadLock lock3 = reentrantReadWriteLock2.readLock();
            int readHoldCount2 = reentrantReadWriteLock2.getWriteHoldCount() == 0 ? reentrantReadWriteLock2.getReadHoldCount() : 0;
            for (int i4 = 0; i4 < readHoldCount2; i4++) {
                lock3.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock2 = reentrantReadWriteLock2.writeLock();
            writeLock2.lock();
            try {
                exceptionCtors.put((Class<? extends Throwable>) exception.getClass(), function1CreateConstructor == null ? new Function1() { // from class: io.ktor.utils.io.ExceptionUtilsJvmKt$tryCopyException$5$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Throwable it = (Throwable) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return null;
                    }
                } : function1CreateConstructor);
                Unit unit2 = Unit.INSTANCE;
                while (i2 < readHoldCount2) {
                    lock3.lock();
                    i2++;
                }
                writeLock2.unlock();
                if (function1CreateConstructor != null) {
                    return (E) function1CreateConstructor.invoke(cause);
                }
                return null;
            } catch (Throwable th2) {
                while (i2 < readHoldCount2) {
                    lock3.lock();
                    i2++;
                }
                writeLock2.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            lock.unlock();
            throw th3;
        }
    }
}
