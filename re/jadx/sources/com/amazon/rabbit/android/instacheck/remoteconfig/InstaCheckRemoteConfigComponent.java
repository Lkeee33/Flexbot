package com.amazon.rabbit.android.instacheck.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import kotlin.Metadata;

/* JADX INFO: compiled from: InstaCheckRemoteConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0017J\b\u0010\u0005\u001a\u00020\u0003H\u0017J\b\u0010\u0006\u001a\u00020\u0003H\u0017J\b\u0010\u0007\u001a\u00020\u0003H\u0017J\b\u0010\b\u001a\u00020\u0003H\u0017J\b\u0010\t\u001a\u00020\u0003H\u0017J\b\u0010\n\u001a\u00020\u0003H\u0017¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/remoteconfig/InstaCheckRemoteConfigComponent;", "", "provideHumanInPhotoHardblockThreshold", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "provideHumanInPhotoSoftblockThreshold", "provideFaceHardblockThreshold", "provideFaceSoftblockThreshold", "provideInCustomerHandHardblockThreshold", "provideInCustomerHandSoftblockThreshold", "provideMaxHardblockCountPerPhoto", "provideMailroomThreshold", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InstaCheckRemoteConfigComponent {

    /* JADX INFO: compiled from: InstaCheckRemoteConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static RemoteConfigId provideFaceHardblockThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideFaceHardblockThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideFaceSoftblockThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideFaceSoftblockThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideHumanInPhotoHardblockThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideHumanInPhotoHardblockThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideHumanInPhotoSoftblockThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideHumanInPhotoSoftblockThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideInCustomerHandHardblockThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideInCustomerHandHardblockThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideInCustomerHandSoftblockThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideInCustomerHandSoftblockThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideMailroomThreshold(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideMailroomThreshold();
        }

        @Deprecated
        public static RemoteConfigId provideMaxHardblockCountPerPhoto(InstaCheckRemoteConfigComponent instaCheckRemoteConfigComponent) {
            return InstaCheckRemoteConfigComponent.super.provideMaxHardblockCountPerPhoto();
        }
    }

    default RemoteConfigId provideFaceHardblockThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getFaceHardblockThreshold();
    }

    default RemoteConfigId provideFaceSoftblockThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getFaceSoftblockThreshold();
    }

    default RemoteConfigId provideHumanInPhotoHardblockThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getHumanInPhotoHardblockThreshold();
    }

    default RemoteConfigId provideHumanInPhotoSoftblockThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getHumanInPhotoSoftblockThreshold();
    }

    default RemoteConfigId provideInCustomerHandHardblockThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getInCustomerHandHardblockThreshold();
    }

    default RemoteConfigId provideInCustomerHandSoftblockThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getInCustomerHandSoftblockThreshold();
    }

    default RemoteConfigId provideMailroomThreshold() {
        return InstaCheckRemoteConfig.INSTANCE.getMailroomThreshold();
    }

    default RemoteConfigId provideMaxHardblockCountPerPhoto() {
        return InstaCheckRemoteConfig.INSTANCE.getMaxHardblockCountPerPhoto();
    }
}
