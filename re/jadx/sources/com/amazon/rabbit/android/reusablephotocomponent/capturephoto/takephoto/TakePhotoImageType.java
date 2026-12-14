package com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto;

import com.amazon.rabbit.android.business.photos.ServicePhotoCaptureAndUploadManager;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TakePhotoTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/capturephoto/takephoto/TakePhotoImageType;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTO_ON_DELIVERY", "PHOTO_ON_ATTENDED_DELIVERY", "LOCKBOX_KEY", "PHOTO_ON_NON_DELIVERY", "PHOTO_ON_PICKUP", "PHOTO_ON_NON_PICKUP", "PHOTO_OF_DEPARTURE_SHEET", ServicePhotoCaptureAndUploadManager.IMAGE_TYPE, "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TakePhotoImageType {
    PHOTO_ON_DELIVERY,
    PHOTO_ON_ATTENDED_DELIVERY,
    LOCKBOX_KEY,
    PHOTO_ON_NON_DELIVERY,
    PHOTO_ON_PICKUP,
    PHOTO_ON_NON_PICKUP,
    PHOTO_OF_DEPARTURE_SHEET,
    PHOTO_ON_SERVICE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<TakePhotoImageType> getEntries() {
        return $ENTRIES;
    }
}
