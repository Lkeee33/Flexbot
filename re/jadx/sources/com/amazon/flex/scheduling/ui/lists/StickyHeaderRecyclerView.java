package com.amazon.flex.scheduling.ui.lists;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.lux.instrumentation.view.recyclerview.LuxRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StickyHeaderRecyclerView.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\t2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/ui/lists/StickyHeaderRecyclerView;", "Lcom/amazon/lux/instrumentation/view/recyclerview/LuxRecyclerView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "addItemDecoration", "", "decor", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "setAdapter", "adapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "setStickyHeaderAdapter", "Lcom/amazon/flex/scheduling/ui/lists/StickyHeaderRecyclerViewAdapter;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StickyHeaderRecyclerView extends LuxRecyclerView {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickyHeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addItemDecoration(new StickyHeaderItemDecorator(), -1);
    }

    public /* synthetic */ StickyHeaderRecyclerView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addItemDecoration(RecyclerView.ItemDecoration decor) {
        Intrinsics.checkNotNullParameter(decor, "decor");
        super.addItemDecoration(decor, getItemDecorationCount() - 1);
    }

    @Override // com.amazon.lux.instrumentation.view.recyclerview.LuxRecyclerView, androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        if (!(adapter instanceof StickyHeaderRecyclerViewAdapter)) {
            throw new IllegalArgumentException("Adapter not supported. StickyHeaderRecyclerView only accepts StickyHeaderRecyclerViewAdapter.");
        }
        super.setAdapter(adapter);
    }

    public final void setStickyHeaderAdapter(StickyHeaderRecyclerViewAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        super.setAdapter(adapter);
    }
}
