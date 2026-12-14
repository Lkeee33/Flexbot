package com.amazon.rabbit.unifiedpickups.util;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerPickupProductInspectionDirective.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput;", "", "packagesRequiringInspection", "", "Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$PackageInspection;", "isBarcodeScanEnforced", "", "<init>", "(Ljava/util/List;Z)V", "getPackagesRequiringInspection", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "PackageInspection", "ProductBarcode", "AcceptableScanValue", "ScanValueType", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomerPickupProductInspectionDirectiveOutput {
    private final boolean isBarcodeScanEnforced;
    private final List<PackageInspection> packagesRequiringInspection;

    /* JADX INFO: compiled from: CustomerPickupProductInspectionDirective.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$AcceptableScanValue;", "", "type", "Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$ScanValueType;", "value", "", "<init>", "(Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$ScanValueType;Ljava/lang/String;)V", "getType", "()Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$ScanValueType;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AcceptableScanValue {
        private final ScanValueType type;
        private final String value;

        public AcceptableScanValue(ScanValueType type, String value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            this.type = type;
            this.value = value;
        }

        public static /* synthetic */ AcceptableScanValue copy$default(AcceptableScanValue acceptableScanValue, ScanValueType scanValueType, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanValueType = acceptableScanValue.type;
            }
            if ((i2 & 2) != 0) {
                str = acceptableScanValue.value;
            }
            return acceptableScanValue.copy(scanValueType, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanValueType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final AcceptableScanValue copy(ScanValueType type, String value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            return new AcceptableScanValue(type, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AcceptableScanValue)) {
                return false;
            }
            AcceptableScanValue acceptableScanValue = (AcceptableScanValue) other;
            return Intrinsics.areEqual(this.type, acceptableScanValue.type) && Intrinsics.areEqual(this.value, acceptableScanValue.value);
        }

        public final ScanValueType getType() {
            return this.type;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode() + (this.type.hashCode() * 31);
        }

        public String toString() {
            return "AcceptableScanValue(type=" + this.type + ", value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CustomerPickupProductInspectionDirective.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$PackageInspection;", "", "packageId", "", "products", "", "Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$ProductBarcode;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPackageId", "()Ljava/lang/String;", "getProducts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PackageInspection {
        private final String packageId;
        private final List<ProductBarcode> products;

        public PackageInspection(String packageId, List<ProductBarcode> products) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(products, "products");
            this.packageId = packageId;
            this.products = products;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PackageInspection copy$default(PackageInspection packageInspection, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = packageInspection.packageId;
            }
            if ((i2 & 2) != 0) {
                list = packageInspection.products;
            }
            return packageInspection.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageId() {
            return this.packageId;
        }

        public final List<ProductBarcode> component2() {
            return this.products;
        }

        public final PackageInspection copy(String packageId, List<ProductBarcode> products) {
            Intrinsics.checkNotNullParameter(packageId, "packageId");
            Intrinsics.checkNotNullParameter(products, "products");
            return new PackageInspection(packageId, products);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageInspection)) {
                return false;
            }
            PackageInspection packageInspection = (PackageInspection) other;
            return Intrinsics.areEqual(this.packageId, packageInspection.packageId) && Intrinsics.areEqual(this.products, packageInspection.products);
        }

        public final String getPackageId() {
            return this.packageId;
        }

        public final List<ProductBarcode> getProducts() {
            return this.products;
        }

        public int hashCode() {
            return this.products.hashCode() + (this.packageId.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("PackageInspection(packageId=", this.packageId, ", products=", CrashDetailKeys.CLOSED_PARENTHESIS, this.products);
        }
    }

    /* JADX INFO: compiled from: CustomerPickupProductInspectionDirective.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$ProductBarcode;", "", "productDescription", "", "acceptableScanValues", "", "Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$AcceptableScanValue;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getProductDescription", "()Ljava/lang/String;", "getAcceptableScanValues", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ProductBarcode {
        private final List<AcceptableScanValue> acceptableScanValues;
        private final String productDescription;

        public ProductBarcode(String productDescription, List<AcceptableScanValue> acceptableScanValues) {
            Intrinsics.checkNotNullParameter(productDescription, "productDescription");
            Intrinsics.checkNotNullParameter(acceptableScanValues, "acceptableScanValues");
            this.productDescription = productDescription;
            this.acceptableScanValues = acceptableScanValues;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductBarcode copy$default(ProductBarcode productBarcode, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = productBarcode.productDescription;
            }
            if ((i2 & 2) != 0) {
                list = productBarcode.acceptableScanValues;
            }
            return productBarcode.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProductDescription() {
            return this.productDescription;
        }

        public final List<AcceptableScanValue> component2() {
            return this.acceptableScanValues;
        }

        public final ProductBarcode copy(String productDescription, List<AcceptableScanValue> acceptableScanValues) {
            Intrinsics.checkNotNullParameter(productDescription, "productDescription");
            Intrinsics.checkNotNullParameter(acceptableScanValues, "acceptableScanValues");
            return new ProductBarcode(productDescription, acceptableScanValues);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductBarcode)) {
                return false;
            }
            ProductBarcode productBarcode = (ProductBarcode) other;
            return Intrinsics.areEqual(this.productDescription, productBarcode.productDescription) && Intrinsics.areEqual(this.acceptableScanValues, productBarcode.acceptableScanValues);
        }

        public final List<AcceptableScanValue> getAcceptableScanValues() {
            return this.acceptableScanValues;
        }

        public final String getProductDescription() {
            return this.productDescription;
        }

        public int hashCode() {
            return this.acceptableScanValues.hashCode() + (this.productDescription.hashCode() * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("ProductBarcode(productDescription=", this.productDescription, ", acceptableScanValues=", CrashDetailKeys.CLOSED_PARENTHESIS, this.acceptableScanValues);
        }
    }

    /* JADX INFO: compiled from: CustomerPickupProductInspectionDirective.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/util/CustomerPickupProductInspectionDirectiveOutput$ScanValueType;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanValueType {
        private final String id;

        public ScanValueType(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public static /* synthetic */ ScanValueType copy$default(ScanValueType scanValueType, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scanValueType.id;
            }
            return scanValueType.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final ScanValueType copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ScanValueType(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanValueType) && Intrinsics.areEqual(this.id, ((ScanValueType) other).id);
        }

        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ScanValueType(id=", this.id, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public CustomerPickupProductInspectionDirectiveOutput(List<PackageInspection> packagesRequiringInspection, boolean z2) {
        Intrinsics.checkNotNullParameter(packagesRequiringInspection, "packagesRequiringInspection");
        this.packagesRequiringInspection = packagesRequiringInspection;
        this.isBarcodeScanEnforced = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerPickupProductInspectionDirectiveOutput copy$default(CustomerPickupProductInspectionDirectiveOutput customerPickupProductInspectionDirectiveOutput, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = customerPickupProductInspectionDirectiveOutput.packagesRequiringInspection;
        }
        if ((i2 & 2) != 0) {
            z2 = customerPickupProductInspectionDirectiveOutput.isBarcodeScanEnforced;
        }
        return customerPickupProductInspectionDirectiveOutput.copy(list, z2);
    }

    public final List<PackageInspection> component1() {
        return this.packagesRequiringInspection;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsBarcodeScanEnforced() {
        return this.isBarcodeScanEnforced;
    }

    public final CustomerPickupProductInspectionDirectiveOutput copy(List<PackageInspection> packagesRequiringInspection, boolean isBarcodeScanEnforced) {
        Intrinsics.checkNotNullParameter(packagesRequiringInspection, "packagesRequiringInspection");
        return new CustomerPickupProductInspectionDirectiveOutput(packagesRequiringInspection, isBarcodeScanEnforced);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerPickupProductInspectionDirectiveOutput)) {
            return false;
        }
        CustomerPickupProductInspectionDirectiveOutput customerPickupProductInspectionDirectiveOutput = (CustomerPickupProductInspectionDirectiveOutput) other;
        return Intrinsics.areEqual(this.packagesRequiringInspection, customerPickupProductInspectionDirectiveOutput.packagesRequiringInspection) && this.isBarcodeScanEnforced == customerPickupProductInspectionDirectiveOutput.isBarcodeScanEnforced;
    }

    public final List<PackageInspection> getPackagesRequiringInspection() {
        return this.packagesRequiringInspection;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBarcodeScanEnforced) + (this.packagesRequiringInspection.hashCode() * 31);
    }

    public final boolean isBarcodeScanEnforced() {
        return this.isBarcodeScanEnforced;
    }

    public String toString() {
        return "CustomerPickupProductInspectionDirectiveOutput(packagesRequiringInspection=" + this.packagesRequiringInspection + ", isBarcodeScanEnforced=" + this.isBarcodeScanEnforced + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
