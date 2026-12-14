package com.amazon.flex.scheduling.network.service;

import a.F$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceCallResult.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0004HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/flex/scheduling/network/service/ServiceCallResult;", ExifInterface.GPS_DIRECTION_TRUE, "", EzetapConstants.CODE, "", "durationInMillis", "", "bundledResult", "<init>", "(IJLjava/lang/Object;)V", "getCode", "()I", "getDurationInMillis", "()J", "getBundledResult", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(IJLjava/lang/Object;)Lcom/amazon/flex/scheduling/network/service/ServiceCallResult;", "equals", "", "other", "hashCode", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceCallResult<T> {
    public static final int $stable = 0;
    private final T bundledResult;
    private final int code;
    private final long durationInMillis;

    public ServiceCallResult(int i2, long j2, T t2) {
        this.code = i2;
        this.durationInMillis = j2;
        this.bundledResult = t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceCallResult copy$default(ServiceCallResult serviceCallResult, int i2, long j2, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i2 = serviceCallResult.code;
        }
        if ((i3 & 2) != 0) {
            j2 = serviceCallResult.durationInMillis;
        }
        if ((i3 & 4) != 0) {
            obj = serviceCallResult.bundledResult;
        }
        return serviceCallResult.copy(i2, j2, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDurationInMillis() {
        return this.durationInMillis;
    }

    public final T component3() {
        return this.bundledResult;
    }

    public final ServiceCallResult<T> copy(int code, long durationInMillis, T bundledResult) {
        return new ServiceCallResult<>(code, durationInMillis, bundledResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceCallResult)) {
            return false;
        }
        ServiceCallResult serviceCallResult = (ServiceCallResult) other;
        return this.code == serviceCallResult.code && this.durationInMillis == serviceCallResult.durationInMillis && Intrinsics.areEqual(this.bundledResult, serviceCallResult.bundledResult);
    }

    public final T getBundledResult() {
        return this.bundledResult;
    }

    public final int getCode() {
        return this.code;
    }

    public final long getDurationInMillis() {
        return this.durationInMillis;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(Integer.hashCode(this.code) * 31, 31, this.durationInMillis);
        T t2 = this.bundledResult;
        return iM + (t2 == null ? 0 : t2.hashCode());
    }

    public String toString() {
        return "ServiceCallResult(code=" + this.code + ", durationInMillis=" + this.durationInMillis + ", bundledResult=" + this.bundledResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
