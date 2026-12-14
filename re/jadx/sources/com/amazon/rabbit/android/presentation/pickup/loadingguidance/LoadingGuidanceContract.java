package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import a.J$$ExternalSyntheticOutline0;
import androidx.annotation.StringRes;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.forwardnode.api.data.dispatch.DispatchRoute;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u0011HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0001J\u0014\u00100\u001a\u00020\u00052\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00103\u001a\u00020\fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceContract;", "", "title", "", "anyDispatchStops", "", "areAllCartsScanned", "isSortedByAscending", "isCartLoadingGuidance", "hasUnstagedCarts", "scannableIdToDispatchRouteMap", "", "", "Lcom/amazon/rabbit/android/forwardnode/api/data/dispatch/DispatchRoute;", "cartIds", "", "routeCoverageCounts", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/RouteCoverageCounts;", "items", "", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceRowItem;", "<init>", "(IZZZZZLjava/util/Map;Ljava/util/Set;Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/RouteCoverageCounts;Ljava/util/List;)V", "getTitle", "()I", "getAnyDispatchStops", "()Z", "getAreAllCartsScanned", "getHasUnstagedCarts", "getScannableIdToDispatchRouteMap", "()Ljava/util/Map;", "getCartIds", "()Ljava/util/Set;", "getRouteCoverageCounts", "()Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/RouteCoverageCounts;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LoadingGuidanceContract {
    public static final int $stable = 8;
    private final boolean anyDispatchStops;
    private final boolean areAllCartsScanned;
    private final Set<String> cartIds;
    private final boolean hasUnstagedCarts;
    private final boolean isCartLoadingGuidance;
    private final boolean isSortedByAscending;
    private final List<LoadingGuidanceRowItem> items;
    private final RouteCoverageCounts routeCoverageCounts;
    private final Map<String, DispatchRoute> scannableIdToDispatchRouteMap;
    private final int title;

    public LoadingGuidanceContract(@StringRes int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Map<String, DispatchRoute> scannableIdToDispatchRouteMap, Set<String> cartIds, RouteCoverageCounts routeCoverageCounts, List<LoadingGuidanceRowItem> items) {
        Intrinsics.checkNotNullParameter(scannableIdToDispatchRouteMap, "scannableIdToDispatchRouteMap");
        Intrinsics.checkNotNullParameter(cartIds, "cartIds");
        Intrinsics.checkNotNullParameter(routeCoverageCounts, "routeCoverageCounts");
        Intrinsics.checkNotNullParameter(items, "items");
        this.title = i2;
        this.anyDispatchStops = z2;
        this.areAllCartsScanned = z3;
        this.isSortedByAscending = z4;
        this.isCartLoadingGuidance = z5;
        this.hasUnstagedCarts = z6;
        this.scannableIdToDispatchRouteMap = scannableIdToDispatchRouteMap;
        this.cartIds = cartIds;
        this.routeCoverageCounts = routeCoverageCounts;
        this.items = items;
    }

    public /* synthetic */ LoadingGuidanceContract(int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Map map, Set set, RouteCoverageCounts routeCoverageCounts, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, z2, z3, z4, z5, (i3 & 32) != 0 ? false : z6, (i3 & 64) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i3 & 128) != 0 ? new LinkedHashSet() : set, (i3 & 256) != 0 ? new RouteCoverageCounts(0, 0, 0, 0, 15, null) : routeCoverageCounts, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadingGuidanceContract copy$default(LoadingGuidanceContract loadingGuidanceContract, int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Map map, Set set, RouteCoverageCounts routeCoverageCounts, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = loadingGuidanceContract.title;
        }
        if ((i3 & 2) != 0) {
            z2 = loadingGuidanceContract.anyDispatchStops;
        }
        if ((i3 & 4) != 0) {
            z3 = loadingGuidanceContract.areAllCartsScanned;
        }
        if ((i3 & 8) != 0) {
            z4 = loadingGuidanceContract.isSortedByAscending;
        }
        if ((i3 & 16) != 0) {
            z5 = loadingGuidanceContract.isCartLoadingGuidance;
        }
        if ((i3 & 32) != 0) {
            z6 = loadingGuidanceContract.hasUnstagedCarts;
        }
        if ((i3 & 64) != 0) {
            map = loadingGuidanceContract.scannableIdToDispatchRouteMap;
        }
        if ((i3 & 128) != 0) {
            set = loadingGuidanceContract.cartIds;
        }
        if ((i3 & 256) != 0) {
            routeCoverageCounts = loadingGuidanceContract.routeCoverageCounts;
        }
        if ((i3 & 512) != 0) {
            list = loadingGuidanceContract.items;
        }
        RouteCoverageCounts routeCoverageCounts2 = routeCoverageCounts;
        List list2 = list;
        Map map2 = map;
        Set set2 = set;
        boolean z7 = z5;
        boolean z8 = z6;
        return loadingGuidanceContract.copy(i2, z2, z3, z4, z7, z8, map2, set2, routeCoverageCounts2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    public final List<LoadingGuidanceRowItem> component10() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAnyDispatchStops() {
        return this.anyDispatchStops;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAreAllCartsScanned() {
        return this.areAllCartsScanned;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSortedByAscending() {
        return this.isSortedByAscending;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCartLoadingGuidance() {
        return this.isCartLoadingGuidance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasUnstagedCarts() {
        return this.hasUnstagedCarts;
    }

    public final Map<String, DispatchRoute> component7() {
        return this.scannableIdToDispatchRouteMap;
    }

    public final Set<String> component8() {
        return this.cartIds;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RouteCoverageCounts getRouteCoverageCounts() {
        return this.routeCoverageCounts;
    }

    public final LoadingGuidanceContract copy(@StringRes int title, boolean anyDispatchStops, boolean areAllCartsScanned, boolean isSortedByAscending, boolean isCartLoadingGuidance, boolean hasUnstagedCarts, Map<String, DispatchRoute> scannableIdToDispatchRouteMap, Set<String> cartIds, RouteCoverageCounts routeCoverageCounts, List<LoadingGuidanceRowItem> items) {
        Intrinsics.checkNotNullParameter(scannableIdToDispatchRouteMap, "scannableIdToDispatchRouteMap");
        Intrinsics.checkNotNullParameter(cartIds, "cartIds");
        Intrinsics.checkNotNullParameter(routeCoverageCounts, "routeCoverageCounts");
        Intrinsics.checkNotNullParameter(items, "items");
        return new LoadingGuidanceContract(title, anyDispatchStops, areAllCartsScanned, isSortedByAscending, isCartLoadingGuidance, hasUnstagedCarts, scannableIdToDispatchRouteMap, cartIds, routeCoverageCounts, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingGuidanceContract)) {
            return false;
        }
        LoadingGuidanceContract loadingGuidanceContract = (LoadingGuidanceContract) other;
        return this.title == loadingGuidanceContract.title && this.anyDispatchStops == loadingGuidanceContract.anyDispatchStops && this.areAllCartsScanned == loadingGuidanceContract.areAllCartsScanned && this.isSortedByAscending == loadingGuidanceContract.isSortedByAscending && this.isCartLoadingGuidance == loadingGuidanceContract.isCartLoadingGuidance && this.hasUnstagedCarts == loadingGuidanceContract.hasUnstagedCarts && Intrinsics.areEqual(this.scannableIdToDispatchRouteMap, loadingGuidanceContract.scannableIdToDispatchRouteMap) && Intrinsics.areEqual(this.cartIds, loadingGuidanceContract.cartIds) && Intrinsics.areEqual(this.routeCoverageCounts, loadingGuidanceContract.routeCoverageCounts) && Intrinsics.areEqual(this.items, loadingGuidanceContract.items);
    }

    public final boolean getAnyDispatchStops() {
        return this.anyDispatchStops;
    }

    public final boolean getAreAllCartsScanned() {
        return this.areAllCartsScanned;
    }

    public final Set<String> getCartIds() {
        return this.cartIds;
    }

    public final boolean getHasUnstagedCarts() {
        return this.hasUnstagedCarts;
    }

    public final List<LoadingGuidanceRowItem> getItems() {
        return this.items;
    }

    public final RouteCoverageCounts getRouteCoverageCounts() {
        return this.routeCoverageCounts;
    }

    public final Map<String, DispatchRoute> getScannableIdToDispatchRouteMap() {
        return this.scannableIdToDispatchRouteMap;
    }

    public final int getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.items.hashCode() + ((this.routeCoverageCounts.hashCode() + FtsTableInfo$$ExternalSyntheticOutline0.m(this.cartIds, DoubleList$$ExternalSyntheticOutline0.m(this.scannableIdToDispatchRouteMap, J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Integer.hashCode(this.title) * 31, 31, this.anyDispatchStops), 31, this.areAllCartsScanned), 31, this.isSortedByAscending), 31, this.isCartLoadingGuidance), 31, this.hasUnstagedCarts), 31), 31)) * 31);
    }

    public final boolean isCartLoadingGuidance() {
        return this.isCartLoadingGuidance;
    }

    public final boolean isSortedByAscending() {
        return this.isSortedByAscending;
    }

    public String toString() {
        int i2 = this.title;
        boolean z2 = this.anyDispatchStops;
        boolean z3 = this.areAllCartsScanned;
        boolean z4 = this.isSortedByAscending;
        boolean z5 = this.isCartLoadingGuidance;
        boolean z6 = this.hasUnstagedCarts;
        Map<String, DispatchRoute> map = this.scannableIdToDispatchRouteMap;
        Set<String> set = this.cartIds;
        RouteCoverageCounts routeCoverageCounts = this.routeCoverageCounts;
        List<LoadingGuidanceRowItem> list = this.items;
        StringBuilder sb = new StringBuilder("LoadingGuidanceContract(title=");
        sb.append(i2);
        sb.append(", anyDispatchStops=");
        sb.append(z2);
        sb.append(", areAllCartsScanned=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", isSortedByAscending=", z4, ", isCartLoadingGuidance=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z5, ", hasUnstagedCarts=", z6, ", scannableIdToDispatchRouteMap=");
        sb.append(map);
        sb.append(", cartIds=");
        sb.append(set);
        sb.append(", routeCoverageCounts=");
        sb.append(routeCoverageCounts);
        sb.append(", items=");
        sb.append(list);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
