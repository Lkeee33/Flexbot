package com.amazon.driversafety.enforcement.service.safetyenforcement;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyEnforcementPayload.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/safetyenforcement/StationConfig;", "", "featuresEnabled", "", "", "rsmIds", "", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "getFeaturesEnabled", "()Ljava/util/List;", "getRsmIds", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StationConfig {
    private final List<String> featuresEnabled;
    private final Set<String> rsmIds;

    public StationConfig(List<String> featuresEnabled, Set<String> rsmIds) {
        Intrinsics.checkNotNullParameter(featuresEnabled, "featuresEnabled");
        Intrinsics.checkNotNullParameter(rsmIds, "rsmIds");
        this.featuresEnabled = featuresEnabled;
        this.rsmIds = rsmIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StationConfig copy$default(StationConfig stationConfig, List list, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = stationConfig.featuresEnabled;
        }
        if ((i2 & 2) != 0) {
            set = stationConfig.rsmIds;
        }
        return stationConfig.copy(list, set);
    }

    public final List<String> component1() {
        return this.featuresEnabled;
    }

    public final Set<String> component2() {
        return this.rsmIds;
    }

    public final StationConfig copy(List<String> featuresEnabled, Set<String> rsmIds) {
        Intrinsics.checkNotNullParameter(featuresEnabled, "featuresEnabled");
        Intrinsics.checkNotNullParameter(rsmIds, "rsmIds");
        return new StationConfig(featuresEnabled, rsmIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StationConfig)) {
            return false;
        }
        StationConfig stationConfig = (StationConfig) other;
        return Intrinsics.areEqual(this.featuresEnabled, stationConfig.featuresEnabled) && Intrinsics.areEqual(this.rsmIds, stationConfig.rsmIds);
    }

    public final List<String> getFeaturesEnabled() {
        return this.featuresEnabled;
    }

    public final Set<String> getRsmIds() {
        return this.rsmIds;
    }

    public int hashCode() {
        return this.rsmIds.hashCode() + (this.featuresEnabled.hashCode() * 31);
    }

    public String toString() {
        return "StationConfig(featuresEnabled=" + this.featuresEnabled + ", rsmIds=" + this.rsmIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
