package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class AccountNotificationCenterRowBinding implements ViewBinding {

    @NonNull
    public final ImageView accountNotificationCenterChevron;

    @NonNull
    public final MeridianText accountNotificationCenterDeadline;

    @NonNull
    public final MeridianText accountNotificationCenterDeadlineLabel;

    @NonNull
    public final MeridianText accountNotificationCenterDescription;

    @NonNull
    public final ImageView accountNotificationCenterIcon;

    @NonNull
    public final MeridianText accountNotificationCenterTitle;

    @NonNull
    private final RelativeLayout rootView;

    private AccountNotificationCenterRowBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull ImageView imageView2, @NonNull MeridianText meridianText4) {
        this.rootView = relativeLayout;
        this.accountNotificationCenterChevron = imageView;
        this.accountNotificationCenterDeadline = meridianText;
        this.accountNotificationCenterDeadlineLabel = meridianText2;
        this.accountNotificationCenterDescription = meridianText3;
        this.accountNotificationCenterIcon = imageView2;
        this.accountNotificationCenterTitle = meridianText4;
    }

    @NonNull
    public static AccountNotificationCenterRowBinding bind(@NonNull View view) {
        int i2 = R.id.account_notification_center_chevron;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.account_notification_center_deadline;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.account_notification_center_deadline_label;
                MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                if (meridianText2 != null) {
                    i2 = R.id.account_notification_center_description;
                    MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText3 != null) {
                        i2 = R.id.account_notification_center_icon;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView2 != null) {
                            i2 = R.id.account_notification_center_title;
                            MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText4 != null) {
                                return new AccountNotificationCenterRowBinding((RelativeLayout) view, imageView, meridianText, meridianText2, meridianText3, imageView2, meridianText4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static AccountNotificationCenterRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AccountNotificationCenterRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.account_notification_center_row, viewGroup, false);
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
