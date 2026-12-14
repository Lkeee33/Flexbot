package com.amazon.flex.rabbit.sentinel.verification;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelResult.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 4)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult;", ExifInterface.GPS_DIRECTION_TRUE, "E", "", "<init>", "()V", "SuccessResult", "ErrorResult", "Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult$ErrorResult;", "Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult$SuccessResult;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SentinelResult<T, E> {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SentinelResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0002HÆ\u0001¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0013\u0010\u0004\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult$ErrorResult;", "E", "Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult;", "", "error", "<init>", "(Ljava/lang/Object;)V", "getError", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult$ErrorResult;", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorResult<E> extends SentinelResult {
        public static final int $stable = 0;
        private final E error;

        public ErrorResult(E e2) {
            super(null);
            this.error = e2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ErrorResult copy$default(ErrorResult errorResult, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = errorResult.error;
            }
            return errorResult.copy(obj);
        }

        public final E component1() {
            return this.error;
        }

        public final ErrorResult<E> copy(E error) {
            return new ErrorResult<>(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorResult) && Intrinsics.areEqual(this.error, ((ErrorResult) other).error);
        }

        public final E getError() {
            return this.error;
        }

        public int hashCode() {
            E e2 = this.error;
            if (e2 == null) {
                return 0;
            }
            return e2.hashCode();
        }

        public String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.error, "ErrorResult(error=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SentinelResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0006\b\u0002\u0010\u0001 \u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0002HÆ\u0001¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0013\u0010\u0004\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult$SuccessResult;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult;", "", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/amazon/flex/rabbit/sentinel/verification/SentinelResult$SuccessResult;", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SuccessResult<T> extends SentinelResult {
        public static final int $stable = 0;
        private final T data;

        public SuccessResult(T t2) {
            super(null);
            this.data = t2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SuccessResult copy$default(SuccessResult successResult, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = successResult.data;
            }
            return successResult.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        public final SuccessResult<T> copy(T data) {
            return new SuccessResult<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SuccessResult) && Intrinsics.areEqual(this.data, ((SuccessResult) other).data);
        }

        public final T getData() {
            return this.data;
        }

        public int hashCode() {
            T t2 = this.data;
            if (t2 == null) {
                return 0;
            }
            return t2.hashCode();
        }

        public String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.data, "SuccessResult(data=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SentinelResult() {
    }

    public /* synthetic */ SentinelResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
