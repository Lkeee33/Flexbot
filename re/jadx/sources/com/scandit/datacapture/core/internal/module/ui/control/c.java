package com.scandit.datacapture.core.internal.module.ui.control;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class c extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ToggleImageButton f6792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6793b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ToggleImageButton toggleImageButton, boolean z2) {
        super(1);
        this.f6792a = toggleImageButton;
        this.f6793b = z2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToggleImageButton it = (ToggleImageButton) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f6792a.setVisibility(this.f6793b ? 0 : 8);
        return Unit.INSTANCE;
    }
}
