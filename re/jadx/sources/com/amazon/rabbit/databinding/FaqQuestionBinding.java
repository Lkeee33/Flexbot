package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FaqQuestionBinding implements ViewBinding {

    @NonNull
    public final LinearLayout faqDivider;

    @NonNull
    public final RelativeLayout faqQuestion;

    @NonNull
    public final ImageView faqQuestionChevron;

    @NonNull
    public final MeridianText faqQuestionText;

    @NonNull
    private final View rootView;

    private FaqQuestionBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText) {
        this.rootView = view;
        this.faqDivider = linearLayout;
        this.faqQuestion = relativeLayout;
        this.faqQuestionChevron = imageView;
        this.faqQuestionText = meridianText;
    }

    @NonNull
    public static FaqQuestionBinding bind(@NonNull View view) {
        int i2 = R.id.faq_divider;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            i2 = R.id.faq_question;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
            if (relativeLayout != null) {
                i2 = R.id.faq_question_chevron;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                if (imageView != null) {
                    i2 = R.id.faq_question_text;
                    MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText != null) {
                        return new FaqQuestionBinding(view, linearLayout, relativeLayout, imageView, meridianText);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FaqQuestionBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.faq_question, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
