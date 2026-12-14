package com.amazon.rabbit.smartpackage.qr;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class QrPayloadPaginator$$InjectAdapter extends Binding<QrPayloadPaginator> implements Provider<QrPayloadPaginator> {
    public QrPayloadPaginator$$InjectAdapter() {
        super("com.amazon.rabbit.smartpackage.qr.QrPayloadPaginator", "members/com.amazon.rabbit.smartpackage.qr.QrPayloadPaginator", false, QrPayloadPaginator.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public QrPayloadPaginator get() {
        return new QrPayloadPaginator();
    }
}
