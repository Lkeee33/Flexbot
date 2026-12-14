package com.amazon.flex.rabbit.sentinel.statemachine.tools;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.statemachine.common.SentinelEventConstants;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SentinelDataStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType;", "", "<init>", "()V", "FlowDurations", "SupportType", "WorkflowState", "InstructionStatus", "WorkflowType", "WorkflowVersion", "SentinelLaunchType", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SentinelSMStatusType {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0017\u001a\u00020\u0005J\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\tR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$FlowDurations;", "", "<init>", "()V", "flowStartTime", "", "getFlowStartTime", "()Ljava/lang/Long;", "setFlowStartTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "uploadStartTime", "getUploadStartTime", "setUploadStartTime", "uploadCompletionTime", "getUploadCompletionTime", "setUploadCompletionTime", "backendResponseTime", "getBackendResponseTime", "setBackendResponseTime", "flowCompletionTime", "getFlowCompletionTime", "setFlowCompletionTime", "takePhotoDuration", "photoUploadDuration", "backendResponseDuration", "totalFlowDuration", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FlowDurations {
        public static final int $stable = 8;
        private Long backendResponseTime;
        private Long flowCompletionTime;
        private Long flowStartTime;
        private Long uploadCompletionTime;
        private Long uploadStartTime;

        public final long backendResponseDuration() {
            Long l2 = this.uploadCompletionTime;
            if (l2 == null) {
                return 0L;
            }
            long jLongValue = l2.longValue();
            Long l3 = this.backendResponseTime;
            Long lValueOf = l3 != null ? Long.valueOf(l3.longValue() - jLongValue) : null;
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
            return 0L;
        }

        public final Long getBackendResponseTime() {
            return this.backendResponseTime;
        }

        public final Long getFlowCompletionTime() {
            return this.flowCompletionTime;
        }

        public final Long getFlowStartTime() {
            return this.flowStartTime;
        }

        public final Long getUploadCompletionTime() {
            return this.uploadCompletionTime;
        }

        public final Long getUploadStartTime() {
            return this.uploadStartTime;
        }

        public final long photoUploadDuration() {
            Long l2 = this.uploadStartTime;
            if (l2 == null) {
                return 0L;
            }
            long jLongValue = l2.longValue();
            Long l3 = this.uploadCompletionTime;
            Long lValueOf = l3 != null ? Long.valueOf(l3.longValue() - jLongValue) : null;
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
            return 0L;
        }

        public final void setBackendResponseTime(Long l2) {
            this.backendResponseTime = l2;
        }

        public final void setFlowCompletionTime(Long l2) {
            this.flowCompletionTime = l2;
        }

        public final void setFlowStartTime(Long l2) {
            this.flowStartTime = l2;
        }

        public final void setUploadCompletionTime(Long l2) {
            this.uploadCompletionTime = l2;
        }

        public final void setUploadStartTime(Long l2) {
            this.uploadStartTime = l2;
        }

        public final long takePhotoDuration() {
            Long l2 = this.flowStartTime;
            if (l2 == null) {
                return 0L;
            }
            long jLongValue = l2.longValue();
            Long l3 = this.uploadStartTime;
            Long lValueOf = l3 != null ? Long.valueOf(l3.longValue() - jLongValue) : null;
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
            return 0L;
        }

        public final long totalFlowDuration() {
            Long l2 = this.flowStartTime;
            if (l2 == null) {
                return 0L;
            }
            long jLongValue = l2.longValue();
            Long l3 = this.flowCompletionTime;
            Long lValueOf = l3 != null ? Long.valueOf(l3.longValue() - jLongValue) : null;
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
            return 0L;
        }
    }

    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_SUPPORTED", "NOT_STARTED", "ACKNOWLEDGED", "REJECTED", "IN_PROGRESS", "PENDING", "PENDING_COMPLETION", "COMPLETED", "FAILED", "NOT_REQUIRED", "Companion", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InstructionStatus {
        NOT_SUPPORTED,
        NOT_STARTED,
        ACKNOWLEDGED,
        REJECTED,
        IN_PROGRESS,
        PENDING,
        PENDING_COMPLETION,
        COMPLETED,
        FAILED,
        NOT_REQUIRED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: SentinelDataStore.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus$Companion;", "", "<init>", "()V", "getInstructionStatus", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "status", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final InstructionStatus getInstructionStatus(String status) {
                InstructionStatus next;
                Iterator<InstructionStatus> it = InstructionStatus.getEntries().iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.name(), status)) {
                        return next;
                    }
                }
                next = null;
                return next;
            }
        }

        public static EnumEntries<InstructionStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DemoFlowDP' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$SentinelLaunchType;", "", "metricName", "", "supportType", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$SupportType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$SupportType;)V", "getMetricName", "()Ljava/lang/String;", "getSupportType", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$SupportType;", "DemoFlowDP", "DemoFlowDA", "InstantOffers", "TravelCompletionStation", "TravelCompletionWaypoint", "TravelCompletionPickup", "StartDuty", "PostSession", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SentinelLaunchType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SentinelLaunchType[] $VALUES;
        public static final SentinelLaunchType DemoFlowDA;
        public static final SentinelLaunchType DemoFlowDP;
        public static final SentinelLaunchType InstantOffers;
        public static final SentinelLaunchType PostSession;
        public static final SentinelLaunchType StartDuty;
        public static final SentinelLaunchType TravelCompletionPickup;
        public static final SentinelLaunchType TravelCompletionStation;
        public static final SentinelLaunchType TravelCompletionWaypoint;
        private final String metricName;
        private final SupportType supportType;

        private static final /* synthetic */ SentinelLaunchType[] $values() {
            return new SentinelLaunchType[]{DemoFlowDP, DemoFlowDA, InstantOffers, TravelCompletionStation, TravelCompletionWaypoint, TravelCompletionPickup, StartDuty, PostSession};
        }

        static {
            SentinelEventConstants.Companion companion = SentinelEventConstants.INSTANCE;
            String demoFlowDPWorkflowName = companion.getDemoFlowDPWorkflowName();
            SupportType supportType = SupportType.NotAttended;
            DemoFlowDP = new SentinelLaunchType("DemoFlowDP", 0, demoFlowDPWorkflowName, supportType);
            String demoFlowDAWorkflowName = companion.getDemoFlowDAWorkflowName();
            SupportType supportType2 = SupportType.Attended;
            DemoFlowDA = new SentinelLaunchType("DemoFlowDA", 1, demoFlowDAWorkflowName, supportType2);
            InstantOffers = new SentinelLaunchType("InstantOffers", 2, companion.getInstantOffersWorkflowName(), supportType);
            TravelCompletionStation = new SentinelLaunchType("TravelCompletionStation", 3, companion.getStationCheckInWorkflowName(), supportType2);
            TravelCompletionWaypoint = new SentinelLaunchType("TravelCompletionWaypoint", 4, companion.getWaypointCheckInWorkflowName(), supportType);
            TravelCompletionPickup = new SentinelLaunchType("TravelCompletionPickup", 5, companion.getPickupWorkflowName(), supportType);
            StartDuty = new SentinelLaunchType("StartDuty", 6, companion.getOnDutyDAWorkflowName(), supportType2);
            PostSession = new SentinelLaunchType("PostSession", 7, companion.getPostSessionName(), supportType2);
            SentinelLaunchType[] sentinelLaunchTypeArr$values = $values();
            $VALUES = sentinelLaunchTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sentinelLaunchTypeArr$values);
        }

        private SentinelLaunchType(String str, int i2, String str2, SupportType supportType) {
            super(str, i2);
            this.metricName = str2;
            this.supportType = supportType;
        }

        public static EnumEntries<SentinelLaunchType> getEntries() {
            return $ENTRIES;
        }

        public static SentinelLaunchType valueOf(String str) {
            return (SentinelLaunchType) Enum.valueOf(SentinelLaunchType.class, str);
        }

        public static SentinelLaunchType[] values() {
            return (SentinelLaunchType[]) $VALUES.clone();
        }

        public final String getMetricName() {
            return this.metricName;
        }

        public final SupportType getSupportType() {
            return this.supportType;
        }
    }

    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$SupportType;", "", "<init>", "(Ljava/lang/String;I)V", "Attended", "NotAttended", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SupportType {
        Attended,
        NotAttended;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SupportType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$WorkflowState;", "", "<init>", "(Ljava/lang/String;I)V", "NotStarted", "InProgress", "Pending", "Retry", "Failed", "Rejected", GuidanceActions.COMPLETED, "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum WorkflowState {
        NotStarted,
        InProgress,
        Pending,
        Retry,
        Failed,
        Rejected,
        Completed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<WorkflowState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$WorkflowType;", "", "workflow", "", "metricName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getWorkflow", "()Ljava/lang/String;", "getMetricName", "NonBlocking", "Blocking", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum WorkflowType {
        NonBlocking("NON_BLOCKING", "sentinel_non_blocking"),
        Blocking("BLOCKING", "sentinel_blocking");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String metricName;
        private final String workflow;

        WorkflowType(String str, String str2) {
            this.workflow = str;
            this.metricName = str2;
        }

        public static EnumEntries<WorkflowType> getEntries() {
            return $ENTRIES;
        }

        public final String getMetricName() {
            return this.metricName;
        }

        public final String getWorkflow() {
            return this.workflow;
        }
    }

    /* JADX INFO: compiled from: SentinelDataStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$WorkflowVersion;", "", "version", "", "<init>", "(Ljava/lang/String;ID)V", "getVersion", "()D", "Legacy", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "V2", EarningsConstants.EARNINGS_FLAG_TIP_EARNINGS_SEPARATE_VERSION, "V4", "Companion", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum WorkflowVersion {
        Legacy(0.0d),
        V1(1.0d),
        V2(2.0d),
        V3(3.0d),
        V4(4.0d);

        private final double version;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: SentinelDataStore.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$WorkflowVersion$Companion;", "", "<init>", "()V", "getWorkflowVersion", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$WorkflowVersion;", "version", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final WorkflowVersion getWorkflowVersion(double version) {
                WorkflowVersion next;
                Iterator<WorkflowVersion> it = WorkflowVersion.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (next.getVersion() != version);
                WorkflowVersion workflowVersion = next;
                return workflowVersion == null ? WorkflowVersion.V4 : workflowVersion;
            }
        }

        WorkflowVersion(double d2) {
            this.version = d2;
        }

        public static EnumEntries<WorkflowVersion> getEntries() {
            return $ENTRIES;
        }

        public final double getVersion() {
            return this.version;
        }
    }
}
