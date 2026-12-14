package com.amazon.rabbit.android.onroad.core.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OnRoadCoreRemoteConfig.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/remoteconfig/OnRoadCoreRemoteConfig;", "", "<init>", "()V", "dynamoRedirect", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getDynamoRedirect", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "qcBackendDrivenVisibility", "getQcBackendDrivenVisibility", "lhyScanDetailToggleOffByDefault", "getLhyScanDetailToggleOffByDefault", "jpTimeWindowEnhancement", "getJpTimeWindowEnhancement", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OnRoadCoreRemoteConfig {
    public static final OnRoadCoreRemoteConfig INSTANCE = new OnRoadCoreRemoteConfig();
    private static final RemoteConfigId dynamoRedirect;
    private static final RemoteConfigId jpTimeWindowEnhancement;
    private static final RemoteConfigId lhyScanDetailToggleOffByDefault;
    private static final RemoteConfigId qcBackendDrivenVisibility;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        dynamoRedirect = new RemoteConfigKey("DYNAMO_REDIRECT", remoteConfigValueType, false, 4, null);
        int i2 = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        qcBackendDrivenVisibility = new RemoteConfigKey("QC_BACKEND_DRIVEN_VISIBILITY", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        lhyScanDetailToggleOffByDefault = new RemoteConfigKey("LHY_SCAN_DETAIL_TOGGLE_OFF_BY_DEFAULT", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        jpTimeWindowEnhancement = new RemoteConfigKey("JP_TIME_WINDOW_ENHANCEMENT", remoteConfigValueType, z2, i2, defaultConstructorMarker);
    }

    private OnRoadCoreRemoteConfig() {
    }

    public final RemoteConfigId getDynamoRedirect() {
        return dynamoRedirect;
    }

    public final RemoteConfigId getJpTimeWindowEnhancement() {
        return jpTimeWindowEnhancement;
    }

    public final RemoteConfigId getLhyScanDetailToggleOffByDefault() {
        return lhyScanDetailToggleOffByDefault;
    }

    public final RemoteConfigId getQcBackendDrivenVisibility() {
        return qcBackendDrivenVisibility;
    }
}
