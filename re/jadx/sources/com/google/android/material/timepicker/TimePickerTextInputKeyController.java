package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: loaded from: classes12.dex */
public final class TimePickerTextInputKeyController implements TextView.OnEditorActionListener, View.OnKeyListener {
    public final ChipTextInputComboView hourLayoutComboView;
    public boolean keyListenerRunning = false;
    public final ChipTextInputComboView minuteLayoutComboView;
    public final TimeModel time;

    public TimePickerTextInputKeyController(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, TimeModel timeModel) {
        this.hourLayoutComboView = chipTextInputComboView;
        this.minuteLayoutComboView = chipTextInputComboView2;
        this.time = timeModel;
    }

    public final void moveSelection(int i2) {
        this.minuteLayoutComboView.setChecked(i2 == 12);
        this.hourLayoutComboView.setChecked(i2 == 10);
        this.time.selection = i2;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
        boolean z2 = i2 == 5;
        if (z2) {
            moveSelection(12);
        }
        return z2;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (this.keyListenerRunning) {
            return false;
        }
        boolean z2 = true;
        this.keyListenerRunning = true;
        EditText editText = (EditText) view;
        if (this.time.selection != 12) {
            Editable text = editText.getText();
            if (text == null) {
                z2 = false;
            } else if (i2 >= 7 && i2 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2) {
                moveSelection(12);
            } else {
                if (i2 >= 7 && i2 <= 16 && editText.getSelectionStart() == 0 && editText.length() == 2) {
                    editText.getText().clear();
                }
                z2 = false;
            }
        } else if (i2 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            moveSelection(10);
        } else {
            if (i2 >= 7 && i2 <= 16 && editText.getSelectionStart() == 0 && editText.length() == 2) {
                editText.getText().clear();
            }
            z2 = false;
        }
        this.keyListenerRunning = false;
        return z2;
    }
}
