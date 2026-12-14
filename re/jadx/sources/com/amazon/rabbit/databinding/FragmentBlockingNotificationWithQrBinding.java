package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager.widget.ViewPager;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.view.PageIndicatorView;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentBlockingNotificationWithQrBinding implements ViewBinding {

    @NonNull
    public final TextView blockingNotificationHeaderText;

    @NonNull
    public final TextView blockingNotificationMessageText;

    @NonNull
    public final Button blockingNotificationWithQrActionPrimaryButton;

    @NonNull
    public final PageIndicatorView blockingNotificationWithQrPageView;

    @NonNull
    public final ImageView packageExceptionRefresh;

    @NonNull
    public final ViewPager qrDetailPager;

    @NonNull
    private final LinearLayout rootView;

    private FragmentBlockingNotificationWithQrBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull PageIndicatorView pageIndicatorView, @NonNull ImageView imageView, @NonNull ViewPager viewPager) {
        this.rootView = linearLayout;
        this.blockingNotificationHeaderText = textView;
        this.blockingNotificationMessageText = textView2;
        this.blockingNotificationWithQrActionPrimaryButton = button;
        this.blockingNotificationWithQrPageView = pageIndicatorView;
        this.packageExceptionRefresh = imageView;
        this.qrDetailPager = viewPager;
    }

    @NonNull
    public static FragmentBlockingNotificationWithQrBinding bind(@NonNull View view) {
        int i2 = R.id.blocking_notification_header_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.blocking_notification_message_text;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.blocking_notification_with_qr_action_primary_button;
                Button button = (Button) ViewBindings.findChildViewById(view, i2);
                if (button != null) {
                    i2 = R.id.blocking_notification_with_qr_page_view;
                    PageIndicatorView pageIndicatorView = (PageIndicatorView) ViewBindings.findChildViewById(view, i2);
                    if (pageIndicatorView != null) {
                        i2 = R.id.package_exception_refresh;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView != null) {
                            i2 = R.id.qr_detail_pager;
                            ViewPager viewPager = (ViewPager) ViewBindings.findChildViewById(view, i2);
                            if (viewPager != null) {
                                return new FragmentBlockingNotificationWithQrBinding((LinearLayout) view, textView, textView2, button, pageIndicatorView, imageView, viewPager);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentBlockingNotificationWithQrBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentBlockingNotificationWithQrBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_blocking_notification_with_qr, viewGroup, false);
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
