package com.scandit.datacapture.core.internal.sdk.utils;

import android.view.View;
import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.sdk.common.geometry.Size2UtilsKt;

/* JADX INFO: loaded from: classes19.dex */
public final class ObjectOverlayUtilsKt {
    public static final Size2 getSize(View view) {
        return view == null ? Size2UtilsKt.getSIZE_2_ZERO() : new Size2(view.getWidth(), view.getHeight());
    }
}
