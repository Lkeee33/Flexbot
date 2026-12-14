package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentFaqBinding implements ViewBinding {

    @NonNull
    public final ExpandableListView faqCategoryList;

    @NonNull
    public final MeridianText faqHeader;

    @NonNull
    public final LinearLayout faqLayout;

    @NonNull
    private final LinearLayout rootView;

    private FragmentFaqBinding(@NonNull LinearLayout linearLayout, @NonNull ExpandableListView expandableListView, @NonNull MeridianText meridianText, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.faqCategoryList = expandableListView;
        this.faqHeader = meridianText;
        this.faqLayout = linearLayout2;
    }

    @NonNull
    public static FragmentFaqBinding bind(@NonNull View view) {
        int i2 = R.id.faq_category_list;
        ExpandableListView expandableListView = (ExpandableListView) ViewBindings.findChildViewById(view, i2);
        if (expandableListView != null) {
            i2 = R.id.faq_header;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new FragmentFaqBinding(linearLayout, expandableListView, meridianText, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentFaqBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentFaqBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_faq, viewGroup, false);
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
