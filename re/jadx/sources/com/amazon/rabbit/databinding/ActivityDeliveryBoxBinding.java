package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes26.dex */
public final class ActivityDeliveryBoxBinding implements ViewBinding {

    @NonNull
    public final EditText accessCodeEditText;

    @NonNull
    public final Button deliveryBoxContinueButton;

    @NonNull
    public final TextView finishMessageLabel;

    @NonNull
    public final TextView labelAccessCode;

    @NonNull
    public final TextView labelNoLockerReq;

    @NonNull
    public final TextView labelSkipStep;

    @NonNull
    public final LinearLayout labelsBottomLayout;

    @NonNull
    public final EditText lockerIdEditText;

    @NonNull
    public final TextView lockerIdLabel;

    @NonNull
    public final TextView lockerLabel;

    @NonNull
    private final LinearLayout rootView;

    private ActivityDeliveryBoxBinding(@NonNull LinearLayout linearLayout, @NonNull EditText editText, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull LinearLayout linearLayout2, @NonNull EditText editText2, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.rootView = linearLayout;
        this.accessCodeEditText = editText;
        this.deliveryBoxContinueButton = button;
        this.finishMessageLabel = textView;
        this.labelAccessCode = textView2;
        this.labelNoLockerReq = textView3;
        this.labelSkipStep = textView4;
        this.labelsBottomLayout = linearLayout2;
        this.lockerIdEditText = editText2;
        this.lockerIdLabel = textView5;
        this.lockerLabel = textView6;
    }

    @NonNull
    public static ActivityDeliveryBoxBinding bind(@NonNull View view) {
        int i2 = R.id.accessCodeEditText;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
        if (editText != null) {
            i2 = R.id.delivery_box_continue_button;
            Button button = (Button) ViewBindings.findChildViewById(view, i2);
            if (button != null) {
                i2 = R.id.finish_message_label;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.labelAccessCode;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.labelNoLockerReq;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView3 != null) {
                            i2 = R.id.labelSkipStep;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView4 != null) {
                                i2 = R.id.labels_bottom_layout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout != null) {
                                    i2 = R.id.lockerIdEditText;
                                    EditText editText2 = (EditText) ViewBindings.findChildViewById(view, i2);
                                    if (editText2 != null) {
                                        i2 = R.id.lockerIdLabel;
                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                                        if (textView5 != null) {
                                            i2 = R.id.locker_label;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i2);
                                            if (textView6 != null) {
                                                return new ActivityDeliveryBoxBinding((LinearLayout) view, editText, button, textView, textView2, textView3, textView4, linearLayout, editText2, textView5, textView6);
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
    public static ActivityDeliveryBoxBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityDeliveryBoxBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_delivery_box, viewGroup, false);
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
