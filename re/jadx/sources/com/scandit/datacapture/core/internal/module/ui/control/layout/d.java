package com.scandit.datacapture.core.internal.module.ui.control.layout;

import com.scandit.datacapture.core.common.geometry.Anchor;

/* JADX INFO: loaded from: classes19.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Anchor[] f6816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Anchor[] f6817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Anchor[] f6818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Anchor[] f6819d;

    static {
        Anchor anchor = Anchor.TOP_LEFT;
        Anchor anchor2 = Anchor.TOP_CENTER;
        Anchor anchor3 = Anchor.CENTER_LEFT;
        Anchor anchor4 = Anchor.CENTER;
        Anchor anchor5 = Anchor.BOTTOM_LEFT;
        Anchor anchor6 = Anchor.BOTTOM_CENTER;
        f6816a = new Anchor[]{anchor, anchor2, anchor3, anchor4, anchor5, anchor6};
        Anchor anchor7 = Anchor.TOP_RIGHT;
        Anchor anchor8 = Anchor.CENTER_RIGHT;
        Anchor anchor9 = Anchor.BOTTOM_RIGHT;
        f6817b = new Anchor[]{anchor7, anchor8, anchor9};
        f6818c = new Anchor[]{anchor7, anchor2, anchor};
        f6819d = new Anchor[]{anchor3, anchor4, anchor8, anchor5, anchor6, anchor9};
    }
}
