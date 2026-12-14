package com.withpersona.sdk2.markwon.image;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes19.dex */
public abstract class AsyncDrawableLoader {
    @NonNull
    public static AsyncDrawableLoader noOp() {
        return new AsyncDrawableLoaderNoOp();
    }
}
