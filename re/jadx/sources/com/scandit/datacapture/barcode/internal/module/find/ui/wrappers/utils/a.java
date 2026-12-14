package com.scandit.datacapture.barcode.internal.module.find.ui.wrappers.utils;

import com.scandit.datacapture.core.common.geometry.Anchor;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: loaded from: classes19.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f5108a;

    static {
        Anchor anchor = Anchor.TOP_LEFT;
        Anchor anchor2 = Anchor.BOTTOM_LEFT;
        f5108a = MapsKt__MapsKt.mapOf(TuplesKt.to(anchor, anchor2), TuplesKt.to(Anchor.TOP_CENTER, Anchor.CENTER_LEFT), TuplesKt.to(Anchor.TOP_RIGHT, anchor), TuplesKt.to(anchor2, Anchor.BOTTOM_RIGHT));
    }
}
