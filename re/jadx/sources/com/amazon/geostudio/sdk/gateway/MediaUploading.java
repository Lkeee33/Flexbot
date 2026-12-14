package com.amazon.geostudio.sdk.gateway;

import com.caverock.androidsvg.SVGParser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MediaUploading.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geostudio/sdk/gateway/MediaUploading;", "", "upload", "Lcom/amazon/geostudio/sdk/gateway/UploadedMediaReference;", SVGParser.XML_STYLESHEET_ATTR_MEDIA, "Lcom/amazon/geostudio/sdk/gateway/CapturedMedia;", "context", "Lcom/amazon/geostudio/sdk/gateway/MediaUploadContext;", "(Lcom/amazon/geostudio/sdk/gateway/CapturedMedia;Lcom/amazon/geostudio/sdk/gateway/MediaUploadContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MediaUploading {
    Object upload(CapturedMedia capturedMedia, MediaUploadContext mediaUploadContext, Continuation<? super UploadedMediaReference> continuation);
}
