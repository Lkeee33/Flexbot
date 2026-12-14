package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\nJ!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\"\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionMetricValues;", "", "commonAttributes", "", "", "<init>", "(Ljava/util/Map;)V", "getCommonAttributes$RabbitAndroidSecureDelivery_release", "()Ljava/util/Map;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionMetricValues {
    private final Map<String, String> commonAttributes;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionMetricValues() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LockActionMetricValues(Map<String, String> map) {
        this.commonAttributes = map;
    }

    public /* synthetic */ LockActionMetricValues(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LockActionMetricValues copy$default(LockActionMetricValues lockActionMetricValues, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = lockActionMetricValues.commonAttributes;
        }
        return lockActionMetricValues.copy(map);
    }

    public final Map<String, String> component1$RabbitAndroidSecureDelivery_release() {
        return this.commonAttributes;
    }

    public final LockActionMetricValues copy(Map<String, String> commonAttributes) {
        return new LockActionMetricValues(commonAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LockActionMetricValues) && Intrinsics.areEqual(this.commonAttributes, ((LockActionMetricValues) other).commonAttributes);
    }

    public final Map<String, String> getCommonAttributes$RabbitAndroidSecureDelivery_release() {
        return this.commonAttributes;
    }

    public int hashCode() {
        Map<String, String> map = this.commonAttributes;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("LockActionMetricValues(commonAttributes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.commonAttributes);
    }
}
