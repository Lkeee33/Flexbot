package com.amazon.rabbit.android.presentation.genericstackedcontent;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageContent.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/genericstackedcontent/ImageContent;", "Lcom/amazon/rabbit/android/presentation/genericstackedcontent/GenericContent;", "imgResource", "", "<init>", "(I)V", "getImgResource", "()I", "getView", "Landroid/view/View;", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ImageContent implements GenericContent {
    public static final int $stable = 0;
    private final int imgResource;

    public ImageContent(@DrawableRes int i2) {
        this.imgResource = i2;
    }

    public final int getImgResource() {
        return this.imgResource;
    }

    @Override // com.amazon.rabbit.android.presentation.genericstackedcontent.GenericContent
    public View getView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(this.imgResource);
        return imageView;
    }
}
