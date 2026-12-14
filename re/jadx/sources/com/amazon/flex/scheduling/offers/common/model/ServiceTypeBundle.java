package com.amazon.flex.scheduling.offers.common.model;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceTypeBundle.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/ServiceTypeBundle;", "", "serviceTypeNameRes", "", "infoTextRes", "faqUrl", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getServiceTypeNameRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInfoTextRes", "getFaqUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/amazon/flex/scheduling/offers/common/model/ServiceTypeBundle;", "equals", "", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceTypeBundle {
    public static final int $stable = 0;
    private final String faqUrl;
    private final Integer infoTextRes;
    private final Integer serviceTypeNameRes;

    public ServiceTypeBundle() {
        this(null, null, null, 7, null);
    }

    public ServiceTypeBundle(Integer num, Integer num2, String str) {
        this.serviceTypeNameRes = num;
        this.infoTextRes = num2;
        this.faqUrl = str;
    }

    public /* synthetic */ ServiceTypeBundle(Integer num, Integer num2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ ServiceTypeBundle copy$default(ServiceTypeBundle serviceTypeBundle, Integer num, Integer num2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = serviceTypeBundle.serviceTypeNameRes;
        }
        if ((i2 & 2) != 0) {
            num2 = serviceTypeBundle.infoTextRes;
        }
        if ((i2 & 4) != 0) {
            str = serviceTypeBundle.faqUrl;
        }
        return serviceTypeBundle.copy(num, num2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getServiceTypeNameRes() {
        return this.serviceTypeNameRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getInfoTextRes() {
        return this.infoTextRes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFaqUrl() {
        return this.faqUrl;
    }

    public final ServiceTypeBundle copy(Integer serviceTypeNameRes, Integer infoTextRes, String faqUrl) {
        return new ServiceTypeBundle(serviceTypeNameRes, infoTextRes, faqUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceTypeBundle)) {
            return false;
        }
        ServiceTypeBundle serviceTypeBundle = (ServiceTypeBundle) other;
        return Intrinsics.areEqual(this.serviceTypeNameRes, serviceTypeBundle.serviceTypeNameRes) && Intrinsics.areEqual(this.infoTextRes, serviceTypeBundle.infoTextRes) && Intrinsics.areEqual(this.faqUrl, serviceTypeBundle.faqUrl);
    }

    public final String getFaqUrl() {
        return this.faqUrl;
    }

    public final Integer getInfoTextRes() {
        return this.infoTextRes;
    }

    public final Integer getServiceTypeNameRes() {
        return this.serviceTypeNameRes;
    }

    public int hashCode() {
        Integer num = this.serviceTypeNameRes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.infoTextRes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.faqUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.serviceTypeNameRes;
        Integer num2 = this.infoTextRes;
        String str = this.faqUrl;
        StringBuilder sb = new StringBuilder("ServiceTypeBundle(serviceTypeNameRes=");
        sb.append(num);
        sb.append(", infoTextRes=");
        sb.append(num2);
        sb.append(", faqUrl=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
