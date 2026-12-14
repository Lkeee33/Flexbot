package com.scandit.datacapture.core.ui.gesture;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ZoomGesture f7534a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ZoomGesture zoomGesture) {
        super(0);
        this.f7534a = zoomGesture;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f7534a;
    }
}
