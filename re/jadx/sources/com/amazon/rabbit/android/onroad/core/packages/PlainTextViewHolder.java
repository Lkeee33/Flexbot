package com.amazon.rabbit.android.onroad.core.packages;

import android.view.View;
import android.widget.TextView;
import com.amazon.rabbit.android.onroad.core.R;
import com.amazon.treeadapter.RenderingViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeViewHolders.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/PlainTextViewHolder;", "Lcom/amazon/treeadapter/RenderingViewHolder;", "Lcom/amazon/rabbit/android/onroad/core/packages/PlainTextRow;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "textView", "Landroid/widget/TextView;", "doRender", "", "value", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlainTextViewHolder extends RenderingViewHolder<PlainTextRow> {
    private final TextView textView;
    private final View view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlainTextViewHolder(View view) {
        super(PlainTextRow.class, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        View viewFindViewById = view.findViewById(R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.textView = (TextView) viewFindViewById;
    }

    @Override // com.amazon.treeadapter.RenderingViewHolder
    public void doRender(PlainTextRow value) {
        CharSequence spanned;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof StringTextRow) {
            spanned = ((StringTextRow) value).getText();
        } else if (value instanceof StringResTextRow) {
            spanned = this.view.getContext().getString(((StringResTextRow) value).getId());
            Intrinsics.checkNotNullExpressionValue(spanned, "getString(...)");
        } else {
            if (!(value instanceof SpannedStringTextRow)) {
                throw new RuntimeException("You need to add a mapping to obtain a string from your PlainTextRow!");
            }
            spanned = ((SpannedStringTextRow) value).getSpanned();
        }
        this.textView.setText(spanned);
    }
}
