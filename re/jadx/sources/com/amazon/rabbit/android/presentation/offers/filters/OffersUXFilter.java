package com.amazon.rabbit.android.presentation.offers.filters;

import androidx.compose.runtime.internal.StabilityInferred;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffersUXFilter.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0012\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/offers/filters/OffersUXFilter;", "", "enabled", "", "withExcludedOffers", "showExcludedOffers", "<init>", "(ZZZ)V", "builder", "Lcom/amazon/rabbit/android/presentation/offers/filters/OffersUXFilter$Builder;", "(Lcom/amazon/rabbit/android/presentation/offers/filters/OffersUXFilter$Builder;)V", "getEnabled", "()Z", "getWithExcludedOffers", "getShowExcludedOffers", "Builder", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OffersUXFilter {
    public static final int $stable = 0;
    private final boolean enabled;
    private final boolean showExcludedOffers;
    private final boolean withExcludedOffers;

    /* JADX INFO: compiled from: OffersUXFilter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/offers/filters/OffersUXFilter$Builder;", "", "<init>", "()V", "enableFiltering", "", "getEnableFiltering", "()Z", "setEnableFiltering", "(Z)V", "withExcludedOffers", "getWithExcludedOffers", "setWithExcludedOffers", "showExcludedOffers", "getShowExcludedOffers", "setShowExcludedOffers", "enabled", "fromOfferFilter", "offersUXFilter", "Lcom/amazon/rabbit/android/presentation/offers/filters/OffersUXFilter;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private boolean enableFiltering;
        private boolean showExcludedOffers;
        private boolean withExcludedOffers;

        public final OffersUXFilter build() {
            return new OffersUXFilter(this, null);
        }

        public final Builder enabled(boolean enabled) {
            this.enableFiltering = enabled;
            return this;
        }

        public final Builder fromOfferFilter(OffersUXFilter offersUXFilter) {
            Intrinsics.checkNotNullParameter(offersUXFilter, "offersUXFilter");
            this.enableFiltering = offersUXFilter.getEnabled();
            this.withExcludedOffers = offersUXFilter.getWithExcludedOffers();
            this.showExcludedOffers = offersUXFilter.getShowExcludedOffers();
            return this;
        }

        public final boolean getEnableFiltering() {
            return this.enableFiltering;
        }

        public final boolean getShowExcludedOffers() {
            return this.showExcludedOffers;
        }

        public final boolean getWithExcludedOffers() {
            return this.withExcludedOffers;
        }

        public final void setEnableFiltering(boolean z2) {
            this.enableFiltering = z2;
        }

        public final void setShowExcludedOffers(boolean z2) {
            this.showExcludedOffers = z2;
        }

        public final void setWithExcludedOffers(boolean z2) {
            this.withExcludedOffers = z2;
        }

        public final Builder showExcludedOffers(boolean showExcludedOffers) {
            this.showExcludedOffers = showExcludedOffers;
            return this;
        }

        public final Builder withExcludedOffers(boolean withExcludedOffers) {
            this.withExcludedOffers = withExcludedOffers;
            return this;
        }
    }

    private OffersUXFilter(Builder builder) {
        this(builder.getEnableFiltering(), builder.getWithExcludedOffers(), builder.getShowExcludedOffers());
    }

    public /* synthetic */ OffersUXFilter(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public OffersUXFilter(boolean z2, boolean z3, boolean z4) {
        this.enabled = z2;
        this.withExcludedOffers = z3;
        this.showExcludedOffers = z4;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getShowExcludedOffers() {
        return this.showExcludedOffers;
    }

    public final boolean getWithExcludedOffers() {
        return this.withExcludedOffers;
    }
}
