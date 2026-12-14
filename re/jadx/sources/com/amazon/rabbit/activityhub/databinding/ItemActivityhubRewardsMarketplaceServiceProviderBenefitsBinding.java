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
public final class ItemActivityhubRewardsMarketplaceServiceProviderBenefitsBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsDescription;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableBodyLevel1;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableBodyLevel2;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableBodyLevel3;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableBodyLevel4;

    @NonNull
    public final LinearLayout activityHubMarketplaceServiceProviderBenefitsTableContainer;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel1;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel2;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel3;

    @NonNull
    public final MarkdownTextView activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel4;

    @NonNull
    public final TableLayout benefitsTable;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubRewardsMarketplaceServiceProviderBenefitsBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull MarkdownTextView markdownTextView4, @NonNull MarkdownTextView markdownTextView5, @NonNull LinearLayout linearLayout2, @NonNull MarkdownTextView markdownTextView6, @NonNull MarkdownTextView markdownTextView7, @NonNull MarkdownTextView markdownTextView8, @NonNull MarkdownTextView markdownTextView9, @NonNull TableLayout tableLayout) {
        this.rootView = linearLayout;
        this.activityHubMarketplaceServiceProviderBenefitsDescription = markdownTextView;
        this.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel1 = markdownTextView2;
        this.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel2 = markdownTextView3;
        this.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel3 = markdownTextView4;
        this.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel4 = markdownTextView5;
        this.activityHubMarketplaceServiceProviderBenefitsTableContainer = linearLayout2;
        this.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel1 = markdownTextView6;
        this.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel2 = markdownTextView7;
        this.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel3 = markdownTextView8;
        this.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel4 = markdownTextView9;
        this.benefitsTable = tableLayout;
    }

    @NonNull
    public static ItemActivityhubRewardsMarketplaceServiceProviderBenefitsBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubMarketplaceServiceProviderBenefitsDescription;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel1;
            MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView2 != null) {
                i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel2;
                MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView3 != null) {
                    i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel3;
                    MarkdownTextView markdownTextView4 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                    if (markdownTextView4 != null) {
                        i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableBodyLevel4;
                        MarkdownTextView markdownTextView5 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView5 != null) {
                            LinearLayout linearLayout = (LinearLayout) view;
                            i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel1;
                            MarkdownTextView markdownTextView6 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView6 != null) {
                                i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel2;
                                MarkdownTextView markdownTextView7 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                if (markdownTextView7 != null) {
                                    i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel3;
                                    MarkdownTextView markdownTextView8 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                    if (markdownTextView8 != null) {
                                        i2 = R.id.activityHubMarketplaceServiceProviderBenefitsTableHeaderLevel4;
                                        MarkdownTextView markdownTextView9 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                                        if (markdownTextView9 != null) {
                                            i2 = R.id.benefitsTable;
                                            TableLayout tableLayout = (TableLayout) ViewBindings.findChildViewById(view, i2);
                                            if (tableLayout != null) {
                                                return new ItemActivityhubRewardsMarketplaceServiceProviderBenefitsBinding(linearLayout, markdownTextView, markdownTextView2, markdownTextView3, markdownTextView4, markdownTextView5, linearLayout, markdownTextView6, markdownTextView7, markdownTextView8, markdownTextView9, tableLayout);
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
    public static ItemActivityhubRewardsMarketplaceServiceProviderBenefitsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubRewardsMarketplaceServiceProviderBenefitsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_rewards_marketplace_service_provider_benefits, viewGroup, false);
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
