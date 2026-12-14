package com.mrousavy.camera.core;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class NoDataError extends RecorderError {
    public NoDataError(Throwable th) {
        super("no-data", GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("The Video Recording failed because no data was received! (", th != null ? th.getMessage() : null, ") Did you stop the recording before any Frames arrived?"), th, false);
    }
}
