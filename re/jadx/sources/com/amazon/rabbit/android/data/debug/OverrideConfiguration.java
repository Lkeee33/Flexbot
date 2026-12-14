package com.amazon.rabbit.android.data.debug;

import a.J$$ExternalSyntheticOutline0;
import a.L$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverrideConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/data/debug/OverrideConfiguration;", "", "name", "", "value", "allowPreLoginUsage", "", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", "getAllowPreLoginUsage", "()Z", "getDescription", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverrideConfiguration {
    public static final int $stable = 0;
    private final boolean allowPreLoginUsage;
    private final String description;
    private final String name;
    private final String value;

    public OverrideConfiguration(String name, String value, boolean z2, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(description, "description");
        this.name = name;
        this.value = value;
        this.allowPreLoginUsage = z2;
        this.description = description;
    }

    public static /* synthetic */ OverrideConfiguration copy$default(OverrideConfiguration overrideConfiguration, String str, String str2, boolean z2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = overrideConfiguration.name;
        }
        if ((i2 & 2) != 0) {
            str2 = overrideConfiguration.value;
        }
        if ((i2 & 4) != 0) {
            z2 = overrideConfiguration.allowPreLoginUsage;
        }
        if ((i2 & 8) != 0) {
            str3 = overrideConfiguration.description;
        }
        return overrideConfiguration.copy(str, str2, z2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllowPreLoginUsage() {
        return this.allowPreLoginUsage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final OverrideConfiguration copy(String name, String value, boolean allowPreLoginUsage, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(description, "description");
        return new OverrideConfiguration(name, value, allowPreLoginUsage, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverrideConfiguration)) {
            return false;
        }
        OverrideConfiguration overrideConfiguration = (OverrideConfiguration) other;
        return Intrinsics.areEqual(this.name, overrideConfiguration.name) && Intrinsics.areEqual(this.value, overrideConfiguration.value) && this.allowPreLoginUsage == overrideConfiguration.allowPreLoginUsage && Intrinsics.areEqual(this.description, overrideConfiguration.description);
    }

    public final boolean getAllowPreLoginUsage() {
        return this.allowPreLoginUsage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.description.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.value), 31, this.allowPreLoginUsage);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.value;
        return L$$ExternalSyntheticOutline0.m(", description=", this.description, CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("OverrideConfiguration(name=", str, ", value=", str2, ", allowPreLoginUsage="), this.allowPreLoginUsage);
    }
}
