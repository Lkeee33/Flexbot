package com.amazon.flex.scheduling.ui.viewutils;

import android.text.SpannableStringBuilder;
import android.text.style.SuperscriptSpan;
import android.view.View;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewVisibilityExtension.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\nH\u0000¨\u0006\f"}, d2 = {"visibleOrGone", "", "Landroid/view/View;", ViewProps.VISIBLE, "", "visibleOrInvisible", "hideView", "showView", "makeInvisible", "appendAsteriskSuperscript", "Landroid/text/SpannableStringBuilder;", "prependAsteriskSuperscript", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewVisibilityExtensionKt {
    public static final void appendAsteriskSuperscript(SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        spannableStringBuilder.append("*");
        spannableStringBuilder.setSpan(new SuperscriptSpan(), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
    }

    public static final void hideView(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void makeInvisible(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public static final void prependAsteriskSuperscript(SpannableStringBuilder spannableStringBuilder) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        spannableStringBuilder.insert(0, "* ");
        spannableStringBuilder.setSpan(new SuperscriptSpan(), 0, 1, 33);
    }

    public static final void showView(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static final void visibleOrGone(View view, boolean z2) {
        if (z2) {
            showView(view);
        } else {
            hideView(view);
        }
    }

    public static final void visibleOrInvisible(View view, boolean z2) {
        if (z2) {
            showView(view);
        } else {
            makeInvisible(view);
        }
    }
}
