package com.amazon.rabbit.android.reusablephotocomponent.uploadphoto.fetchphoto;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FetchImageBase64DataTask.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/reusablephotocomponent/uploadphoto/fetchphoto/PhotoFileNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "photoId", "", "<init>", "(Ljava/lang/String;)V", "RabbitReusablePhotoComponent-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoFileNotFoundException extends Exception {
    public PhotoFileNotFoundException(String str) {
        super(RoomMasterTable$$ExternalSyntheticOutline0.m(str, "photoId", "photoId: ", str, " unable to load file from AssetCache"));
    }
}
