package com.amazon.rabbit.android.presentation.autoassign.workflow;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "", "<init>", "()V", "Initialize", "StopQueryingMessageBus", "MessageBusTimeout", "SignalAwfMessageReceived", "DetectedItineraryPopulated", "RetryMessageBusCall", "RecoverWithExpectedConfiguration", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$DetectedItineraryPopulated;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$Initialize;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$MessageBusTimeout;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$RecoverWithExpectedConfiguration;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$RetryMessageBusCall;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$SignalAwfMessageReceived;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$StopQueryingMessageBus;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AssignWorkflowServiceCallerEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$DetectedItineraryPopulated;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetectedItineraryPopulated extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        public static final DetectedItineraryPopulated INSTANCE = new DetectedItineraryPopulated();

        private DetectedItineraryPopulated() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$Initialize;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$MessageBusTimeout;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MessageBusTimeout extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        public static final MessageBusTimeout INSTANCE = new MessageBusTimeout();

        private MessageBusTimeout() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$RecoverWithExpectedConfiguration;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RecoverWithExpectedConfiguration extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        public static final RecoverWithExpectedConfiguration INSTANCE = new RecoverWithExpectedConfiguration();

        private RecoverWithExpectedConfiguration() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$RetryMessageBusCall;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RetryMessageBusCall extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        public static final RetryMessageBusCall INSTANCE = new RetryMessageBusCall();

        private RetryMessageBusCall() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$SignalAwfMessageReceived;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "awfConfigType", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "<init>", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;)V", "getAwfConfigType", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SignalAwfMessageReceived extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        private final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType awfConfigType;

        public SignalAwfMessageReceived(AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType) {
            super(null);
            this.awfConfigType = assignWorkflowServiceWorkflowType;
        }

        public static /* synthetic */ SignalAwfMessageReceived copy$default(SignalAwfMessageReceived signalAwfMessageReceived, AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                assignWorkflowServiceWorkflowType = signalAwfMessageReceived.awfConfigType;
            }
            return signalAwfMessageReceived.copy(assignWorkflowServiceWorkflowType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType getAwfConfigType() {
            return this.awfConfigType;
        }

        public final SignalAwfMessageReceived copy(AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType awfConfigType) {
            return new SignalAwfMessageReceived(awfConfigType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SignalAwfMessageReceived) && this.awfConfigType == ((SignalAwfMessageReceived) other).awfConfigType;
        }

        public final AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType getAwfConfigType() {
            return this.awfConfigType;
        }

        public int hashCode() {
            AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.awfConfigType;
            if (assignWorkflowServiceWorkflowType == null) {
                return 0;
            }
            return assignWorkflowServiceWorkflowType.hashCode();
        }

        public String toString() {
            return "SignalAwfMessageReceived(awfConfigType=" + this.awfConfigType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceCallerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent$StopQueryingMessageBus;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowServiceCallerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StopQueryingMessageBus extends AssignWorkflowServiceCallerEvent {
        public static final int $stable = 0;
        public static final StopQueryingMessageBus INSTANCE = new StopQueryingMessageBus();

        private StopQueryingMessageBus() {
            super(null);
        }
    }

    private AssignWorkflowServiceCallerEvent() {
    }

    public /* synthetic */ AssignWorkflowServiceCallerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
