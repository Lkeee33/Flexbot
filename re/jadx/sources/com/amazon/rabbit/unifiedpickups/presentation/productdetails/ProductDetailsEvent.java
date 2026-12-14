package com.amazon.rabbit.unifiedpickups.presentation.productdetails;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProductDetailsEvent.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent;", "", "<init>", "()V", "HeaderClicked", "ImageLoaded", "Outcome", "Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$HeaderClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$ImageLoaded;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ProductDetailsEvent {

    /* JADX INFO: compiled from: ProductDetailsEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$HeaderClicked;", "Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent;", "substopId", "", "<init>", "(Ljava/lang/String;)V", "getSubstopId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HeaderClicked extends ProductDetailsEvent {
        private final String substopId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderClicked(String substopId) {
            super(null);
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            this.substopId = substopId;
        }

        public static /* synthetic */ HeaderClicked copy$default(HeaderClicked headerClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = headerClicked.substopId;
            }
            return headerClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubstopId() {
            return this.substopId;
        }

        public final HeaderClicked copy(String substopId) {
            Intrinsics.checkNotNullParameter(substopId, "substopId");
            return new HeaderClicked(substopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HeaderClicked) && Intrinsics.areEqual(this.substopId, ((HeaderClicked) other).substopId);
        }

        public final String getSubstopId() {
            return this.substopId;
        }

        public int hashCode() {
            return this.substopId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HeaderClicked(substopId=", this.substopId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ProductDetailsEvent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$ImageLoaded;", "Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent;", "outcome", "Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$Outcome;", "<init>", "(Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$Outcome;)V", "getOutcome", "()Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$Outcome;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ImageLoaded extends ProductDetailsEvent {
        private final Outcome outcome;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageLoaded(Outcome outcome) {
            super(null);
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            this.outcome = outcome;
        }

        public static /* synthetic */ ImageLoaded copy$default(ImageLoaded imageLoaded, Outcome outcome, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                outcome = imageLoaded.outcome;
            }
            return imageLoaded.copy(outcome);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Outcome getOutcome() {
            return this.outcome;
        }

        public final ImageLoaded copy(Outcome outcome) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            return new ImageLoaded(outcome);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageLoaded) && this.outcome == ((ImageLoaded) other).outcome;
        }

        public final Outcome getOutcome() {
            return this.outcome;
        }

        public int hashCode() {
            return this.outcome.hashCode();
        }

        public String toString() {
            return "ImageLoaded(outcome=" + this.outcome + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ProductDetailsEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsEvent$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "FAILURE", "PLACEHOLDER_NO_URL", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Outcome {
        SUCCESS,
        FAILURE,
        PLACEHOLDER_NO_URL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    private ProductDetailsEvent() {
    }

    public /* synthetic */ ProductDetailsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
