package com.amazon.rabbit.android.robot.client;

import com.amazon.helperdomainservice.messagebus.RobotDeliveryOperationResponse;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotDeliveryOperationClient.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult;", "", CommunicationMetricFailedReason.SUCCESS, "RetryableFailure", "PermanentFailure", "Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult$PermanentFailure;", "Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult$RetryableFailure;", "Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult$Success;", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RobotDeliveryOperationResult {

    /* JADX INFO: compiled from: RobotDeliveryOperationClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult$PermanentFailure;", "Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PermanentFailure implements RobotDeliveryOperationResult {
        public static final PermanentFailure INSTANCE = new PermanentFailure();

        private PermanentFailure() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PermanentFailure);
        }

        public int hashCode() {
            return -1356919653;
        }

        public String toString() {
            return "PermanentFailure";
        }
    }

    /* JADX INFO: compiled from: RobotDeliveryOperationClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult$RetryableFailure;", "Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RetryableFailure implements RobotDeliveryOperationResult {
        public static final RetryableFailure INSTANCE = new RetryableFailure();

        private RetryableFailure() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RetryableFailure);
        }

        public int hashCode() {
            return -335472953;
        }

        public String toString() {
            return "RetryableFailure";
        }
    }

    /* JADX INFO: compiled from: RobotDeliveryOperationClient.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult$Success;", "Lcom/amazon/rabbit/android/robot/client/RobotDeliveryOperationResult;", "response", "Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationResponse;", "<init>", "(Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationResponse;)V", "getResponse", "()Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements RobotDeliveryOperationResult {
        private final RobotDeliveryOperationResponse response;

        public Success(RobotDeliveryOperationResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.response = response;
        }

        public static /* synthetic */ Success copy$default(Success success, RobotDeliveryOperationResponse robotDeliveryOperationResponse, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                robotDeliveryOperationResponse = success.response;
            }
            return success.copy(robotDeliveryOperationResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RobotDeliveryOperationResponse getResponse() {
            return this.response;
        }

        public final Success copy(RobotDeliveryOperationResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new Success(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.response, ((Success) other).response);
        }

        public final RobotDeliveryOperationResponse getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "Success(response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }
}
