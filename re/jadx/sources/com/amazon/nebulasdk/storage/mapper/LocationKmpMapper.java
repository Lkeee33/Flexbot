package com.amazon.nebulasdk.storage.mapper;

import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.nebulasdk.gateways.model.LocationType;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocation;
import com.amazon.rabbit.nebulasdk.dao.model.NebulaLocationType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationKmpMapper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0010"}, d2 = {"Lcom/amazon/nebulasdk/storage/mapper/LocationKmpMapper;", "", "<init>", "()V", "toNebulaLocation", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocation;", "location", "Lcom/amazon/nebulasdk/gateways/model/Location;", "toLocation", "nebulaLocation", "toNebulaLocationType", "Lcom/amazon/rabbit/nebulasdk/dao/model/NebulaLocationType;", "locationType", "Lcom/amazon/nebulasdk/gateways/model/LocationType;", "toLocationType", "nebulaLocationType", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationKmpMapper {
    public static final LocationKmpMapper INSTANCE = new LocationKmpMapper();

    /* JADX INFO: compiled from: LocationKmpMapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LocationType.values().length];
            try {
                iArr[LocationType.ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationType.PLACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NebulaLocationType.values().length];
            try {
                iArr2[NebulaLocationType.ADDRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[NebulaLocationType.PLACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private LocationKmpMapper() {
    }

    public final Location toLocation(NebulaLocation nebulaLocation) {
        Intrinsics.checkNotNullParameter(nebulaLocation, "nebulaLocation");
        return new Location(nebulaLocation.getId(), toLocationType(nebulaLocation.getType()));
    }

    public final LocationType toLocationType(NebulaLocationType nebulaLocationType) {
        Intrinsics.checkNotNullParameter(nebulaLocationType, "nebulaLocationType");
        int i2 = WhenMappings.$EnumSwitchMapping$1[nebulaLocationType.ordinal()];
        if (i2 == 1) {
            return LocationType.ADDRESS;
        }
        if (i2 == 2) {
            return LocationType.PLACE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final NebulaLocation toNebulaLocation(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        return new NebulaLocation(location.id, toNebulaLocationType(location.type));
    }

    public final NebulaLocationType toNebulaLocationType(LocationType locationType) {
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        int i2 = WhenMappings.$EnumSwitchMapping$0[locationType.ordinal()];
        if (i2 == 1) {
            return NebulaLocationType.ADDRESS;
        }
        if (i2 == 2) {
            return NebulaLocationType.PLACE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
