package com.amazon.rabbit.dvic.kmp.impl.business.photostore.photoprocessor;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoProcessor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/PhotoProcessor;", "", "createResizedImageAndThumbnail", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ResizedImage;", "srcImage", "Landroid/graphics/Bitmap;", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/PlatformImage;", "(Landroid/graphics/Bitmap;)Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ResizedImage;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoProcessor {
    ResizedImage createResizedImageAndThumbnail(Bitmap srcImage);
}
