package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubLifetimeComplimentGridBinding implements ViewBinding {

    @NonNull
    public final ImageView focusAreaChevron;

    @NonNull
    public final MarkdownTextView focusAreaDropdown;

    @NonNull
    public final RecyclerView lifetimeComplimentGridAll;

    @NonNull
    public final RecyclerView lifetimeComplimentGridDefault;

    @NonNull
    public final LinearLayout objectiveLifetimeComplimentWidgetView;

    @NonNull
    public final MarkdownTextView objectiveWidgetTitleDynamic;

    @NonNull
    public final MarkdownTextView objectiveWidgetTotalReceivedDynamic;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final LinearLayout seeAllHyperlink;

    private ViewActivityhubLifetimeComplimentGridBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull MarkdownTextView markdownTextView, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull LinearLayout linearLayout2, @NonNull MarkdownTextView markdownTextView2, @NonNull MarkdownTextView markdownTextView3, @NonNull LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.focusAreaChevron = imageView;
        this.focusAreaDropdown = markdownTextView;
        this.lifetimeComplimentGridAll = recyclerView;
        this.lifetimeComplimentGridDefault = recyclerView2;
        this.objectiveLifetimeComplimentWidgetView = linearLayout2;
        this.objectiveWidgetTitleDynamic = markdownTextView2;
        this.objectiveWidgetTotalReceivedDynamic = markdownTextView3;
        this.seeAllHyperlink = linearLayout3;
    }

    @NonNull
    public static ViewActivityhubLifetimeComplimentGridBinding bind(@NonNull View view) {
        int i2 = R.id.focusArea_chevron;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.focusArea_dropdown;
            MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
            if (markdownTextView != null) {
                i2 = R.id.lifetimeComplimentGrid_all;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                if (recyclerView != null) {
                    i2 = R.id.lifetimeComplimentGrid_default;
                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                    if (recyclerView2 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i2 = R.id.objectiveWidgetTitle_dynamic;
                        MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView2 != null) {
                            i2 = R.id.objectiveWidgetTotalReceived_dynamic;
                            MarkdownTextView markdownTextView3 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                            if (markdownTextView3 != null) {
                                i2 = R.id.see_all_hyperlink;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout2 != null) {
                                    return new ViewActivityhubLifetimeComplimentGridBinding(linearLayout, imageView, markdownTextView, recyclerView, recyclerView2, linearLayout, markdownTextView2, markdownTextView3, linearLayout2);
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
    public static ViewActivityhubLifetimeComplimentGridBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubLifetimeComplimentGridBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_lifetime_compliment_grid, viewGroup, false);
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
