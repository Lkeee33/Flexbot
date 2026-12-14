package com.scandit.djinni.ext;

import androidx.annotation.Keep;
import java.util.Objects;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ResultOrError<Result, Error> {

    public interface ErrorHandler<R, Error> {
        R apply(Error error);
    }

    public interface ResultHandler<R, Result> {
        R apply(Result result);
    }

    private ResultOrError() {
    }

    @Keep
    public static <Result, Error> ResultOrError<Result, Error> fromError(final Error error) {
        return new ResultOrError<Result, Error>() { // from class: com.scandit.djinni.ext.ResultOrError.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.scandit.djinni.ext.ResultOrError
            public <R> R match(ResultHandler<R, Result> resultHandler, ErrorHandler<R, Error> errorHandler) {
                return (R) errorHandler.apply(error);
            }
        };
    }

    @Keep
    public static <Result, Error> ResultOrError<Result, Error> fromResult(final Result result) {
        return new ResultOrError<Result, Error>() { // from class: com.scandit.djinni.ext.ResultOrError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.scandit.djinni.ext.ResultOrError
            public <R> R match(ResultHandler<R, Result> resultHandler, ErrorHandler<R, Error> errorHandler) {
                return (R) resultHandler.apply(result);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$equals$0(ResultOrError resultOrError, Object obj) {
        return Boolean.valueOf(obj.equals(resultOrError.resultOr(null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$equals$1(ResultOrError resultOrError, Object obj) {
        return Boolean.valueOf(obj.equals(resultOrError.errorOrNull()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$errorOrNull$6(Object obj) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$errorOrNull$7(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$hashCode$2(Class cls, Object obj) {
        return Integer.valueOf(Objects.hash(cls, 1, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$hashCode$3(Class cls, Object obj) {
        return Integer.valueOf(Objects.hash(cls, 0, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$resultOr$4(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$resultOr$5(Object obj, Object obj2) {
        return obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ResultOrError)) {
            return false;
        }
        final ResultOrError resultOrError = (ResultOrError) obj;
        return ((Boolean) match(new ResultOrError$$ExternalSyntheticLambda0(resultOrError), new ErrorHandler() { // from class: com.scandit.djinni.ext.ResultOrError$$ExternalSyntheticLambda1
            @Override // com.scandit.djinni.ext.ResultOrError.ErrorHandler
            public final Object apply(Object obj2) {
                return ResultOrError.lambda$equals$1(this.f$0, obj2);
            }
        })).booleanValue();
    }

    public Error errorOrNull() {
        return (Error) match(new ResultOrError$$ExternalSyntheticLambda4(), new ResultOrError$$ExternalSyntheticLambda5());
    }

    public int hashCode() {
        Class<?> cls = getClass();
        return ((Integer) match(new ResultOrError$$ExternalSyntheticLambda6(cls), new ResultOrError$$ExternalSyntheticLambda7(cls))).intValue();
    }

    public abstract <R> R match(ResultHandler<R, Result> resultHandler, ErrorHandler<R, Error> errorHandler);

    public Result resultOr(Result result) {
        return (Result) match(new ResultOrError$$ExternalSyntheticLambda2(), new ResultOrError$$ExternalSyntheticLambda3(result));
    }
}
