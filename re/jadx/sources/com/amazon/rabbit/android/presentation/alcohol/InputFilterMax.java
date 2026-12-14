package com.amazon.rabbit.android.presentation.alcohol;

import android.text.InputFilter;
import android.text.Spanned;
import com.amazon.rabbit.android.log.RLog;

/* JADX INFO: loaded from: classes9.dex */
public class InputFilterMax implements InputFilter {
    public static final String LOG_TAG = "InputFilterMax";
    private int max;

    public InputFilterMax(int i2) {
        this.max = i2;
    }

    public InputFilterMax(String str) {
        this.max = Integer.parseInt(str);
    }

    private boolean isInRange(int i2, int i3, int i4) {
        if (i3 > i2) {
            return i4 >= i2 && i4 <= i3;
        }
        return i4 >= i3 && i4 <= i2;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
        try {
            if (isInRange(1, this.max, Integer.parseInt(spanned.toString() + charSequence.toString()))) {
                return null;
            }
            return "";
        } catch (NumberFormatException e2) {
            RLog.w(LOG_TAG, "NumberFormatException In Check ID mm dd yyyy edittexts", e2);
            return "";
        }
    }
}
