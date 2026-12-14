package com.amazon.rabbit.androidPokedexLibrary.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.androidPokedexLibrary.R;

/* JADX INFO: loaded from: classes14.dex */
public final class ActivityFluidicPlayerWebviewBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final WebView webView;

    @NonNull
    public final RelativeLayout webviewUiActivity;

    private ActivityFluidicPlayerWebviewBinding(@NonNull RelativeLayout relativeLayout, @NonNull WebView webView, @NonNull RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.webView = webView;
        this.webviewUiActivity = relativeLayout2;
    }

    @NonNull
    public static ActivityFluidicPlayerWebviewBinding bind(@NonNull View view) {
        int i2 = R.id.webView;
        WebView webView = (WebView) ViewBindings.findChildViewById(view, i2);
        if (webView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        RelativeLayout relativeLayout = (RelativeLayout) view;
        return new ActivityFluidicPlayerWebviewBinding(relativeLayout, webView, relativeLayout);
    }

    @NonNull
    public static ActivityFluidicPlayerWebviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityFluidicPlayerWebviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_fluidic_player_webview, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
