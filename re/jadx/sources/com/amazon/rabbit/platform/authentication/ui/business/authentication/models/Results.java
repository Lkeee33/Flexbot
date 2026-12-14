package com.amazon.rabbit.platform.authentication.ui.business.authentication.models;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Results.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u0006H\u0007¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u0006H\u0007¢\u0006\u0002\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/Results;", "", "<init>", "()V", "success", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/Results$Result;", ExifInterface.GPS_DIRECTION_TRUE, "data", "(Ljava/lang/Object;)Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/Results$Result;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Result", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Results {
    public static final Results INSTANCE = new Results();

    /* JADX INFO: compiled from: Results.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/Results$Result;", ExifInterface.GPS_DIRECTION_TRUE, "", "resultCode", "Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/ResultCode;", "data", "<init>", "(Lcom/amazon/rabbit/platform/authentication/ui/business/authentication/models/ResultCode;Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isSuccess", "", "()Z", "isFailure", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Result<T> {
        private final T data;
        private final boolean isFailure;
        private final boolean isSuccess;

        public Result(ResultCode resultCode, T t2) {
            Intrinsics.checkNotNullParameter(resultCode, "resultCode");
            this.data = t2;
            this.isSuccess = resultCode == ResultCode.SUCCESS;
            this.isFailure = resultCode == ResultCode.FAILED;
        }

        public final T getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: isFailure, reason: from getter */
        public final boolean getIsFailure() {
            return this.isFailure;
        }

        /* JADX INFO: renamed from: isSuccess, reason: from getter */
        public final boolean getIsSuccess() {
            return this.isSuccess;
        }
    }

    private Results() {
    }

    @JvmStatic
    public static final <T> Result<T> failure(T data) {
        return new Result<>(ResultCode.FAILED, data);
    }

    @JvmStatic
    public static final <T> Result<T> success(T data) {
        return new Result<>(ResultCode.SUCCESS, data);
    }
}
