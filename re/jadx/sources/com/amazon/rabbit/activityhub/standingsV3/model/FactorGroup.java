package com.amazon.rabbit.activityhub.standingsV3.model;

import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FactorGroup.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/activityhub/standingsV3/model/FactorGroup;", "", "headerKey", "", "displayOrientation", "Lcom/amazon/rabbit/activityhub/standingsV3/model/DisplayOrientation;", "factors", "", "Lcom/amazon/rabbit/activityhub/standingsV3/model/Factor;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/activityhub/standingsV3/model/DisplayOrientation;Ljava/util/List;)V", "getHeaderKey", "()Ljava/lang/String;", "getDisplayOrientation", "()Lcom/amazon/rabbit/activityhub/standingsV3/model/DisplayOrientation;", "getFactors", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FactorGroup {
    public static final int $stable = 8;
    private final DisplayOrientation displayOrientation;
    private final List<Factor> factors;
    private final String headerKey;

    public FactorGroup(String headerKey, DisplayOrientation displayOrientation, List<Factor> factors) {
        Intrinsics.checkNotNullParameter(headerKey, "headerKey");
        Intrinsics.checkNotNullParameter(displayOrientation, "displayOrientation");
        Intrinsics.checkNotNullParameter(factors, "factors");
        this.headerKey = headerKey;
        this.displayOrientation = displayOrientation;
        this.factors = factors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FactorGroup copy$default(FactorGroup factorGroup, String str, DisplayOrientation displayOrientation, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = factorGroup.headerKey;
        }
        if ((i2 & 2) != 0) {
            displayOrientation = factorGroup.displayOrientation;
        }
        if ((i2 & 4) != 0) {
            list = factorGroup.factors;
        }
        return factorGroup.copy(str, displayOrientation, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeaderKey() {
        return this.headerKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DisplayOrientation getDisplayOrientation() {
        return this.displayOrientation;
    }

    public final List<Factor> component3() {
        return this.factors;
    }

    public final FactorGroup copy(String headerKey, DisplayOrientation displayOrientation, List<Factor> factors) {
        Intrinsics.checkNotNullParameter(headerKey, "headerKey");
        Intrinsics.checkNotNullParameter(displayOrientation, "displayOrientation");
        Intrinsics.checkNotNullParameter(factors, "factors");
        return new FactorGroup(headerKey, displayOrientation, factors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FactorGroup)) {
            return false;
        }
        FactorGroup factorGroup = (FactorGroup) other;
        return Intrinsics.areEqual(this.headerKey, factorGroup.headerKey) && this.displayOrientation == factorGroup.displayOrientation && Intrinsics.areEqual(this.factors, factorGroup.factors);
    }

    public final DisplayOrientation getDisplayOrientation() {
        return this.displayOrientation;
    }

    public final List<Factor> getFactors() {
        return this.factors;
    }

    public final String getHeaderKey() {
        return this.headerKey;
    }

    public int hashCode() {
        return this.factors.hashCode() + ((this.displayOrientation.hashCode() + (this.headerKey.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.headerKey;
        DisplayOrientation displayOrientation = this.displayOrientation;
        List<Factor> list = this.factors;
        StringBuilder sb = new StringBuilder("FactorGroup(headerKey=");
        sb.append(str);
        sb.append(", displayOrientation=");
        sb.append(displayOrientation);
        sb.append(", factors=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
