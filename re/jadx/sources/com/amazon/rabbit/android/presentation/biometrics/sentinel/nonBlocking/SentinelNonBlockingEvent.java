package com.amazon.rabbit.android.presentation.biometrics.sentinel.nonBlocking;

import a.F$$ExternalSyntheticOutline2;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelNonBlockingInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent;", "", "<init>", "()V", "Initial", "SentinelFailed", "SentinelCompleted", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent$Initial;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent$SentinelCompleted;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent$SentinelFailed;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SentinelNonBlockingEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SentinelNonBlockingInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent$Initial;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initial extends SentinelNonBlockingEvent {
        public static final int $stable = 0;
        public static final Initial INSTANCE = new Initial();

        private Initial() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SentinelNonBlockingInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent$SentinelCompleted;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent;", "selfie", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getSelfie", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SentinelCompleted extends SentinelNonBlockingEvent {
        public static final int $stable = 8;
        private final Bitmap selfie;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SentinelCompleted(Bitmap selfie) {
            super(null);
            Intrinsics.checkNotNullParameter(selfie, "selfie");
            this.selfie = selfie;
        }

        public static /* synthetic */ SentinelCompleted copy$default(SentinelCompleted sentinelCompleted, Bitmap bitmap, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                bitmap = sentinelCompleted.selfie;
            }
            return sentinelCompleted.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getSelfie() {
            return this.selfie;
        }

        public final SentinelCompleted copy(Bitmap selfie) {
            Intrinsics.checkNotNullParameter(selfie, "selfie");
            return new SentinelCompleted(selfie);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SentinelCompleted) && Intrinsics.areEqual(this.selfie, ((SentinelCompleted) other).selfie);
        }

        public final Bitmap getSelfie() {
            return this.selfie;
        }

        public int hashCode() {
            return this.selfie.hashCode();
        }

        public String toString() {
            return "SentinelCompleted(selfie=" + this.selfie + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SentinelNonBlockingInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent$SentinelFailed;", "Lcom/amazon/rabbit/android/presentation/biometrics/sentinel/nonBlocking/SentinelNonBlockingEvent;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SentinelFailed extends SentinelNonBlockingEvent {
        public static final int $stable = 8;
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SentinelFailed(Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ SentinelFailed copy$default(SentinelFailed sentinelFailed, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = sentinelFailed.error;
            }
            return sentinelFailed.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final SentinelFailed copy(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new SentinelFailed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SentinelFailed) && Intrinsics.areEqual(this.error, ((SentinelFailed) other).error);
        }

        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return F$$ExternalSyntheticOutline2.m("SentinelFailed(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SentinelNonBlockingEvent() {
    }

    public /* synthetic */ SentinelNonBlockingEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
