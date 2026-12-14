package com.amazon.rabbit.android.accesspoints.business.elockers.verifyelockerfulfillment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerifyELockerFulfillmentInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentCommand$Complete;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VerifyELockerFulfillmentCommand {

    /* JADX INFO: compiled from: VerifyELockerFulfillmentInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentCommand;", UriUtil.LOCAL_RESOURCE_SCHEME, "Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentResult;)V", "getRes", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/verifyelockerfulfillment/VerifyELockerFulfillmentResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends VerifyELockerFulfillmentCommand {
        private final VerifyELockerFulfillmentResult res;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(VerifyELockerFulfillmentResult res) {
            super(null);
            Intrinsics.checkNotNullParameter(res, "res");
            this.res = res;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, VerifyELockerFulfillmentResult verifyELockerFulfillmentResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                verifyELockerFulfillmentResult = complete.res;
            }
            return complete.copy(verifyELockerFulfillmentResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VerifyELockerFulfillmentResult getRes() {
            return this.res;
        }

        public final Complete copy(VerifyELockerFulfillmentResult res) {
            Intrinsics.checkNotNullParameter(res, "res");
            return new Complete(res);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.res, ((Complete) other).res);
        }

        public final VerifyELockerFulfillmentResult getRes() {
            return this.res;
        }

        public int hashCode() {
            return this.res.hashCode();
        }

        public String toString() {
            return "Complete(res=" + this.res + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private VerifyELockerFulfillmentCommand() {
    }

    public /* synthetic */ VerifyELockerFulfillmentCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
