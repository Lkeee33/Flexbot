package io.reactivex.rxjava3.exceptions;

import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import io.reactivex.rxjava3.annotations.NonNull;

/* JADX INFO: loaded from: classes26.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    private static final long serialVersionUID = -6298857009889503852L;

    public OnErrorNotImplementedException(String str, @NonNull Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public OnErrorNotImplementedException(@NonNull Throwable th) {
        this(ReactInstance$$ExternalSyntheticLambda1.m("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | ", th), th);
    }
}
