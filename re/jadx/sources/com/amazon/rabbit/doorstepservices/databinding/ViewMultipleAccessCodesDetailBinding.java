package com.amazon.rabbit.doorstepservices.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.doorstepservices.R;

/* JADX INFO: loaded from: classes15.dex */
public final class ViewMultipleAccessCodesDetailBinding implements ViewBinding {

    @NonNull
    public final MeridianText firstAccessCode;

    @NonNull
    public final RelativeLayout multipleAccessCodeHeader;

    @NonNull
    public final ListView multipleAccessCodeListView;

    @NonNull
    public final MeridianText multipleAccessCodeTitle;

    @NonNull
    public final MeridianText multipleAccessCodesExpandCollapseLink;

    @NonNull
    private final LinearLayout rootView;

    private ViewMultipleAccessCodesDetailBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull RelativeLayout relativeLayout, @NonNull ListView listView, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = linearLayout;
        this.firstAccessCode = meridianText;
        this.multipleAccessCodeHeader = relativeLayout;
        this.multipleAccessCodeListView = listView;
        this.multipleAccessCodeTitle = meridianText2;
        this.multipleAccessCodesExpandCollapseLink = meridianText3;
    }

    @NonNull
    public static ViewMultipleAccessCodesDetailBinding bind(@NonNull View view) {
        int i2 = R.id.first_access_code;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.multiple_access_code_header;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                i2 = R.id.multiple_access_code_list_view;
                ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                if (listView != null) {
                    i2 = R.id.multiple_access_code_title;
                    MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText2 != null) {
                        i2 = R.id.multiple_access_codes_expand_collapse_link;
                        MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText3 != null) {
                            return new ViewMultipleAccessCodesDetailBinding((LinearLayout) view, meridianText, relativeLayout, listView, meridianText2, meridianText3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewMultipleAccessCodesDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewMultipleAccessCodesDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_multiple_access_codes_detail, viewGroup, false);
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
