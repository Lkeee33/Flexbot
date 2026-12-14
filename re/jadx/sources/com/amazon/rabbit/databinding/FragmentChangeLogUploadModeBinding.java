package com.amazon.rabbit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioList;

/* JADX INFO: loaded from: classes26.dex */
public final class FragmentChangeLogUploadModeBinding implements ViewBinding {

    @NonNull
    public final TextView accountLogUploadUsageText;

    @NonNull
    public final RabbitRadioList logUploadModeRadioGroup;

    @NonNull
    public final TextView loggingSerialNumber;

    @NonNull
    public final TextView loggingSerialNumberNot;

    @NonNull
    private final LinearLayout rootView;

    private FragmentChangeLogUploadModeBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull RabbitRadioList rabbitRadioList, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.accountLogUploadUsageText = textView;
        this.logUploadModeRadioGroup = rabbitRadioList;
        this.loggingSerialNumber = textView2;
        this.loggingSerialNumberNot = textView3;
    }

    @NonNull
    public static FragmentChangeLogUploadModeBinding bind(@NonNull View view) {
        int i2 = R.id.account_log_upload_usage_text;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
        if (textView != null) {
            i2 = R.id.log_upload_mode_radio_group;
            RabbitRadioList rabbitRadioList = (RabbitRadioList) ViewBindings.findChildViewById(view, i2);
            if (rabbitRadioList != null) {
                i2 = R.id.logging_serial_number;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView2 != null) {
                    i2 = R.id.logging_serial_number_not;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView3 != null) {
                        return new FragmentChangeLogUploadModeBinding((LinearLayout) view, textView, rabbitRadioList, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    @NonNull
    public static FragmentChangeLogUploadModeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentChangeLogUploadModeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_change_log_upload_mode, viewGroup, false);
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
