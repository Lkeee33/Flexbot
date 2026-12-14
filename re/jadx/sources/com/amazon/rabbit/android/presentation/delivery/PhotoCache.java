package com.amazon.rabbit.android.presentation.delivery;

import android.graphics.Bitmap;
import com.amazon.location.model.Location;
import com.amazon.rabbit.android.shared.imageupload.ImageUploadType;

/* JADX INFO: loaded from: classes9.dex */
public interface PhotoCache {

    @Deprecated
    public interface DownloadBitmapFactory {
        Bitmap downloadBitmapFrom(String str);
    }

    @Deprecated
    public interface LoadCallbacks {
        void onFail();

        void onSuccess(Bitmap bitmap);
    }

    void clearImageUploadingState();

    byte[] compressImageForPODUpload(Bitmap bitmap);

    Bitmap getBitmap();

    byte[] getCompressedImage();

    @Deprecated
    void getDownloadedBitmap(String str, LoadCallbacks loadCallbacks);

    ImageUploadType getImageType();

    @Deprecated
    String getKey();

    Location getLocation();

    @Deprecated
    boolean hasImageUrl();

    void resetInstance();

    @Deprecated
    void resetInstance(String str);

    void setBitmap(Bitmap bitmap);

    void setImageType(ImageUploadType imageUploadType);

    void setLocation(Location location);

    void setToImageUploadingState();
}
