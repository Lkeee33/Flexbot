package com.amazon.rabbit.cvcheckin;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: CvCheckinRemoteConfig.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/cvcheckin/CvCheckinRemoteConfigComponent;", "", "provideCvCheckinEnrollment", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideCvCheckinAutoCheckin", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CvCheckinRemoteConfigComponent {

    /* JADX INFO: compiled from: CvCheckinRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideCvCheckinAutoCheckin(CvCheckinRemoteConfigComponent cvCheckinRemoteConfigComponent) {
            return CvCheckinRemoteConfigComponent.super.provideCvCheckinAutoCheckin();
        }

        @Deprecated
        public static RemoteConfigId provideCvCheckinEnrollment(CvCheckinRemoteConfigComponent cvCheckinRemoteConfigComponent) {
            return CvCheckinRemoteConfigComponent.super.provideCvCheckinEnrollment();
        }
    }

    default RemoteConfigId provideCvCheckinAutoCheckin() {
        return CvCheckinRemoteConfig.INSTANCE.getCvCheckinAutoCheckin();
    }

    default RemoteConfigId provideCvCheckinEnrollment() {
        return CvCheckinRemoteConfig.INSTANCE.getCvCheckinEnrollment();
    }
}
