package com.amazon.identity.auth.device;

import org.w3c.dom.Element;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class vd extends yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2910a;

    public vd(String str) {
        this.f2910a = str;
    }

    @Override // com.amazon.identity.auth.device.yd
    public final void a(Element element) {
        element.appendChild(element.getOwnerDocument().createCDATASection(this.f2910a));
    }
}
