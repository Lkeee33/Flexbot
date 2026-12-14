package com.amazon.rabbit.android.securedelivery.attemptfallbackdelivery;

import com.amazon.nebulasdk.utils.FallbackReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttemptFallbackDeliveryInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/attemptfallbackdelivery/AttemptFallbackDeliveryCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/securedelivery/attemptfallbackdelivery/AttemptFallbackDeliveryCommand$Complete;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AttemptFallbackDeliveryCommand {

    /* JADX INFO: compiled from: AttemptFallbackDeliveryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/attemptfallbackdelivery/AttemptFallbackDeliveryCommand$Complete;", "Lcom/amazon/rabbit/android/securedelivery/attemptfallbackdelivery/AttemptFallbackDeliveryCommand;", "fallbackReason", "Lcom/amazon/nebulasdk/utils/FallbackReason;", "<init>", "(Lcom/amazon/nebulasdk/utils/FallbackReason;)V", "getFallbackReason", "()Lcom/amazon/nebulasdk/utils/FallbackReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends AttemptFallbackDeliveryCommand {
        private final FallbackReason fallbackReason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(FallbackReason fallbackReason) {
            super(null);
            Intrinsics.checkNotNullParameter(fallbackReason, "fallbackReason");
            this.fallbackReason = fallbackReason;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, FallbackReason fallbackReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fallbackReason = complete.fallbackReason;
            }
            return complete.copy(fallbackReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FallbackReason getFallbackReason() {
            return this.fallbackReason;
        }

        public final Complete copy(FallbackReason fallbackReason) {
            Intrinsics.checkNotNullParameter(fallbackReason, "fallbackReason");
            return new Complete(fallbackReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.fallbackReason, ((Complete) other).fallbackReason);
        }

        public final FallbackReason getFallbackReason() {
            return this.fallbackReason;
        }

        public int hashCode() {
            return this.fallbackReason.hashCode();
        }

        public String toString() {
            return "Complete(fallbackReason=" + this.fallbackReason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AttemptFallbackDeliveryCommand() {
    }

    public /* synthetic */ AttemptFallbackDeliveryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
