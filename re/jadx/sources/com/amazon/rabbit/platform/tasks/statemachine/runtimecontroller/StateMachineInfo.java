package com.amazon.rabbit.platform.tasks.statemachine.runtimecontroller;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.model.StateMachine;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.platform.tasks.statemachine.CompoundStateMachineListener;
import com.google.gson.JsonObject;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineRuntimeControllerImpl.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003JU\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/runtimecontroller/StateMachineInfo;", "", "name", "", "id", "stateMachine", "Lcom/amazon/rabbit/asl/model/StateMachine;", HistoryManagerImpl.INPUT_KEY, "Lcom/google/gson/JsonObject;", "listener", "Lcom/amazon/rabbit/platform/tasks/statemachine/CompoundStateMachineListener;", "intrinsicId", "launchId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/asl/model/StateMachine;Lcom/google/gson/JsonObject;Lcom/amazon/rabbit/platform/tasks/statemachine/CompoundStateMachineListener;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getId", "getStateMachine", "()Lcom/amazon/rabbit/asl/model/StateMachine;", "getInput", "()Lcom/google/gson/JsonObject;", "getListener", "()Lcom/amazon/rabbit/platform/tasks/statemachine/CompoundStateMachineListener;", "getIntrinsicId", "getLaunchId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineInfo {
    public static final int $stable = 8;
    private final String id;
    private final JsonObject input;
    private final String intrinsicId;
    private final String launchId;
    private final CompoundStateMachineListener listener;
    private final String name;
    private final StateMachine stateMachine;

    public StateMachineInfo(String name, String id, StateMachine stateMachine, JsonObject input, CompoundStateMachineListener compoundStateMachineListener, String str, String launchId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        this.name = name;
        this.id = id;
        this.stateMachine = stateMachine;
        this.input = input;
        this.listener = compoundStateMachineListener;
        this.intrinsicId = str;
        this.launchId = launchId;
    }

    public /* synthetic */ StateMachineInfo(String str, String str2, StateMachine stateMachine, JsonObject jsonObject, CompoundStateMachineListener compoundStateMachineListener, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, stateMachine, jsonObject, (i2 & 16) != 0 ? null : compoundStateMachineListener, (i2 & 32) != 0 ? null : str3, str4);
    }

    public static /* synthetic */ StateMachineInfo copy$default(StateMachineInfo stateMachineInfo, String str, String str2, StateMachine stateMachine, JsonObject jsonObject, CompoundStateMachineListener compoundStateMachineListener, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stateMachineInfo.name;
        }
        if ((i2 & 2) != 0) {
            str2 = stateMachineInfo.id;
        }
        if ((i2 & 4) != 0) {
            stateMachine = stateMachineInfo.stateMachine;
        }
        if ((i2 & 8) != 0) {
            jsonObject = stateMachineInfo.input;
        }
        if ((i2 & 16) != 0) {
            compoundStateMachineListener = stateMachineInfo.listener;
        }
        if ((i2 & 32) != 0) {
            str3 = stateMachineInfo.intrinsicId;
        }
        if ((i2 & 64) != 0) {
            str4 = stateMachineInfo.launchId;
        }
        String str5 = str3;
        String str6 = str4;
        CompoundStateMachineListener compoundStateMachineListener2 = compoundStateMachineListener;
        StateMachine stateMachine2 = stateMachine;
        return stateMachineInfo.copy(str, str2, stateMachine2, jsonObject, compoundStateMachineListener2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StateMachine getStateMachine() {
        return this.stateMachine;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonObject getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CompoundStateMachineListener getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIntrinsicId() {
        return this.intrinsicId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLaunchId() {
        return this.launchId;
    }

    public final StateMachineInfo copy(String name, String id, StateMachine stateMachine, JsonObject input, CompoundStateMachineListener listener, String intrinsicId, String launchId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        return new StateMachineInfo(name, id, stateMachine, input, listener, intrinsicId, launchId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateMachineInfo)) {
            return false;
        }
        StateMachineInfo stateMachineInfo = (StateMachineInfo) other;
        return Intrinsics.areEqual(this.name, stateMachineInfo.name) && Intrinsics.areEqual(this.id, stateMachineInfo.id) && Intrinsics.areEqual(this.stateMachine, stateMachineInfo.stateMachine) && Intrinsics.areEqual(this.input, stateMachineInfo.input) && Intrinsics.areEqual(this.listener, stateMachineInfo.listener) && Intrinsics.areEqual(this.intrinsicId, stateMachineInfo.intrinsicId) && Intrinsics.areEqual(this.launchId, stateMachineInfo.launchId);
    }

    public final String getId() {
        return this.id;
    }

    public final JsonObject getInput() {
        return this.input;
    }

    public final String getIntrinsicId() {
        return this.intrinsicId;
    }

    public final String getLaunchId() {
        return this.launchId;
    }

    public final CompoundStateMachineListener getListener() {
        return this.listener;
    }

    public final String getName() {
        return this.name;
    }

    public final StateMachine getStateMachine() {
        return this.stateMachine;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.id);
        StateMachine stateMachine = this.stateMachine;
        int iHashCode = (this.input.hashCode() + ((iM + (stateMachine == null ? 0 : stateMachine.hashCode())) * 31)) * 31;
        CompoundStateMachineListener compoundStateMachineListener = this.listener;
        int iHashCode2 = (iHashCode + (compoundStateMachineListener == null ? 0 : compoundStateMachineListener.hashCode())) * 31;
        String str = this.intrinsicId;
        return this.launchId.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.id;
        StateMachine stateMachine = this.stateMachine;
        JsonObject jsonObject = this.input;
        CompoundStateMachineListener compoundStateMachineListener = this.listener;
        String str3 = this.intrinsicId;
        String str4 = this.launchId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StateMachineInfo(name=", str, ", id=", str2, ", stateMachine=");
        sbM.append(stateMachine);
        sbM.append(", input=");
        sbM.append(jsonObject);
        sbM.append(", listener=");
        sbM.append(compoundStateMachineListener);
        sbM.append(", intrinsicId=");
        sbM.append(str3);
        sbM.append(", launchId=");
        return G$$ExternalSyntheticOutline0.m(sbM, str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
