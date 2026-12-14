package com.amazon.rabbit.platform.tasks.aspects.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskStateExtensionLayout.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/aspects/presentation/MatchParamsLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "defaultParams", "Landroid/view/ViewGroup$LayoutParams;", "(Landroid/content/Context;Landroid/view/ViewGroup$LayoutParams;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "addView", "", "child", "Landroid/view/View;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MatchParamsLayout extends FrameLayout {
    public static final int $stable = 8;
    private ViewGroup.LayoutParams defaultParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchParamsLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchParamsLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatchParamsLayout(Context context, ViewGroup.LayoutParams layoutParams) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.defaultParams = layoutParams;
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        if ((child != null ? child.getLayoutParams() : null) == null) {
            ViewGroup.LayoutParams layoutParams = this.defaultParams;
            if (layoutParams != null) {
                addView(child, layoutParams);
            } else {
                addView(child, new FrameLayout.LayoutParams(-1, -1));
            }
        } else {
            super.addView(child);
        }
        requestLayout();
    }
}
