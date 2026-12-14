package com.amazon.rabbit.android.business.routeassignment.odcs.offers.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.bunny.BunnyControllerImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOfferNotification.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/business/routeassignment/odcs/offers/models/WorkOfferNotification;", "", "<init>", "()V", BunnyControllerImpl.METRIC_ITINERARY_SYNC_FLOW_TYPE_V1, "Lcom/amazon/rabbit/android/business/routeassignment/odcs/offers/models/WorkOfferNotification$V1;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkOfferNotification {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: WorkOfferNotification.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/business/routeassignment/odcs/offers/models/WorkOfferNotification$V1;", "Lcom/amazon/rabbit/android/business/routeassignment/odcs/offers/models/WorkOfferNotification;", Extras.INSTANT_OFFER_ID, "", "expirationDate", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getOfferId", "()Ljava/lang/String;", "getExpirationDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/amazon/rabbit/android/business/routeassignment/odcs/offers/models/WorkOfferNotification$V1;", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class V1 extends WorkOfferNotification {
        public static final int $stable = 0;
        private final Long expirationDate;
        private final String offerId;

        public V1(String str, Long l2) {
            super(null);
            this.offerId = str;
            this.expirationDate = l2;
        }

        public static /* synthetic */ V1 copy$default(V1 v1, String str, Long l2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = v1.offerId;
            }
            if ((i2 & 2) != 0) {
                l2 = v1.expirationDate;
            }
            return v1.copy(str, l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getExpirationDate() {
            return this.expirationDate;
        }

        public final V1 copy(String offerId, Long expirationDate) {
            return new V1(offerId, expirationDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof V1)) {
                return false;
            }
            V1 v1 = (V1) other;
            return Intrinsics.areEqual(this.offerId, v1.offerId) && Intrinsics.areEqual(this.expirationDate, v1.expirationDate);
        }

        public final Long getExpirationDate() {
            return this.expirationDate;
        }

        public final String getOfferId() {
            return this.offerId;
        }

        public int hashCode() {
            String str = this.offerId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l2 = this.expirationDate;
            return iHashCode + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            return "V1(offerId=" + this.offerId + ", expirationDate=" + this.expirationDate + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private WorkOfferNotification() {
    }

    public /* synthetic */ WorkOfferNotification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
