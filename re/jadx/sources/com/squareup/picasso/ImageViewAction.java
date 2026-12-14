package com.squareup.picasso;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes19.dex */
public final class ImageViewAction extends Action<ImageView> {
    public Callback callback;

    @Override // com.squareup.picasso.Action
    public final void cancel() {
        this.cancelled = true;
        if (this.callback != null) {
            this.callback = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.picasso.Action
    public final void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError("Attempted to complete action with no result!\n" + this);
        }
        ImageView imageView = (ImageView) this.target.get();
        if (imageView == null) {
            return;
        }
        PicassoDrawable.setBitmap(imageView, this.picasso.context, bitmap, loadedFrom, this.noFade, false);
        Callback callback = this.callback;
        if (callback != null) {
            callback.onSuccess();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.squareup.picasso.Action
    public final void error() {
        Callback callback;
        if (((ImageView) this.target.get()) == null || (callback = this.callback) == null) {
            return;
        }
        callback.onError();
    }
}
