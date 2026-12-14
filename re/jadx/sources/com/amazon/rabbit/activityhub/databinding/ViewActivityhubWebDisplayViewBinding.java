package com.amazon.rabbit.activityhub.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.activityhub.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ViewActivityhubWebDisplayViewBinding implements ViewBinding {

    @NonNull
    public final WebView activityHubWebDisplayView;

    @NonNull
    public final LinearLayout activityHubWebDisplayViewHolder;

    @NonNull
    private final LinearLayout rootView;

    private ViewActivityhubWebDisplayViewBinding(@NonNull LinearLayout linearLayout, @NonNull WebView webView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.activityHubWebDisplayView = webView;
        this.activityHubWebDisplayViewHolder = linearLayout2;
    }

    @NonNull
    public static ViewActivityhubWebDisplayViewBinding bind(@NonNull View view) {
        int i2 = R.id.activityHubWebDisplayView;
        WebView webView = (WebView) ViewBindings.findChildViewById(view, i2);
        if (webView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new ViewActivityhubWebDisplayViewBinding(linearLayout, webView, linearLayout);
    }

    @NonNull
    public static ViewActivityhubWebDisplayViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewActivityhubWebDisplayViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.view_activityhub_web_display_view, viewGroup, false);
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
