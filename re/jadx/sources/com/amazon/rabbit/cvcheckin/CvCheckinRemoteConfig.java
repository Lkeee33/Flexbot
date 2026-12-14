package com.amazon.rabbit.cvcheckin;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CvCheckinRemoteConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/cvcheckin/CvCheckinRemoteConfig;", "", "<init>", "()V", "cvCheckinEnrollment", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getCvCheckinEnrollment", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "cvCheckinAutoCheckin", "getCvCheckinAutoCheckin", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CvCheckinRemoteConfig {
    public static final CvCheckinRemoteConfig INSTANCE = new CvCheckinRemoteConfig();
    private static final RemoteConfigId cvCheckinAutoCheckin;
    private static final RemoteConfigId cvCheckinEnrollment;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.BOOLEAN;
        cvCheckinEnrollment = new RemoteConfigKey("CV_CHECKIN_ENROLLMENT", remoteConfigValueType, false, 4, null);
        cvCheckinAutoCheckin = new RemoteConfigKey("CV_CHECKIN_AUTO_CHECKIN", remoteConfigValueType, false, 4, null);
    }

    private CvCheckinRemoteConfig() {
    }

    public final RemoteConfigId getCvCheckinAutoCheckin() {
        return cvCheckinAutoCheckin;
    }

    public final RemoteConfigId getCvCheckinEnrollment() {
        return cvCheckinEnrollment;
    }
}
