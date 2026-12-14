package com.amazon.flex.scheduling.navigation;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingSurfaceProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceRoute;", "", "parameters", "", "", "<init>", "(Ljava/util/Map;)V", "getParameters", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SchedulingSurfaceRoute {
    public static final int $stable = 8;
    private final Map<String, String> parameters;

    public SchedulingSurfaceRoute(Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.parameters = parameters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SchedulingSurfaceRoute copy$default(SchedulingSurfaceRoute schedulingSurfaceRoute, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = schedulingSurfaceRoute.parameters;
        }
        return schedulingSurfaceRoute.copy(map);
    }

    public final Map<String, String> component1() {
        return this.parameters;
    }

    public final SchedulingSurfaceRoute copy(Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new SchedulingSurfaceRoute(parameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SchedulingSurfaceRoute) && Intrinsics.areEqual(this.parameters, ((SchedulingSurfaceRoute) other).parameters);
    }

    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        return this.parameters.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("SchedulingSurfaceRoute(parameters=", CrashDetailKeys.CLOSED_PARENTHESIS, this.parameters);
    }
}
