package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.LinearLayoutList;

/* JADX INFO: loaded from: classes26.dex */
public final class LayoutSurveyItemCheckBoxBinding implements ViewBinding {

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final LinearLayoutList surveyItemCheckBoxList;

    @NonNull
    public final MeridianText surveyItemPrompt;

    private LayoutSurveyItemCheckBoxBinding(@NonNull ScrollView scrollView, @NonNull LinearLayoutList linearLayoutList, @NonNull MeridianText meridianText) {
        this.rootView = scrollView;
        this.surveyItemCheckBoxList = linearLayoutList;
        this.surveyItemPrompt = meridianText;
    }

    @NonNull
    public static LayoutSurveyItemCheckBoxBinding bind(@NonNull View view) {
        int i2 = R.id.survey_item_check_box_list;
        LinearLayoutList linearLayoutList = (LinearLayoutList) ViewBindings.findChildViewById(view, i2);
        if (linearLayoutList != null) {
            i2 = R.id.survey_item_prompt;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                return new LayoutSurveyItemCheckBoxBinding((ScrollView) view, linearLayoutList, meridianText);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LayoutSurveyItemCheckBoxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutSurveyItemCheckBoxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_survey_item_check_box, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
