package com.amazon.rabbit.android.data.busey.servicemodel;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.omwbuseyservice.types.OperatingEntity;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetRegionsNameAndIdByOperatingEntityInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\n\u0010\b\u001a\u00020\u0007H\u0096\u0080\u0004R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/busey/servicemodel/GetRegionsNameAndIdByOperatingEntityInput;", "", "operatingEntity", "Lcom/amazon/omwbuseyservice/types/OperatingEntity;", "<init>", "(Lcom/amazon/omwbuseyservice/types/OperatingEntity;)V", "toCoralRequestString", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GetRegionsNameAndIdByOperatingEntityInput {
    public static final int $stable = 0;
    public final OperatingEntity operatingEntity;

    public GetRegionsNameAndIdByOperatingEntityInput(OperatingEntity operatingEntity) {
        this.operatingEntity = operatingEntity;
    }

    public final String toCoralRequestString() {
        StringBuilder sb = new StringBuilder();
        if (this.operatingEntity != null) {
            sb.append("?operatingEntity=");
            sb.append(Uri.encode(this.operatingEntity.getValue()));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public String toString() {
        return "GetRegionsNameAndIdByOperatingEntityInput(operatingEntity=" + this.operatingEntity + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
