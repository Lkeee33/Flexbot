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
public final class ItemActivityhubStandingV3CategoryOccurrenceBinding implements ViewBinding {

    @NonNull
    public final MarkdownTextView activityHubStandingsIssueOccurrenceDescription;

    @NonNull
    public final ImageView activityHubStandingsIssueOccurrenceIcon;

    @NonNull
    private final LinearLayout rootView;

    private ItemActivityhubStandingV3CategoryOccurrenceBinding(@NonNull LinearLayout linearLayout, @NonNull MarkdownTextView markdownTextView, @NonNull ImageView imageView) {
        this.rootView = linearLayout;
        this.activityHubStandingsIssueOccurrenceDescription = markdownTextView;
        this.activityHubStandingsIssueOccurrenceIcon = imageView;
    }

    @NonNull
    public static ItemActivityhubStandingV3CategoryOccurrenceBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubStandingsIssueOccurrenceDescription;
        MarkdownTextView markdownTextView = (MarkdownTextView) ViewBindings.findChildViewById(view, i2);
        if (markdownTextView != null) {
            i2 = R.id.activityHubStandingsIssueOccurrenceIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                return new ItemActivityhubStandingV3CategoryOccurrenceBinding((LinearLayout) view, markdownTextView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ItemActivityhubStandingV3CategoryOccurrenceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemActivityhubStandingV3CategoryOccurrenceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.item_activityhub_standing_v3_category_occurrence, viewGroup, false);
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
