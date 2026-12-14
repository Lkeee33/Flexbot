package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsProgressWithCardsBinding implements ViewBinding {

    @NonNull
    public final ItemActivityhubRewardsDetailsCardBinding activityHubRewardsDetailsCard1;

    @NonNull
    public final ItemActivityhubRewardsDetailsCardBinding activityHubRewardsDetailsCard2;

    @NonNull
    public final ItemActivityhubRewardsDetailsCardBinding activityHubRewardsDetailsCard3;

    @NonNull
    public final ItemActivityhubRewardsDetailsCardBinding activityHubRewardsDetailsCard4;

    @NonNull
    public final MarkdownTextView activityHubRewardsDetailsPointIndicator;

    @NonNull
    public final ItemActivityhubRewardsDetailsProgressTrackerStepBinding activityHubRewardsDetailsProgress1;

    @NonNull
    public final ItemActivityhubRewardsDetailsProgressTrackerStepBinding activityHubRewardsDetailsProgress2;

    @NonNull
    public final ItemActivityhubRewardsDetailsProgressTrackerStepBinding activityHubRewardsDetailsProgress3;

    @NonNull
    public final ItemActivityhubRewardsDetailsProgressTrackerStepBinding activityHubRewardsDetailsProgress4;

    @NonNull
    public final RelativeLayout activityHubRewardsDetailsProgressHolder;

    @NonNull
    public final LinearLayout activityHubRewardsDetailsProgressTracker;

    @NonNull
    private final RelativeLayout rootView;

    private ItemActivityhubRewardsDetailsProgressWithCardsBinding(@NonNull RelativeLayout relativeLayout, @NonNull ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBinding, @NonNull ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBinding2, @NonNull ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBinding3, @NonNull ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBinding4, @NonNull MarkdownTextView markdownTextView, @NonNull ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBinding, @NonNull ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBinding2, @NonNull ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBinding3, @NonNull ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBinding4, @NonNull RelativeLayout relativeLayout2, @NonNull LinearLayout linearLayout) {
        this.rootView = relativeLayout;
        this.activityHubRewardsDetailsCard1 = itemActivityhubRewardsDetailsCardBinding;
        this.activityHubRewardsDetailsCard2 = itemActivityhubRewardsDetailsCardBinding2;
        this.activityHubRewardsDetailsCard3 = itemActivityhubRewardsDetailsCardBinding3;
        this.activityHubRewardsDetailsCard4 = itemActivityhubRewardsDetailsCardBinding4;
        this.activityHubRewardsDetailsPointIndicator = markdownTextView;
        this.activityHubRewardsDetailsProgress1 = itemActivityhubRewardsDetailsProgressTrackerStepBinding;
        this.activityHubRewardsDetailsProgress2 = itemActivityhubRewardsDetailsProgressTrackerStepBinding2;
        this.activityHubRewardsDetailsProgress3 = itemActivityhubRewardsDetailsProgressTrackerStepBinding3;
        this.activityHubRewardsDetailsProgress4 = itemActivityhubRewardsDetailsProgressTrackerStepBinding4;
        this.activityHubRewardsDetailsProgressHolder = relativeLayout2;
        this.activityHubRewardsDetailsProgressTracker = linearLayout;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsProgressWithCardsBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        int i2 = R.id.activityHubRewardsDetails_Card1;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById2 != null) {
            ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBindingBind = ItemActivityhubRewardsDetailsCardBinding.bind(viewFindChildViewById2);
            i2 = R.id.activityHubRewardsDetails_Card2;
            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById3 != null) {
                ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBindingBind2 = ItemActivityhubRewardsDetailsCardBinding.bind(viewFindChildViewById3);
                i2 = R.id.activityHubRewardsDetails_Card3;
                View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById4 != null) {
                    ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBindingBind3 = ItemActivityhubRewardsDetailsCardBinding.bind(viewFindChildViewById4);
                    i2 = R.id.activityHubRewardsDetails_Card4;
                    View viewFindChildViewById5 = ViewBindings.findChildViewById(view, i2);
                    if (viewFindChildViewById5 != null) {
                        ItemActivityhubRewardsDetailsCardBinding itemActivityhubRewardsDetailsCardBindingBind4 = ItemActivityhubRewardsDetailsCardBinding.bind(viewFindChildViewById5);
                        i2 = R.id.activityHubRewardsDetails_pointIndicator;
                        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.activityHubRewardsDetails_Progress1))) != null) {
                            ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBindingBind = ItemActivityhubRewardsDetailsProgressTrackerStepBinding.bind(viewFindChildViewById);
                            i2 = R.id.activityHubRewardsDetails_Progress2;
                            View viewFindChildViewById6 = ViewBindings.findChildViewById(view, i2);
                            if (viewFindChildViewById6 != null) {
                                ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBindingBind2 = ItemActivityhubRewardsDetailsProgressTrackerStepBinding.bind(viewFindChildViewById6);
                                i2 = R.id.activityHubRewardsDetails_Progress3;
                                View viewFindChildViewById7 = ViewBindings.findChildViewById(view, i2);
                                if (viewFindChildViewById7 != null) {
                                    ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBindingBind3 = ItemActivityhubRewardsDetailsProgressTrackerStepBinding.bind(viewFindChildViewById7);
                                    i2 = R.id.activityHubRewardsDetails_Progress4;
                                    View viewFindChildViewById8 = ViewBindings.findChildViewById(view, i2);
                                    if (viewFindChildViewById8 != null) {
                                        ItemActivityhubRewardsDetailsProgressTrackerStepBinding itemActivityhubRewardsDetailsProgressTrackerStepBindingBind4 = ItemActivityhubRewardsDetailsProgressTrackerStepBinding.bind(viewFindChildViewById8);
                                        RelativeLayout relativeLayout = (RelativeLayout) view;
                                        i2 = R.id.activityHubRewardsDetails_ProgressTracker;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                        if (linearLayout != null) {
                                            return new ItemActivityhubRewardsDetailsProgressWithCardsBinding(relativeLayout, itemActivityhubRewardsDetailsCardBindingBind, itemActivityhubRewardsDetailsCardBindingBind2, itemActivityhubRewardsDetailsCardBindingBind3, itemActivityhubRewardsDetailsCardBindingBind4, markdownTextView, itemActivityhubRewardsDetailsProgressTrackerStepBindingBind, itemActivityhubRewardsDetailsProgressTrackerStepBindingBind2, itemActivityhubRewardsDetailsProgressTrackerStepBindingBind3, itemActivityhubRewardsDetailsProgressTrackerStepBindingBind4, relativeLayout, linearLayout);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsProgressWithCardsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsProgressWithCardsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_progress_with_cards, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
