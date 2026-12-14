package com.amazon.rabbit.lmp.earnings.presentation.common.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QCBlockEarningsInternal.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/QCBlockEarningsInternal;", "", "blockDetails", "Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "routeDetails", "", "<init>", "(Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;Ljava/util/List;)V", "getBlockDetails", "()Lcom/amazon/rabbit/lmp/earnings/presentation/common/model/ProviderEarningsInternal;", "getRouteDetails", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QCBlockEarningsInternal {
    private final ProviderEarningsInternal blockDetails;
    private final List<ProviderEarningsInternal> routeDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public QCBlockEarningsInternal() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QCBlockEarningsInternal(ProviderEarningsInternal providerEarningsInternal, List<? extends ProviderEarningsInternal> list) {
        this.blockDetails = providerEarningsInternal;
        this.routeDetails = list;
    }

    public /* synthetic */ QCBlockEarningsInternal(ProviderEarningsInternal providerEarningsInternal, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : providerEarningsInternal, (i2 & 2) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QCBlockEarningsInternal copy$default(QCBlockEarningsInternal qCBlockEarningsInternal, ProviderEarningsInternal providerEarningsInternal, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            providerEarningsInternal = qCBlockEarningsInternal.blockDetails;
        }
        if ((i2 & 2) != 0) {
            list = qCBlockEarningsInternal.routeDetails;
        }
        return qCBlockEarningsInternal.copy(providerEarningsInternal, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProviderEarningsInternal getBlockDetails() {
        return this.blockDetails;
    }

    public final List<ProviderEarningsInternal> component2() {
        return this.routeDetails;
    }

    public final QCBlockEarningsInternal copy(ProviderEarningsInternal blockDetails, List<? extends ProviderEarningsInternal> routeDetails) {
        return new QCBlockEarningsInternal(blockDetails, routeDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QCBlockEarningsInternal)) {
            return false;
        }
        QCBlockEarningsInternal qCBlockEarningsInternal = (QCBlockEarningsInternal) other;
        return Intrinsics.areEqual(this.blockDetails, qCBlockEarningsInternal.blockDetails) && Intrinsics.areEqual(this.routeDetails, qCBlockEarningsInternal.routeDetails);
    }

    public final ProviderEarningsInternal getBlockDetails() {
        return this.blockDetails;
    }

    public final List<ProviderEarningsInternal> getRouteDetails() {
        return this.routeDetails;
    }

    public int hashCode() {
        ProviderEarningsInternal providerEarningsInternal = this.blockDetails;
        int iHashCode = (providerEarningsInternal == null ? 0 : providerEarningsInternal.hashCode()) * 31;
        List<ProviderEarningsInternal> list = this.routeDetails;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "QCBlockEarningsInternal(blockDetails=" + this.blockDetails + ", routeDetails=" + this.routeDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
