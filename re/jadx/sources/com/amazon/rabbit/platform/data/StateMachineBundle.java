package com.amazon.rabbit.platform.data;

import a.B$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.asl.model.StateMachine;
import com.amazon.rabbit.platform.aspects.Aspect;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineRepository.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u0019\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R!\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/platform/data/StateMachineBundle;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "stateMachine", "Lcom/amazon/rabbit/asl/model/StateMachine;", "aspects", "", "Lcom/amazon/rabbit/platform/aspects/Aspect;", "aspectFiles", "", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/asl/model/StateMachine;Ljava/util/List;Ljava/util/Map;)V", "getStateMachineName", "()Ljava/lang/String;", "getStateMachine", "()Lcom/amazon/rabbit/asl/model/StateMachine;", "getAspects", "()Ljava/util/List;", "getAspectFiles", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineBundle {
    public static final int $stable = 8;
    private final Map<String, JsonElement> aspectFiles;
    private final List<Aspect> aspects;
    private final StateMachine stateMachine;
    private final String stateMachineName;

    /* JADX WARN: Multi-variable type inference failed */
    public StateMachineBundle(String stateMachineName, StateMachine stateMachine, List<? extends Aspect> aspects, Map<String, ? extends JsonElement> map) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(aspects, "aspects");
        this.stateMachineName = stateMachineName;
        this.stateMachine = stateMachine;
        this.aspects = aspects;
        this.aspectFiles = map;
    }

    public /* synthetic */ StateMachineBundle(String str, StateMachine stateMachine, List list, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, stateMachine, list, (i2 & 8) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StateMachineBundle copy$default(StateMachineBundle stateMachineBundle, String str, StateMachine stateMachine, List list, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stateMachineBundle.stateMachineName;
        }
        if ((i2 & 2) != 0) {
            stateMachine = stateMachineBundle.stateMachine;
        }
        if ((i2 & 4) != 0) {
            list = stateMachineBundle.aspects;
        }
        if ((i2 & 8) != 0) {
            map = stateMachineBundle.aspectFiles;
        }
        return stateMachineBundle.copy(str, stateMachine, list, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StateMachine getStateMachine() {
        return this.stateMachine;
    }

    public final List<Aspect> component3() {
        return this.aspects;
    }

    public final Map<String, JsonElement> component4() {
        return this.aspectFiles;
    }

    public final StateMachineBundle copy(String stateMachineName, StateMachine stateMachine, List<? extends Aspect> aspects, Map<String, ? extends JsonElement> aspectFiles) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(aspects, "aspects");
        return new StateMachineBundle(stateMachineName, stateMachine, aspects, aspectFiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateMachineBundle)) {
            return false;
        }
        StateMachineBundle stateMachineBundle = (StateMachineBundle) other;
        return Intrinsics.areEqual(this.stateMachineName, stateMachineBundle.stateMachineName) && Intrinsics.areEqual(this.stateMachine, stateMachineBundle.stateMachine) && Intrinsics.areEqual(this.aspects, stateMachineBundle.aspects) && Intrinsics.areEqual(this.aspectFiles, stateMachineBundle.aspectFiles);
    }

    public final Map<String, JsonElement> getAspectFiles() {
        return this.aspectFiles;
    }

    public final List<Aspect> getAspects() {
        return this.aspects;
    }

    public final StateMachine getStateMachine() {
        return this.stateMachine;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public int hashCode() {
        int iM = B$$ExternalSyntheticOutline0.m((this.stateMachine.hashCode() + (this.stateMachineName.hashCode() * 31)) * 31, 31, this.aspects);
        Map<String, JsonElement> map = this.aspectFiles;
        return iM + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "StateMachineBundle(stateMachineName=" + this.stateMachineName + ", stateMachine=" + this.stateMachine + ", aspects=" + this.aspects + ", aspectFiles=" + this.aspectFiles + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
