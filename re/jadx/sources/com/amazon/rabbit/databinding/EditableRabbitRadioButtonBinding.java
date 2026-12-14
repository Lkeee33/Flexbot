package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.meridian.radiobutton.MeridianRadioButton;
import com.amazon.meridian.text.MeridianText;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class EditableRabbitRadioButtonBinding implements ViewBinding {

    @NonNull
    public final MeridianRadioButton rabbitRadioButton;

    @NonNull
    public final LinearLayout rabbitRadioButtonLayout;

    @NonNull
    public final MeridianText rabbitRadioButtonSubtext;

    @NonNull
    public final EditText rabbitRadioButtonText;

    @NonNull
    public final ImageView rabbitRadioLock;

    @NonNull
    public final LinearLayout rabbitRadioTextLayout;

    @NonNull
    private final LinearLayout rootView;

    private EditableRabbitRadioButtonBinding(@NonNull LinearLayout linearLayout, @NonNull MeridianRadioButton meridianRadioButton, @NonNull LinearLayout linearLayout2, @NonNull MeridianText meridianText, @NonNull EditText editText, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.rabbitRadioButton = meridianRadioButton;
        this.rabbitRadioButtonLayout = linearLayout2;
        this.rabbitRadioButtonSubtext = meridianText;
        this.rabbitRadioButtonText = editText;
        this.rabbitRadioLock = imageView;
        this.rabbitRadioTextLayout = linearLayout3;
    }

    @NonNull
    public static EditableRabbitRadioButtonBinding bind(@NonNull View view) {
        int i2 = R.id.rabbit_radio_button;
        MeridianRadioButton meridianRadioButton = (MeridianRadioButton) ViewBindings.findChildViewById(view, i2);
        if (meridianRadioButton != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i2 = R.id.rabbit_radio_button_subtext;
            MeridianText meridianText = (MeridianText) ViewBindings.findChildViewById(view, i2);
            if (meridianText != null) {
                i2 = R.id.rabbit_radio_button_text;
                EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
                if (editText != null) {
                    i2 = R.id.rabbit_radio_lock;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        i2 = R.id.rabbit_radio_text_layout;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                        if (linearLayout2 != null) {
                            return new EditableRabbitRadioButtonBinding(linearLayout, meridianRadioButton, linearLayout, meridianText, editText, imageView, linearLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static EditableRabbitRadioButtonBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EditableRabbitRadioButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.editable_rabbit_radio_button, viewGroup, false);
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
