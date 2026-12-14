package com.amazon.rabbit.android.forwardnode.presentation.pickupsummary;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.android.forwardnode.data.pickup.MMotPickupContainer;
import com.amazon.rabbit.android.forwardnode.data.pickup.MMotPickupPackage;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JS\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/pickupsummary/PickupSummaryContract;", "", "title", "", "header", "subHeader", "primaryButtonText", "containers", "", "Lcom/amazon/rabbit/android/forwardnode/data/pickup/MMotPickupContainer;", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, "Lcom/amazon/rabbit/android/forwardnode/data/pickup/MMotPickupPackage;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getHeader", "getSubHeader", "getPrimaryButtonText", "getContainers", "()Ljava/util/List;", "getPackages", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupSummaryContract {
    private final List<MMotPickupContainer> containers;
    private final String header;
    private final List<MMotPickupPackage> packages;
    private final String primaryButtonText;
    private final String subHeader;
    private final String title;

    public PickupSummaryContract(String title, String header, String str, String primaryButtonText, List<MMotPickupContainer> containers, List<MMotPickupPackage> packages) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(containers, "containers");
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.title = title;
        this.header = header;
        this.subHeader = str;
        this.primaryButtonText = primaryButtonText;
        this.containers = containers;
        this.packages = packages;
    }

    public /* synthetic */ PickupSummaryContract(String str, String str2, String str3, String str4, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupSummaryContract copy$default(PickupSummaryContract pickupSummaryContract, String str, String str2, String str3, String str4, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pickupSummaryContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = pickupSummaryContract.header;
        }
        if ((i2 & 4) != 0) {
            str3 = pickupSummaryContract.subHeader;
        }
        if ((i2 & 8) != 0) {
            str4 = pickupSummaryContract.primaryButtonText;
        }
        if ((i2 & 16) != 0) {
            list = pickupSummaryContract.containers;
        }
        if ((i2 & 32) != 0) {
            list2 = pickupSummaryContract.packages;
        }
        List list3 = list;
        List list4 = list2;
        return pickupSummaryContract.copy(str, str2, str3, str4, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubHeader() {
        return this.subHeader;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final List<MMotPickupContainer> component5() {
        return this.containers;
    }

    public final List<MMotPickupPackage> component6() {
        return this.packages;
    }

    public final PickupSummaryContract copy(String title, String header, String subHeader, String primaryButtonText, List<MMotPickupContainer> containers, List<MMotPickupPackage> packages) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        Intrinsics.checkNotNullParameter(containers, "containers");
        Intrinsics.checkNotNullParameter(packages, "packages");
        return new PickupSummaryContract(title, header, subHeader, primaryButtonText, containers, packages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupSummaryContract)) {
            return false;
        }
        PickupSummaryContract pickupSummaryContract = (PickupSummaryContract) other;
        return Intrinsics.areEqual(this.title, pickupSummaryContract.title) && Intrinsics.areEqual(this.header, pickupSummaryContract.header) && Intrinsics.areEqual(this.subHeader, pickupSummaryContract.subHeader) && Intrinsics.areEqual(this.primaryButtonText, pickupSummaryContract.primaryButtonText) && Intrinsics.areEqual(this.containers, pickupSummaryContract.containers) && Intrinsics.areEqual(this.packages, pickupSummaryContract.packages);
    }

    public final List<MMotPickupContainer> getContainers() {
        return this.containers;
    }

    public final String getHeader() {
        return this.header;
    }

    public final List<MMotPickupPackage> getPackages() {
        return this.packages;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSubHeader() {
        return this.subHeader;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.header);
        String str = this.subHeader;
        return this.packages.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.primaryButtonText), 31, this.containers);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.header;
        String str3 = this.subHeader;
        String str4 = this.primaryButtonText;
        List<MMotPickupContainer> list = this.containers;
        List<MMotPickupPackage> list2 = this.packages;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PickupSummaryContract(title=", str, ", header=", str2, ", subHeader=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", primaryButtonText=", str4, ", containers=");
        return ArraySet$$ExternalSyntheticOutline0.m(sbM, list, ", packages=", list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
