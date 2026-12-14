package com.amazon.rabbit.android.dvic.databinding;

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
import com.amazon.rabbit.android.dvic.R;

/* JADX INFO: loaded from: classes4.dex */
public final class DummyDataMockDisplayBinding implements ViewBinding {

    @NonNull
    public final Button continueButton;

    @NonNull
    public final TextView descriptionText;

    @NonNull
    public final Button edgeCaseButton1;

    @NonNull
    public final Button edgeCaseButton2;

    @NonNull
    public final Button edgeCaseButton3;

    @NonNull
    public final Button edgeCaseButton4;

    @NonNull
    public final Button edgeCaseButton5;

    @NonNull
    public final Button happyCaseButton;

    @NonNull
    public final LinearLayout linearLayout;

    @NonNull
    private final LinearLayout rootView;

    private DummyDataMockDisplayBinding(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull TextView textView, @NonNull Button button2, @NonNull Button button3, @NonNull Button button4, @NonNull Button button5, @NonNull Button button6, @NonNull Button button7, @NonNull LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.continueButton = button;
        this.descriptionText = textView;
        this.edgeCaseButton1 = button2;
        this.edgeCaseButton2 = button3;
        this.edgeCaseButton3 = button4;
        this.edgeCaseButton4 = button5;
        this.edgeCaseButton5 = button6;
        this.happyCaseButton = button7;
        this.linearLayout = linearLayout2;
    }

    @NonNull
    public static DummyDataMockDisplayBinding bind(@NonNull View view) {
        int i2 = R.id.continue_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.description_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                i2 = R.id.edge_case_button_1;
                Button button2 = (Button) ViewBindings.findChildViewById(view, i2);
                if (button2 != null) {
                    i2 = R.id.edge_case_button_2;
                    Button button3 = (Button) ViewBindings.findChildViewById(view, i2);
                    if (button3 != null) {
                        i2 = R.id.edge_case_button_3;
                        Button button4 = (Button) ViewBindings.findChildViewById(view, i2);
                        if (button4 != null) {
                            i2 = R.id.edge_case_button_4;
                            Button button5 = (Button) ViewBindings.findChildViewById(view, i2);
                            if (button5 != null) {
                                i2 = R.id.edge_case_button_5;
                                Button button6 = (Button) ViewBindings.findChildViewById(view, i2);
                                if (button6 != null) {
                                    i2 = R.id.happy_case_button;
                                    Button button7 = (Button) ViewBindings.findChildViewById(view, i2);
                                    if (button7 != null) {
                                        i2 = R.id.linearLayout;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                        if (linearLayout != null) {
                                            return new DummyDataMockDisplayBinding((LinearLayout) view, button, textView, button2, button3, button4, button5, button6, button7, linearLayout);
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
    public static DummyDataMockDisplayBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DummyDataMockDisplayBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.dummy_data_mock_display, viewGroup, false);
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
