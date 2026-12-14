package com.amazon.rabbit.android.data.gateway.translators;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class JSONHelper$$InjectAdapter extends Binding<JSONHelper> implements Provider<JSONHelper> {
    public JSONHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.data.gateway.translators.JSONHelper", "members/com.amazon.rabbit.android.data.gateway.translators.JSONHelper", false, JSONHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public JSONHelper get() {
        return new JSONHelper();
    }
}
