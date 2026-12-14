package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class MultipleAccessCodesDetailViewBinding implements ViewBinding {

    @NonNull
    public final TextView firstAccessCode;

    @NonNull
    public final RelativeLayout multipleAccessCodeHeader;

    @NonNull
    public final ListView multipleAccessCodeListView;

    @NonNull
    public final TextView multipleAccessCodeTitle;

    @NonNull
    public final TextView multipleAccessCodesExpandCollapseLink;

    @NonNull
    private final LinearLayout rootView;

    private MultipleAccessCodesDetailViewBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout, @NonNull ListView listView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.firstAccessCode = textView;
        this.multipleAccessCodeHeader = relativeLayout;
        this.multipleAccessCodeListView = listView;
        this.multipleAccessCodeTitle = textView2;
        this.multipleAccessCodesExpandCollapseLink = textView3;
    }

    @NonNull
    public static MultipleAccessCodesDetailViewBinding bind(@NonNull View view) {
        int i2 = R.id.first_access_code;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.multiple_access_code_header;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                i2 = R.id.multiple_access_code_list_view;
                ListView listView = (ListView) ViewBindings.findChildViewById(view, i2);
                if (listView != null) {
                    i2 = R.id.multiple_access_code_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.multiple_access_codes_expand_collapse_link;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView3 != null) {
                            return new MultipleAccessCodesDetailViewBinding((LinearLayout) view, textView, relativeLayout, listView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static MultipleAccessCodesDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MultipleAccessCodesDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.multiple_access_codes_detail_view, viewGroup, false);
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
