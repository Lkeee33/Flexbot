package com.amazon.rabbit.android.data.securePhoto.model;

import a.G$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class SecurePhoto {
    public final String imageBase64;
    public final String imageId;
    public final SecurePhotoMetadata metadata;

    public SecurePhoto(String str, SecurePhotoMetadata securePhotoMetadata, String str2) {
        Preconditions.checkArgument(!TextUtils.isEmpty(str), "imageId must be provided");
        this.imageId = str;
        Preconditions.checkNotNull(securePhotoMetadata, "metadata must be provided");
        this.metadata = securePhotoMetadata;
        Preconditions.checkArgument(!TextUtils.isEmpty(str2), "imageBase64 must be provided");
        this.imageBase64 = str2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SecurePhoto(imageId=");
        sb.append(this.imageId);
        sb.append(", metadata=");
        sb.append(this.metadata);
        sb.append(", imageBase64=");
        return G$$ExternalSyntheticOutline0.m(sb, this.imageBase64, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
