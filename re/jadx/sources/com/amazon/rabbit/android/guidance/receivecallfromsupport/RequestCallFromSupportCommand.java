package com.amazon.rabbit.android.guidance.receivecallfromsupport;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RequestCallFromSupportInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/guidance/receivecallfromsupport/RequestCallFromSupportCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/guidance/receivecallfromsupport/RequestCallFromSupportCommand$Complete;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RequestCallFromSupportCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RequestCallFromSupportInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/guidance/receivecallfromsupport/RequestCallFromSupportCommand$Complete;", "Lcom/amazon/rabbit/android/guidance/receivecallfromsupport/RequestCallFromSupportCommand;", "result", "", "<init>", "(Z)V", "getResult", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends RequestCallFromSupportCommand {
        public static final int $stable = 0;
        private final boolean result;

        public Complete(boolean z2) {
            super(null);
            this.result = z2;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = complete.result;
            }
            return complete.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getResult() {
            return this.result;
        }

        public final Complete copy(boolean result) {
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.result == ((Complete) other).result;
        }

        public final boolean getResult() {
            return this.result;
        }

        public int hashCode() {
            return Boolean.hashCode(this.result);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Complete(result=", CrashDetailKeys.CLOSED_PARENTHESIS, this.result);
        }
    }

    private RequestCallFromSupportCommand() {
    }

    public /* synthetic */ RequestCallFromSupportCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
