package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentOtpDialogBinding implements ViewBinding {

    @NonNull
    public final ImageButton cancelButton;

    @NonNull
    public final ScrollView dialogScrollView;

    @NonNull
    public final Button dialogSubmitButton;

    @NonNull
    public final ImageView envelopeImage;

    @NonNull
    public final MeridianText headingOtpDialog;

    @NonNull
    public final MeridianText otpFindInfo;

    @NonNull
    public final MeridianText otpHandThePhone;

    @NonNull
    public final MeridianText otpHint;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final ImageView smartPhoneImage;

    @NonNull
    public final MeridianText subHeading;

    private FragmentOtpDialogBinding(@NonNull RelativeLayout relativeLayout, @NonNull ImageButton imageButton, @NonNull ScrollView scrollView, @NonNull Button button, @NonNull ImageView imageView, @NonNull MeridianText meridianText, @NonNull MeridianText meridianText2, @NonNull MeridianText meridianText3, @NonNull MeridianText meridianText4, @NonNull ImageView imageView2, @NonNull MeridianText meridianText5) {
        this.rootView = relativeLayout;
        this.cancelButton = imageButton;
        this.dialogScrollView = scrollView;
        this.dialogSubmitButton = button;
        this.envelopeImage = imageView;
        this.headingOtpDialog = meridianText;
        this.otpFindInfo = meridianText2;
        this.otpHandThePhone = meridianText3;
        this.otpHint = meridianText4;
        this.smartPhoneImage = imageView2;
        this.subHeading = meridianText5;
    }

    @NonNull
    public static FragmentOtpDialogBinding bind(@NonNull View view) {
        int i2 = R.id.cancel_button;
        ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i2);
        if (imageButton != null) {
            i2 = R.id.dialog_scroll_view;
            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i2);
            if (scrollView != null) {
                i2 = R.id.dialog_submit_button;
                Button button = (Button) ViewBindings.findChildViewById(view, i2);
                if (button != null) {
                    i2 = R.id.envelope_image;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        i2 = R.id.heading_otp_dialog;
                        MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
                        if (meridianText != null) {
                            i2 = R.id.otp_find_info;
                            MeridianText meridianText2 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                            if (meridianText2 != null) {
                                i2 = R.id.otp_hand_the_phone;
                                MeridianText meridianText3 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                if (meridianText3 != null) {
                                    i2 = R.id.otp_hint;
                                    MeridianText meridianText4 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                    if (meridianText4 != null) {
                                        i2 = R.id.smart_phone_image;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                                        if (imageView2 != null) {
                                            i2 = R.id.sub_heading;
                                            MeridianText meridianText5 = (MeridianText) ViewBindings.findChildViewById(view, i2);
                                            if (meridianText5 != null) {
                                                return new FragmentOtpDialogBinding((RelativeLayout) view, imageButton, scrollView, button, imageView, meridianText, meridianText2, meridianText3, meridianText4, imageView2, meridianText5);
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
    public static FragmentOtpDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentOtpDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_otp_dialog, viewGroup, false);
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
