package com.withpersona.sdk2.inquiry.network.upload;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;

/* JADX INFO: compiled from: VideoUploadResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/upload/VideoUploadResponse;", "", "VideoFileMetadata", "AdditionalVideoFileMetadata", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoUploadResponse {
    public final Long fileByteSize;
    public final String fileContentType;
    public final Boolean fileEncrypted;
    public final String fileKey;
    public final VideoFileMetadata fileMetadata;
    public final String fileName;

    /* JADX INFO: compiled from: VideoUploadResponse.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/upload/VideoUploadResponse$AdditionalVideoFileMetadata;", "", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AdditionalVideoFileMetadata {
        public final Double chunkNumber;
        public final Boolean isLastChunk;
        public final Long recordingStartTime;

        public AdditionalVideoFileMetadata(Double d2, Long l2, Boolean bool) {
            this.chunkNumber = d2;
            this.recordingStartTime = l2;
            this.isLastChunk = bool;
        }
    }

    /* JADX INFO: compiled from: VideoUploadResponse.kt */
    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/upload/VideoUploadResponse$VideoFileMetadata;", "", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class VideoFileMetadata {
        public final AdditionalVideoFileMetadata additionalMetadata;
        public final Boolean analyzed;
        public final Boolean encrypted;

        public VideoFileMetadata(Boolean bool, Boolean bool2, AdditionalVideoFileMetadata additionalVideoFileMetadata) {
            this.analyzed = bool;
            this.encrypted = bool2;
            this.additionalMetadata = additionalVideoFileMetadata;
        }
    }

    public VideoUploadResponse(String str, String str2, Boolean bool, String str3, Long l2, VideoFileMetadata videoFileMetadata) {
        this.fileKey = str;
        this.fileName = str2;
        this.fileEncrypted = bool;
        this.fileContentType = str3;
        this.fileByteSize = l2;
        this.fileMetadata = videoFileMetadata;
    }
}
