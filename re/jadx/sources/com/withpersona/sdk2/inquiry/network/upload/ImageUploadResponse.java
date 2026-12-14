package com.withpersona.sdk2.inquiry.network.upload;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImageUploadResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/upload/ImageUploadResponse;", "", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageUploadResponse {
    public final Long fileByteSize;
    public final String fileContentType;
    public final Boolean fileEncrypted;
    public final String fileKey;
    public final String fileName;

    public ImageUploadResponse(String str, String str2, Boolean bool, String str3, Long l2) {
        this.fileKey = str;
        this.fileName = str2;
        this.fileEncrypted = bool;
        this.fileContentType = str3;
        this.fileByteSize = l2;
    }
}
