package com.amazon.flex.scheduling.offers.common.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferFilterModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J7\u0010\u0010\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/flex/scheduling/offers/common/model/ServiceAreaFilter;", "Lcom/amazon/flex/scheduling/offers/common/model/OfferFilter;", "serviceAreaOptions", "", "Lkotlin/Pair;", "", "selectedServiceAreaIds", "", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "getServiceAreaOptions", "()Ljava/util/List;", "getSelectedServiceAreaIds", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceAreaFilter extends OfferFilter {
    public static final int $stable = 8;
    private final Set<String> selectedServiceAreaIds;
    private final List<Pair<String, String>> serviceAreaOptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceAreaFilter(List<Pair<String, String>> serviceAreaOptions, Set<String> set) {
        super(null);
        Intrinsics.checkNotNullParameter(serviceAreaOptions, "serviceAreaOptions");
        this.serviceAreaOptions = serviceAreaOptions;
        this.selectedServiceAreaIds = set;
    }

    public /* synthetic */ ServiceAreaFilter(List list, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceAreaFilter copy$default(ServiceAreaFilter serviceAreaFilter, List list, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = serviceAreaFilter.serviceAreaOptions;
        }
        if ((i2 & 2) != 0) {
            set = serviceAreaFilter.selectedServiceAreaIds;
        }
        return serviceAreaFilter.copy(list, set);
    }

    public final List<Pair<String, String>> component1() {
        return this.serviceAreaOptions;
    }

    public final Set<String> component2() {
        return this.selectedServiceAreaIds;
    }

    public final ServiceAreaFilter copy(List<Pair<String, String>> serviceAreaOptions, Set<String> selectedServiceAreaIds) {
        Intrinsics.checkNotNullParameter(serviceAreaOptions, "serviceAreaOptions");
        return new ServiceAreaFilter(serviceAreaOptions, selectedServiceAreaIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceAreaFilter)) {
            return false;
        }
        ServiceAreaFilter serviceAreaFilter = (ServiceAreaFilter) other;
        return Intrinsics.areEqual(this.serviceAreaOptions, serviceAreaFilter.serviceAreaOptions) && Intrinsics.areEqual(this.selectedServiceAreaIds, serviceAreaFilter.selectedServiceAreaIds);
    }

    public final Set<String> getSelectedServiceAreaIds() {
        return this.selectedServiceAreaIds;
    }

    public final List<Pair<String, String>> getServiceAreaOptions() {
        return this.serviceAreaOptions;
    }

    public int hashCode() {
        int iHashCode = this.serviceAreaOptions.hashCode() * 31;
        Set<String> set = this.selectedServiceAreaIds;
        return iHashCode + (set == null ? 0 : set.hashCode());
    }

    public String toString() {
        return "ServiceAreaFilter(serviceAreaOptions=" + this.serviceAreaOptions + ", selectedServiceAreaIds=" + this.selectedServiceAreaIds + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
