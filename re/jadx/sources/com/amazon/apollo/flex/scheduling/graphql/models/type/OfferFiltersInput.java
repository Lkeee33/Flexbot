package com.amazon.apollo.flex.scheduling.graphql.models.type;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.apollographql.apollo3.api.Optional;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfferFiltersInput.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003HÆ\u0003JW\u0010\u0017\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/type/OfferFiltersInput;", "", "selectedServiceAreaIds", "Lcom/apollographql/apollo3/api/Optional;", "", "", "timeFilter", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/FilterTimeBlock;", "deliveryRequestOption", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/DeliveryRequestOption;", "dateTimeFilter", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/DateTimeFilter;", "<init>", "(Lcom/apollographql/apollo3/api/Optional;Lcom/apollographql/apollo3/api/Optional;Lcom/apollographql/apollo3/api/Optional;Lcom/apollographql/apollo3/api/Optional;)V", "getSelectedServiceAreaIds", "()Lcom/apollographql/apollo3/api/Optional;", "getTimeFilter", "getDeliveryRequestOption", "getDateTimeFilter", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OfferFiltersInput {
    private final Optional<DateTimeFilter> dateTimeFilter;
    private final Optional<DeliveryRequestOption> deliveryRequestOption;
    private final Optional<List<String>> selectedServiceAreaIds;
    private final Optional<FilterTimeBlock> timeFilter;

    public OfferFiltersInput() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OfferFiltersInput(Optional<? extends List<String>> selectedServiceAreaIds, Optional<FilterTimeBlock> timeFilter, Optional<DeliveryRequestOption> deliveryRequestOption, Optional<DateTimeFilter> dateTimeFilter) {
        Intrinsics.checkNotNullParameter(selectedServiceAreaIds, "selectedServiceAreaIds");
        Intrinsics.checkNotNullParameter(timeFilter, "timeFilter");
        Intrinsics.checkNotNullParameter(deliveryRequestOption, "deliveryRequestOption");
        Intrinsics.checkNotNullParameter(dateTimeFilter, "dateTimeFilter");
        this.selectedServiceAreaIds = selectedServiceAreaIds;
        this.timeFilter = timeFilter;
        this.deliveryRequestOption = deliveryRequestOption;
        this.dateTimeFilter = dateTimeFilter;
    }

    public /* synthetic */ OfferFiltersInput(Optional optional, Optional optional2, Optional optional3, Optional optional4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Optional.Absent.INSTANCE : optional, (i2 & 2) != 0 ? Optional.Absent.INSTANCE : optional2, (i2 & 4) != 0 ? Optional.Absent.INSTANCE : optional3, (i2 & 8) != 0 ? Optional.Absent.INSTANCE : optional4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OfferFiltersInput copy$default(OfferFiltersInput offerFiltersInput, Optional optional, Optional optional2, Optional optional3, Optional optional4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            optional = offerFiltersInput.selectedServiceAreaIds;
        }
        if ((i2 & 2) != 0) {
            optional2 = offerFiltersInput.timeFilter;
        }
        if ((i2 & 4) != 0) {
            optional3 = offerFiltersInput.deliveryRequestOption;
        }
        if ((i2 & 8) != 0) {
            optional4 = offerFiltersInput.dateTimeFilter;
        }
        return offerFiltersInput.copy(optional, optional2, optional3, optional4);
    }

    public final Optional<List<String>> component1() {
        return this.selectedServiceAreaIds;
    }

    public final Optional<FilterTimeBlock> component2() {
        return this.timeFilter;
    }

    public final Optional<DeliveryRequestOption> component3() {
        return this.deliveryRequestOption;
    }

    public final Optional<DateTimeFilter> component4() {
        return this.dateTimeFilter;
    }

    public final OfferFiltersInput copy(Optional<? extends List<String>> selectedServiceAreaIds, Optional<FilterTimeBlock> timeFilter, Optional<DeliveryRequestOption> deliveryRequestOption, Optional<DateTimeFilter> dateTimeFilter) {
        Intrinsics.checkNotNullParameter(selectedServiceAreaIds, "selectedServiceAreaIds");
        Intrinsics.checkNotNullParameter(timeFilter, "timeFilter");
        Intrinsics.checkNotNullParameter(deliveryRequestOption, "deliveryRequestOption");
        Intrinsics.checkNotNullParameter(dateTimeFilter, "dateTimeFilter");
        return new OfferFiltersInput(selectedServiceAreaIds, timeFilter, deliveryRequestOption, dateTimeFilter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferFiltersInput)) {
            return false;
        }
        OfferFiltersInput offerFiltersInput = (OfferFiltersInput) other;
        return Intrinsics.areEqual(this.selectedServiceAreaIds, offerFiltersInput.selectedServiceAreaIds) && Intrinsics.areEqual(this.timeFilter, offerFiltersInput.timeFilter) && Intrinsics.areEqual(this.deliveryRequestOption, offerFiltersInput.deliveryRequestOption) && Intrinsics.areEqual(this.dateTimeFilter, offerFiltersInput.dateTimeFilter);
    }

    public final Optional<DateTimeFilter> getDateTimeFilter() {
        return this.dateTimeFilter;
    }

    public final Optional<DeliveryRequestOption> getDeliveryRequestOption() {
        return this.deliveryRequestOption;
    }

    public final Optional<List<String>> getSelectedServiceAreaIds() {
        return this.selectedServiceAreaIds;
    }

    public final Optional<FilterTimeBlock> getTimeFilter() {
        return this.timeFilter;
    }

    public int hashCode() {
        return this.dateTimeFilter.hashCode() + ((this.deliveryRequestOption.hashCode() + ((this.timeFilter.hashCode() + (this.selectedServiceAreaIds.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "OfferFiltersInput(selectedServiceAreaIds=" + this.selectedServiceAreaIds + ", timeFilter=" + this.timeFilter + ", deliveryRequestOption=" + this.deliveryRequestOption + ", dateTimeFilter=" + this.dateTimeFilter + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
