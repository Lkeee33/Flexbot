package com.amazon.rabbit.android.accessinformation.api.gate;

import com.amazon.keygatewayservice.constants.AccessPointType;
import kotlin.Metadata;

/* JADX INFO: compiled from: AccessDistanceGate.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/gate/AccessDistanceGate;", "", "isDistanceBadgeSupported", "", "isPillBadgeEnabled", "accessPointType", "Lcom/amazon/keygatewayservice/constants/AccessPointType;", "isGuardrailEnabled", "distanceFromAccessPointInMeters", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AccessDistanceGate {
    boolean isDistanceBadgeSupported();

    boolean isGuardrailEnabled(AccessPointType accessPointType, float distanceFromAccessPointInMeters);

    boolean isPillBadgeEnabled(AccessPointType accessPointType);
}
