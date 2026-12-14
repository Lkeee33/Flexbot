package com.amazon.rabbit.android.data.busey.servicemodel;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazon.omwbuseyservice.types.OperatingEntity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetServiceAreasForGeocodeInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\nJ\n\u0010\u000b\u001a\u00020\nH\u0096\u0080\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/data/busey/servicemodel/GetServiceAreasForGeocodeInput;", "", "latitude", "", "longitude", "operatingEntity", "Lcom/amazon/omwbuseyservice/types/OperatingEntity;", "<init>", "(DDLcom/amazon/omwbuseyservice/types/OperatingEntity;)V", "toCoralRequestString", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetServiceAreasForGeocodeInput {
    public static final int $stable = 0;
    public final double latitude;
    public final double longitude;
    public final OperatingEntity operatingEntity;

    public GetServiceAreasForGeocodeInput(double d2, double d3, OperatingEntity operatingEntity) {
        this.latitude = d2;
        this.longitude = d3;
        this.operatingEntity = operatingEntity;
    }

    public final String toCoralRequestString() {
        StringBuilder sb = new StringBuilder("?latitude=");
        sb.append(this.latitude);
        sb.append("&longitude=");
        sb.append(this.longitude);
        if (this.operatingEntity != null) {
            sb.append("&operatingEntity=");
            sb.append(Uri.encode(this.operatingEntity.getValue()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public String toString() {
        double d2 = this.latitude;
        double d3 = this.longitude;
        OperatingEntity operatingEntity = this.operatingEntity;
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(d2, "GetServiceAreasForGeocodeInput(latitude=", ", longitude=");
        sbM.append(d3);
        sbM.append(", operatingEntity=");
        sbM.append(operatingEntity);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
