package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.utility;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.amxl.onroad.R;
import com.amazon.rabbit.android.shared.util.TypefaceUtils;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UdsRowViewHolders.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsPackageNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/utility/UdsPackageRow;", "view", "Landroid/view/View;", "descriptionTypeface", "Landroid/graphics/Typeface;", "<init>", "(Landroid/view/View;Landroid/graphics/Typeface;)V", MetricsConstants.DESCRIPTION, "Landroid/widget/TextView;", "label", "doRender", "", "value", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UdsPackageNodeViewHolder extends RenderingViewHolder<UdsPackageRow> {
    private final TextView description;
    private final Typeface descriptionTypeface;
    private final TextView label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UdsPackageNodeViewHolder(View view, Typeface descriptionTypeface) {
        super(UdsPackageRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(descriptionTypeface, "descriptionTypeface");
        this.descriptionTypeface = descriptionTypeface;
        View viewFindViewById = view.findViewById(R.id.uds_package_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.description = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.uds_package_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.label = (TextView) viewFindViewById2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UdsPackageNodeViewHolder(View view, Typeface typeface, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            typeface = TypefaceUtils.getTypeface(view.getContext(), TypefaceUtils.TypefaceType.BOLD);
            Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
        }
        this(view, typeface);
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(UdsPackageRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.description.setCompoundDrawablesRelativeWithIntrinsicBounds(value.getDrawableRes(), 0, 0, 0);
        this.description.setText(value.getDescription());
        this.description.setTypeface(this.descriptionTypeface);
        this.label.setText(value.getLabel());
    }
}
