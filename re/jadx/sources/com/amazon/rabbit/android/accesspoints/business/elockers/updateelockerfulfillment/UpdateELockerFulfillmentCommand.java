package com.amazon.rabbit.android.accesspoints.business.elockers.updateelockerfulfillment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UpdateELockerFulfillmentInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/updateelockerfulfillment/UpdateELockerFulfillmentCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/updateelockerfulfillment/UpdateELockerFulfillmentCommand$Complete;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UpdateELockerFulfillmentCommand {

    /* JADX INFO: compiled from: UpdateELockerFulfillmentInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/updateelockerfulfillment/UpdateELockerFulfillmentCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/updateelockerfulfillment/UpdateELockerFulfillmentCommand;", "isLockerConnected", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends UpdateELockerFulfillmentCommand {
        private final boolean isLockerConnected;

        public Complete(boolean z2) {
            super(null);
            this.isLockerConnected = z2;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = complete.isLockerConnected;
            }
            return complete.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsLockerConnected() {
            return this.isLockerConnected;
        }

        public final Complete copy(boolean isLockerConnected) {
            return new Complete(isLockerConnected);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && this.isLockerConnected == ((Complete) other).isLockerConnected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLockerConnected);
        }

        public final boolean isLockerConnected() {
            return this.isLockerConnected;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Complete(isLockerConnected=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isLockerConnected);
        }
    }

    private UpdateELockerFulfillmentCommand() {
    }

    public /* synthetic */ UpdateELockerFulfillmentCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
