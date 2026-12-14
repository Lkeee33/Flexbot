package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.rabbit.R;
import com.facebook.react.uimanager.ViewProps;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceAdapter.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$ViewHolder;", "rowItems", "", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceRowItem;", "hwcIconOnClickListener", "Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$HwcIconOnClickListener;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$HwcIconOnClickListener;)V", "getRowItems", "()Ljava/util/List;", "setRowItems", "(Ljava/util/List;)V", "onCreateViewHolder", "viewGroup", "Landroid/view/ViewGroup;", "p1", "", "getItemViewType", ViewProps.POSITION, "onBindViewHolder", "", "viewHolder", "index", "getItemCount", "ViewHolder", "HwcIconOnClickListener", "ViewType", "DividerItemDecoration", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LoadingGuidanceAdapter extends RecyclerView.Adapter<ViewHolder> {
    public static final int $stable = 8;
    private final HwcIconOnClickListener hwcIconOnClickListener;
    private List<LoadingGuidanceRowItem> rowItems;

    /* JADX INFO: compiled from: LoadingGuidanceAdapter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$DividerItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mDivider", "Landroid/graphics/drawable/Drawable;", "onDraw", "", "c", "Landroid/graphics/Canvas;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "getItemOffsets", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DividerItemDecoration extends RecyclerView.ItemDecoration {
        public static final int $stable = 8;
        private final Drawable mDivider;

        public DividerItemDecoration(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.divider_light);
            Intrinsics.checkNotNull(drawable);
            this.mDivider = drawable;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int intrinsicHeight = this.mDivider.getIntrinsicHeight();
            outRect.top = parent.getChildLayoutPosition(view) == 0 ? intrinsicHeight : 0;
            outRect.bottom = intrinsicHeight;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDraw(Canvas c2, RecyclerView parent, RecyclerView.State state) {
            Intrinsics.checkNotNullParameter(c2, "c");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int width = parent.getWidth();
            int childCount = parent.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = parent.getChildAt(i2);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if ((adapter != null ? adapter.getItemViewType(i2) : ViewType.SECTION_HEADER.getValue()) != ViewType.SECTION_HEADER.getValue()) {
                    int bottom = childAt.getBottom();
                    this.mDivider.setBounds(0, bottom - this.mDivider.getIntrinsicHeight(), width, bottom);
                    this.mDivider.draw(c2);
                }
                if (i2 == 0) {
                    this.mDivider.setBounds(0, 0, width, this.mDivider.getIntrinsicHeight());
                    this.mDivider.draw(c2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$HwcIconOnClickListener;", "", "onHwcIconClick", "", "hwcInfoString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface HwcIconOnClickListener {
        void onHwcIconClick(String hwcInfoString);
    }

    /* JADX INFO: compiled from: LoadingGuidanceAdapter.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class ViewHolder extends RecyclerView.ViewHolder {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    /* JADX INFO: compiled from: LoadingGuidanceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceAdapter$ViewType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CONTAINER_ROW", "OV_PACKAGE_ROW", "OV_PACKAGE_SECTION", "SECTION_HEADER", "CART_HEADER_ROW", "UNSTAGED_CART_HEADER_ROW", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ViewType {
        CONTAINER_ROW(0),
        OV_PACKAGE_ROW(1),
        OV_PACKAGE_SECTION(2),
        SECTION_HEADER(3),
        CART_HEADER_ROW(4),
        UNSTAGED_CART_HEADER_ROW(5);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int value;

        ViewType(int i2) {
            this.value = i2;
        }

        public static EnumEntries<ViewType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public LoadingGuidanceAdapter(List<LoadingGuidanceRowItem> rowItems, HwcIconOnClickListener hwcIconOnClickListener) {
        Intrinsics.checkNotNullParameter(rowItems, "rowItems");
        Intrinsics.checkNotNullParameter(hwcIconOnClickListener, "hwcIconOnClickListener");
        this.rowItems = rowItems;
        this.hwcIconOnClickListener = hwcIconOnClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.rowItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        LoadingGuidanceRowItem loadingGuidanceRowItem = this.rowItems.get(position);
        if (loadingGuidanceRowItem instanceof LoadingGuidanceContainerItem) {
            return ViewType.CONTAINER_ROW.getValue();
        }
        if (loadingGuidanceRowItem instanceof LoadingGuidanceOVPackageItem) {
            return ViewType.OV_PACKAGE_ROW.getValue();
        }
        if (!(loadingGuidanceRowItem instanceof LoadingGuidanceOVPackageSectionHeader) && (loadingGuidanceRowItem instanceof LoadingGuidanceOVPackageStopSection)) {
            return ViewType.OV_PACKAGE_SECTION.getValue();
        }
        return ViewType.SECTION_HEADER.getValue();
    }

    public final List<LoadingGuidanceRowItem> getRowItems() {
        return this.rowItems;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int index) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof ContainerItemViewHolder) {
            LoadingGuidanceRowItem loadingGuidanceRowItem = this.rowItems.get(index);
            Intrinsics.checkNotNull(loadingGuidanceRowItem, "null cannot be cast to non-null type com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceContainerItem");
            ((ContainerItemViewHolder) viewHolder).populateData((LoadingGuidanceContainerItem) loadingGuidanceRowItem, this.hwcIconOnClickListener);
        } else if (viewHolder instanceof OVPackageItemViewHolder) {
            LoadingGuidanceRowItem loadingGuidanceRowItem2 = this.rowItems.get(index);
            Intrinsics.checkNotNull(loadingGuidanceRowItem2, "null cannot be cast to non-null type com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceOVPackageItem");
            ((OVPackageItemViewHolder) viewHolder).populateData((LoadingGuidanceOVPackageItem) loadingGuidanceRowItem2, this.hwcIconOnClickListener);
        } else if (viewHolder instanceof OVPackageStopSectionViewHolder) {
            LoadingGuidanceRowItem loadingGuidanceRowItem3 = this.rowItems.get(index);
            Intrinsics.checkNotNull(loadingGuidanceRowItem3, "null cannot be cast to non-null type com.amazon.rabbit.android.presentation.pickup.loadingguidance.LoadingGuidanceOVPackageStopSection");
            ((OVPackageStopSectionViewHolder) viewHolder).populateData((LoadingGuidanceOVPackageStopSection) loadingGuidanceRowItem3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int p1) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (p1 == ViewType.CONTAINER_ROW.getValue()) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.loading_guidance_container_layout, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ContainerItemViewHolder(viewInflate);
        }
        if (p1 == ViewType.OV_PACKAGE_ROW.getValue()) {
            View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.loading_guidance_ov_pckage_layout, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new OVPackageItemViewHolder(viewInflate2);
        }
        if (p1 == ViewType.OV_PACKAGE_SECTION.getValue()) {
            View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.loading_guidance_ov_section_layout, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new OVPackageStopSectionViewHolder(viewInflate3);
        }
        View viewInflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.loading_guidance_section_header_layout, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate4);
        return new ViewHolder(viewInflate4);
    }

    public final void setRowItems(List<LoadingGuidanceRowItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.rowItems = list;
    }
}
