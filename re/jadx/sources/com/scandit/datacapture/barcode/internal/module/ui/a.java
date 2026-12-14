package com.scandit.datacapture.barcode.internal.module.ui;

import android.util.Size;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f5486a = new a();

    public static boolean a(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return size.getHeight() > size.getWidth();
    }

    public static boolean a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getHeight() > view.getWidth();
    }
}
