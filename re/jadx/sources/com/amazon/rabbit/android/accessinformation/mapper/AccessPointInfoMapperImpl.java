package com.amazon.rabbit.android.accessinformation.mapper;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.keygatewayservice.constants.AccessPointType;
import com.amazon.nebulasdk.utils.AccessPointTypeHelper;
import com.amazon.rabbit.android.accessinformation.api.mapper.AccessPointInfoMapper;
import com.amazon.rabbit.android.accessinformation.api.model.AccessPointInfo;
import com.amazon.rabbit.android.accessinformation.api.model.Place;
import com.amazon.rabbit.android.accessinformation.api.model.PlaceType;
import com.amazon.rabbit.android.accessinformation.api.model.UnitAndBuildingAccessPointInfos;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes;
import com.amazon.rabbit.lasthundredyards.models.Location;
import com.amazon.rabbit.lasthundredyards.models.PlaceInfo;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointInfoMapperImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001e\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J<\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/mapper/AccessPointInfoMapperImpl;", "Lcom/amazon/rabbit/android/accessinformation/api/mapper/AccessPointInfoMapper;", "<init>", "()V", "getIsAccessEnabledToUnitAndBuildingAccessPointInfos", "Lkotlin/Pair;", "", "Lcom/amazon/rabbit/android/accessinformation/api/model/UnitAndBuildingAccessPointInfos;", "location", "Lcom/amazon/rabbit/lasthundredyards/models/Location;", "originalContractIds", "", "", "areAllAccessPointsOfType", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "getAccessPointInfoListFromAccessPointAttributes", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "accessPointAttributesList", "Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", PlaceEnrichmentDaoImpl.COL_PLACE_TYPE, "Lcom/amazon/rabbit/android/accessinformation/api/model/PlaceType;", "contractIds", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessPointInfoMapperImpl implements AccessPointInfoMapper {
    public static final int $stable = 0;

    @Inject
    public AccessPointInfoMapperImpl() {
    }

    private final List<AccessPointInfo> getAccessPointInfoListFromAccessPointAttributes(String placeId, List<AccessPointAttributes> accessPointAttributesList, PlaceType placeType, List<String> contractIds) {
        if (placeId == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<AccessPointAttributes> list = accessPointAttributesList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (AccessPointAttributes accessPointAttributes : list) {
            arrayList.add(new AccessPointInfo(accessPointAttributes.getAccessPointId(), accessPointAttributes.getDeviceName(), accessPointAttributes.getSmallImage(), accessPointAttributes.getDeliveryInstructions(), accessPointAttributes.getHasOneClickExit(), AccessPointTypeHelper.getAccessPointTypeOrDefault(accessPointAttributes.getAccessPointType()), contractIds, new Place(placeId, placeType), false, accessPointAttributes.getLatitude(), accessPointAttributes.getLongitude(), accessPointAttributes.getUnitNumbers(), 256, null));
        }
        return arrayList;
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.mapper.AccessPointInfoMapper
    public boolean areAllAccessPointsOfType(List<? extends Substop> substops, AccessPointType accessPointType) {
        Intrinsics.checkNotNullParameter(substops, "substops");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        ArrayList<PlaceInfo> arrayList = new ArrayList();
        for (Substop substop : substops) {
            PlaceInfo placeInfo = substop.getLocation().getPlaceInfo();
            Location overrideDestinationAddress = substop.getOverrideDestinationAddress();
            PlaceInfo placeInfo2 = null;
            PlaceInfo placeInfo3 = overrideDestinationAddress != null ? overrideDestinationAddress.getPlaceInfo() : null;
            Location buildingLocation = substop.getBuildingLocation();
            if (buildingLocation != null) {
                placeInfo2 = buildingLocation.getPlaceInfo();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new PlaceInfo[]{placeInfo, placeInfo3, placeInfo2}));
        }
        ArrayList arrayList2 = new ArrayList();
        for (PlaceInfo placeInfo4 : arrayList) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, CollectionsKt___CollectionsKt.plus((Collection) placeInfo4.getUnitAttributes(), (Iterable) placeInfo4.getBuildingAttributes()));
        }
        if (arrayList2.isEmpty()) {
            return true;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (AccessPointTypeHelper.getAccessPointTypeOrDefault(((AccessPointAttributes) it.next()).getAccessPointType()) != accessPointType) {
                return false;
            }
        }
        return true;
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.mapper.AccessPointInfoMapper
    public Pair<Boolean, UnitAndBuildingAccessPointInfos> getIsAccessEnabledToUnitAndBuildingAccessPointInfos(Location location, Set<String> originalContractIds) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(originalContractIds, "originalContractIds");
        PlaceInfo placeInfo = location.getPlaceInfo();
        String id = placeInfo != null ? placeInfo.getId() : null;
        PlaceInfo placeInfo2 = location.getPlaceInfo();
        String accessBuildingPlaceId = placeInfo2 != null ? placeInfo2.getAccessBuildingPlaceId() : null;
        PlaceInfo placeInfo3 = location.getPlaceInfo();
        List<AccessPointAttributes> unitAttributes = placeInfo3 != null ? placeInfo3.getUnitAttributes() : null;
        if (!location.getAccessInfo().isRemoteUnlockAvailable()) {
            unitAttributes = null;
        }
        if (unitAttributes == null) {
            unitAttributes = CollectionsKt__CollectionsKt.emptyList();
        }
        PlaceInfo placeInfo4 = location.getPlaceInfo();
        List<AccessPointAttributes> buildingAttributes = placeInfo4 != null ? placeInfo4.getBuildingAttributes() : null;
        if (!location.getAccessInfo().isRemoteUnlockAvailable()) {
            buildingAttributes = null;
        }
        if (buildingAttributes == null) {
            buildingAttributes = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z2 = (unitAttributes.isEmpty() && buildingAttributes.isEmpty()) ? false : true;
        if (!z2) {
            originalContractIds = null;
        }
        if (originalContractIds == null) {
            originalContractIds = SetsKt__SetsKt.emptySet();
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(originalContractIds);
        return TuplesKt.to(Boolean.valueOf(location.getAccessInfo().isRemoteUnlockAvailable() && z2), new UnitAndBuildingAccessPointInfos(getAccessPointInfoListFromAccessPointAttributes(id, unitAttributes, PlaceType.UNIT, list), getAccessPointInfoListFromAccessPointAttributes(accessBuildingPlaceId, buildingAttributes, PlaceType.BUILDING, list)));
    }
}
