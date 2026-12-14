package com.amazon.rabbit.android.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.shared.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes11.dex */
public final class ViewVerifyItemQuestionsBinding implements ViewBinding {

    @NonNull
    public final RDSFooter bottomOptionsFooter;

    @NonNull
    public final LinearLayout itemQuestionContainer;

    @NonNull
    public final MeridianText itemVerificationIncorrectMessageText;

    @NonNull
    public final ScrollView itemVerificationScrollView;

    @NonNull
    public final MeridianText itemVerificationTitle;

    @NonNull
    private final View rootView;

    private ViewVerifyItemQuestionsBinding(@NonNull View view, @NonNull RDSFooter rDSFooter, @NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull ScrollView scrollView, @NonNull MeridianText meridianText2) {
        this.rootView = view;
        this.bottomOptionsFooter = rDSFooter;
        this.itemQuestionContainer = linearLayout;
        this.itemVerificationIncorrectMessageText = meridianText;
        this.itemVerificationScrollView = scrollView;
        this.itemVerificationTitle = meridianText2;
    }

    @NonNull
    public static ViewVerifyItemQuestionsBinding bind(@NonNull View view) {
        int i2 = R.id.bottom_options_footer;
        RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
        if (rDSFooter != null) {
            i2 = R.id.item_question_container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
            if (linearLayout != null) {
                i2 = R.id.item_verification_incorrect_message_text;
                MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText != null) {
                    i2 = R.id.item_verification_scroll_view;
                    ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
                    if (scrollView != null) {
                        i2 = R.id.item_verification_title;
                        MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText2 != null) {
                            return new ViewVerifyItemQuestionsBinding(view, rDSFooter, linearLayout, meridianText, scrollView, meridianText2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ViewVerifyItemQuestionsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_verify_item_questions, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
