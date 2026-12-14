package com.amazon.rabbit.activityhub.rewards.details.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressTrackerAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/details/view/ProgressTrackerStepViewHolder;", "", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", ExtendedNewsfeedRow.ICON, "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "dotsArea", "getDotsArea", "()Landroid/view/View;", "dots", "Landroid/widget/LinearLayout;", "getDots", "()Landroid/widget/LinearLayout;", "barProgress", "getBarProgress", "barRest", "getBarRest", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ProgressTrackerStepViewHolder {
    private final View barProgress;
    private final View barRest;
    private final LinearLayout dots;
    private final View dotsArea;
    private final ImageView icon;

    public ProgressTrackerStepViewHolder(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R.id.meridian_icon);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.icon = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.activityhub_rewards_details_progress_dots_area);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.view.View");
        this.dotsArea = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.activityhub_rewards_details_progress_dots);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.dots = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.activityhub_rewards_details_progress_bar);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.view.View");
        this.barProgress = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.activityhub_rewards_details_progress_bar_rest);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.view.View");
        this.barRest = viewFindViewById5;
    }

    public final View getBarProgress() {
        return this.barProgress;
    }

    public final View getBarRest() {
        return this.barRest;
    }

    public final LinearLayout getDots() {
        return this.dots;
    }

    public final View getDotsArea() {
        return this.dotsArea;
    }

    public final ImageView getIcon() {
        return this.icon;
    }
}
