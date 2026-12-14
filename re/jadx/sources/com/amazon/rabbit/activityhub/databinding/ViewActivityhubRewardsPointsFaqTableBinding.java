package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubRewardsPointsFaqTableBinding implements ViewBinding {

    @NonNull
    public final TableLayout faqRewardsPointsTable;

    @NonNull
    public final MarkdownTextView faqRewardsPointsTableDeliveryColumnHeader;

    @NonNull
    public final MarkdownTextView faqRewardsPointsTablePerBlockColumnHeader;

    @NonNull
    public final MarkdownTextView faqRewardsPointsTableStandingColumnHeader;

    @NonNull
    public final MarkdownTextView faqRewardsPointsTableTitle;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubRewardsPointsFaqTableBinding(@NonNull LinearLayout linearLayout, @NonNull TableLayout tableLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull MarkdownTextView markdownTextView4) {
        this.rootView = linearLayout;
        this.faqRewardsPointsTable = tableLayout;
        this.faqRewardsPointsTableDeliveryColumnHeader = markdownTextView;
        this.faqRewardsPointsTablePerBlockColumnHeader = markdownTextView2;
        this.faqRewardsPointsTableStandingColumnHeader = markdownTextView3;
        this.faqRewardsPointsTableTitle = markdownTextView4;
    }

    @NonNull
    public static ViewActivityhubRewardsPointsFaqTableBinding bind(@NonNull View view) {
        int i2 = R.id.faq_rewards_points_table;
        TableLayout tableLayout = (TableLayout) ViewBindings.findChildViewById(view, i2);
        if (tableLayout != null) {
            i2 = R.id.faq_rewards_points_table_delivery_column_header;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                i2 = R.id.faq_rewards_points_table_per_block_column_header;
                MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView2 != null) {
                    i2 = R.id.faq_rewards_points_table_standing_column_header;
                    MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView3 != null) {
                        i2 = R.id.faq_rewards_points_table_title;
                        MarkdownTextView markdownTextView4 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView4 != null) {
                            return new ViewActivityhubRewardsPointsFaqTableBinding((LinearLayout) view, tableLayout, markdownTextView, markdownTextView2, markdownTextView3, markdownTextView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubRewardsPointsFaqTableBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubRewardsPointsFaqTableBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_rewards_points_faq_table, viewGroup, false);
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
