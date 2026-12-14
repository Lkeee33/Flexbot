package com.mrousavy.camera.core;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class ViewNotFoundError extends CameraError {
    public ViewNotFoundError(int i2) {
        super("system", "view-not-found", Transition$$ExternalSyntheticLambda2.m(i2, "The given view (ID ", ") was not found in the view manager."), null);
    }
}
