package com.amazon.rabbit.android.presentation.scan.barcode;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualPackageValidator.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome;", "", "<init>", "()V", "Fail", CommunicationMetricFailedReason.SUCCESS, "Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome$Fail;", "Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome$Success;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ValidationOutcome {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ManualPackageValidator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome$Fail;", "Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Fail extends ValidationOutcome {
        public static final int $stable = 0;
        public static final Fail INSTANCE = new Fail();

        private Fail() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ManualPackageValidator.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome$Success;", "Lcom/amazon/rabbit/android/presentation/scan/barcode/ValidationOutcome;", "resolvedScannableId", "", "<init>", "(Ljava/lang/String;)V", "getResolvedScannableId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends ValidationOutcome {
        public static final int $stable = 0;
        private final String resolvedScannableId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String resolvedScannableId) {
            super(null);
            Intrinsics.checkNotNullParameter(resolvedScannableId, "resolvedScannableId");
            this.resolvedScannableId = resolvedScannableId;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = success.resolvedScannableId;
            }
            return success.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResolvedScannableId() {
            return this.resolvedScannableId;
        }

        public final Success copy(String resolvedScannableId) {
            Intrinsics.checkNotNullParameter(resolvedScannableId, "resolvedScannableId");
            return new Success(resolvedScannableId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.resolvedScannableId, ((Success) other).resolvedScannableId);
        }

        public final String getResolvedScannableId() {
            return this.resolvedScannableId;
        }

        public int hashCode() {
            return this.resolvedScannableId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Success(resolvedScannableId=", this.resolvedScannableId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ValidationOutcome() {
    }

    public /* synthetic */ ValidationOutcome(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
