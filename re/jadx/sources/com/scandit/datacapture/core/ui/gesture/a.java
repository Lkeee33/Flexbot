package com.scandit.datacapture.core.ui.gesture;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FocusGesture f7531a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FocusGesture focusGesture) {
        super(0);
        this.f7531a = focusGesture;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f7531a;
    }
}
