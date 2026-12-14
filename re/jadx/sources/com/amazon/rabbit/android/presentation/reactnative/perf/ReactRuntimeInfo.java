package com.amazon.rabbit.android.presentation.reactnative.perf;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReactHostRegistry.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reactnative/perf/ReactRuntimeInfo;", "", "runtime", "", "bundleSource", "bundleVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRuntime", "()Ljava/lang/String;", "getBundleSource", "getBundleVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReactRuntimeInfo {
    public static final int $stable = 0;
    private final String bundleSource;
    private final String bundleVersion;
    private final String runtime;

    public ReactRuntimeInfo(String runtime, String bundleSource, String str) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(bundleSource, "bundleSource");
        this.runtime = runtime;
        this.bundleSource = bundleSource;
        this.bundleVersion = str;
    }

    public static /* synthetic */ ReactRuntimeInfo copy$default(ReactRuntimeInfo reactRuntimeInfo, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reactRuntimeInfo.runtime;
        }
        if ((i2 & 2) != 0) {
            str2 = reactRuntimeInfo.bundleSource;
        }
        if ((i2 & 4) != 0) {
            str3 = reactRuntimeInfo.bundleVersion;
        }
        return reactRuntimeInfo.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRuntime() {
        return this.runtime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBundleSource() {
        return this.bundleSource;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBundleVersion() {
        return this.bundleVersion;
    }

    public final ReactRuntimeInfo copy(String runtime, String bundleSource, String bundleVersion) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(bundleSource, "bundleSource");
        return new ReactRuntimeInfo(runtime, bundleSource, bundleVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReactRuntimeInfo)) {
            return false;
        }
        ReactRuntimeInfo reactRuntimeInfo = (ReactRuntimeInfo) other;
        return Intrinsics.areEqual(this.runtime, reactRuntimeInfo.runtime) && Intrinsics.areEqual(this.bundleSource, reactRuntimeInfo.bundleSource) && Intrinsics.areEqual(this.bundleVersion, reactRuntimeInfo.bundleVersion);
    }

    public final String getBundleSource() {
        return this.bundleSource;
    }

    public final String getBundleVersion() {
        return this.bundleVersion;
    }

    public final String getRuntime() {
        return this.runtime;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.runtime.hashCode() * 31, 31, this.bundleSource);
        String str = this.bundleVersion;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.runtime;
        String str2 = this.bundleSource;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ReactRuntimeInfo(runtime=", str, ", bundleSource=", str2, ", bundleVersion="), this.bundleVersion, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
