package com.amazon.rabbit.android.webview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.webview.R;

/* JADX INFO: loaded from: classes14.dex */
public final class RabbitWebviewBinding implements ViewBinding {

    @NonNull
    public final WebView rabbitWebView;

    @NonNull
    public final LinearLayout rabbitWebViewHolder;

    @NonNull
    private final LinearLayout rootView;

    private RabbitWebviewBinding(@NonNull LinearLayout linearLayout, @NonNull WebView webView, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.rabbitWebView = webView;
        this.rabbitWebViewHolder = linearLayout2;
    }

    @NonNull
    public static RabbitWebviewBinding bind(@NonNull View view) {
        int i2 = R.id.rabbitWebView;
        WebView webView = (WebView) ViewBindings.findChildViewById(view, i2);
        if (webView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new RabbitWebviewBinding(linearLayout, webView, linearLayout);
    }

    @NonNull
    public static RabbitWebviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RabbitWebviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.rabbit_webview, viewGroup, false);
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
