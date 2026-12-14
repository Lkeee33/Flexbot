package com.amazon.rabbit.android.onroad.core.lasthundredyards.legacy;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.lasthundredyards.models.Floor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LastHundredYardsTranslator.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/lasthundredyards/legacy/FloorAdapter;", "Lcom/amazon/rabbit/lasthundredyards/models/Floor;", "daoFloor", "Lcom/amazon/rabbit/android/data/deg/Floor;", HandleDeliveryExceptionTask.KEY_BUILDING_ID, "", "<init>", "(Lcom/amazon/rabbit/android/data/deg/Floor;Ljava/lang/String;)V", "getBuildingId", "()Ljava/lang/String;", "id", "getId", EnrichmentsDaoConstants.COL_FLOOR_INDEX, "", "getFloorIndex", "()I", "floorDisplay", "getFloorDisplay", "entranceId", "getEntranceId", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class FloorAdapter implements Floor {
    private final String buildingId;
    private final String entranceId;
    private final String floorDisplay;
    private final int floorIndex;
    private final String id;

    public FloorAdapter(com.amazon.rabbit.android.data.deg.Floor daoFloor, String buildingId) {
        Intrinsics.checkNotNullParameter(daoFloor, "daoFloor");
        Intrinsics.checkNotNullParameter(buildingId, "buildingId");
        this.buildingId = buildingId;
        this.id = daoFloor.getFloorId();
        this.floorIndex = daoFloor.getFloorIndex();
        this.floorDisplay = daoFloor.getFloorDisplay();
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Floor
    public String getBuildingId() {
        return this.buildingId;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Floor
    public String getEntranceId() {
        return this.entranceId;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Floor
    public String getFloorDisplay() {
        return this.floorDisplay;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Floor
    public int getFloorIndex() {
        return this.floorIndex;
    }

    @Override // com.amazon.rabbit.lasthundredyards.models.Floor
    public String getId() {
        return this.id;
    }
}
