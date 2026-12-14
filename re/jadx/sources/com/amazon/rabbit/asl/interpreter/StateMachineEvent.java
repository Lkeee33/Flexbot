package com.amazon.rabbit.asl.interpreter;

import a.c$$ExternalSyntheticOutline0;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Interpreter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent;", "", "<init>", "()V", "StepStart", "StepFinish", "StateMachineStart", "StateMachineFinish", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StateMachineFinish;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StateMachineStart;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StepFinish;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StepStart;", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StateMachineEvent {

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\f\u001a\u00020\rH\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StateMachineFinish;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent;", "stateVariable", "Lcom/google/gson/JsonElement;", "error", "", "<init>", "(Lcom/google/gson/JsonElement;Ljava/lang/Throwable;)V", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getError", "()Ljava/lang/Throwable;", "toString", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineFinish extends StateMachineEvent {
        private final Throwable error;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateMachineFinish(JsonElement stateVariable, Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateVariable = stateVariable;
            this.error = th;
        }

        public /* synthetic */ StateMachineFinish(JsonElement jsonElement, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(jsonElement, (i2 & 2) != 0 ? null : th);
        }

        public static /* synthetic */ StateMachineFinish copy$default(StateMachineFinish stateMachineFinish, JsonElement jsonElement, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jsonElement = stateMachineFinish.stateVariable;
            }
            if ((i2 & 2) != 0) {
                th = stateMachineFinish.error;
            }
            return stateMachineFinish.copy(jsonElement, th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final StateMachineFinish copy(JsonElement stateVariable, Throwable error) {
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StateMachineFinish(stateVariable, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateMachineFinish)) {
                return false;
            }
            StateMachineFinish stateMachineFinish = (StateMachineFinish) other;
            return Intrinsics.areEqual(this.stateVariable, stateMachineFinish.stateVariable) && Intrinsics.areEqual(this.error, stateMachineFinish.error);
        }

        public final Throwable getError() {
            return this.error;
        }

        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public int hashCode() {
            int iHashCode = this.stateVariable.hashCode() * 31;
            Throwable th = this.error;
            return iHashCode + (th == null ? 0 : th.hashCode());
        }

        public String toString() {
            Throwable th = this.error;
            return th != null ? ReactInstance$$ExternalSyntheticLambda1.m("State Machine Did Finish with Error: ", th) : "State Machine Did Finish";
        }
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\f\u001a\u00020\u0005H\u0096\u0080\u0004J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StateMachineStart;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent;", "stateVariable", "Lcom/google/gson/JsonElement;", "startAtStateName", "", "<init>", "(Lcom/google/gson/JsonElement;Ljava/lang/String;)V", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getStartAtStateName", "()Ljava/lang/String;", "toString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StateMachineStart extends StateMachineEvent {
        private final String startAtStateName;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateMachineStart(JsonElement stateVariable, String startAtStateName) {
            super(null);
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            Intrinsics.checkNotNullParameter(startAtStateName, "startAtStateName");
            this.stateVariable = stateVariable;
            this.startAtStateName = startAtStateName;
        }

        public static /* synthetic */ StateMachineStart copy$default(StateMachineStart stateMachineStart, JsonElement jsonElement, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                jsonElement = stateMachineStart.stateVariable;
            }
            if ((i2 & 2) != 0) {
                str = stateMachineStart.startAtStateName;
            }
            return stateMachineStart.copy(jsonElement, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStartAtStateName() {
            return this.startAtStateName;
        }

        public final StateMachineStart copy(JsonElement stateVariable, String startAtStateName) {
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            Intrinsics.checkNotNullParameter(startAtStateName, "startAtStateName");
            return new StateMachineStart(stateVariable, startAtStateName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StateMachineStart)) {
                return false;
            }
            StateMachineStart stateMachineStart = (StateMachineStart) other;
            return Intrinsics.areEqual(this.stateVariable, stateMachineStart.stateVariable) && Intrinsics.areEqual(this.startAtStateName, stateMachineStart.startAtStateName);
        }

        public final String getStartAtStateName() {
            return this.startAtStateName;
        }

        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        public int hashCode() {
            return this.startAtStateName.hashCode() + (this.stateVariable.hashCode() * 31);
        }

        public String toString() {
            return "State Machine Did Start";
        }
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u0014\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StepFinish;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent;", "stateName", "", "stateType", "stateVariable", "Lcom/google/gson/JsonElement;", "error", "", "resource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Throwable;Ljava/lang/String;)V", "getStateName", "()Ljava/lang/String;", "getStateType", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getError", "()Ljava/lang/Throwable;", "getResource", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StepFinish extends StateMachineEvent {
        private final Throwable error;
        private final String resource;
        private final String stateName;
        private final String stateType;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StepFinish(String stateName, String stateType, JsonElement stateVariable, Throwable th, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateType, "stateType");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateName = stateName;
            this.stateType = stateType;
            this.stateVariable = stateVariable;
            this.error = th;
            this.resource = str;
        }

        public /* synthetic */ StepFinish(String str, String str2, JsonElement jsonElement, Throwable th, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, jsonElement, (i2 & 8) != 0 ? null : th, (i2 & 16) != 0 ? null : str3);
        }

        public static /* synthetic */ StepFinish copy$default(StepFinish stepFinish, String str, String str2, JsonElement jsonElement, Throwable th, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stepFinish.stateName;
            }
            if ((i2 & 2) != 0) {
                str2 = stepFinish.stateType;
            }
            if ((i2 & 4) != 0) {
                jsonElement = stepFinish.stateVariable;
            }
            if ((i2 & 8) != 0) {
                th = stepFinish.error;
            }
            if ((i2 & 16) != 0) {
                str3 = stepFinish.resource;
            }
            String str4 = str3;
            JsonElement jsonElement2 = jsonElement;
            return stepFinish.copy(str, str2, jsonElement2, th, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateType() {
            return this.stateType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        public final StepFinish copy(String stateName, String stateType, JsonElement stateVariable, Throwable error, String resource) {
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateType, "stateType");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StepFinish(stateName, stateType, stateVariable, error, resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepFinish)) {
                return false;
            }
            StepFinish stepFinish = (StepFinish) other;
            return Intrinsics.areEqual(this.stateName, stepFinish.stateName) && Intrinsics.areEqual(this.stateType, stepFinish.stateType) && Intrinsics.areEqual(this.stateVariable, stepFinish.stateVariable) && Intrinsics.areEqual(this.error, stepFinish.error) && Intrinsics.areEqual(this.resource, stepFinish.resource);
        }

        public final Throwable getError() {
            return this.error;
        }

        public final String getResource() {
            return this.resource;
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
            int iHashCode = (this.stateVariable.hashCode() + c$$ExternalSyntheticOutline0.m(this.stateName.hashCode() * 31, 31, this.stateType)) * 31;
            Throwable th = this.error;
            int iHashCode2 = (iHashCode + (th == null ? 0 : th.hashCode())) * 31;
            String str = this.resource;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            Throwable th = this.error;
            return th != null ? ReactInstance$$ExternalSyntheticLambda1.m("State Machine State Did Finish with Error: ", th) : "State Machine State Did Finish";
        }
    }

    /* JADX INFO: compiled from: Interpreter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent$StepStart;", "Lcom/amazon/rabbit/asl/interpreter/StateMachineEvent;", "stateName", "", "stateType", "stateVariable", "Lcom/google/gson/JsonElement;", "resource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;)V", "getStateName", "()Ljava/lang/String;", "getStateType", "getStateVariable", "()Lcom/google/gson/JsonElement;", "getResource", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StepStart extends StateMachineEvent {
        private final String resource;
        private final String stateName;
        private final String stateType;
        private final JsonElement stateVariable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StepStart(String stateName, String stateType, JsonElement stateVariable, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateType, "stateType");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            this.stateName = stateName;
            this.stateType = stateType;
            this.stateVariable = stateVariable;
            this.resource = str;
        }

        public /* synthetic */ StepStart(String str, String str2, JsonElement jsonElement, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, jsonElement, (i2 & 8) != 0 ? null : str3);
        }

        public static /* synthetic */ StepStart copy$default(StepStart stepStart, String str, String str2, JsonElement jsonElement, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = stepStart.stateName;
            }
            if ((i2 & 2) != 0) {
                str2 = stepStart.stateType;
            }
            if ((i2 & 4) != 0) {
                jsonElement = stepStart.stateVariable;
            }
            if ((i2 & 8) != 0) {
                str3 = stepStart.resource;
            }
            return stepStart.copy(str, str2, jsonElement, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateType() {
            return this.stateType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonElement getStateVariable() {
            return this.stateVariable;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getResource() {
            return this.resource;
        }

        public final StepStart copy(String stateName, String stateType, JsonElement stateVariable, String resource) {
            Intrinsics.checkNotNullParameter(stateName, "stateName");
            Intrinsics.checkNotNullParameter(stateType, "stateType");
            Intrinsics.checkNotNullParameter(stateVariable, "stateVariable");
            return new StepStart(stateName, stateType, stateVariable, resource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepStart)) {
                return false;
            }
            StepStart stepStart = (StepStart) other;
            return Intrinsics.areEqual(this.stateName, stepStart.stateName) && Intrinsics.areEqual(this.stateType, stepStart.stateType) && Intrinsics.areEqual(this.stateVariable, stepStart.stateVariable) && Intrinsics.areEqual(this.resource, stepStart.resource);
        }

        public final String getResource() {
            return this.resource;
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
            int iHashCode = (this.stateVariable.hashCode() + c$$ExternalSyntheticOutline0.m(this.stateName.hashCode() * 31, 31, this.stateType)) * 31;
            String str = this.resource;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "State Machine State Did Start";
        }
    }

    private StateMachineEvent() {
    }

    public /* synthetic */ StateMachineEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
