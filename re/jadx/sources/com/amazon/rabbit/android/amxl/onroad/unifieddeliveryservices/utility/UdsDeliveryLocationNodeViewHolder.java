package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.amxl.onroad.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsRowViewHolders.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsDeliveryLocationNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsDeliveryLocationRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "deliveryLocation", "Landroid/widget/TextView;", "doRender", "", "value", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UdsDeliveryLocationNodeViewHolder extends RenderingViewHolder<UdsDeliveryLocationRow> {
    private final TextView deliveryLocation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UdsDeliveryLocationNodeViewHolder(View view) {
        super(UdsDeliveryLocationRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.uds_delivery_location_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.deliveryLocation = (TextView) viewFindViewById;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(UdsDeliveryLocationRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.deliveryLocation.setText(value.getName());
    }
}
