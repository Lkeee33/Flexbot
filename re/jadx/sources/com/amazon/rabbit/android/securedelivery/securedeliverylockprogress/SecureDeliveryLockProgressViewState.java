package com.amazon.rabbit.android.securedelivery.securedeliverylockprogress;

import com.amazon.ags.APStateEnum;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliveryLockProgressInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState;", "", "<init>", "()V", "InProgress", CommunicationMetricFailedReason.SUCCESS, "Fail", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState$Fail;", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState$Success;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SecureDeliveryLockProgressViewState {

    /* JADX INFO: compiled from: SecureDeliveryLockProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState$Fail;", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Fail extends SecureDeliveryLockProgressViewState {
        public static final Fail INSTANCE = new Fail();

        private Fail() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SecureDeliveryLockProgressInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState$InProgress;", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InProgress extends SecureDeliveryLockProgressViewState {
        public static final InProgress INSTANCE = new InProgress();

        private InProgress() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SecureDeliveryLockProgressInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState$Success;", "Lcom/amazon/rabbit/android/securedelivery/securedeliverylockprogress/SecureDeliveryLockProgressViewState;", "imageId", "", "initialAccessPointState", "Lcom/amazon/ags/APStateEnum;", "<init>", "(Ljava/lang/String;Lcom/amazon/ags/APStateEnum;)V", "getImageId", "()Ljava/lang/String;", "getInitialAccessPointState", "()Lcom/amazon/ags/APStateEnum;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends SecureDeliveryLockProgressViewState {
        private final String imageId;
        private final APStateEnum initialAccessPointState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String imageId, APStateEnum initialAccessPointState) {
            super(null);
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
            this.imageId = imageId;
            this.initialAccessPointState = initialAccessPointState;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, APStateEnum aPStateEnum, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = success.imageId;
            }
            if ((i2 & 2) != 0) {
                aPStateEnum = success.initialAccessPointState;
            }
            return success.copy(str, aPStateEnum);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageId() {
            return this.imageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final APStateEnum getInitialAccessPointState() {
            return this.initialAccessPointState;
        }

        public final Success copy(String imageId, APStateEnum initialAccessPointState) {
            Intrinsics.checkNotNullParameter(imageId, "imageId");
            Intrinsics.checkNotNullParameter(initialAccessPointState, "initialAccessPointState");
            return new Success(imageId, initialAccessPointState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.imageId, success.imageId) && this.initialAccessPointState == success.initialAccessPointState;
        }

        public final String getImageId() {
            return this.imageId;
        }

        public final APStateEnum getInitialAccessPointState() {
            return this.initialAccessPointState;
        }

        public int hashCode() {
            return this.initialAccessPointState.hashCode() + (this.imageId.hashCode() * 31);
        }

        public String toString() {
            return "Success(imageId=" + this.imageId + ", initialAccessPointState=" + this.initialAccessPointState + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SecureDeliveryLockProgressViewState() {
    }

    public /* synthetic */ SecureDeliveryLockProgressViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
