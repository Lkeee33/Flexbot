package com.amazon.rabbit.android.instacheck.remoteconfig;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigKey;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigValueType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InstaCheckRemoteConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/instacheck/remoteconfig/InstaCheckRemoteConfig;", "", "<init>", "()V", "humanInPhotoHardblockThreshold", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "getHumanInPhotoHardblockThreshold", "()Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigId;", "humanInPhotoSoftblockThreshold", "getHumanInPhotoSoftblockThreshold", "faceHardblockThreshold", "getFaceHardblockThreshold", "faceSoftblockThreshold", "getFaceSoftblockThreshold", "inCustomerHandHardblockThreshold", "getInCustomerHandHardblockThreshold", "inCustomerHandSoftblockThreshold", "getInCustomerHandSoftblockThreshold", "maxHardblockCountPerPhoto", "getMaxHardblockCountPerPhoto", "mailroomThreshold", "getMailroomThreshold", "RabbitAndroidInstaCheck_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstaCheckRemoteConfig {
    public static final InstaCheckRemoteConfig INSTANCE = new InstaCheckRemoteConfig();
    private static final RemoteConfigId faceHardblockThreshold;
    private static final RemoteConfigId faceSoftblockThreshold;
    private static final RemoteConfigId humanInPhotoHardblockThreshold;
    private static final RemoteConfigId humanInPhotoSoftblockThreshold;
    private static final RemoteConfigId inCustomerHandHardblockThreshold;
    private static final RemoteConfigId inCustomerHandSoftblockThreshold;
    private static final RemoteConfigId mailroomThreshold;
    private static final RemoteConfigId maxHardblockCountPerPhoto;

    static {
        RemoteConfigValueType remoteConfigValueType = RemoteConfigValueType.DOUBLE;
        humanInPhotoHardblockThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_HUMAN_IN_PHOTO_HARDBLOCK_THRESHOLD", remoteConfigValueType, false, 4, null);
        int i2 = 4;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z2 = false;
        humanInPhotoSoftblockThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_HUMAN_IN_PHOTO_SOFTBLOCK_THRESHOLD", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        faceHardblockThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_FACE_HARDBLOCK_THRESHOLD", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        faceSoftblockThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_FACE_SOFTBLOCK_THRESHOLD", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        inCustomerHandHardblockThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_IN_CUSTOMER_HAND_HARDBLOCK_THRESHOLD", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        inCustomerHandSoftblockThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_IN_CUSTOMER_HAND_SOFTBLOCK_THRESHOLD", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        maxHardblockCountPerPhoto = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_MAX_HARDBLOCK_COUNT_PER_PHOTO", remoteConfigValueType, z2, i2, defaultConstructorMarker);
        mailroomThreshold = new RemoteConfigKey("EGREGIOUS_DELIVERY_BODHI_MODEL_MAILROOM_THRESHOLD", remoteConfigValueType, z2, i2, defaultConstructorMarker);
    }

    private InstaCheckRemoteConfig() {
    }

    public final RemoteConfigId getFaceHardblockThreshold() {
        return faceHardblockThreshold;
    }

    public final RemoteConfigId getFaceSoftblockThreshold() {
        return faceSoftblockThreshold;
    }

    public final RemoteConfigId getHumanInPhotoHardblockThreshold() {
        return humanInPhotoHardblockThreshold;
    }

    public final RemoteConfigId getHumanInPhotoSoftblockThreshold() {
        return humanInPhotoSoftblockThreshold;
    }

    public final RemoteConfigId getInCustomerHandHardblockThreshold() {
        return inCustomerHandHardblockThreshold;
    }

    public final RemoteConfigId getInCustomerHandSoftblockThreshold() {
        return inCustomerHandSoftblockThreshold;
    }

    public final RemoteConfigId getMailroomThreshold() {
        return mailroomThreshold;
    }

    public final RemoteConfigId getMaxHardblockCountPerPhoto() {
        return maxHardblockCountPerPhoto;
    }
}
