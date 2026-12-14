package com.amazon.rabbit.activityhub.presentation.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.widget.NestedScrollView;
import com.amazon.rabbit.activityhub.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NestedScrollBaseView.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/activityhub/presentation/view/NestedScrollBaseView;", "Landroidx/core/widget/NestedScrollView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attachableView", "Landroid/view/ViewGroup;", "getAttachableView", "()Landroid/view/ViewGroup;", "addView", "", "child", "Landroid/view/View;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class NestedScrollBaseView extends NestedScrollView {
    public static final int $stable = 8;
    private final ViewGroup attachableView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollBaseView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setId(R.id.activity_hub_base_scroll_view);
        setFillViewport(true);
        LayoutInflater.from(context).inflate(R.layout.view_activityhub_scrollable_base, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.activityHubBaseLinearLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.attachableView = (ViewGroup) viewFindViewById;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.attachableView.addView(child);
    }

    public final ViewGroup getAttachableView() {
        return this.attachableView;
    }
}
