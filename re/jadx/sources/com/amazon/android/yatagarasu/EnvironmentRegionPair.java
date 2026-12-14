package com.amazon.android.yatagarasu;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entrypoint.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/android/yatagarasu/EnvironmentRegionPair;", "", "environment", "Lcom/amazon/android/yatagarasu/Env;", "region", "Lcom/amazon/android/yatagarasu/Region;", "<init>", "(Lcom/amazon/android/yatagarasu/Env;Lcom/amazon/android/yatagarasu/Region;)V", "getEnvironment", "()Lcom/amazon/android/yatagarasu/Env;", "getRegion", "()Lcom/amazon/android/yatagarasu/Region;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AndroidYatagarasu_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class EnvironmentRegionPair {
    private final Env environment;
    private final Region region;

    public EnvironmentRegionPair(Env environment, Region region) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(region, "region");
        this.environment = environment;
        this.region = region;
    }

    public static /* synthetic */ EnvironmentRegionPair copy$default(EnvironmentRegionPair environmentRegionPair, Env env, Region region, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            env = environmentRegionPair.environment;
        }
        if ((i2 & 2) != 0) {
            region = environmentRegionPair.region;
        }
        return environmentRegionPair.copy(env, region);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Env getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    public final EnvironmentRegionPair copy(Env environment, Region region) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(region, "region");
        return new EnvironmentRegionPair(environment, region);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnvironmentRegionPair)) {
            return false;
        }
        EnvironmentRegionPair environmentRegionPair = (EnvironmentRegionPair) other;
        return Intrinsics.areEqual(this.environment, environmentRegionPair.environment) && Intrinsics.areEqual(this.region, environmentRegionPair.region);
    }

    public final Env getEnvironment() {
        return this.environment;
    }

    public final Region getRegion() {
        return this.region;
    }

    public int hashCode() {
        return this.region.hashCode() + (this.environment.hashCode() * 31);
    }

    public String toString() {
        return "EnvironmentRegionPair(environment=" + this.environment + ", region=" + this.region + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
