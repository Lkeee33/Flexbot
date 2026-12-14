package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.selectwaste;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastereturntostation.WADMGetMinimalContainerResponse;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWasteContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteContract;", "", "title", "", "containerInfo", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "primaryButtonTitle", "storedWasteOrders", "", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/selectwaste/SelectWasteOrder;", "toStoreWasteOrders", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getContainerInfo", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "getPrimaryButtonTitle", "getStoredWasteOrders", "()Ljava/util/List;", "getToStoreWasteOrders", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectWasteContract {
    private final WADMGetMinimalContainerResponse containerInfo;
    private final String primaryButtonTitle;
    private final List<SelectWasteOrder> storedWasteOrders;
    private final String title;
    private final List<SelectWasteOrder> toStoreWasteOrders;

    public SelectWasteContract(String title, WADMGetMinimalContainerResponse containerInfo, String primaryButtonTitle, List<SelectWasteOrder> storedWasteOrders, List<SelectWasteOrder> toStoreWasteOrders) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(containerInfo, "containerInfo");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(storedWasteOrders, "storedWasteOrders");
        Intrinsics.checkNotNullParameter(toStoreWasteOrders, "toStoreWasteOrders");
        this.title = title;
        this.containerInfo = containerInfo;
        this.primaryButtonTitle = primaryButtonTitle;
        this.storedWasteOrders = storedWasteOrders;
        this.toStoreWasteOrders = toStoreWasteOrders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectWasteContract copy$default(SelectWasteContract selectWasteContract, String str, WADMGetMinimalContainerResponse wADMGetMinimalContainerResponse, String str2, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectWasteContract.title;
        }
        if ((i2 & 2) != 0) {
            wADMGetMinimalContainerResponse = selectWasteContract.containerInfo;
        }
        if ((i2 & 4) != 0) {
            str2 = selectWasteContract.primaryButtonTitle;
        }
        if ((i2 & 8) != 0) {
            list = selectWasteContract.storedWasteOrders;
        }
        if ((i2 & 16) != 0) {
            list2 = selectWasteContract.toStoreWasteOrders;
        }
        List list3 = list2;
        String str3 = str2;
        return selectWasteContract.copy(str, wADMGetMinimalContainerResponse, str3, list, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WADMGetMinimalContainerResponse getContainerInfo() {
        return this.containerInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final List<SelectWasteOrder> component4() {
        return this.storedWasteOrders;
    }

    public final List<SelectWasteOrder> component5() {
        return this.toStoreWasteOrders;
    }

    public final SelectWasteContract copy(String title, WADMGetMinimalContainerResponse containerInfo, String primaryButtonTitle, List<SelectWasteOrder> storedWasteOrders, List<SelectWasteOrder> toStoreWasteOrders) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(containerInfo, "containerInfo");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(storedWasteOrders, "storedWasteOrders");
        Intrinsics.checkNotNullParameter(toStoreWasteOrders, "toStoreWasteOrders");
        return new SelectWasteContract(title, containerInfo, primaryButtonTitle, storedWasteOrders, toStoreWasteOrders);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWasteContract)) {
            return false;
        }
        SelectWasteContract selectWasteContract = (SelectWasteContract) other;
        return Intrinsics.areEqual(this.title, selectWasteContract.title) && Intrinsics.areEqual(this.containerInfo, selectWasteContract.containerInfo) && Intrinsics.areEqual(this.primaryButtonTitle, selectWasteContract.primaryButtonTitle) && Intrinsics.areEqual(this.storedWasteOrders, selectWasteContract.storedWasteOrders) && Intrinsics.areEqual(this.toStoreWasteOrders, selectWasteContract.toStoreWasteOrders);
    }

    public final WADMGetMinimalContainerResponse getContainerInfo() {
        return this.containerInfo;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final List<SelectWasteOrder> getStoredWasteOrders() {
        return this.storedWasteOrders;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<SelectWasteOrder> getToStoreWasteOrders() {
        return this.toStoreWasteOrders;
    }

    public int hashCode() {
        return this.toStoreWasteOrders.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.containerInfo.hashCode() + (this.title.hashCode() * 31)) * 31, 31, this.primaryButtonTitle), 31, this.storedWasteOrders);
    }

    public String toString() {
        String str = this.title;
        WADMGetMinimalContainerResponse wADMGetMinimalContainerResponse = this.containerInfo;
        String str2 = this.primaryButtonTitle;
        List<SelectWasteOrder> list = this.storedWasteOrders;
        List<SelectWasteOrder> list2 = this.toStoreWasteOrders;
        StringBuilder sb = new StringBuilder("SelectWasteContract(title=");
        sb.append(str);
        sb.append(", containerInfo=");
        sb.append(wADMGetMinimalContainerResponse);
        sb.append(", primaryButtonTitle=");
        D$$ExternalSyntheticOutline1.m(str2, ", storedWasteOrders=", ", toStoreWasteOrders=", sb, list);
        return D$$ExternalSyntheticOutline0.m(sb, list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
