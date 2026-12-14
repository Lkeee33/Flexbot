package com.amazon.rabbit.android.onroad.core.packages;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class ProductDetailsHelper$$InjectAdapter extends Binding<ProductDetailsHelper> implements Provider<ProductDetailsHelper> {
    public ProductDetailsHelper$$InjectAdapter() {
        super("com.amazon.rabbit.android.onroad.core.packages.ProductDetailsHelper", "members/com.amazon.rabbit.android.onroad.core.packages.ProductDetailsHelper", false, ProductDetailsHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ProductDetailsHelper get() {
        return new ProductDetailsHelper();
    }
}
