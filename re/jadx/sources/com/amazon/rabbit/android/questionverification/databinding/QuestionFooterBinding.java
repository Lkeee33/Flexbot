package com.amazon.rabbit.android.questionverification.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.button.MeridianButton;
import com.amazon.rabbit.android.questionverification.R;
import com.amazon.rds.footer.RDSFooter;

/* JADX INFO: loaded from: classes10.dex */
public final class QuestionFooterBinding implements ViewBinding {

    @NonNull
    public final RDSFooter questionButtonFooter;

    @NonNull
    public final MeridianButton questionPrimaryButton;

    @NonNull
    public final MeridianButton questionSecondaryButton;

    @NonNull
    private final LinearLayout rootView;

    private QuestionFooterBinding(@NonNull LinearLayout linearLayout, @NonNull RDSFooter rDSFooter, @NonNull MeridianButton meridianButton, @NonNull MeridianButton meridianButton2) {
        this.rootView = linearLayout;
        this.questionButtonFooter = rDSFooter;
        this.questionPrimaryButton = meridianButton;
        this.questionSecondaryButton = meridianButton2;
    }

    @NonNull
    public static QuestionFooterBinding bind(@NonNull View view) {
        int i2 = R.id.question_button_footer;
        RDSFooter rDSFooter = (RDSFooter) ViewBindings.findChildViewById(view, i2);
        if (rDSFooter != null) {
            i2 = R.id.question_primary_button;
            MeridianButton meridianButton = (MeridianButton) ViewBindings.findChildViewById(view, i2);
            if (meridianButton != null) {
                i2 = R.id.question_secondary_button;
                MeridianButton meridianButton2 = (MeridianButton) ViewBindings.findChildViewById(view, i2);
                if (meridianButton2 != null) {
                    return new QuestionFooterBinding((LinearLayout) view, rDSFooter, meridianButton, meridianButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static QuestionFooterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static QuestionFooterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.question_footer, viewGroup, false);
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
