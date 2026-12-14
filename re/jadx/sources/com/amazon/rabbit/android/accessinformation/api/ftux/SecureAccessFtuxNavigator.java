package com.amazon.rabbit.android.accessinformation.api.ftux;

import android.content.Context;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import com.amazon.rabbit.lasthundredyards.models.Stop;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SecureAccessFtuxNavigator.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\\\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/ftux/SecureAccessFtuxNavigator;", "", "showSecureAccessNaviGuidanceIfAvailable", "", "activityContext", "Landroid/content/Context;", "stop", "Lcom/amazon/rabbit/lasthundredyards/models/Stop;", "showSecureAccessLockboxNaviGuidanceIfAvailable", QueryValidator.TR_ID_PARAM, "", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "stopId", "addressId", "substopKey", "unitPlaceId", "buildingPlaceId", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SecureAccessFtuxNavigator {
    void showSecureAccessLockboxNaviGuidanceIfAvailable(Context activityContext, List<String> transportRequestIds, String accessPointId, String stopId, String addressId, String substopKey, String unitPlaceId, String buildingPlaceId, String ingressPoint);

    void showSecureAccessNaviGuidanceIfAvailable(Context activityContext, Stop stop);
}
