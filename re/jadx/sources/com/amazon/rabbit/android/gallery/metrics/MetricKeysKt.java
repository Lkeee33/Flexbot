package com.amazon.rabbit.android.gallery.metrics;

import kotlin.Metadata;

/* JADX INFO: compiled from: MetricKeys.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"POLAROID_DOWNLOAD_TYPE", "", "GUIDANCE_IMAGE_DOWNLOAD_TYPE", "HOST_SCREEN_GALLERY", "galleryRenderMetricType", "source", "Lcom/amazon/rabbit/android/gallery/metrics/GalleryPhotoSource;", "RabbitAndroidGallery_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MetricKeysKt {
    public static final String GUIDANCE_IMAGE_DOWNLOAD_TYPE = "guidance_image";
    public static final String HOST_SCREEN_GALLERY = "gallery";
    public static final String POLAROID_DOWNLOAD_TYPE = "polaroid_address_image";

    public static final String galleryRenderMetricType(GalleryPhotoSource galleryPhotoSource) {
        if (galleryPhotoSource == null) {
            galleryPhotoSource = GalleryPhotoSource.POLAROID;
        }
        return galleryPhotoSource.getMetricValue();
    }
}
