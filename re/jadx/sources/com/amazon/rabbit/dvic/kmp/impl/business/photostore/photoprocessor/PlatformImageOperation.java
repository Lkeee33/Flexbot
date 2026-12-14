package com.amazon.rabbit.dvic.kmp.impl.business.photostore.photoprocessor;

import android.graphics.Bitmap;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformImageOperation.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u0003j\u0002`\u0004H&¢\u0006\u0002\u0010\u000bJ%\u0010\f\u001a\u00060\u0003j\u0002`\u00042\n\u0010\n\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\r\u001a\u00020\tH&¢\u0006\u0002\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\u0010\n\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0010\u001a\u00020\u0011H&¢\u0006\u0002\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00142\n\u0010\n\u001a\u00060\u0003j\u0002`\u0004H&¢\u0006\u0002\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/PlatformImageOperation;", "", "decode", "Landroid/graphics/Bitmap;", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/PlatformImage;", "bytes", "", "([B)Landroid/graphics/Bitmap;", "getImageDimension", "Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ImageDimension;", "image", "(Landroid/graphics/Bitmap;)Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ImageDimension;", "resize", "imageDimension", "(Landroid/graphics/Bitmap;Lcom/amazon/rabbit/dvic/kmp/impl/business/photostore/photoprocessor/ImageDimension;)Landroid/graphics/Bitmap;", "encodeJpeg", "quality", "", "(Landroid/graphics/Bitmap;F)[B", "dispose", "", "(Landroid/graphics/Bitmap;)V", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlatformImageOperation {
    Bitmap decode(byte[] bytes);

    void dispose(Bitmap image);

    byte[] encodeJpeg(Bitmap image, float quality);

    ImageDimension getImageDimension(Bitmap image);

    Bitmap resize(Bitmap image, ImageDimension imageDimension);
}
