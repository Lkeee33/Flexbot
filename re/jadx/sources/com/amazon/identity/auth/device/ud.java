package com.amazon.identity.auth.device;

import org.w3c.dom.Element;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ud extends yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2851b;

    public ud(String str, String str2) {
        this.f2850a = str;
        this.f2851b = str2;
    }

    @Override // com.amazon.identity.auth.device.yd
    public final void a(Element element) {
        element.setAttribute(this.f2850a, this.f2851b);
    }
}
