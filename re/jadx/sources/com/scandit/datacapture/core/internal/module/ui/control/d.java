package com.scandit.datacapture.core.internal.module.ui.control;

import android.graphics.Bitmap;
import com.scandit.datacapture.core.internal.module.utils.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f6805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ToggleImageButton f6806b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Bitmap bitmap, ToggleImageButton toggleImageButton) {
        super(1);
        this.f6805a = bitmap;
        this.f6806b = toggleImageButton;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToggleImageButton it = (ToggleImageButton) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f6806b.setImageDrawable(new l(this.f6805a, ((Number) ToggleImageButton.f6786e.getValue()).floatValue()));
        return Unit.INSTANCE;
    }
}
