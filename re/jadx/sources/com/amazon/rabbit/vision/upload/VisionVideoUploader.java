package com.amazon.rabbit.vision.upload;

import com.amazon.rabbit.vision.model.upload.VideoMetadata;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: VisionVideoUploader.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/vision/upload/VisionVideoUploader;", "", "uploadVideo", "", "videoByteStream", "", "metadata", "Lcom/amazon/rabbit/vision/model/upload/VideoMetadata;", "([BLcom/amazon/rabbit/vision/model/upload/VideoMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VisionVideoUploader {
    Object uploadVideo(byte[] bArr, VideoMetadata videoMetadata, Continuation<? super Boolean> continuation);
}
