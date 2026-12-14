package com.amazon.rabbit.platform.tasks;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.asl.interpreter.StateMachineEvent;
import com.amazon.rabbit.platform.metrics.PlatformEvent;
import com.google.gson.JsonElement;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \f2\u00020\u0001:\u0006\f\r\u000e\u000f\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "Lcom/amazon/rabbit/platform/metrics/PlatformEvent;", "<init>", "()V", "stateMachineId", "", "getStateMachineId", "()Ljava/lang/String;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "getStateMachineName", "stateMachineVersion", "getStateMachineVersion", "Companion", "StateStart", "StateFinish", "StateMachineStart", "StateMachineFinish", "StateMachineLaunchError", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateFinish;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateMachineFinish;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateMachineLaunchError;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateMachineStart;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateStart;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StateMachineLifecycleEvent implements PlatformEvent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "event", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent;", "stateMachineId", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineVersion", "from$RabbitPlatformInternal_Android_release", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StateMachineLifecycleEvent from$RabbitPlatformInternal_Android_release(StateMachineEvent event, String stateMachineId, String stateMachineName, String stateMachineVersion) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            if (event instanceof StateMachineEvent.StepStart) {
                StateMachineEvent.StepStart stepStart = (StateMachineEvent.StepStart) event;
                return new StateStart(stateMachineId, stateMachineName, stateMachineVersion, stepStart.getStateName(), stepStart.getStateVariable(), stepStart.getStateType(), stepStart.getResource());
            }
            if (event instanceof StateMachineEvent.StepFinish) {
                StateMachineEvent.StepFinish stepFinish = (StateMachineEvent.StepFinish) event;
                return new StateFinish(stateMachineId, stateMachineName, stateMachineVersion, stepFinish.getStateName(), stepFinish.getStateVariable(), stepFinish.getError(), stepFinish.getStateType(), stepFinish.getResource());
            }
            if (event instanceof StateMachineEvent.StateMachineStart) {
                StateMachineEvent.StateMachineStart stateMachineStart = (StateMachineEvent.StateMachineStart) event;
                return new StateMachineStart(stateMachineId, stateMachineName, stateMachineVersion, stateMachineStart.getStartAtStateName(), stateMachineStart.getStateVariable());
            }
            if (!(event instanceof StateMachineEvent.StateMachineFinish)) {
                return null;
            }
            StateMachineEvent.StateMachineFinish stateMachineFinish = (StateMachineEvent.StateMachineFinish) event;
            return new StateMachineFinish(stateMachineId, stateMachineName, stateMachineVersion, stateMachineFinish.getStateVariable(), stateMachineFinish.getError());
        }
    }

    /* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\n\u0010\u001a\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J_\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateFinish;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "stateMachineId", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineVersion", "stateName", "stateVariable", "Lcom/google/gson/JsonElement;", "error", "", "stateType", "resource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "getStateMachineId", "()Ljava/lang/String;", "getStateMachineName", "getStateMachineVersion", "getStateName", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getError", "()Ljava/lang/Throwable;", "getStateType", "getResource", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateFinish extends StateMachineLifecycleEvent {
        public static final int $stable = 8;
        private final Throwable error;
        private final String resource;
        private final String stateMachineId;
        private final String stateMachineName;
        private final String stateMachineVersion;
        private final String stateName;
        private final String stateType;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateFinish(String stateMachineId, String stateMachineName, String stateMachineVersion, String stateName, JsonElement stateVariable, Throwable th, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateMachineId = stateMachineId;
            this.stateMachineName = stateMachineName;
            this.stateMachineVersion = stateMachineVersion;
            this.stateName = stateName;
            this.stateVariable = stateVariable;
            this.error = th;
            this.stateType = str;
            this.resource = str2;
        }

        public /* synthetic */ StateFinish(String str, String str2, String str3, String str4, JsonElement jsonElement, Throwable th, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, jsonElement, (i2 & 32) != 0 ? null : th, (i2 & 64) != 0 ? null : str5, (i2 & 128) != 0 ? null : str6);
        }

        public static /* synthetic */ StateFinish copy$default(StateFinish stateFinish, String str, String str2, String str3, String str4, JsonElement jsonElement, Throwable th, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateFinish.stateMachineId;
            }
            if ((i2 & 2) != 0) {
                str2 = stateFinish.stateMachineName;
            }
            if ((i2 & 4) != 0) {
                str3 = stateFinish.stateMachineVersion;
            }
            if ((i2 & 8) != 0) {
                str4 = stateFinish.stateName;
            }
            if ((i2 & 16) != 0) {
                jsonElement = stateFinish.stateVariable;
            }
            if ((i2 & 32) != 0) {
                th = stateFinish.error;
            }
            if ((i2 & 64) != 0) {
                str5 = stateFinish.stateType;
            }
            if ((i2 & 128) != 0) {
                str6 = stateFinish.resource;
            }
            String str7 = str5;
            String str8 = str6;
            JsonElement jsonElement2 = jsonElement;
            Throwable th2 = th;
            return stateFinish.copy(str, str2, str3, str4, jsonElement2, th2, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getStateType() {
            return this.stateType;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        public final StateFinish copy(String stateMachineId, String stateMachineName, String stateMachineVersion, String stateName, JsonElement stateVariable, Throwable error, String stateType, String resource) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StateFinish(stateMachineId, stateMachineName, stateMachineVersion, stateName, stateVariable, error, stateType, resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateFinish)) {
                return false;
            }
            StateFinish stateFinish = (StateFinish) other;
            return Intrinsics.areEqual(this.stateMachineId, stateFinish.stateMachineId) && Intrinsics.areEqual(this.stateMachineName, stateFinish.stateMachineName) && Intrinsics.areEqual(this.stateMachineVersion, stateFinish.stateMachineVersion) && Intrinsics.areEqual(this.stateName, stateFinish.stateName) && Intrinsics.areEqual(this.stateVariable, stateFinish.stateVariable) && Intrinsics.areEqual(this.error, stateFinish.error) && Intrinsics.areEqual(this.stateType, stateFinish.stateType) && Intrinsics.areEqual(this.resource, stateFinish.resource);
        }

        public final Throwable getError() {
            return this.error;
        }

        public final String getResource() {
            return this.resource;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineId() {
            return this.stateMachineId;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        public final String getStateName() {
            return this.stateName;
        }

        public final String getStateType() {
            return this.stateType;
        }

        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public int hashCode() {
            int iHashCode = (this.stateVariable.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stateMachineId.hashCode() * 31, 31, this.stateMachineName), 31, this.stateMachineVersion), 31, this.stateName)) * 31;
            Throwable th = this.error;
            int iHashCode2 = (iHashCode + (th == null ? 0 : th.hashCode())) * 31;
            String str = this.stateType;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.resource;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String stateMachineId = getStateMachineId();
            String stateMachineName = getStateMachineName();
            return MetricSchema$$ExternalSyntheticOutline1.m(MetricSchema$$ExternalSyntheticOutline2.m("StateFinish: ", stateMachineId, ", ", stateMachineName, ", "), getStateMachineVersion(), ", ", this.stateName);
        }
    }

    /* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0014\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateMachineFinish;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "stateMachineId", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineVersion", "stateVariable", "Lcom/google/gson/JsonElement;", "error", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Throwable;)V", "getStateMachineId", "()Ljava/lang/String;", "getStateMachineName", "getStateMachineVersion", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getError", "()Ljava/lang/Throwable;", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineFinish extends StateMachineLifecycleEvent {
        public static final int $stable = 8;
        private final Throwable error;
        private final String stateMachineId;
        private final String stateMachineName;
        private final String stateMachineVersion;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateMachineFinish(String stateMachineId, String stateMachineName, String stateMachineVersion, JsonElement stateVariable, Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateMachineId = stateMachineId;
            this.stateMachineName = stateMachineName;
            this.stateMachineVersion = stateMachineVersion;
            this.stateVariable = stateVariable;
            this.error = th;
        }

        public /* synthetic */ StateMachineFinish(String str, String str2, String str3, JsonElement jsonElement, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, jsonElement, (i2 & 16) != 0 ? null : th);
        }

        public static /* synthetic */ StateMachineFinish copy$default(StateMachineFinish stateMachineFinish, String str, String str2, String str3, JsonElement jsonElement, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateMachineFinish.stateMachineId;
            }
            if ((i2 & 2) != 0) {
                str2 = stateMachineFinish.stateMachineName;
            }
            if ((i2 & 4) != 0) {
                str3 = stateMachineFinish.stateMachineVersion;
            }
            if ((i2 & 8) != 0) {
                jsonElement = stateMachineFinish.stateVariable;
            }
            if ((i2 & 16) != 0) {
                th = stateMachineFinish.error;
            }
            Throwable th2 = th;
            String str4 = str3;
            return stateMachineFinish.copy(str, str2, str4, jsonElement, th2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final StateMachineFinish copy(String stateMachineId, String stateMachineName, String stateMachineVersion, JsonElement stateVariable, Throwable error) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StateMachineFinish(stateMachineId, stateMachineName, stateMachineVersion, stateVariable, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateMachineFinish)) {
                return false;
            }
            StateMachineFinish stateMachineFinish = (StateMachineFinish) other;
            return Intrinsics.areEqual(this.stateMachineId, stateMachineFinish.stateMachineId) && Intrinsics.areEqual(this.stateMachineName, stateMachineFinish.stateMachineName) && Intrinsics.areEqual(this.stateMachineVersion, stateMachineFinish.stateMachineVersion) && Intrinsics.areEqual(this.stateVariable, stateMachineFinish.stateVariable) && Intrinsics.areEqual(this.error, stateMachineFinish.error);
        }

        public final Throwable getError() {
            return this.error;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineId() {
            return this.stateMachineId;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public int hashCode() {
            int iHashCode = (this.stateVariable.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stateMachineId.hashCode() * 31, 31, this.stateMachineName), 31, this.stateMachineVersion)) * 31;
            Throwable th = this.error;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            String stateMachineId = getStateMachineId();
            String stateMachineName = getStateMachineName();
            String stateMachineVersion = getStateMachineVersion();
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StateMachineFinish: ", stateMachineId, ", ", stateMachineName, ", ");
            sbM.append(stateMachineVersion);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0012\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateMachineLaunchError;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "stateMachineId", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineVersion", "error", "", "launchId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V", "getStateMachineId", "()Ljava/lang/String;", "getStateMachineName", "getStateMachineVersion", "getError", "()Ljava/lang/Throwable;", "getLaunchId", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineLaunchError extends StateMachineLifecycleEvent {
        public static final int $stable = 8;
        private final Throwable error;
        private final String launchId;
        private final String stateMachineId;
        private final String stateMachineName;
        private final String stateMachineVersion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateMachineLaunchError(String stateMachineId, String stateMachineName, String stateMachineVersion, Throwable error, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(error, "error");
            this.stateMachineId = stateMachineId;
            this.stateMachineName = stateMachineName;
            this.stateMachineVersion = stateMachineVersion;
            this.error = error;
            this.launchId = str;
        }

        public /* synthetic */ StateMachineLaunchError(String str, String str2, String str3, Throwable th, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, th, (i2 & 16) != 0 ? UUID.randomUUID().toString() : str4);
        }

        public static /* synthetic */ StateMachineLaunchError copy$default(StateMachineLaunchError stateMachineLaunchError, String str, String str2, String str3, Throwable th, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateMachineLaunchError.stateMachineId;
            }
            if ((i2 & 2) != 0) {
                str2 = stateMachineLaunchError.stateMachineName;
            }
            if ((i2 & 4) != 0) {
                str3 = stateMachineLaunchError.stateMachineVersion;
            }
            if ((i2 & 8) != 0) {
                th = stateMachineLaunchError.error;
            }
            if ((i2 & 16) != 0) {
                str4 = stateMachineLaunchError.launchId;
            }
            String str5 = str4;
            String str6 = str3;
            return stateMachineLaunchError.copy(str, str2, str6, th, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLaunchId() {
            return this.launchId;
        }

        public final StateMachineLaunchError copy(String stateMachineId, String stateMachineName, String stateMachineVersion, Throwable error, String launchId) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(error, "error");
            return new StateMachineLaunchError(stateMachineId, stateMachineName, stateMachineVersion, error, launchId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateMachineLaunchError)) {
                return false;
            }
            StateMachineLaunchError stateMachineLaunchError = (StateMachineLaunchError) other;
            return Intrinsics.areEqual(this.stateMachineId, stateMachineLaunchError.stateMachineId) && Intrinsics.areEqual(this.stateMachineName, stateMachineLaunchError.stateMachineName) && Intrinsics.areEqual(this.stateMachineVersion, stateMachineLaunchError.stateMachineVersion) && Intrinsics.areEqual(this.error, stateMachineLaunchError.error) && Intrinsics.areEqual(this.launchId, stateMachineLaunchError.launchId);
        }

        public final Throwable getError() {
            return this.error;
        }

        public final String getLaunchId() {
            return this.launchId;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineId() {
            return this.stateMachineId;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        public int hashCode() {
            int iHashCode = (this.error.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stateMachineId.hashCode() * 31, 31, this.stateMachineName), 31, this.stateMachineVersion)) * 31;
            String str = this.launchId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            String stateMachineId = getStateMachineId();
            String stateMachineName = getStateMachineName();
            String stateMachineVersion = getStateMachineVersion();
            Throwable th = this.error;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StateMachineLaunchError: ", stateMachineId, ", ", stateMachineName, ", ");
            sbM.append(stateMachineVersion);
            sbM.append(", ");
            sbM.append(th);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0012\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateMachineStart;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "stateMachineId", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineVersion", "startAtStateName", "stateVariable", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getStateMachineId", "()Ljava/lang/String;", "getStateMachineName", "getStateMachineVersion", "getStartAtStateName", "getStateVariable", "()Lcom/google/gson/JsonElement;", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineStart extends StateMachineLifecycleEvent {
        public static final int $stable = 8;
        private final String startAtStateName;
        private final String stateMachineId;
        private final String stateMachineName;
        private final String stateMachineVersion;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateMachineStart(String stateMachineId, String stateMachineName, String stateMachineVersion, String startAtStateName, JsonElement stateVariable) {
            super(null);
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(startAtStateName, "startAtStateName");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateMachineId = stateMachineId;
            this.stateMachineName = stateMachineName;
            this.stateMachineVersion = stateMachineVersion;
            this.startAtStateName = startAtStateName;
            this.stateVariable = stateVariable;
        }

        public static /* synthetic */ StateMachineStart copy$default(StateMachineStart stateMachineStart, String str, String str2, String str3, String str4, JsonElement jsonElement, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateMachineStart.stateMachineId;
            }
            if ((i2 & 2) != 0) {
                str2 = stateMachineStart.stateMachineName;
            }
            if ((i2 & 4) != 0) {
                str3 = stateMachineStart.stateMachineVersion;
            }
            if ((i2 & 8) != 0) {
                str4 = stateMachineStart.startAtStateName;
            }
            if ((i2 & 16) != 0) {
                jsonElement = stateMachineStart.stateVariable;
            }
            JsonElement jsonElement2 = jsonElement;
            String str5 = str3;
            return stateMachineStart.copy(str, str2, str5, str4, jsonElement2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStartAtStateName() {
            return this.startAtStateName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public final StateMachineStart copy(String stateMachineId, String stateMachineName, String stateMachineVersion, String startAtStateName, JsonElement stateVariable) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(startAtStateName, "startAtStateName");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StateMachineStart(stateMachineId, stateMachineName, stateMachineVersion, startAtStateName, stateVariable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateMachineStart)) {
                return false;
            }
            StateMachineStart stateMachineStart = (StateMachineStart) other;
            return Intrinsics.areEqual(this.stateMachineId, stateMachineStart.stateMachineId) && Intrinsics.areEqual(this.stateMachineName, stateMachineStart.stateMachineName) && Intrinsics.areEqual(this.stateMachineVersion, stateMachineStart.stateMachineVersion) && Intrinsics.areEqual(this.startAtStateName, stateMachineStart.startAtStateName) && Intrinsics.areEqual(this.stateVariable, stateMachineStart.stateVariable);
        }

        public final String getStartAtStateName() {
            return this.startAtStateName;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineId() {
            return this.stateMachineId;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public int hashCode() {
            return this.stateVariable.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stateMachineId.hashCode() * 31, 31, this.stateMachineName), 31, this.stateMachineVersion), 31, this.startAtStateName);
        }

        public String toString() {
            String stateMachineId = getStateMachineId();
            String stateMachineName = getStateMachineName();
            String stateMachineVersion = getStateMachineVersion();
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StateMachineStart: ", stateMachineId, ", ", stateMachineName, ", ");
            sbM.append(stateMachineVersion);
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: StateMachineLifecycleEvent.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\n\u0010\u0016\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent$StateStart;", "Lcom/amazon/rabbit/platform/tasks/StateMachineLifecycleEvent;", "stateMachineId", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "stateMachineVersion", "stateName", "stateVariable", "Lcom/google/gson/JsonElement;", "stateType", "resource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;)V", "getStateMachineId", "()Ljava/lang/String;", "getStateMachineName", "getStateMachineVersion", "getStateName", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getStateType", "getResource", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateStart extends StateMachineLifecycleEvent {
        public static final int $stable = 8;
        private final String resource;
        private final String stateMachineId;
        private final String stateMachineName;
        private final String stateMachineVersion;
        private final String stateName;
        private final String stateType;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateStart(String stateMachineId, String stateMachineName, String stateMachineVersion, String stateName, JsonElement stateVariable, String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateMachineId = stateMachineId;
            this.stateMachineName = stateMachineName;
            this.stateMachineVersion = stateMachineVersion;
            this.stateName = stateName;
            this.stateVariable = stateVariable;
            this.stateType = str;
            this.resource = str2;
        }

        public /* synthetic */ StateStart(String str, String str2, String str3, String str4, JsonElement jsonElement, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, jsonElement, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6);
        }

        public static /* synthetic */ StateStart copy$default(StateStart stateStart, String str, String str2, String str3, String str4, JsonElement jsonElement, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stateStart.stateMachineId;
            }
            if ((i2 & 2) != 0) {
                str2 = stateStart.stateMachineName;
            }
            if ((i2 & 4) != 0) {
                str3 = stateStart.stateMachineVersion;
            }
            if ((i2 & 8) != 0) {
                str4 = stateStart.stateName;
            }
            if ((i2 & 16) != 0) {
                jsonElement = stateStart.stateVariable;
            }
            if ((i2 & 32) != 0) {
                str5 = stateStart.stateType;
            }
            if ((i2 & 64) != 0) {
                str6 = stateStart.resource;
            }
            String str7 = str5;
            String str8 = str6;
            JsonElement jsonElement2 = jsonElement;
            String str9 = str3;
            return stateStart.copy(str, str2, str9, str4, jsonElement2, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateMachineId() {
            return this.stateMachineId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateMachineName() {
            return this.stateMachineName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getStateType() {
            return this.stateType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        public final StateStart copy(String stateMachineId, String stateMachineName, String stateMachineVersion, String stateName, JsonElement stateVariable, String stateType, String resource) {
            Intrinsics.checkNotNullParameter(stateMachineId, "stateMachineId");
            Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
            Intrinsics.checkNotNullParameter(stateMachineVersion, "stateMachineVersion");
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StateStart(stateMachineId, stateMachineName, stateMachineVersion, stateName, stateVariable, stateType, resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateStart)) {
                return false;
            }
            StateStart stateStart = (StateStart) other;
            return Intrinsics.areEqual(this.stateMachineId, stateStart.stateMachineId) && Intrinsics.areEqual(this.stateMachineName, stateStart.stateMachineName) && Intrinsics.areEqual(this.stateMachineVersion, stateStart.stateMachineVersion) && Intrinsics.areEqual(this.stateName, stateStart.stateName) && Intrinsics.areEqual(this.stateVariable, stateStart.stateVariable) && Intrinsics.areEqual(this.stateType, stateStart.stateType) && Intrinsics.areEqual(this.resource, stateStart.resource);
        }

        public final String getResource() {
            return this.resource;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineId() {
            return this.stateMachineId;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineName() {
            return this.stateMachineName;
        }

        @Override // com.amazon.rabbit.platform.tasks.StateMachineLifecycleEvent
        public String getStateMachineVersion() {
            return this.stateMachineVersion;
        }

        public final String getStateName() {
            return this.stateName;
        }

        public final String getStateType() {
            return this.stateType;
        }

        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public int hashCode() {
            int iHashCode = (this.stateVariable.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stateMachineId.hashCode() * 31, 31, this.stateMachineName), 31, this.stateMachineVersion), 31, this.stateName)) * 31;
            String str = this.stateType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.resource;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String stateMachineId = getStateMachineId();
            String stateMachineName = getStateMachineName();
            return MetricSchema$$ExternalSyntheticOutline1.m(MetricSchema$$ExternalSyntheticOutline2.m("StateStart: ", stateMachineId, ", ", stateMachineName, ", "), getStateMachineVersion(), ", ", this.stateName);
        }
    }

    private StateMachineLifecycleEvent() {
    }

    public /* synthetic */ StateMachineLifecycleEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getStateMachineId();

    public abstract String getStateMachineName();

    public abstract String getStateMachineVersion();
}
