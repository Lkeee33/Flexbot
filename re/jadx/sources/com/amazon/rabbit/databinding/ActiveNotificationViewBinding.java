package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ActiveNotificationViewBinding implements ViewBinding {

    @NonNull
    public final TextView activeNotification;

    @NonNull
    public final Button retryButton;

    @NonNull
    private final LinearLayout rootView;

    private ActiveNotificationViewBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull Button button) {
        this.rootView = linearLayout;
        this.activeNotification = textView;
        this.retryButton = button;
    }

    @NonNull
    public static ActiveNotificationViewBinding bind(@NonNull View view) {
        int i2 = R.id.active_notification;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.retry_button;
            Button button = (Button) ViewBindings.findChildViewById(view, i2);
            if (button != null) {
                return new ActiveNotificationViewBinding((LinearLayout) view, textView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static ActiveNotificationViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActiveNotificationViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.active_notification_view, viewGroup, false);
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
