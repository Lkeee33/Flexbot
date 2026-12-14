package com.amazon.rabbit.android.onroad.core.scanpackages;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FulfillmentScanBundleGenerator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/AcceptableAndUnacceptableResult;", "", "acceptableScannableValueToItemMap", "", "", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem;", "unacceptableScannableValues", "", "<init>", "(Ljava/util/Map;Ljava/util/Set;)V", "getAcceptableScannableValueToItemMap", "()Ljava/util/Map;", "getUnacceptableScannableValues", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AcceptableAndUnacceptableResult {
    private final Map<String, ScannableItem> acceptableScannableValueToItemMap;
    private final Set<String> unacceptableScannableValues;

    /* JADX WARN: Multi-variable type inference failed */
    public AcceptableAndUnacceptableResult(Map<String, ? extends ScannableItem> acceptableScannableValueToItemMap, Set<String> unacceptableScannableValues) {
        Intrinsics.checkNotNullParameter(acceptableScannableValueToItemMap, "acceptableScannableValueToItemMap");
        Intrinsics.checkNotNullParameter(unacceptableScannableValues, "unacceptableScannableValues");
        this.acceptableScannableValueToItemMap = acceptableScannableValueToItemMap;
        this.unacceptableScannableValues = unacceptableScannableValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcceptableAndUnacceptableResult copy$default(AcceptableAndUnacceptableResult acceptableAndUnacceptableResult, Map map, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = acceptableAndUnacceptableResult.acceptableScannableValueToItemMap;
        }
        if ((i2 & 2) != 0) {
            set = acceptableAndUnacceptableResult.unacceptableScannableValues;
        }
        return acceptableAndUnacceptableResult.copy(map, set);
    }

    public final Map<String, ScannableItem> component1() {
        return this.acceptableScannableValueToItemMap;
    }

    public final Set<String> component2() {
        return this.unacceptableScannableValues;
    }

    public final AcceptableAndUnacceptableResult copy(Map<String, ? extends ScannableItem> acceptableScannableValueToItemMap, Set<String> unacceptableScannableValues) {
        Intrinsics.checkNotNullParameter(acceptableScannableValueToItemMap, "acceptableScannableValueToItemMap");
        Intrinsics.checkNotNullParameter(unacceptableScannableValues, "unacceptableScannableValues");
        return new AcceptableAndUnacceptableResult(acceptableScannableValueToItemMap, unacceptableScannableValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcceptableAndUnacceptableResult)) {
            return false;
        }
        AcceptableAndUnacceptableResult acceptableAndUnacceptableResult = (AcceptableAndUnacceptableResult) other;
        return Intrinsics.areEqual(this.acceptableScannableValueToItemMap, acceptableAndUnacceptableResult.acceptableScannableValueToItemMap) && Intrinsics.areEqual(this.unacceptableScannableValues, acceptableAndUnacceptableResult.unacceptableScannableValues);
    }

    public final Map<String, ScannableItem> getAcceptableScannableValueToItemMap() {
        return this.acceptableScannableValueToItemMap;
    }

    public final Set<String> getUnacceptableScannableValues() {
        return this.unacceptableScannableValues;
    }

    public int hashCode() {
        return this.unacceptableScannableValues.hashCode() + (this.acceptableScannableValueToItemMap.hashCode() * 31);
    }

    public String toString() {
        return "AcceptableAndUnacceptableResult(acceptableScannableValueToItemMap=" + this.acceptableScannableValueToItemMap + ", unacceptableScannableValues=" + this.unacceptableScannableValues + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
