package com.amazon.rabbit.android.accessinformation.api.navigation;

import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbit.lasthundredyards.models.Stop;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureAccessGuidanceInputBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J^\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0016\u001a\u00020\u0015H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceInputBuilder;", "", "getSecureAccessGuidanceStateMachineInput", "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessGuidanceInput;", "stop", "Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "getSecureAccessLockboxGuidanceStateMachineInput", "Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessLockboxGuidanceInput;", QueryValidator.TR_ID_PARAM, "", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "stopId", "addressId", "substopKey", "unitPlaceId", "buildingPlaceId", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "isManualLaunch", "", "getSecureAccessGuidancePreCheckStateMachineInput", "Lcom/google/gson/JsonObject;", "getSecureAccessLockboxGuidancePreCheckStateMachineInput", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessGuidanceInputBuilder {

    /* JADX INFO: compiled from: SecureAccessGuidanceInputBuilder.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ SecureAccessLockboxGuidanceInput getSecureAccessLockboxGuidanceStateMachineInput$default(SecureAccessGuidanceInputBuilder secureAccessGuidanceInputBuilder, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z2, int i2, Object obj) {
        if (obj == null) {
            return secureAccessGuidanceInputBuilder.getSecureAccessLockboxGuidanceStateMachineInput(list, str, str2, str3, str4, str5, str6, str7, (i2 & 256) != 0 ? false : z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSecureAccessLockboxGuidanceStateMachineInput");
    }

    JsonObject getSecureAccessGuidancePreCheckStateMachineInput(Stop stop);

    SecureAccessGuidanceInput getSecureAccessGuidanceStateMachineInput(Stop stop);

    JsonObject getSecureAccessLockboxGuidancePreCheckStateMachineInput();

    SecureAccessLockboxGuidanceInput getSecureAccessLockboxGuidanceStateMachineInput(List<String> transportRequestIds, String accessPointId, String stopId, String addressId, String substopKey, String unitPlaceId, String buildingPlaceId, String ingressPoint, boolean isManualLaunch);
}
