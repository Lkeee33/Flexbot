package com.amazon.rabbit.android.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.uimanager.ViewProps;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.Footer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderFooterRecyclerView.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016J\u000e\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aH\u0016J\u0012\u0010\u001d\u001a\u00020\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/HeaderFooterRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "headerRecyclerAdapter", "Lcom/amazon/rabbit/android/presentation/view/HeaderFooterRecyclerAdapter;", "header", "Landroid/view/View;", "getHeader", "()Landroid/view/View;", "setHeader", "(Landroid/view/View;)V", Footer.type, "getFooter", "setFooter", "setAdapter", "", "adapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getAdapter", "setLayoutManager", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "HeaderFooterSpanSizeLookup", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeaderFooterRecyclerView extends RecyclerView {
    private View footer;
    private View header;
    private HeaderFooterRecyclerAdapter headerRecyclerAdapter;

    /* JADX INFO: compiled from: HeaderFooterRecyclerView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/HeaderFooterRecyclerView$HeaderFooterSpanSizeLookup;", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "<init>", "(Lcom/amazon/rabbit/android/presentation/view/HeaderFooterRecyclerView;Landroidx/recyclerview/widget/GridLayoutManager;)V", "previousSpanSizeLookup", "getSpanSize", "", ViewProps.POSITION, "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class HeaderFooterSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {
        private final GridLayoutManager layoutManager;
        private final GridLayoutManager.SpanSizeLookup previousSpanSizeLookup;
        final /* synthetic */ HeaderFooterRecyclerView this$0;

        public HeaderFooterSpanSizeLookup(HeaderFooterRecyclerView headerFooterRecyclerView, GridLayoutManager layoutManager) {
            Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
            this.this$0 = headerFooterRecyclerView;
            this.layoutManager = layoutManager;
            this.previousSpanSizeLookup = layoutManager.getSpanSizeLookup();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            HeaderFooterRecyclerAdapter headerFooterRecyclerAdapter = this.this$0.headerRecyclerAdapter;
            if (headerFooterRecyclerAdapter != null && (headerFooterRecyclerAdapter.isHeader(position) || headerFooterRecyclerAdapter.isFooter(position))) {
                return this.layoutManager.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.previousSpanSizeLookup;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(position);
            }
            return 1;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderFooterRecyclerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderFooterRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderFooterRecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public RecyclerView.Adapter<?> getAdapter() {
        HeaderFooterRecyclerAdapter headerFooterRecyclerAdapter = this.headerRecyclerAdapter;
        if (headerFooterRecyclerAdapter != null) {
            return headerFooterRecyclerAdapter.getBaseAdapter();
        }
        return null;
    }

    public final View getFooter() {
        return this.footer;
    }

    public final View getHeader() {
        return this.header;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        if (adapter != null) {
            HeaderFooterRecyclerAdapter headerFooterRecyclerAdapter = new HeaderFooterRecyclerAdapter(adapter);
            headerFooterRecyclerAdapter.setHeader(this.header);
            headerFooterRecyclerAdapter.setFooter(this.footer);
            this.headerRecyclerAdapter = headerFooterRecyclerAdapter;
        } else {
            this.headerRecyclerAdapter = null;
        }
        super.setAdapter(this.headerRecyclerAdapter);
    }

    public final void setFooter(View view) {
        this.footer = view;
        HeaderFooterRecyclerAdapter headerFooterRecyclerAdapter = this.headerRecyclerAdapter;
        if (headerFooterRecyclerAdapter != null) {
            headerFooterRecyclerAdapter.setFooter(view);
        }
    }

    public final void setHeader(View view) {
        this.header = view;
        HeaderFooterRecyclerAdapter headerFooterRecyclerAdapter = this.headerRecyclerAdapter;
        if (headerFooterRecyclerAdapter != null) {
            headerFooterRecyclerAdapter.setHeader(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new HeaderFooterSpanSizeLookup(this, gridLayoutManager));
        }
        super.setLayoutManager(layoutManager);
    }
}
