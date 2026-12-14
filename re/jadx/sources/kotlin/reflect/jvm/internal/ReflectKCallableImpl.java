package kotlin.reflect.jvm.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.IllegalCallableAccessException;

/* JADX INFO: compiled from: ReflectKCallableImpl.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/jvm/internal/ReflectKCallableImpl;", "R", "Lkotlin/reflect/jvm/internal/ReflectKCallable;", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReflectKCallableImpl<R> implements ReflectKCallable<R> {
    public final ReflectProperties.LazySoftVal<Object[]> _absentArguments;

    public ReflectKCallableImpl() {
        ReflectProperties.LazySoftVal<Object[]> lazySoftValLazySoft = ReflectProperties.lazySoft(new ReflectKCallableImpl$_absentArguments$1(0, this, ReflectKCallableKt.class, "computeAbsentArguments", "computeAbsentArguments(Lkotlin/reflect/jvm/internal/ReflectKCallable;)[Ljava/lang/Object;", 1));
        Intrinsics.checkNotNullExpressionValue(lazySoftValLazySoft, "lazySoft(...)");
        this._absentArguments = lazySoftValLazySoft;
    }

    @Override // kotlin.reflect.KCallable
    public final R call(Object... args) throws IllegalCallableAccessException {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return (R) getCaller().call(args);
        } catch (IllegalAccessException cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            throw new IllegalCallableAccessException(cause);
        }
    }

    @Override // kotlin.reflect.KCallable
    public final R callBy(Map<KParameter, ? extends Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return ReflectKCallableKt.isAnnotationConstructor(this) ? (R) ReflectKCallableKt.callAnnotationConstructor(this, args) : (R) ReflectKCallableKt.callDefaultMethod(this, args, null);
    }

    @Override // kotlin.reflect.jvm.internal.ReflectKCallable
    public final Object[] getAbsentArguments() {
        return (Object[]) this._absentArguments.invoke().clone();
    }
}
