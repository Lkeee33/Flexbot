package com.amazon.rabbit.android.stopdetail;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.onroad.core.packages.SpooRow;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0014R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/SpooNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/core/packages/SpooRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "resources", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "spooId", "Lcom/amazon/meridian/text/MeridianText;", ExtendedNewsfeedRow.ICON, "Landroid/widget/ImageView;", "label", "doRender", "", "value", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class SpooNodeViewHolder extends RenderingViewHolder<SpooRow> {
    private final ImageView icon;
    private final MeridianText label;
    private final Resources resources;
    private final MeridianText spooId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpooNodeViewHolder(View view) {
        super(SpooRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.resources = view.getContext().getResources();
        View viewFindViewById = view.findViewById(R.id.spoo_id);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.spooId = (MeridianText) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.spoo_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.icon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.spoo_id_type);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.label = (MeridianText) viewFindViewById3;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(SpooRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.spooId.setText(value.getSpooId());
        this.icon.setImageDrawable(this.resources.getDrawable(value.getDrawableRes(), null));
        this.label.setText(value.getLabel());
    }
}
