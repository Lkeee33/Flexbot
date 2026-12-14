package com.amazon.rabbit.android.onroad.core.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.android.onroad.core.R;

/* JADX INFO: loaded from: classes8.dex */
public final class DialogSafetyAlertBinding implements ViewBinding {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView safetyAlertDogDesc1Point1;

    @NonNull
    public final TextView safetyAlertDogDesc1Point2;

    @NonNull
    public final TextView safetyAlertDogDesc1Point3;

    @NonNull
    public final TextView safetyAlertDogDesc2Point1;

    @NonNull
    public final TextView safetyAlertDogDesc2Point2;

    @NonNull
    public final TextView safetyAlertDogDesc2Point3;

    @NonNull
    public final TextView safetyAlertDogDesc3;

    @NonNull
    public final TextView safetyAlertDogTitle1;

    @NonNull
    public final TextView safetyAlertDogTitle2;

    @NonNull
    public final TextView safetyAlertDogTitle3;

    @NonNull
    public final TextView safetyAlertDogTitle4;

    private DialogSafetyAlertBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11) {
        this.rootView = linearLayout;
        this.safetyAlertDogDesc1Point1 = textView;
        this.safetyAlertDogDesc1Point2 = textView2;
        this.safetyAlertDogDesc1Point3 = textView3;
        this.safetyAlertDogDesc2Point1 = textView4;
        this.safetyAlertDogDesc2Point2 = textView5;
        this.safetyAlertDogDesc2Point3 = textView6;
        this.safetyAlertDogDesc3 = textView7;
        this.safetyAlertDogTitle1 = textView8;
        this.safetyAlertDogTitle2 = textView9;
        this.safetyAlertDogTitle3 = textView10;
        this.safetyAlertDogTitle4 = textView11;
    }

    @NonNull
    public static DialogSafetyAlertBinding bind(@NonNull View view) {
        int i2 = R.id.safety_alert_dog_desc_1_point_1;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.safety_alert_dog_desc_1_point_2;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView2 != null) {
                i2 = R.id.safety_alert_dog_desc_1_point_3;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView3 != null) {
                    i2 = R.id.safety_alert_dog_desc_2_point_1;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView4 != null) {
                        i2 = R.id.safety_alert_dog_desc_2_point_2;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i2);
                        if (textView5 != null) {
                            i2 = R.id.safety_alert_dog_desc_2_point_3;
                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView6 != null) {
                                i2 = R.id.safety_alert_dog_desc_3;
                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i2);
                                if (textView7 != null) {
                                    i2 = R.id.safety_alert_dog_title_1;
                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i2);
                                    if (textView8 != null) {
                                        i2 = R.id.safety_alert_dog_title_2;
                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view, i2);
                                        if (textView9 != null) {
                                            i2 = R.id.safety_alert_dog_title_3;
                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view, i2);
                                            if (textView10 != null) {
                                                i2 = R.id.safety_alert_dog_title_4;
                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view, i2);
                                                if (textView11 != null) {
                                                    return new DialogSafetyAlertBinding((LinearLayout) view, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static DialogSafetyAlertBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSafetyAlertBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_safety_alert, viewGroup, false);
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
