package com.amazon.lastmile.incidentreport.models;

import androidx.compose.material.icons.automirrored.filled.ExitToAppKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentReportStopInfo.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toCardinalString", "", "Lcom/amazon/lastmile/incidentreport/models/LatLng;", "incident-report-public.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class IncidentReportStopInfoKt {
    public static final String toCardinalString(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<this>");
        Triple<Integer, Integer, Double> cardinalString$convertDecimalToDMS = toCardinalString$convertDecimalToDMS(latLng.getLatitude());
        int iIntValue = cardinalString$convertDecimalToDMS.first.intValue();
        int iIntValue2 = cardinalString$convertDecimalToDMS.second.intValue();
        double dDoubleValue = cardinalString$convertDecimalToDMS.third.doubleValue();
        Triple<Integer, Integer, Double> cardinalString$convertDecimalToDMS2 = toCardinalString$convertDecimalToDMS(latLng.getLongitude());
        int iIntValue3 = cardinalString$convertDecimalToDMS2.first.intValue();
        int iIntValue4 = cardinalString$convertDecimalToDMS2.second.intValue();
        double dDoubleValue2 = cardinalString$convertDecimalToDMS2.third.doubleValue();
        String str = latLng.getLatitude() >= 0.0d ? "N" : "S";
        String str2 = latLng.getLongitude() >= 0.0d ? "E" : "W";
        StringBuilder sb = new StringBuilder();
        sb.append(iIntValue);
        sb.append("°");
        sb.append(iIntValue2);
        sb.append("'");
        ExitToAppKt$$ExternalSyntheticOutline0.m(dDoubleValue, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, str, sb);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(iIntValue3, iIntValue4, ", ", "°", sb);
        FtsTableInfo$$ExternalSyntheticOutline0.m(dDoubleValue2, "'", ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, sb);
        sb.append(str2);
        return sb.toString();
    }

    private static final Triple<Integer, Integer, Double> toCardinalString$convertDecimalToDMS(double d2) {
        int iAbs = (int) Math.abs(d2);
        double d3 = 60;
        double dAbs = (Math.abs(d2) - ((double) iAbs)) * d3;
        int i2 = (int) dAbs;
        return new Triple<>(Integer.valueOf(iAbs), Integer.valueOf(i2), Double.valueOf(Math.rint(((dAbs - ((double) i2)) * d3) * ((double) 100)) / 100.0d));
    }
}
