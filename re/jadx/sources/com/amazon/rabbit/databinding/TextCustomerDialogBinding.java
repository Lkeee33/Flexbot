package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioList;

/* JADX INFO: loaded from: classes26.dex */
public final class TextCustomerDialogBinding implements ViewBinding {

    @NonNull
    public final Button cancelTextButton;

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final Button sendTextButton;

    @NonNull
    public final TextView textCustomerHeader;

    @NonNull
    public final TextView textCustomerSubheader;

    @NonNull
    public final RabbitRadioList textMessageRadioList;

    private TextCustomerDialogBinding(@NonNull ScrollView scrollView, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RabbitRadioList rabbitRadioList) {
        this.rootView = scrollView;
        this.cancelTextButton = button;
        this.sendTextButton = button2;
        this.textCustomerHeader = textView;
        this.textCustomerSubheader = textView2;
        this.textMessageRadioList = rabbitRadioList;
    }

    @NonNull
    public static TextCustomerDialogBinding bind(@NonNull View view) {
        int i2 = R.id.cancel_text_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i2);
        if (button != null) {
            i2 = R.id.send_text_button;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i2);
            if (button2 != null) {
                i2 = R.id.text_customer_header;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.text_customer_subheader;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        i2 = R.id.text_message_radio_list;
                        RabbitRadioList rabbitRadioList = (RabbitRadioList) ViewBindings.findChildViewById(view, i2);
                        if (rabbitRadioList != null) {
                            return new TextCustomerDialogBinding((ScrollView) view, button, button2, textView, textView2, rabbitRadioList);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static TextCustomerDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TextCustomerDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.text_customer_dialog, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
