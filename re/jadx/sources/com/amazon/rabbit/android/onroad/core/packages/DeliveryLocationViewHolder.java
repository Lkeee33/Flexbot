package com.amazon.rabbit.android.onroad.core.packages;

import android.content.res.Resources;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeViewHolders.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0014R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/DeliveryLocationViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/core/packages/ServiceLocationRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "deliveryLocationText", "Landroid/widget/TextView;", "doRender", "", "value", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeliveryLocationViewHolder extends RenderingViewHolder<ServiceLocationRow> {
    private final TextView deliveryLocationText;
    private final Resources resources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryLocationViewHolder(View view) {
        super(ServiceLocationRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.resources = view.getResources();
        View viewFindViewById = view.findViewById(R.id.delivery_location_type);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.deliveryLocationText = (TextView) viewFindViewById;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(ServiceLocationRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.deliveryLocationText.setText(Html.fromHtml(this.resources.getString(R.string.detail_drawer_uds_deliver_to_label, value.getServiceLocation())));
    }
}
