package com.amazon.rabbit.android.presentation.alert.dialog;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.rabbit.R;

/* JADX INFO: loaded from: classes9.dex */
public class OptionsDialogFragmentUtil {
    public void createLayoutRows(LayoutInflater layoutInflater, LinearLayout linearLayout, OptionsInfo[] optionsInfoArr) {
        for (int i2 = 0; i2 < optionsInfoArr.length; i2++) {
            View viewInflate = layoutInflater.inflate(R.layout.options_dialog_row, (ViewGroup) linearLayout, false);
            viewInflate.setId(i2);
            TextView textView = (TextView) viewInflate.findViewById(R.id.options_dialog_row_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.options_dialog_row_text);
            OptionsInfo optionsInfo = optionsInfoArr[i2];
            int i3 = optionsInfo.titleRef;
            if (i3 == 0) {
                textView.setText(optionsInfo.title);
            } else {
                textView.setText(i3);
            }
            OptionsInfo optionsInfo2 = optionsInfoArr[i2];
            int i4 = optionsInfo2.textRef;
            if (i4 != 0) {
                textView2.setText(i4);
            } else if (TextUtils.isEmpty(optionsInfo2.text)) {
                textView.setLineSpacing(0.0f, 1.0f);
                textView2.setVisibility(8);
            } else {
                textView2.setText(optionsInfoArr[i2].text);
            }
            linearLayout.addView(viewInflate);
        }
    }
}
