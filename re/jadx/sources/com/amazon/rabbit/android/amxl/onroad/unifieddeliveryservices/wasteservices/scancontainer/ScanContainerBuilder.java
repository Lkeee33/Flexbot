package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer;

import android.content.Context;
import android.view.ViewGroup;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.brics.ViewBuilder;
import com.amazon.rabbit.brics.ViewRouter;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanContainerBuilder.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerBuilder;", "Lcom/amazon/rabbit/brics/ViewBuilder;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerView;", "<init>", "()V", "onCreateView", "context", "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/brics/ViewRouter;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScanContainerBuilder implements ViewBuilder<ScanContainerView> {
    @Inject
    public ScanContainerBuilder() {
    }

    public final ViewRouter<?, ?> build() {
        DaggerAndroid.inject(this);
        return new ScanContainerRouter(new ScanContainerInteractor(), this);
    }

    @Override // com.amazon.rabbit.brics.ViewBuilder
    public ScanContainerView onCreateView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
