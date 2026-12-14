package com.amazon.rabbit.android.compliance.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.compliance.R;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDocComplianceInvalidDocumentBinding implements ViewBinding {

    @NonNull
    public final TextView invalidDocDetails;

    @NonNull
    public final Button invalidDocOkButton;

    @NonNull
    public final ScrollView invalidDocTextScroll;

    @NonNull
    public final TextView invalidDocTitle;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    private final ConstraintLayout rootView;

    private FragmentDocComplianceInvalidDocumentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull ScrollView scrollView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.invalidDocDetails = textView;
        this.invalidDocOkButton = button;
        this.invalidDocTextScroll = scrollView;
        this.invalidDocTitle = textView2;
        this.linearLayout = linearLayout;
    }

    @NonNull
    public static FragmentDocComplianceInvalidDocumentBinding bind(@NonNull View view) {
        int i2 = R.id.invalid_doc_details;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.invalid_doc_ok_button;
            Button button = (Button) ViewBindings.findChildViewById(view, i2);
            if (button != null) {
                i2 = R.id.invalid_doc_text_scroll;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
                if (scrollView != null) {
                    i2 = R.id.invalid_doc_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.linearLayout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout != null) {
                            return new FragmentDocComplianceInvalidDocumentBinding((ConstraintLayout) view, textView, button, scrollView, textView2, linearLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentDocComplianceInvalidDocumentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDocComplianceInvalidDocumentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_doc_compliance_invalid_document, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
