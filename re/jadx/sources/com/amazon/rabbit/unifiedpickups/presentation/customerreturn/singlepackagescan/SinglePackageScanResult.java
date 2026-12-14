package com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan;

import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.reviewsummary.CapturedPhoto;
import com.amazon.rabbit.android.onroad.core.selectexceptionreason.SelectExceptionReasonResult;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SinglePackageScanResult.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B+\u0012\u000e\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0019\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0012HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult;", "", "fulfillmentBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "outcome", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome;", "capturedPhoto", "Lcom/amazon/rabbit/android/onroad/core/reviewsummary/CapturedPhoto;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome;Lcom/amazon/rabbit/android/onroad/core/reviewsummary/CapturedPhoto;)V", "getFulfillmentBundle", "()Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "getOutcome", "()Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome;", "getCapturedPhoto", "()Lcom/amazon/rabbit/android/onroad/core/reviewsummary/CapturedPhoto;", "scannedGenericLabel", "", "getScannedGenericLabel", "()Ljava/lang/String;", "exceptionResult", "Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "getExceptionResult", "()Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Outcome", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SinglePackageScanResult {
    private final CapturedPhoto capturedPhoto;
    private final FulfillmentBundle fulfillmentBundle;
    private final Outcome outcome;

    /* JADX INFO: compiled from: SinglePackageScanResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome;", "", "Scanned", "Excepted", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome$Excepted;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome$Scanned;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: SinglePackageScanResult.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome$Excepted;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome;", "exceptionResult", "Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;)V", "getExceptionResult", "()Lcom/amazon/rabbit/android/onroad/core/selectexceptionreason/SelectExceptionReasonResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Excepted implements Outcome {
            private final SelectExceptionReasonResult exceptionResult;

            public Excepted(SelectExceptionReasonResult exceptionResult) {
                Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                this.exceptionResult = exceptionResult;
            }

            public static /* synthetic */ Excepted copy$default(Excepted excepted, SelectExceptionReasonResult selectExceptionReasonResult, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    selectExceptionReasonResult = excepted.exceptionResult;
                }
                return excepted.copy(selectExceptionReasonResult);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SelectExceptionReasonResult getExceptionResult() {
                return this.exceptionResult;
            }

            public final Excepted copy(SelectExceptionReasonResult exceptionResult) {
                Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                return new Excepted(exceptionResult);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Excepted) && Intrinsics.areEqual(this.exceptionResult, ((Excepted) other).exceptionResult);
            }

            public final SelectExceptionReasonResult getExceptionResult() {
                return this.exceptionResult;
            }

            public int hashCode() {
                return this.exceptionResult.hashCode();
            }

            public String toString() {
                return "Excepted(exceptionResult=" + this.exceptionResult + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        /* JADX INFO: compiled from: SinglePackageScanResult.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome$Scanned;", "Lcom/amazon/rabbit/unifiedpickups/presentation/customerreturn/singlepackagescan/SinglePackageScanResult$Outcome;", "genericLabel", "", "<init>", "(Ljava/lang/String;)V", "getGenericLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Scanned implements Outcome {
            private final String genericLabel;

            public Scanned(String genericLabel) {
                Intrinsics.checkNotNullParameter(genericLabel, "genericLabel");
                this.genericLabel = genericLabel;
            }

            public static /* synthetic */ Scanned copy$default(Scanned scanned, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = scanned.genericLabel;
                }
                return scanned.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getGenericLabel() {
                return this.genericLabel;
            }

            public final Scanned copy(String genericLabel) {
                Intrinsics.checkNotNullParameter(genericLabel, "genericLabel");
                return new Scanned(genericLabel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Scanned) && Intrinsics.areEqual(this.genericLabel, ((Scanned) other).genericLabel);
            }

            public final String getGenericLabel() {
                return this.genericLabel;
            }

            public int hashCode() {
                return this.genericLabel.hashCode();
            }

            public String toString() {
                return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Scanned(genericLabel=", this.genericLabel, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }
    }

    public SinglePackageScanResult(FulfillmentBundle fulfillmentBundle, Outcome outcome, CapturedPhoto capturedPhoto) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.fulfillmentBundle = fulfillmentBundle;
        this.outcome = outcome;
        this.capturedPhoto = capturedPhoto;
    }

    public /* synthetic */ SinglePackageScanResult(FulfillmentBundle fulfillmentBundle, Outcome outcome, CapturedPhoto capturedPhoto, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fulfillmentBundle, outcome, (i2 & 4) != 0 ? null : capturedPhoto);
    }

    public static /* synthetic */ SinglePackageScanResult copy$default(SinglePackageScanResult singlePackageScanResult, FulfillmentBundle fulfillmentBundle, Outcome outcome, CapturedPhoto capturedPhoto, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fulfillmentBundle = singlePackageScanResult.fulfillmentBundle;
        }
        if ((i2 & 2) != 0) {
            outcome = singlePackageScanResult.outcome;
        }
        if ((i2 & 4) != 0) {
            capturedPhoto = singlePackageScanResult.capturedPhoto;
        }
        return singlePackageScanResult.copy(fulfillmentBundle, outcome, capturedPhoto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FulfillmentBundle getFulfillmentBundle() {
        return this.fulfillmentBundle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Outcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CapturedPhoto getCapturedPhoto() {
        return this.capturedPhoto;
    }

    public final SinglePackageScanResult copy(FulfillmentBundle fulfillmentBundle, Outcome outcome, CapturedPhoto capturedPhoto) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new SinglePackageScanResult(fulfillmentBundle, outcome, capturedPhoto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SinglePackageScanResult)) {
            return false;
        }
        SinglePackageScanResult singlePackageScanResult = (SinglePackageScanResult) other;
        return Intrinsics.areEqual(this.fulfillmentBundle, singlePackageScanResult.fulfillmentBundle) && Intrinsics.areEqual(this.outcome, singlePackageScanResult.outcome) && Intrinsics.areEqual(this.capturedPhoto, singlePackageScanResult.capturedPhoto);
    }

    public final CapturedPhoto getCapturedPhoto() {
        return this.capturedPhoto;
    }

    public final SelectExceptionReasonResult getExceptionResult() {
        Outcome outcome = this.outcome;
        Outcome.Excepted excepted = outcome instanceof Outcome.Excepted ? (Outcome.Excepted) outcome : null;
        if (excepted != null) {
            return excepted.getExceptionResult();
        }
        return null;
    }

    public final FulfillmentBundle getFulfillmentBundle() {
        return this.fulfillmentBundle;
    }

    public final Outcome getOutcome() {
        return this.outcome;
    }

    public final String getScannedGenericLabel() {
        Outcome outcome = this.outcome;
        Outcome.Scanned scanned = outcome instanceof Outcome.Scanned ? (Outcome.Scanned) outcome : null;
        if (scanned != null) {
            return scanned.getGenericLabel();
        }
        return null;
    }

    public int hashCode() {
        FulfillmentBundle fulfillmentBundle = this.fulfillmentBundle;
        int iHashCode = (this.outcome.hashCode() + ((fulfillmentBundle == null ? 0 : fulfillmentBundle.hashCode()) * 31)) * 31;
        CapturedPhoto capturedPhoto = this.capturedPhoto;
        return iHashCode + (capturedPhoto != null ? capturedPhoto.hashCode() : 0);
    }

    public String toString() {
        return "SinglePackageScanResult(fulfillmentBundle=" + this.fulfillmentBundle + ", outcome=" + this.outcome + ", capturedPhoto=" + this.capturedPhoto + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
