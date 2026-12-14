package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import android.view.View;
import android.widget.ImageView;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.unifiedpickups.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CustomerPickupInfoViewHolder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/CustomerPickupInfoViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/CustomerPickupInfoRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "packageStatusImageView", "Landroid/widget/ImageView;", "packageStatusTextView", "Lcom/amazon/meridian/text/MeridianText;", "doRender", "", "value", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomerPickupInfoViewHolder extends RenderingViewHolder<CustomerPickupInfoRow> {
    private final ImageView packageStatusImageView;
    private final MeridianText packageStatusTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomerPickupInfoViewHolder(View view) {
        super(CustomerPickupInfoRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.package_status_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.packageStatusImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.package_status_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.packageStatusTextView = (MeridianText) viewFindViewById2;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(CustomerPickupInfoRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getDrawableRes() != 0) {
            this.packageStatusImageView.setVisibility(0);
            this.packageStatusImageView.setImageResource(value.getDrawableRes());
        } else {
            this.packageStatusImageView.setVisibility(8);
        }
        this.packageStatusTextView.setText(value.getLabel());
    }
}
