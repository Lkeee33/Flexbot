package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableRow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubRewardsPointsFaqTablerowBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView faqRewardsTableRowBlockValue;

    @NonNull
    public final MarkdownTextView faqRewardsTableRowPackageValue;

    @NonNull
    public final MarkdownTextView faqRewardsTableRowStanding;

    @NonNull
    private final TableRow rootView;

    private ViewActivityhubRewardsPointsFaqTablerowBinding(@NonNull TableRow tableRow, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3) {
        this.rootView = tableRow;
        this.faqRewardsTableRowBlockValue = markdownTextView;
        this.faqRewardsTableRowPackageValue = markdownTextView2;
        this.faqRewardsTableRowStanding = markdownTextView3;
    }

    @NonNull
    public static ViewActivityhubRewardsPointsFaqTablerowBinding bind(@NonNull View view) {
        int i2 = R.id.faq_rewards_table_row_block_value;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.faq_rewards_table_row_package_value;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                i2 = R.id.faq_rewards_table_row_standing;
                MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView3 != null) {
                    return new ViewActivityhubRewardsPointsFaqTablerowBinding((TableRow) view, markdownTextView, markdownTextView2, markdownTextView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewActivityhubRewardsPointsFaqTablerowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubRewardsPointsFaqTablerowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_rewards_points_faq_tablerow, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public TableRow getRoot() {
        return this.rootView;
    }
}
