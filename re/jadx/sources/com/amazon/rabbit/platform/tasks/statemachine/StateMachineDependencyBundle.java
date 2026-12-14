package com.amazon.rabbit.platform.tasks.statemachine;

import a.L$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.data.StateMachineComponent;
import com.amazon.rabbit.platform.data.StateMachineDataSourceComponent;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineDependencyBundle.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineDependencyBundle;", "", "dependencies", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSourceComponent;", "<init>", "(Ljava/util/Set;)V", "getDependencies", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineDependencyBundle {
    public static final int $stable = 8;
    private final Set<StateMachineDataSourceComponent> dependencies;

    /* JADX INFO: compiled from: StateMachineDependencyBundle.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0000J\u0006\u0010\f\u001a\u00020\u0000J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J\u0006\u0010\u000f\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineDependencyBundle$Builder;", "", "intrinsicName", "", "<init>", "(Ljava/lang/String;)V", "getIntrinsicName", "()Ljava/lang/String;", "dependencies", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSourceComponent;", "withStateMachine", "withAspects", "withAspectsFile", "aspectName", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/platform/tasks/statemachine/StateMachineDependencyBundle;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private final Set<StateMachineDataSourceComponent> dependencies;
        private final String intrinsicName;

        public Builder(String intrinsicName) {
            Intrinsics.checkNotNullParameter(intrinsicName, "intrinsicName");
            this.intrinsicName = intrinsicName;
            this.dependencies = new LinkedHashSet();
        }

        public final StateMachineDependencyBundle build() {
            return new StateMachineDependencyBundle(this.dependencies);
        }

        public final String getIntrinsicName() {
            return this.intrinsicName;
        }

        public final Builder withAspects() {
            this.dependencies.add(new StateMachineDataSourceComponent(this.intrinsicName, StateMachineComponent.Aspects, null, 4, null));
            return this;
        }

        public final Builder withAspectsFile(String aspectName) {
            Intrinsics.checkNotNullParameter(aspectName, "aspectName");
            this.dependencies.add(new StateMachineDataSourceComponent(this.intrinsicName, StateMachineComponent.NamedAspects, aspectName));
            return this;
        }

        public final Builder withStateMachine() {
            this.dependencies.add(new StateMachineDataSourceComponent(this.intrinsicName, StateMachineComponent.StateMachine, null, 4, null));
            return this;
        }
    }

    public StateMachineDependencyBundle(Set<StateMachineDataSourceComponent> dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.dependencies = dependencies;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StateMachineDependencyBundle copy$default(StateMachineDependencyBundle stateMachineDependencyBundle, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = stateMachineDependencyBundle.dependencies;
        }
        return stateMachineDependencyBundle.copy(set);
    }

    public final Set<StateMachineDataSourceComponent> component1() {
        return this.dependencies;
    }

    public final StateMachineDependencyBundle copy(Set<StateMachineDataSourceComponent> dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        return new StateMachineDependencyBundle(dependencies);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StateMachineDependencyBundle) && Intrinsics.areEqual(this.dependencies, ((StateMachineDependencyBundle) other).dependencies);
    }

    public final Set<StateMachineDataSourceComponent> getDependencies() {
        return this.dependencies;
    }

    public int hashCode() {
        return this.dependencies.hashCode();
    }

    public String toString() {
        return L$$ExternalSyntheticOutline0.m("StateMachineDependencyBundle(dependencies=", CrashDetailKeys.CLOSED_PARENTHESIS, this.dependencies);
    }
}
