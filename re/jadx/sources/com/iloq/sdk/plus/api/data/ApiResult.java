package com.iloq.sdk.plus.api.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.mac.AesCmacKeyManager$$ExternalSyntheticLambda0;
import com.iloq.sdk.plus.api.errors.ApiError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public abstract class ApiResult<T> {

    public static final class Error extends ApiResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ApiError f3343a;

        public Error(ApiError reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f3343a = reason;
        }

        public static Error copy$default(Error error, ApiError reason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reason = error.f3343a;
            }
            error.getClass();
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Error(reason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.f3343a, ((Error) obj).f3343a);
        }

        public final int hashCode() {
            return this.f3343a.hashCode();
        }

        public final String toString() {
            return "Error(reason=" + this.f3343a + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class Success<T> extends ApiResult<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f3344a;

        public Success(T t2) {
            this.f3344a = t2;
        }

        public static Success copy$default(Success success, Object obj, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                obj = success.f3344a;
            }
            success.getClass();
            return new Success(obj);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.f3344a, ((Success) obj).f3344a);
        }

        public final int hashCode() {
            Object obj = this.f3344a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public final String toString() {
            return AesCmacKeyManager$$ExternalSyntheticLambda0.m(this.f3344a, "Success(data=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
