package com.amazon.rabbit.android.payments.presentation.widget;

import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.amazon.rabbit.android.payments.R;

/* JADX INFO: loaded from: classes9.dex */
public class PhoneSettingsSwitchDialog extends DialogFragment {
    TextView mHeaderTextView;
    TextView mMessageTextView;
    Button mPrimaryButton;
    Button mSecondaryButton;

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().requestFeature(1);
        setCancelable(false);
        return dialogOnCreateDialog;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_blocking_notification, viewGroup, false);
        this.mHeaderTextView = (TextView) viewInflate.findViewById(R.id.blocking_notification_header_text);
        this.mMessageTextView = (TextView) viewInflate.findViewById(R.id.blocking_notification_message_text);
        this.mPrimaryButton = (Button) viewInflate.findViewById(R.id.blocking_notification_action_primary_button);
        this.mSecondaryButton = (Button) viewInflate.findViewById(R.id.blocking_notification_action_secondary_button);
        this.mPrimaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.payments.presentation.widget.PhoneSettingsSwitchDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhoneSettingsSwitchDialog.this.startActivity(new Intent("android.settings.SETTINGS"));
            }
        });
        this.mSecondaryButton.setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.payments.presentation.widget.PhoneSettingsSwitchDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PhoneSettingsSwitchDialog.this.getActivity().finish();
            }
        });
        return viewInflate;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        getDialog().getWindow().setLayout(-1, -1);
    }

    public void setupView(@StringRes int i2, @StringRes int i3, @StringRes int i4, @StringRes int i5) {
        this.mHeaderTextView.setText(i2);
        this.mHeaderTextView.setVisibility(0);
        this.mMessageTextView.setText(i3);
        this.mMessageTextView.setVisibility(0);
        this.mPrimaryButton.setText(i4);
        this.mPrimaryButton.setAllCaps(true);
        this.mPrimaryButton.setVisibility(0);
        this.mSecondaryButton.setText(i5);
        this.mSecondaryButton.setAllCaps(true);
        this.mSecondaryButton.setVisibility(0);
    }
}
