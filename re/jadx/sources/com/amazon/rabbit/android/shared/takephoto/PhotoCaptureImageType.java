package com.amazon.rabbit.android.shared.takephoto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PhotoCaptureBaseStateMachineInput.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/shared/takephoto/PhotoCaptureImageType;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTO_ON_DELIVERY", "PHOTO_ON_ATTENDED_DELIVERY", "LOCKBOX_KEY", "PHOTO_ON_NON_DELIVERY", "PHOTO_ON_PICKUP", "PHOTO_ON_NON_PICKUP", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PhotoCaptureImageType {
    PHOTO_ON_DELIVERY,
    PHOTO_ON_ATTENDED_DELIVERY,
    LOCKBOX_KEY,
    PHOTO_ON_NON_DELIVERY,
    PHOTO_ON_PICKUP,
    PHOTO_ON_NON_PICKUP;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<PhotoCaptureImageType> getEntries() {
        return $ENTRIES;
    }
}
