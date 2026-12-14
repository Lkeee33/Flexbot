package com.amazon.lastmile.itinerary.provider.hash;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.service.models.AddressId;
import com.amazon.lastmile.itinerary.service.models.ContainerId;
import com.amazon.lastmile.itinerary.service.models.FulfillmentId;
import com.amazon.lastmile.itinerary.service.models.ItemId;
import com.amazon.lastmile.itinerary.service.models.PackageId;
import com.amazon.lastmile.itinerary.service.models.PlaceId;
import com.amazon.lastmile.itinerary.service.models.StopId;
import com.amazon.lastmile.itinerary.service.models.SubstopId;
import com.amazon.lastmile.itinerary.service.models.WorkflowConstructId;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryHash.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bï\u0001\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\t\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010-\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u001b\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\tHÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00101\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0015\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0089\u0002\u00109\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\t2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\tHÆ\u0001J\u0014\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020\fHÖ\u0081\u0004J\n\u0010>\u001a\u00020?HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#¨\u0006@"}, d2 = {"Lcom/amazon/lastmile/itinerary/provider/hash/ItineraryHash;", "", "itineraryId", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "stopSequences", "", "Lcom/amazon/lastmile/itinerary/service/models/StopId;", "stopIdToSubstopSequence", "", "Lcom/amazon/lastmile/itinerary/service/models/SubstopId;", "stopIdToHash", "", "substopIdToHash", "fulfillmentIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/FulfillmentId;", "packageIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/PackageId;", "workflowConstructIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/WorkflowConstructId;", "addressIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/AddressId;", "placeIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/PlaceId;", "itemIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/ItemId;", "containerIdToHash", "Lcom/amazon/lastmile/itinerary/service/models/ContainerId;", "<init>", "(Ljava/util/UUID;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getItineraryId", "()Ljava/util/UUID;", "getStopSequences", "()Ljava/util/List;", "getStopIdToSubstopSequence", "()Ljava/util/Map;", "getStopIdToHash", "getSubstopIdToHash", "getFulfillmentIdToHash", "getPackageIdToHash", "getWorkflowConstructIdToHash", "getAddressIdToHash", "getPlaceIdToHash", "getItemIdToHash", "getContainerIdToHash", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "", "itinerary-provider-service-impl-provider.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItineraryHash {
    private final Map<AddressId, Integer> addressIdToHash;
    private final Map<ContainerId, Integer> containerIdToHash;
    private final Map<FulfillmentId, Integer> fulfillmentIdToHash;
    private final Map<ItemId, Integer> itemIdToHash;
    private final UUID itineraryId;
    private final Map<PackageId, Integer> packageIdToHash;
    private final Map<PlaceId, Integer> placeIdToHash;
    private final Map<StopId, Integer> stopIdToHash;
    private final Map<StopId, List<SubstopId>> stopIdToSubstopSequence;
    private final List<StopId> stopSequences;
    private final Map<SubstopId, Integer> substopIdToHash;
    private final Map<WorkflowConstructId, Integer> workflowConstructIdToHash;

    /* JADX WARN: Multi-variable type inference failed */
    public ItineraryHash(UUID itineraryId, List<StopId> stopSequences, Map<StopId, ? extends List<SubstopId>> stopIdToSubstopSequence, Map<StopId, Integer> stopIdToHash, Map<SubstopId, Integer> substopIdToHash, Map<FulfillmentId, Integer> fulfillmentIdToHash, Map<PackageId, Integer> packageIdToHash, Map<WorkflowConstructId, Integer> workflowConstructIdToHash, Map<AddressId, Integer> addressIdToHash, Map<PlaceId, Integer> placeIdToHash, Map<ItemId, Integer> itemIdToHash, Map<ContainerId, Integer> containerIdToHash) {
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        Intrinsics.checkNotNullParameter(stopSequences, "stopSequences");
        Intrinsics.checkNotNullParameter(stopIdToSubstopSequence, "stopIdToSubstopSequence");
        Intrinsics.checkNotNullParameter(stopIdToHash, "stopIdToHash");
        Intrinsics.checkNotNullParameter(substopIdToHash, "substopIdToHash");
        Intrinsics.checkNotNullParameter(fulfillmentIdToHash, "fulfillmentIdToHash");
        Intrinsics.checkNotNullParameter(packageIdToHash, "packageIdToHash");
        Intrinsics.checkNotNullParameter(workflowConstructIdToHash, "workflowConstructIdToHash");
        Intrinsics.checkNotNullParameter(addressIdToHash, "addressIdToHash");
        Intrinsics.checkNotNullParameter(placeIdToHash, "placeIdToHash");
        Intrinsics.checkNotNullParameter(itemIdToHash, "itemIdToHash");
        Intrinsics.checkNotNullParameter(containerIdToHash, "containerIdToHash");
        this.itineraryId = itineraryId;
        this.stopSequences = stopSequences;
        this.stopIdToSubstopSequence = stopIdToSubstopSequence;
        this.stopIdToHash = stopIdToHash;
        this.substopIdToHash = substopIdToHash;
        this.fulfillmentIdToHash = fulfillmentIdToHash;
        this.packageIdToHash = packageIdToHash;
        this.workflowConstructIdToHash = workflowConstructIdToHash;
        this.addressIdToHash = addressIdToHash;
        this.placeIdToHash = placeIdToHash;
        this.itemIdToHash = itemIdToHash;
        this.containerIdToHash = containerIdToHash;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItineraryHash copy$default(ItineraryHash itineraryHash, UUID uuid, List list, Map map, Map map2, Map map3, Map map4, Map map5, Map map6, Map map7, Map map8, Map map9, Map map10, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uuid = itineraryHash.itineraryId;
        }
        if ((i2 & 2) != 0) {
            list = itineraryHash.stopSequences;
        }
        if ((i2 & 4) != 0) {
            map = itineraryHash.stopIdToSubstopSequence;
        }
        if ((i2 & 8) != 0) {
            map2 = itineraryHash.stopIdToHash;
        }
        if ((i2 & 16) != 0) {
            map3 = itineraryHash.substopIdToHash;
        }
        if ((i2 & 32) != 0) {
            map4 = itineraryHash.fulfillmentIdToHash;
        }
        if ((i2 & 64) != 0) {
            map5 = itineraryHash.packageIdToHash;
        }
        if ((i2 & 128) != 0) {
            map6 = itineraryHash.workflowConstructIdToHash;
        }
        if ((i2 & 256) != 0) {
            map7 = itineraryHash.addressIdToHash;
        }
        if ((i2 & 512) != 0) {
            map8 = itineraryHash.placeIdToHash;
        }
        if ((i2 & 1024) != 0) {
            map9 = itineraryHash.itemIdToHash;
        }
        if ((i2 & 2048) != 0) {
            map10 = itineraryHash.containerIdToHash;
        }
        Map map11 = map9;
        Map map12 = map10;
        Map map13 = map7;
        Map map14 = map8;
        Map map15 = map5;
        Map map16 = map6;
        Map map17 = map3;
        Map map18 = map4;
        return itineraryHash.copy(uuid, list, map, map2, map17, map18, map15, map16, map13, map14, map11, map12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UUID getItineraryId() {
        return this.itineraryId;
    }

    public final Map<PlaceId, Integer> component10() {
        return this.placeIdToHash;
    }

    public final Map<ItemId, Integer> component11() {
        return this.itemIdToHash;
    }

    public final Map<ContainerId, Integer> component12() {
        return this.containerIdToHash;
    }

    public final List<StopId> component2() {
        return this.stopSequences;
    }

    public final Map<StopId, List<SubstopId>> component3() {
        return this.stopIdToSubstopSequence;
    }

    public final Map<StopId, Integer> component4() {
        return this.stopIdToHash;
    }

    public final Map<SubstopId, Integer> component5() {
        return this.substopIdToHash;
    }

    public final Map<FulfillmentId, Integer> component6() {
        return this.fulfillmentIdToHash;
    }

    public final Map<PackageId, Integer> component7() {
        return this.packageIdToHash;
    }

    public final Map<WorkflowConstructId, Integer> component8() {
        return this.workflowConstructIdToHash;
    }

    public final Map<AddressId, Integer> component9() {
        return this.addressIdToHash;
    }

    public final ItineraryHash copy(UUID itineraryId, List<StopId> stopSequences, Map<StopId, ? extends List<SubstopId>> stopIdToSubstopSequence, Map<StopId, Integer> stopIdToHash, Map<SubstopId, Integer> substopIdToHash, Map<FulfillmentId, Integer> fulfillmentIdToHash, Map<PackageId, Integer> packageIdToHash, Map<WorkflowConstructId, Integer> workflowConstructIdToHash, Map<AddressId, Integer> addressIdToHash, Map<PlaceId, Integer> placeIdToHash, Map<ItemId, Integer> itemIdToHash, Map<ContainerId, Integer> containerIdToHash) {
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        Intrinsics.checkNotNullParameter(stopSequences, "stopSequences");
        Intrinsics.checkNotNullParameter(stopIdToSubstopSequence, "stopIdToSubstopSequence");
        Intrinsics.checkNotNullParameter(stopIdToHash, "stopIdToHash");
        Intrinsics.checkNotNullParameter(substopIdToHash, "substopIdToHash");
        Intrinsics.checkNotNullParameter(fulfillmentIdToHash, "fulfillmentIdToHash");
        Intrinsics.checkNotNullParameter(packageIdToHash, "packageIdToHash");
        Intrinsics.checkNotNullParameter(workflowConstructIdToHash, "workflowConstructIdToHash");
        Intrinsics.checkNotNullParameter(addressIdToHash, "addressIdToHash");
        Intrinsics.checkNotNullParameter(placeIdToHash, "placeIdToHash");
        Intrinsics.checkNotNullParameter(itemIdToHash, "itemIdToHash");
        Intrinsics.checkNotNullParameter(containerIdToHash, "containerIdToHash");
        return new ItineraryHash(itineraryId, stopSequences, stopIdToSubstopSequence, stopIdToHash, substopIdToHash, fulfillmentIdToHash, packageIdToHash, workflowConstructIdToHash, addressIdToHash, placeIdToHash, itemIdToHash, containerIdToHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryHash)) {
            return false;
        }
        ItineraryHash itineraryHash = (ItineraryHash) other;
        return Intrinsics.areEqual(this.itineraryId, itineraryHash.itineraryId) && Intrinsics.areEqual(this.stopSequences, itineraryHash.stopSequences) && Intrinsics.areEqual(this.stopIdToSubstopSequence, itineraryHash.stopIdToSubstopSequence) && Intrinsics.areEqual(this.stopIdToHash, itineraryHash.stopIdToHash) && Intrinsics.areEqual(this.substopIdToHash, itineraryHash.substopIdToHash) && Intrinsics.areEqual(this.fulfillmentIdToHash, itineraryHash.fulfillmentIdToHash) && Intrinsics.areEqual(this.packageIdToHash, itineraryHash.packageIdToHash) && Intrinsics.areEqual(this.workflowConstructIdToHash, itineraryHash.workflowConstructIdToHash) && Intrinsics.areEqual(this.addressIdToHash, itineraryHash.addressIdToHash) && Intrinsics.areEqual(this.placeIdToHash, itineraryHash.placeIdToHash) && Intrinsics.areEqual(this.itemIdToHash, itineraryHash.itemIdToHash) && Intrinsics.areEqual(this.containerIdToHash, itineraryHash.containerIdToHash);
    }

    public final Map<AddressId, Integer> getAddressIdToHash() {
        return this.addressIdToHash;
    }

    public final Map<ContainerId, Integer> getContainerIdToHash() {
        return this.containerIdToHash;
    }

    public final Map<FulfillmentId, Integer> getFulfillmentIdToHash() {
        return this.fulfillmentIdToHash;
    }

    public final Map<ItemId, Integer> getItemIdToHash() {
        return this.itemIdToHash;
    }

    public final UUID getItineraryId() {
        return this.itineraryId;
    }

    public final Map<PackageId, Integer> getPackageIdToHash() {
        return this.packageIdToHash;
    }

    public final Map<PlaceId, Integer> getPlaceIdToHash() {
        return this.placeIdToHash;
    }

    public final Map<StopId, Integer> getStopIdToHash() {
        return this.stopIdToHash;
    }

    public final Map<StopId, List<SubstopId>> getStopIdToSubstopSequence() {
        return this.stopIdToSubstopSequence;
    }

    public final List<StopId> getStopSequences() {
        return this.stopSequences;
    }

    public final Map<SubstopId, Integer> getSubstopIdToHash() {
        return this.substopIdToHash;
    }

    public final Map<WorkflowConstructId, Integer> getWorkflowConstructIdToHash() {
        return this.workflowConstructIdToHash;
    }

    public int hashCode() {
        return this.containerIdToHash.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.itemIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.placeIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.addressIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.workflowConstructIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.packageIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.fulfillmentIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.substopIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.stopIdToHash, DoubleList$$ExternalSyntheticOutline0.m(this.stopIdToSubstopSequence, B$$ExternalSyntheticOutline0.m(this.itineraryId.hashCode() * 31, 31, this.stopSequences), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        return "ItineraryHash(itineraryId=" + this.itineraryId + ", stopSequences=" + this.stopSequences + ", stopIdToSubstopSequence=" + this.stopIdToSubstopSequence + ", stopIdToHash=" + this.stopIdToHash + ", substopIdToHash=" + this.substopIdToHash + ", fulfillmentIdToHash=" + this.fulfillmentIdToHash + ", packageIdToHash=" + this.packageIdToHash + ", workflowConstructIdToHash=" + this.workflowConstructIdToHash + ", addressIdToHash=" + this.addressIdToHash + ", placeIdToHash=" + this.placeIdToHash + ", itemIdToHash=" + this.itemIdToHash + ", containerIdToHash=" + this.containerIdToHash + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
