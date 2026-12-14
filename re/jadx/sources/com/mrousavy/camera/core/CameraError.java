package com.mrousavy.camera.core;

import androidx.room.InvalidationTracker$Companion$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraError.kt */
/* JADX INFO: loaded from: classes17.dex */
public abstract class CameraError extends Throwable {
    public final String domain;
    public final String id;
    public final String message;

    /* JADX WARN: Illegal instructions before constructor call */
    public CameraError(String domain, String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        StringBuilder sbM = InvalidationTracker$Companion$$ExternalSyntheticOutline0.m(str, "id", str2, "message", "[");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, domain, "/", str, "] ");
        sbM.append(str2);
        super(sbM.toString(), th);
        this.domain = domain;
        this.id = str;
        this.message = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.message;
    }
}
