package com.amazon.rabbit.android.data.busey.servicemodel;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.omwbuseyservice.types.OperatingEntity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetServiceAreasForRegionIdInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0003J\n\u0010\t\u001a\u00020\u0003H\u0096\u0080\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/data/busey/servicemodel/GetServiceAreasForRegionIdInput;", "", "regionId", "", "operatingEntity", "Lcom/amazon/omwbuseyservice/types/OperatingEntity;", "<init>", "(Ljava/lang/String;Lcom/amazon/omwbuseyservice/types/OperatingEntity;)V", "toCoralRequestString", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetServiceAreasForRegionIdInput {
    public static final int $stable = 0;
    public final OperatingEntity operatingEntity;
    public final String regionId;

    public GetServiceAreasForRegionIdInput(String regionId, OperatingEntity operatingEntity) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        this.regionId = regionId;
        this.operatingEntity = operatingEntity;
        Preconditions.checkNotNull(regionId, "regionId is missing", new Object[0]);
    }

    public final String toCoralRequestString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.regionId);
        if (this.operatingEntity != null) {
            sb.append("?operatingEntity=");
            sb.append(Uri.encode(this.operatingEntity.getValue()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public String toString() {
        return "GetServiceAreasForRegionIdInput(regionId=" + this.regionId + ", operatingEntity=" + this.operatingEntity + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
