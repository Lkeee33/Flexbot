package com.amazon.flex.scheduling.validation.liveness.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.ui.liveness.model.FaceLivenessDetectionException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessValidationViewEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent;", "", "LivenessSessionCompleted", "LivenessSessionError", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent$LivenessSessionCompleted;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent$LivenessSessionError;", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LivenessValidationViewEvent {

    /* JADX INFO: compiled from: LivenessValidationViewEvent.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent$LivenessSessionCompleted;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LivenessSessionCompleted implements LivenessValidationViewEvent {
        public static final int $stable = 0;
        public static final LivenessSessionCompleted INSTANCE = new LivenessSessionCompleted();

        private LivenessSessionCompleted() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LivenessSessionCompleted);
        }

        public int hashCode() {
            return 971140713;
        }

        public String toString() {
            return "LivenessSessionCompleted";
        }
    }

    /* JADX INFO: compiled from: LivenessValidationViewEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent$LivenessSessionError;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewEvent;", "error", "Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "<init>", "(Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;)V", "getError", "()Lcom/amplifyframework/ui/liveness/model/FaceLivenessDetectionException;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LivenessSessionError implements LivenessValidationViewEvent {
        public static final int $stable = FaceLivenessDetectionException.$stable;
        private final FaceLivenessDetectionException error;

        public LivenessSessionError(FaceLivenessDetectionException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ LivenessSessionError copy$default(LivenessSessionError livenessSessionError, FaceLivenessDetectionException faceLivenessDetectionException, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                faceLivenessDetectionException = livenessSessionError.error;
            }
            return livenessSessionError.copy(faceLivenessDetectionException);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FaceLivenessDetectionException getError() {
            return this.error;
        }

        public final LivenessSessionError copy(FaceLivenessDetectionException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new LivenessSessionError(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LivenessSessionError) && Intrinsics.areEqual(this.error, ((LivenessSessionError) other).error);
        }

        public final FaceLivenessDetectionException getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "LivenessSessionError(error=" + this.error + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
