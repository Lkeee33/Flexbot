package com.amazon.rabbit.android.data.packagescan;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.data.scan.ScanContextType;
import com.amazon.rabbit.android.data.scan.ScanMetaDataKey;
import com.amazon.rabbit.android.data.tree.ScanTreeType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageScanConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011Bg\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010 \u001a\u00020!J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003Ju\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fHÆ\u0001J\u0014\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001c¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/data/packagescan/PackageScanConfiguration;", "", "primaryStopId", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "taskConvertedTrIds", "scannableKeysInOrder", "Lcom/amazon/rabbit/android/data/scan/ScanMetaDataKey;", "viewType", "Lcom/amazon/rabbit/android/data/tree/ScanTreeType;", "allowAdditionalPickupScans", "", "scanContextType", "Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "enableScanWithShipperPackageEnrichment", "isContainerPickupFlow", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/amazon/rabbit/android/data/tree/ScanTreeType;ZLcom/amazon/rabbit/android/data/scan/ScanContextType;ZZ)V", "getPrimaryStopId", "()Ljava/lang/String;", "getTrIds", "()Ljava/util/List;", "getTaskConvertedTrIds", "getScannableKeysInOrder", "getViewType", "()Lcom/amazon/rabbit/android/data/tree/ScanTreeType;", "getAllowAdditionalPickupScans", "()Z", "getScanContextType", "()Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "getEnableScanWithShipperPackageEnrichment", "toIntent", "Landroid/content/Intent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageScanConfiguration {
    private final boolean allowAdditionalPickupScans;
    private final boolean enableScanWithShipperPackageEnrichment;
    private final boolean isContainerPickupFlow;
    private final String primaryStopId;
    private final ScanContextType scanContextType;
    private final List<ScanMetaDataKey> scannableKeysInOrder;
    private final List<String> taskConvertedTrIds;
    private final List<String> trIds;
    private final ScanTreeType viewType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PackageScanConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/data/packagescan/PackageScanConfiguration$Companion;", "", "<init>", "()V", "fromIntent", "Lcom/amazon/rabbit/android/data/packagescan/PackageScanConfiguration;", "intent", "Landroid/content/Intent;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PackageScanConfiguration fromIntent(Intent intent) throws IllegalArgumentException {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (!intent.hasExtra("com.amazon.rabbit.intent.extra.STOP_ID") || !intent.hasExtra(OnRoadExtras.TR_IDS) || !intent.hasExtra(OnRoadExtras.TASK_CONVERTED_TR_IDS) || !intent.hasExtra(OnRoadExtras.SCANNABLE_KEYS) || !intent.hasExtra(OnRoadExtras.VIEW_TYPE) || !intent.hasExtra(OnRoadExtras.SCAN_CONTEXT_TYPE) || !intent.hasExtra(OnRoadExtras.ENABLE_SCAN_WITH_SHIPPER_PACKAGE_ENRICHMENT) || !intent.hasExtra(OnRoadExtras.ENABLE_SCAN_WITH_CONTAINER_PICKUP)) {
                throw new IllegalArgumentException("Intent does not contains sufficient extra fields to generate PackageScanConfiguration");
            }
            String stringExtra = intent.getStringExtra("com.amazon.rabbit.intent.extra.STOP_ID");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String str = stringExtra;
            List stringArrayListExtra = intent.getStringArrayListExtra(OnRoadExtras.TR_IDS);
            if (stringArrayListExtra == null) {
                stringArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
            }
            List list = stringArrayListExtra;
            List stringArrayListExtra2 = intent.getStringArrayListExtra(OnRoadExtras.TASK_CONVERTED_TR_IDS);
            if (stringArrayListExtra2 == null) {
                stringArrayListExtra2 = CollectionsKt__CollectionsKt.emptyList();
            }
            List list2 = stringArrayListExtra2;
            ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra(OnRoadExtras.SCANNABLE_KEYS);
            if (stringArrayListExtra3 != null) {
                listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stringArrayListExtra3, 10));
                for (String str2 : stringArrayListExtra3) {
                    Intrinsics.checkNotNull(str2);
                    listEmptyList.add(ScanMetaDataKey.valueOf(str2));
                }
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List list3 = listEmptyList;
            String stringExtra2 = intent.getStringExtra(OnRoadExtras.VIEW_TYPE);
            if (stringExtra2 == null) {
                stringExtra2 = ScanTreeType.CONTAINER_FIRST.toString();
            }
            ScanTreeType scanTreeTypeValueOf = ScanTreeType.valueOf(stringExtra2);
            boolean booleanExtra = intent.getBooleanExtra(OnRoadExtras.ALLOW_ADDITIONAL_SCANS, false);
            String stringExtra3 = intent.getStringExtra(OnRoadExtras.SCAN_CONTEXT_TYPE);
            if (stringExtra3 == null) {
                stringExtra3 = ScanContextType.PACKAGE_DELIVERY_SCAN.toString();
            }
            return new PackageScanConfiguration(str, list, list2, list3, scanTreeTypeValueOf, booleanExtra, ScanContextType.valueOf(stringExtra3), intent.getBooleanExtra(OnRoadExtras.ENABLE_SCAN_WITH_SHIPPER_PACKAGE_ENRICHMENT, false), intent.getBooleanExtra(OnRoadExtras.ENABLE_SCAN_WITH_CONTAINER_PICKUP, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackageScanConfiguration(String primaryStopId, List<String> trIds, List<String> taskConvertedTrIds, List<? extends ScanMetaDataKey> scannableKeysInOrder, ScanTreeType viewType, boolean z2, ScanContextType scanContextType, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(primaryStopId, "primaryStopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(scannableKeysInOrder, "scannableKeysInOrder");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(scanContextType, "scanContextType");
        this.primaryStopId = primaryStopId;
        this.trIds = trIds;
        this.taskConvertedTrIds = taskConvertedTrIds;
        this.scannableKeysInOrder = scannableKeysInOrder;
        this.viewType = viewType;
        this.allowAdditionalPickupScans = z2;
        this.scanContextType = scanContextType;
        this.enableScanWithShipperPackageEnrichment = z3;
        this.isContainerPickupFlow = z4;
    }

    public /* synthetic */ PackageScanConfiguration(String str, List list, List list2, List list3, ScanTreeType scanTreeType, boolean z2, ScanContextType scanContextType, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, list2, list3, scanTreeType, z2, scanContextType, (i2 & 128) != 0 ? false : z3, (i2 & 256) != 0 ? false : z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackageScanConfiguration copy$default(PackageScanConfiguration packageScanConfiguration, String str, List list, List list2, List list3, ScanTreeType scanTreeType, boolean z2, ScanContextType scanContextType, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packageScanConfiguration.primaryStopId;
        }
        if ((i2 & 2) != 0) {
            list = packageScanConfiguration.trIds;
        }
        if ((i2 & 4) != 0) {
            list2 = packageScanConfiguration.taskConvertedTrIds;
        }
        if ((i2 & 8) != 0) {
            list3 = packageScanConfiguration.scannableKeysInOrder;
        }
        if ((i2 & 16) != 0) {
            scanTreeType = packageScanConfiguration.viewType;
        }
        if ((i2 & 32) != 0) {
            z2 = packageScanConfiguration.allowAdditionalPickupScans;
        }
        if ((i2 & 64) != 0) {
            scanContextType = packageScanConfiguration.scanContextType;
        }
        if ((i2 & 128) != 0) {
            z3 = packageScanConfiguration.enableScanWithShipperPackageEnrichment;
        }
        if ((i2 & 256) != 0) {
            z4 = packageScanConfiguration.isContainerPickupFlow;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z2;
        ScanContextType scanContextType2 = scanContextType;
        ScanTreeType scanTreeType2 = scanTreeType;
        List list4 = list2;
        return packageScanConfiguration.copy(str, list, list4, list3, scanTreeType2, z7, scanContextType2, z5, z6);
    }

    @JvmStatic
    public static final PackageScanConfiguration fromIntent(Intent intent) throws IllegalArgumentException {
        return INSTANCE.fromIntent(intent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryStopId() {
        return this.primaryStopId;
    }

    public final List<String> component2() {
        return this.trIds;
    }

    public final List<String> component3() {
        return this.taskConvertedTrIds;
    }

    public final List<ScanMetaDataKey> component4() {
        return this.scannableKeysInOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScanTreeType getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAllowAdditionalPickupScans() {
        return this.allowAdditionalPickupScans;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ScanContextType getScanContextType() {
        return this.scanContextType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getEnableScanWithShipperPackageEnrichment() {
        return this.enableScanWithShipperPackageEnrichment;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsContainerPickupFlow() {
        return this.isContainerPickupFlow;
    }

    public final PackageScanConfiguration copy(String primaryStopId, List<String> trIds, List<String> taskConvertedTrIds, List<? extends ScanMetaDataKey> scannableKeysInOrder, ScanTreeType viewType, boolean allowAdditionalPickupScans, ScanContextType scanContextType, boolean enableScanWithShipperPackageEnrichment, boolean isContainerPickupFlow) {
        Intrinsics.checkNotNullParameter(primaryStopId, "primaryStopId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(scannableKeysInOrder, "scannableKeysInOrder");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(scanContextType, "scanContextType");
        return new PackageScanConfiguration(primaryStopId, trIds, taskConvertedTrIds, scannableKeysInOrder, viewType, allowAdditionalPickupScans, scanContextType, enableScanWithShipperPackageEnrichment, isContainerPickupFlow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageScanConfiguration)) {
            return false;
        }
        PackageScanConfiguration packageScanConfiguration = (PackageScanConfiguration) other;
        return Intrinsics.areEqual(this.primaryStopId, packageScanConfiguration.primaryStopId) && Intrinsics.areEqual(this.trIds, packageScanConfiguration.trIds) && Intrinsics.areEqual(this.taskConvertedTrIds, packageScanConfiguration.taskConvertedTrIds) && Intrinsics.areEqual(this.scannableKeysInOrder, packageScanConfiguration.scannableKeysInOrder) && this.viewType == packageScanConfiguration.viewType && this.allowAdditionalPickupScans == packageScanConfiguration.allowAdditionalPickupScans && this.scanContextType == packageScanConfiguration.scanContextType && this.enableScanWithShipperPackageEnrichment == packageScanConfiguration.enableScanWithShipperPackageEnrichment && this.isContainerPickupFlow == packageScanConfiguration.isContainerPickupFlow;
    }

    public final boolean getAllowAdditionalPickupScans() {
        return this.allowAdditionalPickupScans;
    }

    public final boolean getEnableScanWithShipperPackageEnrichment() {
        return this.enableScanWithShipperPackageEnrichment;
    }

    public final String getPrimaryStopId() {
        return this.primaryStopId;
    }

    public final ScanContextType getScanContextType() {
        return this.scanContextType;
    }

    public final List<ScanMetaDataKey> getScannableKeysInOrder() {
        return this.scannableKeysInOrder;
    }

    public final List<String> getTaskConvertedTrIds() {
        return this.taskConvertedTrIds;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public final ScanTreeType getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isContainerPickupFlow) + J$$ExternalSyntheticOutline0.m((this.scanContextType.hashCode() + J$$ExternalSyntheticOutline0.m((this.viewType.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.primaryStopId.hashCode() * 31, 31, this.trIds), 31, this.taskConvertedTrIds), 31, this.scannableKeysInOrder)) * 31, 31, this.allowAdditionalPickupScans)) * 31, 31, this.enableScanWithShipperPackageEnrichment);
    }

    public final boolean isContainerPickupFlow() {
        return this.isContainerPickupFlow;
    }

    public final Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtra("com.amazon.rabbit.intent.extra.STOP_ID", this.primaryStopId);
        intent.putStringArrayListExtra(OnRoadExtras.TR_IDS, new ArrayList<>(this.trIds));
        intent.putStringArrayListExtra(OnRoadExtras.TASK_CONVERTED_TR_IDS, new ArrayList<>(this.taskConvertedTrIds));
        List<ScanMetaDataKey> list = this.scannableKeysInOrder;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScanMetaDataKey) it.next()).toString());
        }
        intent.putStringArrayListExtra(OnRoadExtras.SCANNABLE_KEYS, new ArrayList<>(arrayList));
        intent.putExtra(OnRoadExtras.VIEW_TYPE, this.viewType.toString());
        intent.putExtra(OnRoadExtras.ALLOW_ADDITIONAL_SCANS, this.allowAdditionalPickupScans);
        intent.putExtra(OnRoadExtras.SCAN_CONTEXT_TYPE, this.scanContextType.toString());
        intent.putExtra(OnRoadExtras.ENABLE_SCAN_WITH_SHIPPER_PACKAGE_ENRICHMENT, this.enableScanWithShipperPackageEnrichment);
        intent.putExtra(OnRoadExtras.ENABLE_SCAN_WITH_CONTAINER_PICKUP, this.isContainerPickupFlow);
        return intent;
    }

    public String toString() {
        String str = this.primaryStopId;
        List<String> list = this.trIds;
        List<String> list2 = this.taskConvertedTrIds;
        List<ScanMetaDataKey> list3 = this.scannableKeysInOrder;
        ScanTreeType scanTreeType = this.viewType;
        boolean z2 = this.allowAdditionalPickupScans;
        ScanContextType scanContextType = this.scanContextType;
        boolean z3 = this.enableScanWithShipperPackageEnrichment;
        boolean z4 = this.isContainerPickupFlow;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("PackageScanConfiguration(primaryStopId=", str, ", trIds=", ", taskConvertedTrIds=", list);
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sbM, list2, ", scannableKeysInOrder=", list3, ", viewType=");
        sbM.append(scanTreeType);
        sbM.append(", allowAdditionalPickupScans=");
        sbM.append(z2);
        sbM.append(", scanContextType=");
        sbM.append(scanContextType);
        sbM.append(", enableScanWithShipperPackageEnrichment=");
        sbM.append(z3);
        sbM.append(", isContainerPickupFlow=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
