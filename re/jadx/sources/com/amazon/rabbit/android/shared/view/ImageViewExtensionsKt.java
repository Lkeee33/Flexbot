package com.amazon.rabbit.android.shared.view;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;

/* JADX INFO: compiled from: ImageViewExtensions.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004¨\u0006\u0005"}, d2 = {"drawableDelegate", "Lkotlin/properties/ReadWriteProperty;", "", "Landroid/graphics/drawable/Drawable;", "Landroid/widget/ImageView;", "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImageViewExtensionsKt {
    public static final ReadWriteProperty<Object, Drawable> drawableDelegate(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        return new DrawableDelegate(imageView);
    }
}
