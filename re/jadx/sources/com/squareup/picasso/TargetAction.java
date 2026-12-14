package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes19.dex */
public final class TargetAction extends Action<Target> {
    @Override // com.squareup.picasso.Action
    public final void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
        if (bitmap == null) {
            throw new AssertionError("Attempted to complete action with no result!\n" + this);
        }
        Target target = getTarget();
        if (target != null) {
            target.onBitmapLoaded(bitmap, loadedFrom);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.Action
    public final void error() {
        Target target = getTarget();
        if (target != null) {
            target.onBitmapFailed(null);
        }
    }
}
