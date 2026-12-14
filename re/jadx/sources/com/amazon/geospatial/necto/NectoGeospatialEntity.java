package com.amazon.geospatial.necto;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/geospatial/necto/NectoGeospatialEntity;", "", "geospatialEntityIDInput", "Lcom/amazon/geospatial/necto/GeospatialEntityIDInput;", "addressEntity", "Lcom/amazon/geospatial/necto/AddressEntity;", "place", "Lcom/amazon/geospatial/necto/PlaceEntity;", "<init>", "(Lcom/amazon/geospatial/necto/GeospatialEntityIDInput;Lcom/amazon/geospatial/necto/AddressEntity;Lcom/amazon/geospatial/necto/PlaceEntity;)V", "getGeospatialEntityIDInput", "()Lcom/amazon/geospatial/necto/GeospatialEntityIDInput;", "getAddressEntity", "()Lcom/amazon/geospatial/necto/AddressEntity;", "getPlace", "()Lcom/amazon/geospatial/necto/PlaceEntity;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoGeospatialEntity {
    private final AddressEntity addressEntity;
    private final GeospatialEntityIDInput geospatialEntityIDInput;
    private final PlaceEntity place;

    public NectoGeospatialEntity(GeospatialEntityIDInput geospatialEntityIDInput, AddressEntity addressEntity, PlaceEntity placeEntity) {
        this.geospatialEntityIDInput = geospatialEntityIDInput;
        this.addressEntity = addressEntity;
        this.place = placeEntity;
    }

    public static /* synthetic */ NectoGeospatialEntity copy$default(NectoGeospatialEntity nectoGeospatialEntity, GeospatialEntityIDInput geospatialEntityIDInput, AddressEntity addressEntity, PlaceEntity placeEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            geospatialEntityIDInput = nectoGeospatialEntity.geospatialEntityIDInput;
        }
        if ((i2 & 2) != 0) {
            addressEntity = nectoGeospatialEntity.addressEntity;
        }
        if ((i2 & 4) != 0) {
            placeEntity = nectoGeospatialEntity.place;
        }
        return nectoGeospatialEntity.copy(geospatialEntityIDInput, addressEntity, placeEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GeospatialEntityIDInput getGeospatialEntityIDInput() {
        return this.geospatialEntityIDInput;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AddressEntity getAddressEntity() {
        return this.addressEntity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlaceEntity getPlace() {
        return this.place;
    }

    public final NectoGeospatialEntity copy(GeospatialEntityIDInput geospatialEntityIDInput, AddressEntity addressEntity, PlaceEntity place) {
        return new NectoGeospatialEntity(geospatialEntityIDInput, addressEntity, place);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoGeospatialEntity)) {
            return false;
        }
        NectoGeospatialEntity nectoGeospatialEntity = (NectoGeospatialEntity) other;
        return Intrinsics.areEqual(this.geospatialEntityIDInput, nectoGeospatialEntity.geospatialEntityIDInput) && Intrinsics.areEqual(this.addressEntity, nectoGeospatialEntity.addressEntity) && Intrinsics.areEqual(this.place, nectoGeospatialEntity.place);
    }

    public final AddressEntity getAddressEntity() {
        return this.addressEntity;
    }

    public final GeospatialEntityIDInput getGeospatialEntityIDInput() {
        return this.geospatialEntityIDInput;
    }

    public final PlaceEntity getPlace() {
        return this.place;
    }

    public int hashCode() {
        GeospatialEntityIDInput geospatialEntityIDInput = this.geospatialEntityIDInput;
        int iHashCode = (geospatialEntityIDInput == null ? 0 : geospatialEntityIDInput.hashCode()) * 31;
        AddressEntity addressEntity = this.addressEntity;
        int iHashCode2 = (iHashCode + (addressEntity == null ? 0 : addressEntity.hashCode())) * 31;
        PlaceEntity placeEntity = this.place;
        return iHashCode2 + (placeEntity != null ? placeEntity.hashCode() : 0);
    }

    public String toString() {
        return "NectoGeospatialEntity(geospatialEntityIDInput=" + this.geospatialEntityIDInput + ", addressEntity=" + this.addressEntity + ", place=" + this.place + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
