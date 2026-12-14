package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.play.core.integrity.be;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.info.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C2974c extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be f4071a;

    public C2974c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        be rowFactory = new be(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rowFactory, "rowFactory");
        super(context);
        this.f4071a = rowFactory;
        setId(View.generateViewId());
        setOrientation(1);
        setShowDividers(2);
    }
}
