package com.amazon.rabbit.pickup.routeexception;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes16.dex */
public final class BottomSheetBuilder$$InjectAdapter extends Binding<BottomSheetBuilder> implements Provider<BottomSheetBuilder> {
    public BottomSheetBuilder$$InjectAdapter() {
        super("com.amazon.rabbit.pickup.routeexception.BottomSheetBuilder", "members/com.amazon.rabbit.pickup.routeexception.BottomSheetBuilder", false, BottomSheetBuilder.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public BottomSheetBuilder get() {
        return new BottomSheetBuilder();
    }
}
