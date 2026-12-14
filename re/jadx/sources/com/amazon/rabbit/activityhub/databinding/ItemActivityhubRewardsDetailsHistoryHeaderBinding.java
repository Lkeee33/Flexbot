package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubRewardsDetailsHistoryHeaderBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryEarningPeriodText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderBlockCountText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderBlockLabelText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderBlockPointsText;

    @NonNull
    public final TableRow activityHubDetailsHistoryHeaderBlockRow;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderDeliveriesCountText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderDeliveriesLabelText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderDeliveriesPointsText;

    @NonNull
    public final TableRow activityHubDetailsHistoryHeaderDeliveryRow;

    @NonNull
    public final LinearLayout activityHubDetailsHistoryHeaderNoPoints;

    @NonNull
    public final LinearLayout activityHubDetailsHistoryHeaderPoints;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderTotalCountText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderTotalLabel;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsLabelText;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsPointsText;

    @NonNull
    public final TableRow activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsRow;

    @NonNull
    public final TableRow activityHubDetailsHistoryHeaderTotalRow;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryNoPointsBody;

    @NonNull
    public final MarkdownTextView activityHubDetailsHistoryNoPointsTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsDetailsHistoryHeaderBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull MarkdownTextView markdownTextView4, @NonNull TableRow tableRow, @NonNull MarkdownTextView markdownTextView5, @NonNull MarkdownTextView markdownTextView6, @NonNull MarkdownTextView markdownTextView7, @NonNull TableRow tableRow2, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull MarkdownTextView markdownTextView8, @NonNull MarkdownTextView markdownTextView9, @NonNull MarkdownTextView markdownTextView10, @NonNull MarkdownTextView markdownTextView11, @NonNull TableRow tableRow3, @NonNull TableRow tableRow4, @NonNull MarkdownTextView markdownTextView12, @NonNull MarkdownTextView markdownTextView13) {
        this.rootView = linearLayout;
        this.activityHubDetailsHistoryEarningPeriodText = markdownTextView;
        this.activityHubDetailsHistoryHeaderBlockCountText = markdownTextView2;
        this.activityHubDetailsHistoryHeaderBlockLabelText = markdownTextView3;
        this.activityHubDetailsHistoryHeaderBlockPointsText = markdownTextView4;
        this.activityHubDetailsHistoryHeaderBlockRow = tableRow;
        this.activityHubDetailsHistoryHeaderDeliveriesCountText = markdownTextView5;
        this.activityHubDetailsHistoryHeaderDeliveriesLabelText = markdownTextView6;
        this.activityHubDetailsHistoryHeaderDeliveriesPointsText = markdownTextView7;
        this.activityHubDetailsHistoryHeaderDeliveryRow = tableRow2;
        this.activityHubDetailsHistoryHeaderNoPoints = linearLayout2;
        this.activityHubDetailsHistoryHeaderPoints = linearLayout3;
        this.activityHubDetailsHistoryHeaderTotalCountText = markdownTextView8;
        this.activityHubDetailsHistoryHeaderTotalLabel = markdownTextView9;
        this.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsLabelText = markdownTextView10;
        this.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsPointsText = markdownTextView11;
        this.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsRow = tableRow3;
        this.activityHubDetailsHistoryHeaderTotalRow = tableRow4;
        this.activityHubDetailsHistoryNoPointsBody = markdownTextView12;
        this.activityHubDetailsHistoryNoPointsTitle = markdownTextView13;
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHistoryHeaderBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubDetailsHistoryEarningPeriodText;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHubDetailsHistoryHeaderBlockCountText;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                i2 = R.id.activityHubDetailsHistoryHeaderBlockLabelText;
                MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView3 != null) {
                    i2 = R.id.activityHubDetailsHistoryHeaderBlockPointsText;
                    MarkdownTextView markdownTextView4 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView4 != null) {
                        i2 = R.id.activityHubDetailsHistoryHeaderBlockRow;
                        TableRow tableRow = (TableRow) ViewBindings.findChildViewById(view, i2);
                        if (tableRow != null) {
                            i2 = R.id.activityHubDetailsHistoryHeaderDeliveriesCountText;
                            MarkdownTextView markdownTextView5 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView5 != null) {
                                i2 = R.id.activityHubDetailsHistoryHeaderDeliveriesLabelText;
                                MarkdownTextView markdownTextView6 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                if (markdownTextView6 != null) {
                                    i2 = R.id.activityHubDetailsHistoryHeaderDeliveriesPointsText;
                                    MarkdownTextView markdownTextView7 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                    if (markdownTextView7 != null) {
                                        i2 = R.id.activityHubDetailsHistoryHeaderDeliveryRow;
                                        TableRow tableRow2 = (TableRow) ViewBindings.findChildViewById(view, i2);
                                        if (tableRow2 != null) {
                                            i2 = R.id.activityHubDetailsHistoryHeaderNoPoints;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                            if (linearLayout != null) {
                                                i2 = R.id.activityHubDetailsHistoryHeaderPoints;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                                if (linearLayout2 != null) {
                                                    i2 = R.id.activityHubDetailsHistoryHeaderTotalCountText;
                                                    MarkdownTextView markdownTextView8 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                    if (markdownTextView8 != null) {
                                                        i2 = R.id.activityHubDetailsHistoryHeaderTotalLabel;
                                                        MarkdownTextView markdownTextView9 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                        if (markdownTextView9 != null) {
                                                            i2 = R.id.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsLabelText;
                                                            MarkdownTextView markdownTextView10 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                            if (markdownTextView10 != null) {
                                                                i2 = R.id.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsPointsText;
                                                                MarkdownTextView markdownTextView11 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                                if (markdownTextView11 != null) {
                                                                    i2 = R.id.activityHubDetailsHistoryHeaderTotalPromotionalBonusPointsRow;
                                                                    TableRow tableRow3 = (TableRow) ViewBindings.findChildViewById(view, i2);
                                                                    if (tableRow3 != null) {
                                                                        i2 = R.id.activityHubDetailsHistoryHeaderTotalRow;
                                                                        TableRow tableRow4 = (TableRow) ViewBindings.findChildViewById(view, i2);
                                                                        if (tableRow4 != null) {
                                                                            i2 = R.id.activityHubDetailsHistory_NoPointsBody;
                                                                            MarkdownTextView markdownTextView12 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                                            if (markdownTextView12 != null) {
                                                                                i2 = R.id.activityHubDetailsHistory_NoPointsTitle;
                                                                                MarkdownTextView markdownTextView13 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                                                                if (markdownTextView13 != null) {
                                                                                    return new ItemActivityhubRewardsDetailsHistoryHeaderBinding((LinearLayout) view, markdownTextView, markdownTextView2, markdownTextView3, markdownTextView4, tableRow, markdownTextView5, markdownTextView6, markdownTextView7, tableRow2, linearLayout, linearLayout2, markdownTextView8, markdownTextView9, markdownTextView10, markdownTextView11, tableRow3, tableRow4, markdownTextView12, markdownTextView13);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
    public static ItemActivityhubRewardsDetailsHistoryHeaderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsDetailsHistoryHeaderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_details_history_header, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
