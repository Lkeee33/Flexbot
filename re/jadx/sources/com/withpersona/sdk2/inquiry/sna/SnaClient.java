package com.withpersona.sdk2.inquiry.sna;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnaClient.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface SnaClient {

    /* JADX INFO: compiled from: SnaClient.kt */
    public interface Factory {
        SnaClient create();
    }

    /* JADX INFO: compiled from: SnaClient.kt */
    public interface Response {

        /* JADX INFO: compiled from: SnaClient.kt */
        public static final class Error implements Response {
            public final String errorMessage;
            public final String errorName;

            public Error(String errorName, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorName, "errorName");
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.errorName = errorName;
                this.errorMessage = errorMessage;
            }

            public static Error copy$default(Error error, String errorName, String errorMessage, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    errorName = error.errorName;
                }
                if ((i2 & 2) != 0) {
                    errorMessage = error.errorMessage;
                }
                error.getClass();
                Intrinsics.checkNotNullParameter(errorName, "errorName");
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                return new Error(errorName, errorMessage);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Error)) {
                    return false;
                }
                Error error = (Error) obj;
                return Intrinsics.areEqual(this.errorName, error.errorName) && Intrinsics.areEqual(this.errorMessage, error.errorMessage);
            }

            public final int hashCode() {
                return this.errorMessage.hashCode() + (this.errorName.hashCode() * 31);
            }

            public final String toString() {
                return Q$$ExternalSyntheticOutline0.m("Error(errorName=", this.errorName, ", errorMessage=", this.errorMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: SnaClient.kt */
        public static final class Success implements Response {
            public final String code;

            public Success(String code) {
                Intrinsics.checkNotNullParameter(code, "code");
                this.code = code;
            }

            public static Success copy$default(Success success, String code, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    code = success.code;
                }
                success.getClass();
                Intrinsics.checkNotNullParameter(code, "code");
                return new Success(code);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Success) && Intrinsics.areEqual(this.code, ((Success) obj).code);
            }

            public final int hashCode() {
                return this.code.hashCode();
            }

            public final String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Success(code=", this.code, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }
    }

    Response performSilentNetworkAuth();
}
