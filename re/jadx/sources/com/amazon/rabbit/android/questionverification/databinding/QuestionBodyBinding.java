package com.amazon.rabbit.android.questionverification.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.android.questionverification.R;

/* JADX INFO: loaded from: classes10.dex */
public final class QuestionBodyBinding implements ViewBinding {

    @NonNull
    public final MeridianText questionBodyDescriptionText;

    @NonNull
    public final MeridianText questionBodyTitleText;

    @NonNull
    public final MeridianText questionHeaderText;

    @NonNull
    private final LinearLayout rootView;

    private QuestionBodyBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = linearLayout;
        this.questionBodyDescriptionText = meridianText;
        this.questionBodyTitleText = meridianText2;
        this.questionHeaderText = meridianText3;
    }

    @NonNull
    public static QuestionBodyBinding bind(@NonNull View view) {
        int i2 = R.id.question_body_description_text;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.question_body_title_text;
            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText2 != null) {
                i2 = R.id.question_header_text;
                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText3 != null) {
                    return new QuestionBodyBinding((LinearLayout) view, meridianText, meridianText2, meridianText3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static QuestionBodyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static QuestionBodyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.question_body, viewGroup, false);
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
