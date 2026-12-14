package com.amazon.rabbit.android.data.tsms;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PutPlateMappingResult.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/tsms/PutPlateMappingResult;", "", "isSuccess", "", "httpStatus", "", "<init>", "(ZI)V", "()Z", "getHttpStatus", "()I", "toString", "", "Companion", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PutPlateMappingResult {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int httpStatus;
    private final boolean isSuccess;

    /* JADX INFO: compiled from: PutPlateMappingResult.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/tsms/PutPlateMappingResult$Companion;", "", "<init>", "()V", "success", "Lcom/amazon/rabbit/android/data/tsms/PutPlateMappingResult;", "httpStatus", "", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PutPlateMappingResult failure(int httpStatus) {
            return new PutPlateMappingResult(false, httpStatus, null);
        }

        @JvmStatic
        public final PutPlateMappingResult success(int httpStatus) {
            return new PutPlateMappingResult(true, httpStatus, null);
        }
    }

    private PutPlateMappingResult(boolean z2, int i2) {
        this.isSuccess = z2;
        this.httpStatus = i2;
    }

    public /* synthetic */ PutPlateMappingResult(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, i2);
    }

    @JvmStatic
    public static final PutPlateMappingResult failure(int i2) {
        return INSTANCE.failure(i2);
    }

    @JvmStatic
    public static final PutPlateMappingResult success(int i2) {
        return INSTANCE.success(i2);
    }

    public final int getHttpStatus() {
        return this.httpStatus;
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "PutPlateMappingResult(isSuccess=" + this.isSuccess + ", httpStatus=" + this.httpStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
