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
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ItemActivityhubChallengesV4CellCompactBinding implements ViewBinding {

    @NonNull
    public final MeridianText activityHubChallengesCellDescription;

    @NonNull
    public final ImageView activityHubChallengesCellImage;

    @NonNull
    public final MeridianText activityHubChallengesCellOutcome;

    @NonNull
    public final MeridianText activityHubChallengesCellTitle;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubChallengesV4CellCompactBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3) {
        this.rootView = linearLayout;
        this.activityHubChallengesCellDescription = meridianText;
        this.activityHubChallengesCellImage = imageView;
        this.activityHubChallengesCellOutcome = meridianText2;
        this.activityHubChallengesCellTitle = meridianText3;
    }

    @NonNull
    public static ItemActivityhubChallengesV4CellCompactBinding bind(@NonNull View view) {
        int i2 = R.id.activityHub_challenges_cell_description;
        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
        if (meridianText != null) {
            i2 = R.id.activityHub_challenges_cell_image;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.activityHub_challenges_cell_outcome;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.activityHub_challenges_cell_title;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        return new ItemActivityhubChallengesV4CellCompactBinding((LinearLayout) view, meridianText, imageView, meridianText2, meridianText3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubChallengesV4CellCompactBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubChallengesV4CellCompactBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_challenges_v4_cell_compact, viewGroup, false);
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
