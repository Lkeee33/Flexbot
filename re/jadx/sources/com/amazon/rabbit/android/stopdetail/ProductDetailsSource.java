package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.unifiedpickups.presentation.productdetails.ProductDetailsRow;
import com.eze.api.EzeAPIConstants;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProductDetailsSource.kt */
/* JADX INFO: loaded from: classes11.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005J\u0006\u0010\f\u001a\u00020\tR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/ProductDetailsSource;", "", "<init>", "()V", "current", "", "", "Lcom/amazon/rabbit/unifiedpickups/presentation/productdetails/ProductDetailsRow;", "set", "", EzeAPIConstants.KEY_PRODUCT_DETAILS, "get", "clear", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProductDetailsSource {
    private volatile Map<String, ProductDetailsRow> current = MapsKt__MapsKt.emptyMap();

    @Inject
    public ProductDetailsSource() {
    }

    public final void clear() {
        this.current = MapsKt__MapsKt.emptyMap();
    }

    public final Map<String, ProductDetailsRow> get() {
        return this.current;
    }

    public final void set(Map<String, ProductDetailsRow> productDetails) {
        Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        this.current = productDetails;
    }
}
