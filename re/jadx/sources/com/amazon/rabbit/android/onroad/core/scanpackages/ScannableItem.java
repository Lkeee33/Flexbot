package com.amazon.rabbit.android.onroad.core.scanpackages;

import com.amazon.lastmile.itinerary.models.Container;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.lastmile.itinerary.models.bundles.PackageBundle;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesConstants.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem;", "", "<init>", "()V", GlanceViewTracker.JSON_KEY_ITEM_ID, "", "getItemId", "()Ljava/lang/String;", "itemType", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItemType;", "getItemType", "()Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItemType;", "Package", "Bag", "ExtraHaulPickupPackage", "ChildItem", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$Bag;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$ChildItem;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$ExtraHaulPickupPackage;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$Package;", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScannableItem {

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$Bag;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem;", "container", "Lcom/amazon/lastmile/itinerary/models/Container;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Container;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Container;)V", "getContainer", "()Lcom/amazon/lastmile/itinerary/models/Container;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Bag extends ScannableItem {
        private final Container container;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bag(Container container) {
            super(null);
            Intrinsics.checkNotNullParameter(container, "container");
            this.container = container;
        }

        public static /* synthetic */ Bag copy$default(Bag bag, Container container, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                container = bag.container;
            }
            return bag.copy(container);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Container getContainer() {
            return this.container;
        }

        public final Bag copy(Container container) {
            Intrinsics.checkNotNullParameter(container, "container");
            return new Bag(container);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Bag) && Intrinsics.areEqual(this.container, ((Bag) other).container);
        }

        public final Container getContainer() {
            return this.container;
        }

        public int hashCode() {
            return this.container.hashCode();
        }

        public String toString() {
            return "Bag(container=" + this.container + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$ChildItem;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ChildItem extends ScannableItem {
        private final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChildItem(String label) {
            super(null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
        }

        public static /* synthetic */ ChildItem copy$default(ChildItem childItem, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = childItem.label;
            }
            return childItem.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final ChildItem copy(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new ChildItem(label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChildItem) && Intrinsics.areEqual(this.label, ((ChildItem) other).label);
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return this.label.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ChildItem(label=", this.label, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$ExtraHaulPickupPackage;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem;", "extraHaulPickupPackage", "Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupPackage;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/ExtraHaulPickupPackage;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupPackage;)V", "getExtraHaulPickupPackage", "()Lcom/amazon/lastmile/itinerary/models/ExtraHaulPickupPackage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExtraHaulPickupPackage extends ScannableItem {
        private final com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage extraHaulPickupPackage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExtraHaulPickupPackage(com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage extraHaulPickupPackage) {
            super(null);
            Intrinsics.checkNotNullParameter(extraHaulPickupPackage, "extraHaulPickupPackage");
            this.extraHaulPickupPackage = extraHaulPickupPackage;
        }

        public static /* synthetic */ ExtraHaulPickupPackage copy$default(ExtraHaulPickupPackage extraHaulPickupPackage, com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage extraHaulPickupPackage2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                extraHaulPickupPackage2 = extraHaulPickupPackage.extraHaulPickupPackage;
            }
            return extraHaulPickupPackage.copy(extraHaulPickupPackage2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage getExtraHaulPickupPackage() {
            return this.extraHaulPickupPackage;
        }

        public final ExtraHaulPickupPackage copy(com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage extraHaulPickupPackage) {
            Intrinsics.checkNotNullParameter(extraHaulPickupPackage, "extraHaulPickupPackage");
            return new ExtraHaulPickupPackage(extraHaulPickupPackage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExtraHaulPickupPackage) && Intrinsics.areEqual(this.extraHaulPickupPackage, ((ExtraHaulPickupPackage) other).extraHaulPickupPackage);
        }

        public final com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage getExtraHaulPickupPackage() {
            return this.extraHaulPickupPackage;
        }

        public int hashCode() {
            return this.extraHaulPickupPackage.hashCode();
        }

        public String toString() {
            return "ExtraHaulPickupPackage(extraHaulPickupPackage=" + this.extraHaulPickupPackage + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanPackagesConstants.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem$Package;", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScannableItem;", "fulfillmentBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;)V", "getFulfillmentBundle", "()Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Package extends ScannableItem {
        private final FulfillmentBundle fulfillmentBundle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Package(FulfillmentBundle fulfillmentBundle) {
            super(null);
            Intrinsics.checkNotNullParameter(fulfillmentBundle, "fulfillmentBundle");
            this.fulfillmentBundle = fulfillmentBundle;
        }

        public static /* synthetic */ Package copy$default(Package r0, FulfillmentBundle fulfillmentBundle, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fulfillmentBundle = r0.fulfillmentBundle;
            }
            return r0.copy(fulfillmentBundle);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FulfillmentBundle getFulfillmentBundle() {
            return this.fulfillmentBundle;
        }

        public final Package copy(FulfillmentBundle fulfillmentBundle) {
            Intrinsics.checkNotNullParameter(fulfillmentBundle, "fulfillmentBundle");
            return new Package(fulfillmentBundle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Package) && Intrinsics.areEqual(this.fulfillmentBundle, ((Package) other).fulfillmentBundle);
        }

        public final FulfillmentBundle getFulfillmentBundle() {
            return this.fulfillmentBundle;
        }

        public int hashCode() {
            return this.fulfillmentBundle.hashCode();
        }

        public String toString() {
            return "Package(fulfillmentBundle=" + this.fulfillmentBundle + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScannableItem() {
    }

    public /* synthetic */ ScannableItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String getItemId() {
        com.amazon.lastmile.itinerary.models.Package r0;
        String id;
        if (this instanceof Package) {
            Package r1 = (Package) this;
            PackageBundle packageBundle = r1.getFulfillmentBundle().getPackageBundle();
            return (packageBundle == null || (r0 = packageBundle.getPackage()) == null || (id = r0.getId()) == null) ? r1.getFulfillmentBundle().getFulfillment().getId() : id;
        }
        if (this instanceof Bag) {
            return ((Bag) this).getContainer().getId();
        }
        if (this instanceof ExtraHaulPickupPackage) {
            return ((ExtraHaulPickupPackage) this).getExtraHaulPickupPackage().getTrackingId();
        }
        if (this instanceof ChildItem) {
            return ((ChildItem) this).getLabel();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ScannableItemType getItemType() {
        if (!(this instanceof Package) && !(this instanceof Bag)) {
            if (this instanceof ExtraHaulPickupPackage) {
                return ScannableItemType.EXTRA_ITEM;
            }
            if (this instanceof ChildItem) {
                return ScannableItemType.CHILD_ITEM;
            }
            throw new NoWhenBranchMatchedException();
        }
        return ScannableItemType.ASSIGNED_ITEM;
    }
}
