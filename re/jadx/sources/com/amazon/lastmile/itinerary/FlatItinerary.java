package com.amazon.lastmile.itinerary;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.lastmile.itinerary.models.Address;
import com.amazon.lastmile.itinerary.models.Container;
import com.amazon.lastmile.itinerary.models.Fulfillment;
import com.amazon.lastmile.itinerary.models.Item;
import com.amazon.lastmile.itinerary.models.Package;
import com.amazon.lastmile.itinerary.models.Stop;
import com.amazon.lastmile.itinerary.models.Substop;
import com.amazon.lastmile.itinerary.models.WorkflowConstruct;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlatItineraryProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003HÆ\u0003J\u001b\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u0010HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003HÆ\u0003Jµ\u0001\u0010/\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u000eHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR#\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001a¨\u00066"}, d2 = {"Lcom/amazon/lastmile/itinerary/FlatItinerary;", "", MagicStopsDaoConstants.TABLE_STOPS, "", "Lcom/amazon/lastmile/itinerary/models/Stop;", MagicStopsDaoConstants.TABLE_STOP_ADDRESSES, "Lcom/amazon/lastmile/itinerary/models/Address;", "fulfillments", "Lcom/amazon/lastmile/itinerary/models/Fulfillment;", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, "Lcom/amazon/lastmile/itinerary/models/Package;", MagicStopsDaoConstants.TABLE_SUBSTOPS, "Lcom/amazon/lastmile/itinerary/models/Substop;", "stopPositions", "", "substopPositions", "", "containers", "Lcom/amazon/lastmile/itinerary/models/Container;", "items", "Lcom/amazon/lastmile/itinerary/models/Item;", "workflowConstructs", "Lcom/amazon/lastmile/itinerary/models/WorkflowConstruct;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getStops", "()Ljava/util/List;", "getAddresses", "getFulfillments", "getPackages", "getSubstops", "getStopPositions", "getSubstopPositions", "()Ljava/util/Map;", "getContainers", "getItems", "getWorkflowConstructs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "itinerary-provider-service-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FlatItinerary {
    private final List<Address> addresses;
    private final List<Container> containers;
    private final List<Fulfillment> fulfillments;
    private final List<Item> items;
    private final List<Package> packages;
    private final List<String> stopPositions;
    private final List<Stop> stops;
    private final Map<String, List<String>> substopPositions;
    private final List<Substop> substops;
    private final List<WorkflowConstruct> workflowConstructs;

    /* JADX WARN: Multi-variable type inference failed */
    public FlatItinerary(List<Stop> stops, List<Address> addresses, List<Fulfillment> fulfillments, List<Package> packages, List<Substop> substops, List<String> stopPositions, Map<String, ? extends List<String>> substopPositions, List<Container> containers, List<Item> items, List<WorkflowConstruct> workflowConstructs) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        Intrinsics.checkNotNullParameter(fulfillments, "fulfillments");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(stopPositions, "stopPositions");
        Intrinsics.checkNotNullParameter(substopPositions, "substopPositions");
        Intrinsics.checkNotNullParameter(containers, "containers");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        this.stops = stops;
        this.addresses = addresses;
        this.fulfillments = fulfillments;
        this.packages = packages;
        this.substops = substops;
        this.stopPositions = stopPositions;
        this.substopPositions = substopPositions;
        this.containers = containers;
        this.items = items;
        this.workflowConstructs = workflowConstructs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlatItinerary copy$default(FlatItinerary flatItinerary, List list, List list2, List list3, List list4, List list5, List list6, Map map, List list7, List list8, List list9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = flatItinerary.stops;
        }
        if ((i2 & 2) != 0) {
            list2 = flatItinerary.addresses;
        }
        if ((i2 & 4) != 0) {
            list3 = flatItinerary.fulfillments;
        }
        if ((i2 & 8) != 0) {
            list4 = flatItinerary.packages;
        }
        if ((i2 & 16) != 0) {
            list5 = flatItinerary.substops;
        }
        if ((i2 & 32) != 0) {
            list6 = flatItinerary.stopPositions;
        }
        if ((i2 & 64) != 0) {
            map = flatItinerary.substopPositions;
        }
        if ((i2 & 128) != 0) {
            list7 = flatItinerary.containers;
        }
        if ((i2 & 256) != 0) {
            list8 = flatItinerary.items;
        }
        if ((i2 & 512) != 0) {
            list9 = flatItinerary.workflowConstructs;
        }
        List list10 = list8;
        List list11 = list9;
        Map map2 = map;
        List list12 = list7;
        List list13 = list5;
        List list14 = list6;
        return flatItinerary.copy(list, list2, list3, list4, list13, list14, map2, list12, list10, list11);
    }

    public final List<Stop> component1() {
        return this.stops;
    }

    public final List<WorkflowConstruct> component10() {
        return this.workflowConstructs;
    }

    public final List<Address> component2() {
        return this.addresses;
    }

    public final List<Fulfillment> component3() {
        return this.fulfillments;
    }

    public final List<Package> component4() {
        return this.packages;
    }

    public final List<Substop> component5() {
        return this.substops;
    }

    public final List<String> component6() {
        return this.stopPositions;
    }

    public final Map<String, List<String>> component7() {
        return this.substopPositions;
    }

    public final List<Container> component8() {
        return this.containers;
    }

    public final List<Item> component9() {
        return this.items;
    }

    public final FlatItinerary copy(List<Stop> stops, List<Address> addresses, List<Fulfillment> fulfillments, List<Package> packages, List<Substop> substops, List<String> stopPositions, Map<String, ? extends List<String>> substopPositions, List<Container> containers, List<Item> items, List<WorkflowConstruct> workflowConstructs) {
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        Intrinsics.checkNotNullParameter(fulfillments, "fulfillments");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(stopPositions, "stopPositions");
        Intrinsics.checkNotNullParameter(substopPositions, "substopPositions");
        Intrinsics.checkNotNullParameter(containers, "containers");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(workflowConstructs, "workflowConstructs");
        return new FlatItinerary(stops, addresses, fulfillments, packages, substops, stopPositions, substopPositions, containers, items, workflowConstructs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlatItinerary)) {
            return false;
        }
        FlatItinerary flatItinerary = (FlatItinerary) other;
        return Intrinsics.areEqual(this.stops, flatItinerary.stops) && Intrinsics.areEqual(this.addresses, flatItinerary.addresses) && Intrinsics.areEqual(this.fulfillments, flatItinerary.fulfillments) && Intrinsics.areEqual(this.packages, flatItinerary.packages) && Intrinsics.areEqual(this.substops, flatItinerary.substops) && Intrinsics.areEqual(this.stopPositions, flatItinerary.stopPositions) && Intrinsics.areEqual(this.substopPositions, flatItinerary.substopPositions) && Intrinsics.areEqual(this.containers, flatItinerary.containers) && Intrinsics.areEqual(this.items, flatItinerary.items) && Intrinsics.areEqual(this.workflowConstructs, flatItinerary.workflowConstructs);
    }

    public final List<Address> getAddresses() {
        return this.addresses;
    }

    public final List<Container> getContainers() {
        return this.containers;
    }

    public final List<Fulfillment> getFulfillments() {
        return this.fulfillments;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final List<Package> getPackages() {
        return this.packages;
    }

    public final List<String> getStopPositions() {
        return this.stopPositions;
    }

    public final List<Stop> getStops() {
        return this.stops;
    }

    public final Map<String, List<String>> getSubstopPositions() {
        return this.substopPositions;
    }

    public final List<Substop> getSubstops() {
        return this.substops;
    }

    public final List<WorkflowConstruct> getWorkflowConstructs() {
        return this.workflowConstructs;
    }

    public int hashCode() {
        return this.workflowConstructs.hashCode() + B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(DoubleList$$ExternalSyntheticOutline0.m(this.substopPositions, B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(this.stops.hashCode() * 31, 31, this.addresses), 31, this.fulfillments), 31, this.packages), 31, this.substops), 31, this.stopPositions), 31), 31, this.containers), 31, this.items);
    }

    public String toString() {
        List<Stop> list = this.stops;
        List<Address> list2 = this.addresses;
        List<Fulfillment> list3 = this.fulfillments;
        List<Package> list4 = this.packages;
        List<Substop> list5 = this.substops;
        List<String> list6 = this.stopPositions;
        Map<String, List<String>> map = this.substopPositions;
        List<Container> list7 = this.containers;
        List<Item> list8 = this.items;
        List<WorkflowConstruct> list9 = this.workflowConstructs;
        StringBuilder sbM = CompositionImpl$$ExternalSyntheticOutline0.m("FlatItinerary(stops=", ", addresses=", ", fulfillments=", list, list2);
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sbM, list3, ", packages=", list4, ", substops=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sbM, list5, ", stopPositions=", list6, ", substopPositions=");
        sbM.append(map);
        sbM.append(", containers=");
        sbM.append(list7);
        sbM.append(", items=");
        return ArraySet$$ExternalSyntheticOutline0.m(sbM, list8, ", workflowConstructs=", list9, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
