package com.amazon.rabbit.android.data.deg;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.PlaceTag;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: Place.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003Jy\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001c¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/Place;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "", PlaceEnrichmentDaoImpl.COL_PLACE_TYPE, "Lcom/amazon/rabbit/android/data/deg/PlaceType;", PlaceEnrichmentDaoImpl.COL_PLACE_SUB_TYPE, "Lcom/amazon/rabbit/android/data/deg/PlaceSubType;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/data/deg/Address;", PlaceEnrichmentDaoImpl.COL_PLACE_FLOORS, "", "Lcom/amazon/rabbit/android/data/deg/Floor;", PlaceEnrichmentDaoImpl.COL_PLACE_TAGS, "Lcom/amazon/rabbit/itinerarycontract/PlaceTag;", PlaceEnrichmentDaoImpl.COL_PLACE_NOTES, PlaceEnrichmentDaoImpl.COL_PLACE_ACCESS_CODES, "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/deg/PlaceType;Lcom/amazon/rabbit/android/data/deg/PlaceSubType;Lcom/amazon/rabbit/android/data/deg/Address;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPlaceId", "()Ljava/lang/String;", "getPlaceType", "()Lcom/amazon/rabbit/android/data/deg/PlaceType;", "getPlaceSubType", "()Lcom/amazon/rabbit/android/data/deg/PlaceSubType;", "getAddress", "()Lcom/amazon/rabbit/android/data/deg/Address;", "getFloors", "()Ljava/util/List;", "getPlaceTags", "getNotes", "getAccessCodes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Place {
    private final List<String> accessCodes;
    private final Address address;
    private final List<Floor> floors;
    private final List<String> notes;
    private final String placeId;
    private final PlaceSubType placeSubType;
    private final List<PlaceTag> placeTags;
    private final PlaceType placeType;

    /* JADX WARN: Multi-variable type inference failed */
    public Place(String placeId, PlaceType placeType, PlaceSubType placeSubType, Address address, List<Floor> list, List<? extends PlaceTag> placeTags, List<String> list2, List<String> list3) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(placeType, "placeType");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(placeTags, "placeTags");
        this.placeId = placeId;
        this.placeType = placeType;
        this.placeSubType = placeSubType;
        this.address = address;
        this.floors = list;
        this.placeTags = placeTags;
        this.notes = list2;
        this.accessCodes = list3;
    }

    public /* synthetic */ Place(String str, PlaceType placeType, PlaceSubType placeSubType, Address address, List list, List list2, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, placeType, placeSubType, address, list, (i2 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i2 & 64) != 0 ? null : list3, (i2 & 128) != 0 ? null : list4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Place copy$default(Place place, String str, PlaceType placeType, PlaceSubType placeSubType, Address address, List list, List list2, List list3, List list4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = place.placeId;
        }
        if ((i2 & 2) != 0) {
            placeType = place.placeType;
        }
        if ((i2 & 4) != 0) {
            placeSubType = place.placeSubType;
        }
        if ((i2 & 8) != 0) {
            address = place.address;
        }
        if ((i2 & 16) != 0) {
            list = place.floors;
        }
        if ((i2 & 32) != 0) {
            list2 = place.placeTags;
        }
        if ((i2 & 64) != 0) {
            list3 = place.notes;
        }
        if ((i2 & 128) != 0) {
            list4 = place.accessCodes;
        }
        List list5 = list3;
        List list6 = list4;
        List list7 = list;
        List list8 = list2;
        return place.copy(str, placeType, placeSubType, address, list7, list8, list5, list6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaceId() {
        return this.placeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlaceType getPlaceType() {
        return this.placeType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlaceSubType getPlaceSubType() {
        return this.placeSubType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    public final List<Floor> component5() {
        return this.floors;
    }

    public final List<PlaceTag> component6() {
        return this.placeTags;
    }

    public final List<String> component7() {
        return this.notes;
    }

    public final List<String> component8() {
        return this.accessCodes;
    }

    public final Place copy(String placeId, PlaceType placeType, PlaceSubType placeSubType, Address address, List<Floor> floors, List<? extends PlaceTag> placeTags, List<String> notes, List<String> accessCodes) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(placeType, "placeType");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(placeTags, "placeTags");
        return new Place(placeId, placeType, placeSubType, address, floors, placeTags, notes, accessCodes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Place)) {
            return false;
        }
        Place place = (Place) other;
        return Intrinsics.areEqual(this.placeId, place.placeId) && this.placeType == place.placeType && this.placeSubType == place.placeSubType && Intrinsics.areEqual(this.address, place.address) && Intrinsics.areEqual(this.floors, place.floors) && Intrinsics.areEqual(this.placeTags, place.placeTags) && Intrinsics.areEqual(this.notes, place.notes) && Intrinsics.areEqual(this.accessCodes, place.accessCodes);
    }

    public final List<String> getAccessCodes() {
        return this.accessCodes;
    }

    public final Address getAddress() {
        return this.address;
    }

    public final List<Floor> getFloors() {
        return this.floors;
    }

    public final List<String> getNotes() {
        return this.notes;
    }

    public final String getPlaceId() {
        return this.placeId;
    }

    public final PlaceSubType getPlaceSubType() {
        return this.placeSubType;
    }

    public final List<PlaceTag> getPlaceTags() {
        return this.placeTags;
    }

    public final PlaceType getPlaceType() {
        return this.placeType;
    }

    public int hashCode() {
        int iHashCode = (this.placeType.hashCode() + (this.placeId.hashCode() * 31)) * 31;
        PlaceSubType placeSubType = this.placeSubType;
        int iHashCode2 = (this.address.hashCode() + ((iHashCode + (placeSubType == null ? 0 : placeSubType.hashCode())) * 31)) * 31;
        List<Floor> list = this.floors;
        int iM = B$$ExternalSyntheticOutline0.m((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31, 31, this.placeTags);
        List<String> list2 = this.notes;
        int iHashCode3 = (iM + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.accessCodes;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        String str = this.placeId;
        PlaceType placeType = this.placeType;
        PlaceSubType placeSubType = this.placeSubType;
        Address address = this.address;
        List<Floor> list = this.floors;
        List<PlaceTag> list2 = this.placeTags;
        List<String> list3 = this.notes;
        List<String> list4 = this.accessCodes;
        StringBuilder sb = new StringBuilder("Place(placeId=");
        sb.append(str);
        sb.append(", placeType=");
        sb.append(placeType);
        sb.append(", placeSubType=");
        sb.append(placeSubType);
        sb.append(", address=");
        sb.append(address);
        sb.append(", floors=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, list, ", placeTags=", list2, ", notes=");
        return ArraySet$$ExternalSyntheticOutline0.m(sb, list3, ", accessCodes=", list4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
