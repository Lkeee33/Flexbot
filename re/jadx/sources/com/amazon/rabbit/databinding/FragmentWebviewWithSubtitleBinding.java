package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentWebviewWithSubtitleBinding implements ViewBinding {

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final HeaderBinding subtitleText;

    @NonNull
    public final WebView webview;

    private FragmentWebviewWithSubtitleBinding(@NonNull RelativeLayout relativeLayout, @NonNull HeaderBinding headerBinding, @NonNull WebView webView) {
        this.rootView = relativeLayout;
        this.subtitleText = headerBinding;
        this.webview = webView;
    }

    @NonNull
    public static FragmentWebviewWithSubtitleBinding bind(@NonNull View view) {
        int i2 = R.id.subtitle_text;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            HeaderBinding headerBindingBind = HeaderBinding.bind(viewFindChildViewById);
            int i3 = R.id.webview;
            WebView webView = (WebView) ViewBindings.findChildViewById(view, i3);
            if (webView != null) {
                return new FragmentWebviewWithSubtitleBinding((RelativeLayout) view, headerBindingBind, webView);
            }
            i2 = i3;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentWebviewWithSubtitleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentWebviewWithSubtitleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_webview_with_subtitle, viewGroup, false);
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
