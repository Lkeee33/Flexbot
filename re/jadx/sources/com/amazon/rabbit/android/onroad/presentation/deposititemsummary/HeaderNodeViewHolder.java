package com.amazon.rabbit.android.onroad.presentation.deposititemsummary;

import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.onroad.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DepositItemSummaryTreeAdapterDelegate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/HeaderNodeViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/presentation/deposititemsummary/HeaderRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "titleTextView", "Landroid/widget/TextView;", "doRender", "", "value", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class HeaderNodeViewHolder extends RenderingViewHolder<HeaderRow> {
    private final TextView titleTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderNodeViewHolder(View view) {
        super(HeaderRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.header_row_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(HeaderRow value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.titleTextView.setText(value.getTitle());
    }
}
