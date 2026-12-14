package com.amazon.rabbit.platform.data;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineDataSource.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/platform/data/StateMachineDataSourceComponent;", "", "intrinsicName", "", "component", "Lcom/amazon/rabbit/platform/data/StateMachineComponent;", "componentName", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/data/StateMachineComponent;Ljava/lang/String;)V", "getIntrinsicName", "()Ljava/lang/String;", "getComponent", "()Lcom/amazon/rabbit/platform/data/StateMachineComponent;", "getComponentName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineDataSourceComponent {
    public static final int $stable = 0;
    private final StateMachineComponent component;
    private final String componentName;
    private final String intrinsicName;

    public StateMachineDataSourceComponent(String intrinsicName, StateMachineComponent component, String str) {
        Intrinsics.checkNotNullParameter(intrinsicName, "intrinsicName");
        Intrinsics.checkNotNullParameter(component, "component");
        this.intrinsicName = intrinsicName;
        this.component = component;
        this.componentName = str;
    }

    public /* synthetic */ StateMachineDataSourceComponent(String str, StateMachineComponent stateMachineComponent, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, stateMachineComponent, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ StateMachineDataSourceComponent copy$default(StateMachineDataSourceComponent stateMachineDataSourceComponent, String str, StateMachineComponent stateMachineComponent, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stateMachineDataSourceComponent.intrinsicName;
        }
        if ((i2 & 2) != 0) {
            stateMachineComponent = stateMachineDataSourceComponent.component;
        }
        if ((i2 & 4) != 0) {
            str2 = stateMachineDataSourceComponent.componentName;
        }
        return stateMachineDataSourceComponent.copy(str, stateMachineComponent, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIntrinsicName() {
        return this.intrinsicName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StateMachineComponent getComponent() {
        return this.component;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponentName() {
        return this.componentName;
    }

    public final StateMachineDataSourceComponent copy(String intrinsicName, StateMachineComponent component, String componentName) {
        Intrinsics.checkNotNullParameter(intrinsicName, "intrinsicName");
        Intrinsics.checkNotNullParameter(component, "component");
        return new StateMachineDataSourceComponent(intrinsicName, component, componentName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateMachineDataSourceComponent)) {
            return false;
        }
        StateMachineDataSourceComponent stateMachineDataSourceComponent = (StateMachineDataSourceComponent) other;
        return Intrinsics.areEqual(this.intrinsicName, stateMachineDataSourceComponent.intrinsicName) && this.component == stateMachineDataSourceComponent.component && Intrinsics.areEqual(this.componentName, stateMachineDataSourceComponent.componentName);
    }

    public final StateMachineComponent getComponent() {
        return this.component;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final String getIntrinsicName() {
        return this.intrinsicName;
    }

    public int hashCode() {
        int iHashCode = (this.component.hashCode() + (this.intrinsicName.hashCode() * 31)) * 31;
        String str = this.componentName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.intrinsicName;
        StateMachineComponent stateMachineComponent = this.component;
        String str2 = this.componentName;
        StringBuilder sb = new StringBuilder("StateMachineDataSourceComponent(intrinsicName=");
        sb.append(str);
        sb.append(", component=");
        sb.append(stateMachineComponent);
        sb.append(", componentName=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
