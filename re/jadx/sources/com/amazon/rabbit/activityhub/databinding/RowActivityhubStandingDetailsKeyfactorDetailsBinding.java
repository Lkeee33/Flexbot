package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;
import com.amazon.rabbit.lapin.presentation.view.MarkdownTextView;

/* JADX INFO: loaded from: classes26.dex */
public final class RowActivityhubStandingDetailsKeyfactorDetailsBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView standingsDetailsKeyFactorBracket;

    @NonNull
    public final ImageView standingsDetailsKeyFactorDetailsImage;

    @NonNull
    public final MarkdownTextView standingsDetailsKeyFactorDetailsMessage;

    @NonNull
    public final ImageView standingsDetailsKeyFactorDetailsMessageIcon;

    @NonNull
    public final MarkdownTextView standingsDetailsKeyFactorDetailsText;

    private RowActivityhubStandingDetailsKeyfactorDetailsBinding(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView3, @NonNull MarkdownTextView markdownTextView2) {
        this.rootView = linearLayout;
        this.standingsDetailsKeyFactorBracket = imageView;
        this.standingsDetailsKeyFactorDetailsImage = imageView2;
        this.standingsDetailsKeyFactorDetailsMessage = markdownTextView;
        this.standingsDetailsKeyFactorDetailsMessageIcon = imageView3;
        this.standingsDetailsKeyFactorDetailsText = markdownTextView2;
    }

    @NonNull
    public static RowActivityhubStandingDetailsKeyfactorDetailsBinding bind(@NonNull View view) {
        int i2 = R.id.standingsDetailsKeyFactorBracket;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.standingsDetailsKeyFactorDetailsImage;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null) {
                i2 = R.id.standingsDetailsKeyFactorDetailsMessage;
                MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                if (markdownTextView != null) {
                    i2 = R.id.standingsDetailsKeyFactorDetailsMessageIcon;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView3 != null) {
                        i2 = R.id.standingsDetailsKeyFactorDetailsText;
                        MarkdownTextView markdownTextView2 = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
                        if (markdownTextView2 != null) {
                            return new RowActivityhubStandingDetailsKeyfactorDetailsBinding((LinearLayout) view, imageView, imageView2, markdownTextView, imageView3, markdownTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static RowActivityhubStandingDetailsKeyfactorDetailsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RowActivityhubStandingDetailsKeyfactorDetailsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.row_activityhub_standing_details_keyfactor_details, viewGroup, false);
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
