package com.amazon.rabbit.returns.business.revy.adolselection;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewMultilineExt.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"allowMultilineTextViews", "", "Landroid/view/ViewGroup;", "maxLines", "", "RabbitReturns-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewMultilineExtKt {
    public static final void allowMultilineTextViews(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setSingleLine(false);
                textView.setMaxLines(i2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
            } else if (childAt instanceof ViewGroup) {
                allowMultilineTextViews((ViewGroup) childAt, i2);
            }
        }
    }

    public static /* synthetic */ void allowMultilineTextViews$default(ViewGroup viewGroup, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 2;
        }
        allowMultilineTextViews(viewGroup, i2);
    }
}
