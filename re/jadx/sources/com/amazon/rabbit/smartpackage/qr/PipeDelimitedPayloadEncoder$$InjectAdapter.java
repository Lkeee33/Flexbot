package com.amazon.rabbit.smartpackage.qr;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes17.dex */
public final class PipeDelimitedPayloadEncoder$$InjectAdapter extends Binding<PipeDelimitedPayloadEncoder> implements Provider<PipeDelimitedPayloadEncoder> {
    public PipeDelimitedPayloadEncoder$$InjectAdapter() {
        super("com.amazon.rabbit.smartpackage.qr.PipeDelimitedPayloadEncoder", "members/com.amazon.rabbit.smartpackage.qr.PipeDelimitedPayloadEncoder", false, PipeDelimitedPayloadEncoder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public PipeDelimitedPayloadEncoder get() {
        return new PipeDelimitedPayloadEncoder();
    }
}
