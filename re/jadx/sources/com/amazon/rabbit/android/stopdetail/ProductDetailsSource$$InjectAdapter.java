package com.amazon.rabbit.android.stopdetail;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes11.dex */
public final class ProductDetailsSource$$InjectAdapter extends Binding<ProductDetailsSource> implements Provider<ProductDetailsSource> {
    public ProductDetailsSource$$InjectAdapter() {
        super("com.amazon.rabbit.android.stopdetail.ProductDetailsSource", "members/com.amazon.rabbit.android.stopdetail.ProductDetailsSource", true, ProductDetailsSource.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public ProductDetailsSource get() {
        return new ProductDetailsSource();
    }
}
