package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.card.MeridianCard;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class HealthcareSubsidyCardBinding implements ViewBinding {

    @NonNull
    public final MeridianCard healthcareSubsidyCard;

    @NonNull
    public final ImageView healthcareSubsidyCardImage;

    @NonNull
    public final MeridianText healthcareSubsidyCardMessage;

    @NonNull
    public final MeridianText healthcareSubsidyCardTitle;

    @NonNull
    private final MeridianCard rootView;

    private HealthcareSubsidyCardBinding(@NonNull MeridianCard meridianCard, @NonNull MeridianCard meridianCard2, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2) {
        this.rootView = meridianCard;
        this.healthcareSubsidyCard = meridianCard2;
        this.healthcareSubsidyCardImage = imageView;
        this.healthcareSubsidyCardMessage = meridianText;
        this.healthcareSubsidyCardTitle = meridianText2;
    }

    @NonNull
    public static HealthcareSubsidyCardBinding bind(@NonNull View view) {
        MeridianCard meridianCard = (MeridianCard) view;
        int i2 = R.id.healthcare_subsidy_card_image;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.healthcare_subsidy_card_message;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.healthcare_subsidy_card_title;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    return new HealthcareSubsidyCardBinding(meridianCard, meridianCard, imageView, meridianText, meridianText2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static HealthcareSubsidyCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HealthcareSubsidyCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.healthcare_subsidy_card, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public MeridianCard getRoot() {
        return this.rootView;
    }
}
