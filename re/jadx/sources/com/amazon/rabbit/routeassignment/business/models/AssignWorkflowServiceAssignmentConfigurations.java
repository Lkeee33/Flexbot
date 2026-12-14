package com.amazon.rabbit.routeassignment.business.models;

import a.C0742g$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import com.amazon.rabbit.android.util.CollectionUtils;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u000b\u0082\u0001\u0001\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations;", "", "<init>", "()V", "getScheduleIdToAssignConfigItemMap", "", "", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "logAssignWorkflowItems", "", "payloadIsEmpty", "", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "AssignWorkflowServiceConfigItem", "AssignWorkflowServiceAssignWorkflowAttribute", "AssignWorkflowServiceOverriddenAttributes", "AssignWorkflowServiceWorkflowType", "AssignWorkflowPickupCompletionState", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$V1;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AssignWorkflowServiceAssignmentConfigurations {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "COMPLETE", "INCOMPLETE", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AssignWorkflowPickupCompletionState {
        COMPLETE("COMPLETE"),
        INCOMPLETE("INCOMPLETE");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        AssignWorkflowPickupCompletionState(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<AssignWorkflowPickupCompletionState> getEntries() {
            return $ENTRIES;
        }

        public final String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute;", "", "<init>", "()V", "getWaitingTimeInSeconds", "", "()Ljava/lang/Double;", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class AssignWorkflowServiceAssignWorkflowAttribute {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute;", "waitTimeInSeconds", "", "<init>", "(Ljava/lang/Double;)V", "getWaitTimeInSeconds", "()Ljava/lang/Double;", "setWaitTimeInSeconds", "Ljava/lang/Double;", "getWaitingTimeInSeconds", "component1", "copy", "(Ljava/lang/Double;)Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class V1 extends AssignWorkflowServiceAssignWorkflowAttribute {
            public static final int $stable = 8;
            private Double waitTimeInSeconds;

            public V1(Double d2) {
                super(null);
                this.waitTimeInSeconds = d2;
            }

            public static /* synthetic */ V1 copy$default(V1 v1, Double d2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    d2 = v1.waitTimeInSeconds;
                }
                return v1.copy(d2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Double getWaitTimeInSeconds() {
                return this.waitTimeInSeconds;
            }

            public final V1 copy(Double waitTimeInSeconds) {
                return new V1(waitTimeInSeconds);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof V1) && Intrinsics.areEqual((Object) this.waitTimeInSeconds, (Object) ((V1) other).waitTimeInSeconds);
            }

            public final Double getWaitTimeInSeconds() {
                return this.waitTimeInSeconds;
            }

            @Override // com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceAssignWorkflowAttribute
            public Double getWaitingTimeInSeconds() {
                return this.waitTimeInSeconds;
            }

            public int hashCode() {
                Double d2 = this.waitTimeInSeconds;
                if (d2 == null) {
                    return 0;
                }
                return d2.hashCode();
            }

            public final void setWaitTimeInSeconds(Double d2) {
                this.waitTimeInSeconds = d2;
            }

            public String toString() {
                return "V1(waitTimeInSeconds=" + this.waitTimeInSeconds + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        private AssignWorkflowServiceAssignWorkflowAttribute() {
        }

        public /* synthetic */ AssignWorkflowServiceAssignWorkflowAttribute(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Double getWaitingTimeInSeconds();
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u000f\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\n\u0082\u0001\u0001\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "", "<init>", "()V", "getConfigAssignWorkflowType", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "getPickupCompletionStatus", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;", "getWaitTime", "", "()Ljava/lang/Double;", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem$V1;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class AssignWorkflowServiceConfigItem {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\"\u001a\u00020\u000bH\u0016J\u000f\u0010#\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u0003H\u0016J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003JJ\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0006\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00065"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem$V1;", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "assignWorkflowType", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "assignWorkflowAttribute", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "isOverridden", "", "overriddenAttributes", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;", "pickupCompletionState", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;", "<init>", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;Ljava/lang/Boolean;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;)V", "getAssignWorkflowType", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "setAssignWorkflowType", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;)V", "getAssignWorkflowAttribute", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "setAssignWorkflowAttribute", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;)V", "()Ljava/lang/Boolean;", "setOverridden", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOverriddenAttributes", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;", "setOverriddenAttributes", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;)V", "getPickupCompletionState", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;", "setPickupCompletionState", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;)V", "getPickupCompletionStatus", "getWaitTime", "", "()Ljava/lang/Double;", "getConfigAssignWorkflowType", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;Ljava/lang/Boolean;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowPickupCompletionState;)Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem$V1;", "equals", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class V1 extends AssignWorkflowServiceConfigItem {
            public static final int $stable = 8;
            private AssignWorkflowServiceAssignWorkflowAttribute.V1 assignWorkflowAttribute;
            private AssignWorkflowServiceWorkflowType assignWorkflowType;
            private Boolean isOverridden;
            private AssignWorkflowServiceOverriddenAttributes.V1 overriddenAttributes;
            private AssignWorkflowPickupCompletionState pickupCompletionState;

            public V1(AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, AssignWorkflowServiceAssignWorkflowAttribute.V1 v1, Boolean bool, AssignWorkflowServiceOverriddenAttributes.V1 v2, AssignWorkflowPickupCompletionState assignWorkflowPickupCompletionState) {
                super(null);
                this.assignWorkflowType = assignWorkflowServiceWorkflowType;
                this.assignWorkflowAttribute = v1;
                this.isOverridden = bool;
                this.overriddenAttributes = v2;
                this.pickupCompletionState = assignWorkflowPickupCompletionState;
            }

            public static /* synthetic */ V1 copy$default(V1 v1, AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, AssignWorkflowServiceAssignWorkflowAttribute.V1 v2, Boolean bool, AssignWorkflowServiceOverriddenAttributes.V1 v3, AssignWorkflowPickupCompletionState assignWorkflowPickupCompletionState, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    assignWorkflowServiceWorkflowType = v1.assignWorkflowType;
                }
                if ((i2 & 2) != 0) {
                    v2 = v1.assignWorkflowAttribute;
                }
                if ((i2 & 4) != 0) {
                    bool = v1.isOverridden;
                }
                if ((i2 & 8) != 0) {
                    v3 = v1.overriddenAttributes;
                }
                if ((i2 & 16) != 0) {
                    assignWorkflowPickupCompletionState = v1.pickupCompletionState;
                }
                AssignWorkflowPickupCompletionState assignWorkflowPickupCompletionState2 = assignWorkflowPickupCompletionState;
                Boolean bool2 = bool;
                return v1.copy(assignWorkflowServiceWorkflowType, v2, bool2, v3, assignWorkflowPickupCompletionState2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AssignWorkflowServiceWorkflowType getAssignWorkflowType() {
                return this.assignWorkflowType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final AssignWorkflowServiceAssignWorkflowAttribute.V1 getAssignWorkflowAttribute() {
                return this.assignWorkflowAttribute;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Boolean getIsOverridden() {
                return this.isOverridden;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final AssignWorkflowServiceOverriddenAttributes.V1 getOverriddenAttributes() {
                return this.overriddenAttributes;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final AssignWorkflowPickupCompletionState getPickupCompletionState() {
                return this.pickupCompletionState;
            }

            public final V1 copy(AssignWorkflowServiceWorkflowType assignWorkflowType, AssignWorkflowServiceAssignWorkflowAttribute.V1 assignWorkflowAttribute, Boolean isOverridden, AssignWorkflowServiceOverriddenAttributes.V1 overriddenAttributes, AssignWorkflowPickupCompletionState pickupCompletionState) {
                return new V1(assignWorkflowType, assignWorkflowAttribute, isOverridden, overriddenAttributes, pickupCompletionState);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof V1)) {
                    return false;
                }
                V1 v1 = (V1) other;
                return this.assignWorkflowType == v1.assignWorkflowType && Intrinsics.areEqual(this.assignWorkflowAttribute, v1.assignWorkflowAttribute) && Intrinsics.areEqual(this.isOverridden, v1.isOverridden) && Intrinsics.areEqual(this.overriddenAttributes, v1.overriddenAttributes) && this.pickupCompletionState == v1.pickupCompletionState;
            }

            public final AssignWorkflowServiceAssignWorkflowAttribute.V1 getAssignWorkflowAttribute() {
                return this.assignWorkflowAttribute;
            }

            public final AssignWorkflowServiceWorkflowType getAssignWorkflowType() {
                return this.assignWorkflowType;
            }

            @Override // com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem
            public AssignWorkflowServiceWorkflowType getConfigAssignWorkflowType() {
                AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.assignWorkflowType;
                return assignWorkflowServiceWorkflowType == null ? AssignWorkflowServiceWorkflowType.MANUAL : assignWorkflowServiceWorkflowType;
            }

            public final AssignWorkflowServiceOverriddenAttributes.V1 getOverriddenAttributes() {
                return this.overriddenAttributes;
            }

            public final AssignWorkflowPickupCompletionState getPickupCompletionState() {
                return this.pickupCompletionState;
            }

            @Override // com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem
            public AssignWorkflowPickupCompletionState getPickupCompletionStatus() {
                AssignWorkflowPickupCompletionState assignWorkflowPickupCompletionState = this.pickupCompletionState;
                return assignWorkflowPickupCompletionState == null ? AssignWorkflowPickupCompletionState.INCOMPLETE : assignWorkflowPickupCompletionState;
            }

            @Override // com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem
            public Double getWaitTime() {
                AssignWorkflowServiceAssignWorkflowAttribute.V1 v1 = this.assignWorkflowAttribute;
                if (v1 != null) {
                    return v1.getWaitingTimeInSeconds();
                }
                return null;
            }

            public int hashCode() {
                AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.assignWorkflowType;
                int iHashCode = (assignWorkflowServiceWorkflowType == null ? 0 : assignWorkflowServiceWorkflowType.hashCode()) * 31;
                AssignWorkflowServiceAssignWorkflowAttribute.V1 v1 = this.assignWorkflowAttribute;
                int iHashCode2 = (iHashCode + (v1 == null ? 0 : v1.hashCode())) * 31;
                Boolean bool = this.isOverridden;
                int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
                AssignWorkflowServiceOverriddenAttributes.V1 v2 = this.overriddenAttributes;
                int iHashCode4 = (iHashCode3 + (v2 == null ? 0 : v2.hashCode())) * 31;
                AssignWorkflowPickupCompletionState assignWorkflowPickupCompletionState = this.pickupCompletionState;
                return iHashCode4 + (assignWorkflowPickupCompletionState != null ? assignWorkflowPickupCompletionState.hashCode() : 0);
            }

            public final Boolean isOverridden() {
                return this.isOverridden;
            }

            public final void setAssignWorkflowAttribute(AssignWorkflowServiceAssignWorkflowAttribute.V1 v1) {
                this.assignWorkflowAttribute = v1;
            }

            public final void setAssignWorkflowType(AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType) {
                this.assignWorkflowType = assignWorkflowServiceWorkflowType;
            }

            public final void setOverridden(Boolean bool) {
                this.isOverridden = bool;
            }

            public final void setOverriddenAttributes(AssignWorkflowServiceOverriddenAttributes.V1 v1) {
                this.overriddenAttributes = v1;
            }

            public final void setPickupCompletionState(AssignWorkflowPickupCompletionState assignWorkflowPickupCompletionState) {
                this.pickupCompletionState = assignWorkflowPickupCompletionState;
            }

            public String toString() {
                return "V1(assignWorkflowType=" + this.assignWorkflowType + ", assignWorkflowAttribute=" + this.assignWorkflowAttribute + ", isOverridden=" + this.isOverridden + ", overriddenAttributes=" + this.overriddenAttributes + ", pickupCompletionState=" + this.pickupCompletionState + CrashDetailKeys.CLOSED_PARENTHESIS;
            }
        }

        private AssignWorkflowServiceConfigItem() {
        }

        public /* synthetic */ AssignWorkflowServiceConfigItem(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract AssignWorkflowServiceWorkflowType getConfigAssignWorkflowType();

        public abstract AssignWorkflowPickupCompletionState getPickupCompletionStatus();

        public abstract Double getWaitTime();
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes;", "", "<init>", "()V", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class AssignWorkflowServiceOverriddenAttributes {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0007HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes$V1;", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceOverriddenAttributes;", "originalAssignWorkflowType", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "originalOverriddenAttribute", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "overriddenBy", "", "overriddenReason", "<init>", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;Ljava/lang/String;Ljava/lang/String;)V", "getOriginalAssignWorkflowType", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "setOriginalAssignWorkflowType", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;)V", "getOriginalOverriddenAttribute", "()Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;", "setOriginalOverriddenAttribute", "(Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceAssignWorkflowAttribute$V1;)V", "getOverriddenBy", "()Ljava/lang/String;", "setOverriddenBy", "(Ljava/lang/String;)V", "getOverriddenReason", "setOverriddenReason", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class V1 extends AssignWorkflowServiceOverriddenAttributes {
            public static final int $stable = 8;
            private AssignWorkflowServiceWorkflowType originalAssignWorkflowType;
            private AssignWorkflowServiceAssignWorkflowAttribute.V1 originalOverriddenAttribute;
            private String overriddenBy;
            private String overriddenReason;

            public V1(AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, AssignWorkflowServiceAssignWorkflowAttribute.V1 v1, String str, String str2) {
                super(null);
                this.originalAssignWorkflowType = assignWorkflowServiceWorkflowType;
                this.originalOverriddenAttribute = v1;
                this.overriddenBy = str;
                this.overriddenReason = str2;
            }

            public static /* synthetic */ V1 copy$default(V1 v1, AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType, AssignWorkflowServiceAssignWorkflowAttribute.V1 v2, String str, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    assignWorkflowServiceWorkflowType = v1.originalAssignWorkflowType;
                }
                if ((i2 & 2) != 0) {
                    v2 = v1.originalOverriddenAttribute;
                }
                if ((i2 & 4) != 0) {
                    str = v1.overriddenBy;
                }
                if ((i2 & 8) != 0) {
                    str2 = v1.overriddenReason;
                }
                return v1.copy(assignWorkflowServiceWorkflowType, v2, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AssignWorkflowServiceWorkflowType getOriginalAssignWorkflowType() {
                return this.originalAssignWorkflowType;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final AssignWorkflowServiceAssignWorkflowAttribute.V1 getOriginalOverriddenAttribute() {
                return this.originalOverriddenAttribute;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getOverriddenBy() {
                return this.overriddenBy;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getOverriddenReason() {
                return this.overriddenReason;
            }

            public final V1 copy(AssignWorkflowServiceWorkflowType originalAssignWorkflowType, AssignWorkflowServiceAssignWorkflowAttribute.V1 originalOverriddenAttribute, String overriddenBy, String overriddenReason) {
                return new V1(originalAssignWorkflowType, originalOverriddenAttribute, overriddenBy, overriddenReason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof V1)) {
                    return false;
                }
                V1 v1 = (V1) other;
                return this.originalAssignWorkflowType == v1.originalAssignWorkflowType && Intrinsics.areEqual(this.originalOverriddenAttribute, v1.originalOverriddenAttribute) && Intrinsics.areEqual(this.overriddenBy, v1.overriddenBy) && Intrinsics.areEqual(this.overriddenReason, v1.overriddenReason);
            }

            public final AssignWorkflowServiceWorkflowType getOriginalAssignWorkflowType() {
                return this.originalAssignWorkflowType;
            }

            public final AssignWorkflowServiceAssignWorkflowAttribute.V1 getOriginalOverriddenAttribute() {
                return this.originalOverriddenAttribute;
            }

            public final String getOverriddenBy() {
                return this.overriddenBy;
            }

            public final String getOverriddenReason() {
                return this.overriddenReason;
            }

            public int hashCode() {
                AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.originalAssignWorkflowType;
                int iHashCode = (assignWorkflowServiceWorkflowType == null ? 0 : assignWorkflowServiceWorkflowType.hashCode()) * 31;
                AssignWorkflowServiceAssignWorkflowAttribute.V1 v1 = this.originalOverriddenAttribute;
                int iHashCode2 = (iHashCode + (v1 == null ? 0 : v1.hashCode())) * 31;
                String str = this.overriddenBy;
                int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.overriddenReason;
                return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
            }

            public final void setOriginalAssignWorkflowType(AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType) {
                this.originalAssignWorkflowType = assignWorkflowServiceWorkflowType;
            }

            public final void setOriginalOverriddenAttribute(AssignWorkflowServiceAssignWorkflowAttribute.V1 v1) {
                this.originalOverriddenAttribute = v1;
            }

            public final void setOverriddenBy(String str) {
                this.overriddenBy = str;
            }

            public final void setOverriddenReason(String str) {
                this.overriddenReason = str;
            }

            public String toString() {
                AssignWorkflowServiceWorkflowType assignWorkflowServiceWorkflowType = this.originalAssignWorkflowType;
                AssignWorkflowServiceAssignWorkflowAttribute.V1 v1 = this.originalOverriddenAttribute;
                String str = this.overriddenBy;
                String str2 = this.overriddenReason;
                StringBuilder sb = new StringBuilder("V1(originalAssignWorkflowType=");
                sb.append(assignWorkflowServiceWorkflowType);
                sb.append(", originalOverriddenAttribute=");
                sb.append(v1);
                sb.append(", overriddenBy=");
                return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", overriddenReason=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        private AssignWorkflowServiceOverriddenAttributes() {
        }

        public /* synthetic */ AssignWorkflowServiceOverriddenAttributes(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceWorkflowType;", "", "stringValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStringValue", "()Ljava/lang/String;", "AUTO_ASSIGN", "UNIFIED_AUTO_ASSIGN", "PUBR", TakePhotoTaskHandlerContractKt.DEFAULT, "MANUAL", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum AssignWorkflowServiceWorkflowType {
        AUTO_ASSIGN("AUTO_ASSIGN"),
        UNIFIED_AUTO_ASSIGN("UNIFIED_AUTO_ASSIGN"),
        PUBR("PUBR"),
        DEFAULT(TakePhotoTaskHandlerContractKt.DEFAULT),
        MANUAL("MANUAL");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String stringValue;

        AssignWorkflowServiceWorkflowType(String str) {
            this.stringValue = str;
        }

        public static EnumEntries<AssignWorkflowServiceWorkflowType> getEntries() {
            return $ENTRIES;
        }

        public final String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowServiceAssignmentConfigurations.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0003H\u0016J\n\u0010\r\u001a\u00020\u0004H\u0096\u0080\u0004J\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R(\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$V1;", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations;", "reservationIdToAssignConfigItemMap", "", "", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem$V1;", "<init>", "(Ljava/util/Map;)V", "getReservationIdToAssignConfigItemMap", "()Ljava/util/Map;", "setReservationIdToAssignConfigItemMap", "getScheduleIdToAssignConfigItemMap", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "toString", "component1", "copy", "equals", "", "other", "", "hashCode", "", "Companion", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends AssignWorkflowServiceAssignmentConfigurations {
        public static final String TOPIC_NAME = "AssignWorkflow.AssignmentConfigurations.v1";
        private Map<String, AssignWorkflowServiceConfigItem.V1> reservationIdToAssignConfigItemMap;
        public static final int $stable = 8;

        public V1(Map<String, AssignWorkflowServiceConfigItem.V1> map) {
            super(null);
            this.reservationIdToAssignConfigItemMap = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ V1 copy$default(V1 v1, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = v1.reservationIdToAssignConfigItemMap;
            }
            return v1.copy(map);
        }

        public final Map<String, AssignWorkflowServiceConfigItem.V1> component1() {
            return this.reservationIdToAssignConfigItemMap;
        }

        public final V1 copy(Map<String, AssignWorkflowServiceConfigItem.V1> reservationIdToAssignConfigItemMap) {
            return new V1(reservationIdToAssignConfigItemMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof V1) && Intrinsics.areEqual(this.reservationIdToAssignConfigItemMap, ((V1) other).reservationIdToAssignConfigItemMap);
        }

        public final Map<String, AssignWorkflowServiceConfigItem.V1> getReservationIdToAssignConfigItemMap() {
            return this.reservationIdToAssignConfigItemMap;
        }

        @Override // com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations
        public Map<String, AssignWorkflowServiceConfigItem> getScheduleIdToAssignConfigItemMap() {
            Map<String, AssignWorkflowServiceConfigItem.V1> map = this.reservationIdToAssignConfigItemMap;
            return map == null ? MapsKt__MapsKt.emptyMap() : map;
        }

        public int hashCode() {
            Map<String, AssignWorkflowServiceConfigItem.V1> map = this.reservationIdToAssignConfigItemMap;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        public final void setReservationIdToAssignConfigItemMap(Map<String, AssignWorkflowServiceConfigItem.V1> map) {
            this.reservationIdToAssignConfigItemMap = map;
        }

        public String toString() {
            String json = new Gson().toJson(getScheduleIdToAssignConfigItemMap());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
    }

    private AssignWorkflowServiceAssignmentConfigurations() {
    }

    public /* synthetic */ AssignWorkflowServiceAssignmentConfigurations(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Map<String, AssignWorkflowServiceConfigItem> getScheduleIdToAssignConfigItemMap();

    public final void logAssignWorkflowItems() {
        if (payloadIsEmpty()) {
            RLog.e("AssignWorkflowServiceAssignmentConfigurations", "[AA] Received an empty response in payload.reservationIdToAssignConfigItemMap", (Throwable) null);
        }
        Map<String, AssignWorkflowServiceConfigItem> scheduleIdToAssignConfigItemMap = getScheduleIdToAssignConfigItemMap();
        for (String str : scheduleIdToAssignConfigItemMap.keySet()) {
            RLog.i("AssignWorkflowServiceAssignmentConfigurations", "[AA] Assign Workflow Item Received: " + str + ": " + scheduleIdToAssignConfigItemMap.get(str), (Throwable) null);
        }
    }

    public final boolean payloadIsEmpty() {
        Map<String, AssignWorkflowServiceConfigItem> scheduleIdToAssignConfigItemMap = getScheduleIdToAssignConfigItemMap();
        return CollectionUtils.isNullOrEmpty(scheduleIdToAssignConfigItemMap != null ? scheduleIdToAssignConfigItemMap.values() : null);
    }
}
