package com.amazon.rabbit.android.accessinformation.api.gate;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import kotlin.Metadata;

/* JADX INFO: compiled from: BusinessHoursGuardrailGate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailGate;", "", "isEnabled", "", "()Z", "evaluate", "Lcom/amazon/rabbit/android/accessinformation/api/gate/BusinessHoursGuardrailResult;", "accessPointName", "", PlaceEnrichmentDaoImpl.COL_PLACE_ID, "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BusinessHoursGuardrailGate {
    BusinessHoursGuardrailResult evaluate(String accessPointName, String placeId);

    boolean isEnabled();
}
