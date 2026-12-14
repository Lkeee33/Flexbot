package com.scandit.datacapture.barcode.internal.module.ui.popover;

import android.util.Size;

/* JADX INFO: loaded from: classes19.dex */
public final class J {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5536c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EnumC3073j f5534a = EnumC3073j.VERTICAL;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EnumC3075o f5537d = EnumC3075o.VERTICAL_BELOW;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Size f5538e = new Size(0, 0);

    public static final void a(J j2, N n2, O o2) {
        j2.getClass();
        j2.f5534a = EnumC3073j.HORIZONTAL;
        j2.f5535b = (n2.f5557a - n2.f5559c) - o2.f5561a.getWidth();
        j2.f5536c = n2.f5558b - P.a(o2.f5561a);
        j2.f5537d = EnumC3075o.HORIZONTAL_LEFT;
    }

    public static final void b(J j2, N n2, O o2) {
        j2.getClass();
        j2.f5534a = EnumC3073j.HORIZONTAL;
        j2.f5535b = n2.f5557a + n2.f5559c;
        j2.f5536c = n2.f5558b - P.a(o2.f5561a);
        j2.f5537d = EnumC3075o.HORIZONTAL_RIGHT;
    }

    public static final void c(J j2, N n2, O o2) {
        j2.getClass();
        j2.f5534a = EnumC3073j.VERTICAL;
        j2.f5535b = n2.f5557a - P.b(o2.f5562b);
        j2.f5536c = (n2.f5558b - n2.f5560d) - o2.f5562b.getHeight();
        j2.f5537d = EnumC3075o.VERTICAL_ABOVE;
    }

    public static final void d(J j2, N n2, O o2) {
        j2.getClass();
        j2.f5534a = EnumC3073j.VERTICAL;
        j2.f5535b = n2.f5557a - P.b(o2.f5562b);
        j2.f5536c = n2.f5558b + n2.f5560d;
        j2.f5537d = EnumC3075o.VERTICAL_BELOW;
    }
}
