package com.amazon.rabbit.platform.data;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateMachineDataSource.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\bHÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "stateMachineStream", "Ljava/io/InputStream;", "aspectsStream", "aspectFilesStream", "", "<init>", "(Ljava/lang/String;Ljava/io/InputStream;Ljava/io/InputStream;Ljava/util/Map;)V", "getStateMachineName", "()Ljava/lang/String;", "getStateMachineStream", "()Ljava/io/InputStream;", "getAspectsStream", "getAspectFilesStream", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StateMachineDataSource {
    public static final int $stable = 8;
    private final Map<String, InputStream> aspectFilesStream;
    private final InputStream aspectsStream;
    private final String stateMachineName;
    private final InputStream stateMachineStream;

    /* JADX WARN: Multi-variable type inference failed */
    public StateMachineDataSource(String stateMachineName, InputStream inputStream, InputStream inputStream2, Map<String, ? extends InputStream> map) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        this.stateMachineName = stateMachineName;
        this.stateMachineStream = inputStream;
        this.aspectsStream = inputStream2;
        this.aspectFilesStream = map;
    }

    public /* synthetic */ StateMachineDataSource(String str, InputStream inputStream, InputStream inputStream2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, inputStream, inputStream2, (i2 & 8) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StateMachineDataSource copy$default(StateMachineDataSource stateMachineDataSource, String str, InputStream inputStream, InputStream inputStream2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stateMachineDataSource.stateMachineName;
        }
        if ((i2 & 2) != 0) {
            inputStream = stateMachineDataSource.stateMachineStream;
        }
        if ((i2 & 4) != 0) {
            inputStream2 = stateMachineDataSource.aspectsStream;
        }
        if ((i2 & 8) != 0) {
            map = stateMachineDataSource.aspectFilesStream;
        }
        return stateMachineDataSource.copy(str, inputStream, inputStream2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InputStream getStateMachineStream() {
        return this.stateMachineStream;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InputStream getAspectsStream() {
        return this.aspectsStream;
    }

    public final Map<String, InputStream> component4() {
        return this.aspectFilesStream;
    }

    public final StateMachineDataSource copy(String stateMachineName, InputStream stateMachineStream, InputStream aspectsStream, Map<String, ? extends InputStream> aspectFilesStream) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        return new StateMachineDataSource(stateMachineName, stateMachineStream, aspectsStream, aspectFilesStream);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateMachineDataSource)) {
            return false;
        }
        StateMachineDataSource stateMachineDataSource = (StateMachineDataSource) other;
        return Intrinsics.areEqual(this.stateMachineName, stateMachineDataSource.stateMachineName) && Intrinsics.areEqual(this.stateMachineStream, stateMachineDataSource.stateMachineStream) && Intrinsics.areEqual(this.aspectsStream, stateMachineDataSource.aspectsStream) && Intrinsics.areEqual(this.aspectFilesStream, stateMachineDataSource.aspectFilesStream);
    }

    public final Map<String, InputStream> getAspectFilesStream() {
        return this.aspectFilesStream;
    }

    public final InputStream getAspectsStream() {
        return this.aspectsStream;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public final InputStream getStateMachineStream() {
        return this.stateMachineStream;
    }

    public int hashCode() {
        int iHashCode = this.stateMachineName.hashCode() * 31;
        InputStream inputStream = this.stateMachineStream;
        int iHashCode2 = (iHashCode + (inputStream == null ? 0 : inputStream.hashCode())) * 31;
        InputStream inputStream2 = this.aspectsStream;
        int iHashCode3 = (iHashCode2 + (inputStream2 == null ? 0 : inputStream2.hashCode())) * 31;
        Map<String, InputStream> map = this.aspectFilesStream;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "StateMachineDataSource(stateMachineName=" + this.stateMachineName + ", stateMachineStream=" + this.stateMachineStream + ", aspectsStream=" + this.aspectsStream + ", aspectFilesStream=" + this.aspectFilesStream + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
