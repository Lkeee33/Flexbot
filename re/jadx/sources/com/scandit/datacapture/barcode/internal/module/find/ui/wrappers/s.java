package com.scandit.datacapture.barcode.internal.module.find.ui.wrappers;

import android.content.Context;
import android.widget.FrameLayout;
import com.scandit.datacapture.barcode.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class s extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.scandit.datacapture.barcode.internal.module.ui.shutterbutton.f f5101a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(com.scandit.datacapture.barcode.internal.module.ui.shutterbutton.f fVar) {
        super(1);
        this.f5101a = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FrameLayout frameLayout = new FrameLayout(it);
        frameLayout.setId(R$id.sc_find_shutter_button_container_view);
        frameLayout.setClipChildren(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(this.f5101a, layoutParams);
        frameLayout.setVisibility(4);
        return frameLayout;
    }
}
