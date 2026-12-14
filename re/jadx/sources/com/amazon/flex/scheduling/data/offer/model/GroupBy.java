package com.amazon.flex.scheduling.data.offer.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OfferQuery.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupBy;", "", "<init>", "()V", "Day", "ServiceArea", "Lcom/amazon/flex/scheduling/data/offer/model/GroupBy$Day;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupBy$ServiceArea;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GroupBy {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OfferQuery.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupBy$Day;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupBy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Day extends GroupBy {
        public static final int $stable = 0;
        public static final Day INSTANCE = new Day();

        private Day() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Day);
        }

        public int hashCode() {
            return 968684779;
        }

        public String toString() {
            return "Day";
        }
    }

    /* JADX INFO: compiled from: OfferQuery.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/data/offer/model/GroupBy$ServiceArea;", "Lcom/amazon/flex/scheduling/data/offer/model/GroupBy;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ServiceArea extends GroupBy {
        public static final int $stable = 0;
        public static final ServiceArea INSTANCE = new ServiceArea();

        private ServiceArea() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ServiceArea);
        }

        public int hashCode() {
            return -773891279;
        }

        public String toString() {
            return "ServiceArea";
        }
    }

    private GroupBy() {
    }

    public /* synthetic */ GroupBy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
