package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class NotificationRowBinding implements ViewBinding {

    @NonNull
    public final ImageView connectionClose;

    @NonNull
    public final ImageView connectionSuccess;

    @NonNull
    public final RelativeLayout notificationRow;

    @NonNull
    public final MeridianText notificationRowAction;

    @NonNull
    public final ImageView notificationRowClose;

    @NonNull
    public final MeridianText notificationRowErrorCode;

    @NonNull
    public final MeridianText notificationRowTitle;

    @NonNull
    public final MeridianText rdsSubTitle;

    @NonNull
    public final MeridianText rdsTitle;

    @NonNull
    public final RelativeLayout rlConnectionParent;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final FrameLayout topLayout;

    private NotificationRowBinding(@NonNull FrameLayout frameLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull RelativeLayout relativeLayout, @NonNull MeridianText meridianText, @NonNull ImageView imageView3, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull MeridianText meridianText5, @NonNull RelativeLayout relativeLayout2, @NonNull FrameLayout frameLayout2) {
        this.rootView = frameLayout;
        this.connectionClose = imageView;
        this.connectionSuccess = imageView2;
        this.notificationRow = relativeLayout;
        this.notificationRowAction = meridianText;
        this.notificationRowClose = imageView3;
        this.notificationRowErrorCode = meridianText2;
        this.notificationRowTitle = meridianText3;
        this.rdsSubTitle = meridianText4;
        this.rdsTitle = meridianText5;
        this.rlConnectionParent = relativeLayout2;
        this.topLayout = frameLayout2;
    }

    @NonNull
    public static NotificationRowBinding bind(@NonNull View view) {
        int i2 = R.id.connection_close;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            i2 = R.id.connection_success;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView2 != null) {
                i2 = R.id.notification_row;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                if (relativeLayout != null) {
                    i2 = R.id.notification_row_action;
                    MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                    if (meridianText != null) {
                        i2 = R.id.notification_row_close;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i2);
                        if (imageView3 != null) {
                            i2 = R.id.notification_row_error_code;
                            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText2 != null) {
                                i2 = R.id.notification_row_title;
                                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText3 != null) {
                                    i2 = R.id.rds_sub_title;
                                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText4 != null) {
                                        i2 = R.id.rds_title;
                                        MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                        if (meridianText5 != null) {
                                            i2 = R.id.rl_connection_parent;
                                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i2);
                                            if (relativeLayout2 != null) {
                                                FrameLayout frameLayout = (FrameLayout) view;
                                                return new NotificationRowBinding(frameLayout, imageView, imageView2, relativeLayout, meridianText, imageView3, meridianText2, meridianText3, meridianText4, meridianText5, relativeLayout2, frameLayout);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static NotificationRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotificationRowBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.notification_row, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
