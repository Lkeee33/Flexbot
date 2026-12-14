package com.amazon.rabbit.android.securedelivery.selectfallbackreason;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectFallbackReasonInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonCommand$Complete;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectFallbackReasonCommand {

    /* JADX INFO: compiled from: SelectFallbackReasonInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonCommand$Complete;", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonCommand;", "selectFallbackReasonResult", "Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonResult;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonResult;)V", "getSelectFallbackReasonResult$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/rabbit/android/securedelivery/selectfallbackreason/SelectFallbackReasonResult;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends SelectFallbackReasonCommand {
        private final SelectFallbackReasonResult selectFallbackReasonResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(SelectFallbackReasonResult selectFallbackReasonResult) {
            super(null);
            Intrinsics.checkNotNullParameter(selectFallbackReasonResult, "selectFallbackReasonResult");
            this.selectFallbackReasonResult = selectFallbackReasonResult;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, SelectFallbackReasonResult selectFallbackReasonResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                selectFallbackReasonResult = complete.selectFallbackReasonResult;
            }
            return complete.copy(selectFallbackReasonResult);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final SelectFallbackReasonResult getSelectFallbackReasonResult() {
            return this.selectFallbackReasonResult;
        }

        public final Complete copy(SelectFallbackReasonResult selectFallbackReasonResult) {
            Intrinsics.checkNotNullParameter(selectFallbackReasonResult, "selectFallbackReasonResult");
            return new Complete(selectFallbackReasonResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.selectFallbackReasonResult, ((Complete) other).selectFallbackReasonResult);
        }

        public final SelectFallbackReasonResult getSelectFallbackReasonResult$RabbitAndroidSecureDelivery_release() {
            return this.selectFallbackReasonResult;
        }

        public int hashCode() {
            return this.selectFallbackReasonResult.hashCode();
        }

        public String toString() {
            return "Complete(selectFallbackReasonResult=" + this.selectFallbackReasonResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SelectFallbackReasonCommand() {
    }

    public /* synthetic */ SelectFallbackReasonCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
