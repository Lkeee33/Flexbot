package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent;", "", "<init>", "()V", "Initialize", "PackageHeaderClicked", "ProductImageLoaded", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent$Initialize;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent$PackageHeaderClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent$ProductImageLoaded;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewCustomerPickupSummaryEvent {

    /* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent$Initialize;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends ReviewCustomerPickupSummaryEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 543409206;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent$PackageHeaderClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent;", "trackingId", "", "<init>", "(Ljava/lang/String;)V", "getTrackingId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PackageHeaderClicked extends ReviewCustomerPickupSummaryEvent {
        private final String trackingId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageHeaderClicked(String trackingId) {
            super(null);
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            this.trackingId = trackingId;
        }

        public static /* synthetic */ PackageHeaderClicked copy$default(PackageHeaderClicked packageHeaderClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = packageHeaderClicked.trackingId;
            }
            return packageHeaderClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTrackingId() {
            return this.trackingId;
        }

        public final PackageHeaderClicked copy(String trackingId) {
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            return new PackageHeaderClicked(trackingId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageHeaderClicked) && Intrinsics.areEqual(this.trackingId, ((PackageHeaderClicked) other).trackingId);
        }

        public final String getTrackingId() {
            return this.trackingId;
        }

        public int hashCode() {
            return this.trackingId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PackageHeaderClicked(trackingId=", this.trackingId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent$ProductImageLoaded;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryEvent;", "rendered", "", "trackingId", "", "<init>", "(ZLjava/lang/String;)V", "getRendered", "()Z", "getTrackingId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProductImageLoaded extends ReviewCustomerPickupSummaryEvent {
        private final boolean rendered;
        private final String trackingId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductImageLoaded(boolean z2, String trackingId) {
            super(null);
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            this.rendered = z2;
            this.trackingId = trackingId;
        }

        public static /* synthetic */ ProductImageLoaded copy$default(ProductImageLoaded productImageLoaded, boolean z2, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = productImageLoaded.rendered;
            }
            if ((i2 & 2) != 0) {
                str = productImageLoaded.trackingId;
            }
            return productImageLoaded.copy(z2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRendered() {
            return this.rendered;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTrackingId() {
            return this.trackingId;
        }

        public final ProductImageLoaded copy(boolean rendered, String trackingId) {
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            return new ProductImageLoaded(rendered, trackingId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductImageLoaded)) {
                return false;
            }
            ProductImageLoaded productImageLoaded = (ProductImageLoaded) other;
            return this.rendered == productImageLoaded.rendered && Intrinsics.areEqual(this.trackingId, productImageLoaded.trackingId);
        }

        public final boolean getRendered() {
            return this.rendered;
        }

        public final String getTrackingId() {
            return this.trackingId;
        }

        public int hashCode() {
            return this.trackingId.hashCode() + (Boolean.hashCode(this.rendered) * 31);
        }

        public String toString() {
            return "ProductImageLoaded(rendered=" + this.rendered + ", trackingId=" + this.trackingId + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ReviewCustomerPickupSummaryEvent() {
    }

    public /* synthetic */ ReviewCustomerPickupSummaryEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
