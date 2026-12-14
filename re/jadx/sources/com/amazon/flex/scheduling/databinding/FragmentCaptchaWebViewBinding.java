package com.amazon.flex.scheduling.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.flex.scheduling.R;

/* JADX INFO: loaded from: classes23.dex */
public final class FragmentCaptchaWebViewBinding implements ViewBinding {

    @NonNull
    public final WebView captchaWebView;

    @NonNull
    private final LinearLayout rootView;

    private FragmentCaptchaWebViewBinding(@NonNull LinearLayout linearLayout, @NonNull WebView webView) {
        this.rootView = linearLayout;
        this.captchaWebView = webView;
    }

    @NonNull
    public static FragmentCaptchaWebViewBinding bind(@NonNull View view) {
        int i2 = R.id.captcha_web_view;
        WebView webView = (WebView) ViewBindings.findChildViewById(view, i2);
        if (webView != null) {
            return new FragmentCaptchaWebViewBinding((LinearLayout) view, webView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentCaptchaWebViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentCaptchaWebViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_captcha_web_view, viewGroup, false);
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
