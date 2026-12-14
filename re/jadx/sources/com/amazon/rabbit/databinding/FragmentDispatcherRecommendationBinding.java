package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioList;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentDispatcherRecommendationBinding implements ViewBinding {

    @NonNull
    public final RabbitRadioList dispatcherRecommendationList;

    @NonNull
    private final LinearLayout rootView;

    private FragmentDispatcherRecommendationBinding(@NonNull LinearLayout linearLayout, @NonNull RabbitRadioList rabbitRadioList) {
        this.rootView = linearLayout;
        this.dispatcherRecommendationList = rabbitRadioList;
    }

    @NonNull
    public static FragmentDispatcherRecommendationBinding bind(@NonNull View view) {
        int i2 = R.id.dispatcher_recommendation_list;
        RabbitRadioList rabbitRadioList = (RabbitRadioList) ViewBindings.findChildViewById(view, i2);
        if (rabbitRadioList != null) {
            return new FragmentDispatcherRecommendationBinding((LinearLayout) view, rabbitRadioList);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentDispatcherRecommendationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDispatcherRecommendationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dispatcher_recommendation, viewGroup, false);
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
