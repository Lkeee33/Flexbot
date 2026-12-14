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
import com.amazon.rabbit.android.presentation.widget.RabbitRadioList;

/* JADX INFO: loaded from: classes26.dex */
public final class LayoutSurveyItemRadioBinding implements ViewBinding {

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final MeridianText surveyItemPrompt;

    @NonNull
    public final RabbitRadioList surveyItemRadioList;

    private LayoutSurveyItemRadioBinding(@NonNull ScrollView scrollView, @NonNull MeridianText meridianText, @NonNull RabbitRadioList rabbitRadioList) {
        this.rootView = scrollView;
        this.surveyItemPrompt = meridianText;
        this.surveyItemRadioList = rabbitRadioList;
    }

    @NonNull
    public static LayoutSurveyItemRadioBinding bind(@NonNull View view) {
        int i2 = R.id.survey_item_prompt;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.survey_item_radio_list;
            RabbitRadioList rabbitRadioList = (RabbitRadioList) ViewBindings.findChildViewById(view, i2);
            if (rabbitRadioList != null) {
                return new LayoutSurveyItemRadioBinding((ScrollView) view, meridianText, rabbitRadioList);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static LayoutSurveyItemRadioBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutSurveyItemRadioBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_survey_item_radio, viewGroup, false);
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
