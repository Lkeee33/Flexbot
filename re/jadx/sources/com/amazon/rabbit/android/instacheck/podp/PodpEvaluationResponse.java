package com.amazon.rabbit.android.instacheck.podp;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PodpEvaluationClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0002\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse;", "", "<init>", "()V", "modelVerdict", "", "getModelVerdict", "()Ljava/lang/String;", "errorType", "getErrorType", "Answered", "FailedOpen", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse$Answered;", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse$FailedOpen;", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PodpEvaluationResponse {

    /* JADX INFO: compiled from: PodpEvaluationClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse$Answered;", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse;", "modelVerdict", "", "<init>", "(Ljava/lang/String;)V", "getModelVerdict", "()Ljava/lang/String;", "errorType", "getErrorType", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Answered extends PodpEvaluationResponse {
        private final String modelVerdict;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Answered(String modelVerdict) {
            super(null);
            Intrinsics.checkNotNullParameter(modelVerdict, "modelVerdict");
            this.modelVerdict = modelVerdict;
        }

        public static /* synthetic */ Answered copy$default(Answered answered, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = answered.modelVerdict;
            }
            return answered.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModelVerdict() {
            return this.modelVerdict;
        }

        public final Answered copy(String modelVerdict) {
            Intrinsics.checkNotNullParameter(modelVerdict, "modelVerdict");
            return new Answered(modelVerdict);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Answered) && Intrinsics.areEqual(this.modelVerdict, ((Answered) other).modelVerdict);
        }

        @Override // com.amazon.rabbit.android.instacheck.podp.PodpEvaluationResponse
        public String getErrorType() {
            return null;
        }

        @Override // com.amazon.rabbit.android.instacheck.podp.PodpEvaluationResponse
        public String getModelVerdict() {
            return this.modelVerdict;
        }

        public int hashCode() {
            return this.modelVerdict.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Answered(modelVerdict=", this.modelVerdict, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PodpEvaluationClient.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse$FailedOpen;", "Lcom/amazon/rabbit/android/instacheck/podp/PodpEvaluationResponse;", "errorType", "", "<init>", "(Ljava/lang/String;)V", "getErrorType", "()Ljava/lang/String;", "modelVerdict", "getModelVerdict", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FailedOpen extends PodpEvaluationResponse {
        private final String errorType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FailedOpen(String errorType) {
            super(null);
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.errorType = errorType;
        }

        public static /* synthetic */ FailedOpen copy$default(FailedOpen failedOpen, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = failedOpen.errorType;
            }
            return failedOpen.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorType() {
            return this.errorType;
        }

        public final FailedOpen copy(String errorType) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            return new FailedOpen(errorType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FailedOpen) && Intrinsics.areEqual(this.errorType, ((FailedOpen) other).errorType);
        }

        @Override // com.amazon.rabbit.android.instacheck.podp.PodpEvaluationResponse
        public String getErrorType() {
            return this.errorType;
        }

        @Override // com.amazon.rabbit.android.instacheck.podp.PodpEvaluationResponse
        public String getModelVerdict() {
            return null;
        }

        public int hashCode() {
            return this.errorType.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FailedOpen(errorType=", this.errorType, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private PodpEvaluationResponse() {
    }

    public /* synthetic */ PodpEvaluationResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getErrorType();

    public abstract String getModelVerdict();
}
