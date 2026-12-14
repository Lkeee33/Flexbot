package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.dto;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.Package;
import com.amazon.lastmile.itinerary.models.PackageSize;
import com.amazon.lastmile.itinerary.models.PackageType;
import com.amazon.rabbit.android.data.ptrs.model.LabelExtensionsKt;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.packages.TrToPackageConverterHelper;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServicesWorkflowDTOs.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/dto/ServicesPackageData;", "", "id", "", "scannableId", "sortAssistId", "packageType", "packageSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getScannableId", "getSortAssistId", "getPackageType", "getPackageSize", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServicesPackageData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final String packageSize;
    private final String packageType;
    private final String scannableId;
    private final String sortAssistId;

    /* JADX INFO: compiled from: ServicesWorkflowDTOs.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bJ\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/dto/ServicesPackageData$Companion;", "", "<init>", "()V", "fromPackage", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/dto/ServicesPackageData;", "packageModel", "Lcom/amazon/lastmile/itinerary/models/Package;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Package;", "fromTransportRequest", "tr", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ServicesPackageData fromPackage(Package packageModel) {
            Intrinsics.checkNotNullParameter(packageModel, "packageModel");
            String id = packageModel.getId();
            String scannableId = packageModel.getScannableId();
            String sortAssistId = packageModel.getSortAssistId();
            PackageType packageType = packageModel.getPackageType();
            String strName = packageType != null ? packageType.name() : null;
            PackageSize packageSize = packageModel.getPackageSize();
            return new ServicesPackageData(id, scannableId, sortAssistId, strName, packageSize != null ? packageSize.name() : null);
        }

        public final ServicesPackageData fromTransportRequest(TransportRequest tr) {
            Intrinsics.checkNotNullParameter(tr, "tr");
            Package r6 = TrToPackageConverterHelper.toPackage(tr);
            String transportRequestId = tr.getTransportRequestId();
            String scannableId = tr.getScannableId();
            String sortAssistId = LabelExtensionsKt.getSortAssistId(tr);
            PackageType packageType = r6.getPackageType();
            String strName = packageType != null ? packageType.name() : null;
            PackageSize packageSize = r6.getPackageSize();
            return new ServicesPackageData(transportRequestId, scannableId, sortAssistId, strName, packageSize != null ? packageSize.name() : null);
        }
    }

    public ServicesPackageData(String id, String scannableId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        this.id = id;
        this.scannableId = scannableId;
        this.sortAssistId = str;
        this.packageType = str2;
        this.packageSize = str3;
    }

    public static /* synthetic */ ServicesPackageData copy$default(ServicesPackageData servicesPackageData, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = servicesPackageData.id;
        }
        if ((i2 & 2) != 0) {
            str2 = servicesPackageData.scannableId;
        }
        if ((i2 & 4) != 0) {
            str3 = servicesPackageData.sortAssistId;
        }
        if ((i2 & 8) != 0) {
            str4 = servicesPackageData.packageType;
        }
        if ((i2 & 16) != 0) {
            str5 = servicesPackageData.packageSize;
        }
        String str6 = str5;
        String str7 = str3;
        return servicesPackageData.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSortAssistId() {
        return this.sortAssistId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPackageType() {
        return this.packageType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPackageSize() {
        return this.packageSize;
    }

    public final ServicesPackageData copy(String id, String scannableId, String sortAssistId, String packageType, String packageSize) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new ServicesPackageData(id, scannableId, sortAssistId, packageType, packageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesPackageData)) {
            return false;
        }
        ServicesPackageData servicesPackageData = (ServicesPackageData) other;
        return Intrinsics.areEqual(this.id, servicesPackageData.id) && Intrinsics.areEqual(this.scannableId, servicesPackageData.scannableId) && Intrinsics.areEqual(this.sortAssistId, servicesPackageData.sortAssistId) && Intrinsics.areEqual(this.packageType, servicesPackageData.packageType) && Intrinsics.areEqual(this.packageSize, servicesPackageData.packageSize);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPackageSize() {
        return this.packageSize;
    }

    public final String getPackageType() {
        return this.packageType;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final String getSortAssistId() {
        return this.sortAssistId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.scannableId);
        String str = this.sortAssistId;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.packageType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.packageSize;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.scannableId;
        String str3 = this.sortAssistId;
        String str4 = this.packageType;
        String str5 = this.packageSize;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ServicesPackageData(id=", str, ", scannableId=", str2, ", sortAssistId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", packageType=", str4, ", packageSize=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
