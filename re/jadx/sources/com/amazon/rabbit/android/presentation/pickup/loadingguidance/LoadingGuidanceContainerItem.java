package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import a.F$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.widget.tree.ContainerItem;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\"\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b#J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÀ\u0003¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b'J\u000e\u0010(\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b)J\u0010\u0010*\u001a\u0004\u0018\u00010\nHÀ\u0003¢\u0006\u0002\b+J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b-JO\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u00065"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContainerItem;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceRowItem;", "sortZone", "", "trIDs", "", "startingStopNumber", "", "endingStopNumber", "item", "Lcom/amazon/rabbit/android/presentation/widget/tree/ContainerItem;", "routeCode", "<init>", "(Ljava/lang/String;Ljava/util/Set;IILcom/amazon/rabbit/android/presentation/widget/tree/ContainerItem;Ljava/lang/String;)V", "getSortZone$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "setSortZone$app_StandaloneDefaultPermProdRelease", "(Ljava/lang/String;)V", "getTrIDs$app_StandaloneDefaultPermProdRelease", "()Ljava/util/Set;", "setTrIDs$app_StandaloneDefaultPermProdRelease", "(Ljava/util/Set;)V", "getStartingStopNumber$app_StandaloneDefaultPermProdRelease", "()I", "setStartingStopNumber$app_StandaloneDefaultPermProdRelease", "(I)V", "getEndingStopNumber$app_StandaloneDefaultPermProdRelease", "setEndingStopNumber$app_StandaloneDefaultPermProdRelease", "getItem$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/presentation/widget/tree/ContainerItem;", "setItem$app_StandaloneDefaultPermProdRelease", "(Lcom/amazon/rabbit/android/presentation/widget/tree/ContainerItem;)V", "getRouteCode$app_StandaloneDefaultPermProdRelease", "setRouteCode$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "component4", "component4$app_StandaloneDefaultPermProdRelease", "component5", "component5$app_StandaloneDefaultPermProdRelease", "component6", "component6$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceContainerItem extends LoadingGuidanceRowItem {
    public static final int $stable = 8;
    private int endingStopNumber;
    private ContainerItem item;
    private String routeCode;
    private String sortZone;
    private int startingStopNumber;
    private Set<String> trIDs;

    public LoadingGuidanceContainerItem() {
        this(null, null, 0, 0, null, null, 63, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingGuidanceContainerItem(String sortZone, Set<String> trIDs, int i2, int i3, ContainerItem containerItem, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(sortZone, "sortZone");
        Intrinsics.checkNotNullParameter(trIDs, "trIDs");
        this.sortZone = sortZone;
        this.trIDs = trIDs;
        this.startingStopNumber = i2;
        this.endingStopNumber = i3;
        this.item = containerItem;
        this.routeCode = str;
    }

    public /* synthetic */ LoadingGuidanceContainerItem(String str, Set set, int i2, int i3, ContainerItem containerItem, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? new LinkedHashSet() : set, (i4 & 4) != 0 ? Integer.MAX_VALUE : i2, (i4 & 8) != 0 ? Integer.MIN_VALUE : i3, (i4 & 16) != 0 ? null : containerItem, (i4 & 32) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadingGuidanceContainerItem copy$default(LoadingGuidanceContainerItem loadingGuidanceContainerItem, String str, Set set, int i2, int i3, ContainerItem containerItem, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = loadingGuidanceContainerItem.sortZone;
        }
        if ((i4 & 2) != 0) {
            set = loadingGuidanceContainerItem.trIDs;
        }
        if ((i4 & 4) != 0) {
            i2 = loadingGuidanceContainerItem.startingStopNumber;
        }
        if ((i4 & 8) != 0) {
            i3 = loadingGuidanceContainerItem.endingStopNumber;
        }
        if ((i4 & 16) != 0) {
            containerItem = loadingGuidanceContainerItem.item;
        }
        if ((i4 & 32) != 0) {
            str2 = loadingGuidanceContainerItem.routeCode;
        }
        ContainerItem containerItem2 = containerItem;
        String str3 = str2;
        return loadingGuidanceContainerItem.copy(str, set, i2, i3, containerItem2, str3);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getSortZone() {
        return this.sortZone;
    }

    public final Set<String> component2$app_StandaloneDefaultPermProdRelease() {
        return this.trIDs;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getStartingStopNumber() {
        return this.startingStopNumber;
    }

    /* JADX INFO: renamed from: component4$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getEndingStopNumber() {
        return this.endingStopNumber;
    }

    /* JADX INFO: renamed from: component5$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final ContainerItem getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component6$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getRouteCode() {
        return this.routeCode;
    }

    public final LoadingGuidanceContainerItem copy(String sortZone, Set<String> trIDs, int startingStopNumber, int endingStopNumber, ContainerItem item, String routeCode) {
        Intrinsics.checkNotNullParameter(sortZone, "sortZone");
        Intrinsics.checkNotNullParameter(trIDs, "trIDs");
        return new LoadingGuidanceContainerItem(sortZone, trIDs, startingStopNumber, endingStopNumber, item, routeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceContainerItem)) {
            return false;
        }
        LoadingGuidanceContainerItem loadingGuidanceContainerItem = (LoadingGuidanceContainerItem) other;
        return Intrinsics.areEqual(this.sortZone, loadingGuidanceContainerItem.sortZone) && Intrinsics.areEqual(this.trIDs, loadingGuidanceContainerItem.trIDs) && this.startingStopNumber == loadingGuidanceContainerItem.startingStopNumber && this.endingStopNumber == loadingGuidanceContainerItem.endingStopNumber && Intrinsics.areEqual(this.item, loadingGuidanceContainerItem.item) && Intrinsics.areEqual(this.routeCode, loadingGuidanceContainerItem.routeCode);
    }

    public final int getEndingStopNumber$app_StandaloneDefaultPermProdRelease() {
        return this.endingStopNumber;
    }

    public final ContainerItem getItem$app_StandaloneDefaultPermProdRelease() {
        return this.item;
    }

    public final String getRouteCode$app_StandaloneDefaultPermProdRelease() {
        return this.routeCode;
    }

    public final String getSortZone$app_StandaloneDefaultPermProdRelease() {
        return this.sortZone;
    }

    public final int getStartingStopNumber$app_StandaloneDefaultPermProdRelease() {
        return this.startingStopNumber;
    }

    public final Set<String> getTrIDs$app_StandaloneDefaultPermProdRelease() {
        return this.trIDs;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.endingStopNumber, F$$ExternalSyntheticOutline0.m(this.startingStopNumber, FtsTableInfo$$ExternalSyntheticOutline0.m(this.trIDs, this.sortZone.hashCode() * 31, 31), 31), 31);
        ContainerItem containerItem = this.item;
        int iHashCode = (iM + (containerItem == null ? 0 : containerItem.hashCode())) * 31;
        String str = this.routeCode;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setEndingStopNumber$app_StandaloneDefaultPermProdRelease(int i2) {
        this.endingStopNumber = i2;
    }

    public final void setItem$app_StandaloneDefaultPermProdRelease(ContainerItem containerItem) {
        this.item = containerItem;
    }

    public final void setRouteCode$app_StandaloneDefaultPermProdRelease(String str) {
        this.routeCode = str;
    }

    public final void setSortZone$app_StandaloneDefaultPermProdRelease(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sortZone = str;
    }

    public final void setStartingStopNumber$app_StandaloneDefaultPermProdRelease(int i2) {
        this.startingStopNumber = i2;
    }

    public final void setTrIDs$app_StandaloneDefaultPermProdRelease(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.trIDs = set;
    }

    public String toString() {
        String str = this.sortZone;
        Set<String> set = this.trIDs;
        int i2 = this.startingStopNumber;
        int i3 = this.endingStopNumber;
        ContainerItem containerItem = this.item;
        String str2 = this.routeCode;
        StringBuilder sb = new StringBuilder("LoadingGuidanceContainerItem(sortZone=");
        sb.append(str);
        sb.append(", trIDs=");
        sb.append(set);
        sb.append(", startingStopNumber=");
        MetricSchema$$ExternalSyntheticOutline1.m(i2, i3, ", endingStopNumber=", ", item=", sb);
        sb.append(containerItem);
        sb.append(", routeCode=");
        sb.append(str2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
