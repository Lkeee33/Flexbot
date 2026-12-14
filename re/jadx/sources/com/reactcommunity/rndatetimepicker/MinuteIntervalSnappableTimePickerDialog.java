package com.reactcommunity.rndatetimepicker;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import com.google.android.material.timepicker.TimeModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes17.dex */
public class MinuteIntervalSnappableTimePickerDialog extends TimePickerDialog {
    public final Handler handler;
    public final Context mContext;
    public final RNTimePickerDisplay mDisplay;
    public TimePicker mTimePicker;
    public final int mTimePickerInterval;
    public final TimePickerDialog.OnTimeSetListener mTimeSetListener;
    public AnonymousClass1 runnable;

    public MinuteIntervalSnappableTimePickerDialog(Context context, int i2, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i3, int i4, int i5, boolean z2, RNTimePickerDisplay rNTimePickerDisplay) {
        super(context, i2, onTimeSetListener, i3, i4, z2);
        this.handler = new Handler();
        this.mTimePickerInterval = i5;
        this.mTimeSetListener = onTimeSetListener;
        this.mDisplay = rNTimePickerDisplay;
        this.mContext = context;
    }

    public MinuteIntervalSnappableTimePickerDialog(Context context, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i2, int i3, int i4, boolean z2, RNTimePickerDisplay rNTimePickerDisplay) {
        super(context, onTimeSetListener, i2, i3, z2);
        this.handler = new Handler();
        this.mTimePickerInterval = i4;
        this.mTimeSetListener = onTimeSetListener;
        this.mDisplay = rNTimePickerDisplay;
        this.mContext = context;
    }

    public static boolean isValidMinuteInterval(int i2) {
        return i2 >= 1 && i2 <= 30 && 60 % i2 == 0;
    }

    public final boolean isSpinner() {
        return this.mDisplay == RNTimePickerDisplay.SPINNER;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = this.mContext;
        TimePicker timePicker = (TimePicker) findViewById(context.getResources().getIdentifier("timePicker", "id", "android"));
        this.mTimePicker = timePicker;
        int i2 = this.mTimePickerInterval;
        if (i2 != 1) {
            if (timePicker == null) {
                Log.e("RN-datetimepicker", "time picker was null");
                return;
            }
            int iIntValue = timePicker.getCurrentMinute().intValue();
            if (!isSpinner()) {
                this.mTimePicker.setCurrentMinute(Integer.valueOf(snapRealMinutesToInterval(iIntValue)));
                return;
            }
            NumberPicker numberPicker = (NumberPicker) findViewById(context.getResources().getIdentifier("minute", "id", "android"));
            numberPicker.setMinValue(0);
            int i3 = 60 / i2;
            numberPicker.setMaxValue(i3 - 1);
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 < 60; i4 += i2) {
                arrayList.add(String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i4)));
            }
            numberPicker.setDisplayedValues((String[]) arrayList.toArray(new String[0]));
            this.mTimePicker.setCurrentMinute(Integer.valueOf(snapRealMinutesToInterval(iIntValue) / i2));
        }
    }

    @Override // android.app.TimePickerDialog, android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3 = this.mTimePickerInterval;
        boolean z2 = i3 != 1 || isSpinner();
        TimePicker timePicker = this.mTimePicker;
        if (timePicker == null || i2 != -1 || !z2) {
            super.onClick(dialogInterface, i2);
            return;
        }
        timePicker.clearFocus();
        int iIntValue = this.mTimePicker.getCurrentHour().intValue();
        int iIntValue2 = this.mTimePicker.getCurrentMinute().intValue();
        if (isSpinner()) {
            iIntValue2 *= i3;
        }
        if (i3 != 1) {
            iIntValue2 = snapRealMinutesToInterval(iIntValue2);
        }
        TimePickerDialog.OnTimeSetListener onTimeSetListener = this.mTimeSetListener;
        if (onTimeSetListener != null) {
            onTimeSetListener.onTimeSet(this.mTimePicker, iIntValue, iIntValue2);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.handler.removeCallbacks(this.runnable);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.reactcommunity.rndatetimepicker.MinuteIntervalSnappableTimePickerDialog$1, java.lang.Runnable] */
    @Override // android.app.TimePickerDialog, android.widget.TimePicker.OnTimeChangedListener
    public final void onTimeChanged(final TimePicker timePicker, final int i2, int i3) {
        boolean zIsSpinner = isSpinner();
        int i4 = this.mTimePickerInterval;
        int i5 = zIsSpinner ? i3 * i4 : i3;
        AnonymousClass1 anonymousClass1 = this.runnable;
        Handler handler = this.handler;
        handler.removeCallbacks(anonymousClass1);
        if (!isSpinner()) {
            if (isSpinner()) {
                throw new RuntimeException("minutesNeedCorrection is not intended to be used with spinner, spinner won't allow picking invalid values");
            }
            if (i4 != 1 && i5 != snapRealMinutesToInterval(i5)) {
                final int iSnapRealMinutesToInterval = snapRealMinutesToInterval(i5);
                if (isSpinner()) {
                    throw new RuntimeException("spinner never needs to be corrected because wrong values are not offered to user (both in scrolling and textInput mode)!");
                }
                ?? r0 = new Runnable() { // from class: com.reactcommunity.rndatetimepicker.MinuteIntervalSnappableTimePickerDialog.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MinuteIntervalSnappableTimePickerDialog minuteIntervalSnappableTimePickerDialog = MinuteIntervalSnappableTimePickerDialog.this;
                        View viewFindViewById = minuteIntervalSnappableTimePickerDialog.findViewById(minuteIntervalSnappableTimePickerDialog.mContext.getResources().getIdentifier("input_mode", "id", "android"));
                        int i6 = i2;
                        TimePicker timePicker2 = timePicker;
                        int i7 = iSnapRealMinutesToInterval;
                        if (viewFindViewById == null || !viewFindViewById.hasFocus()) {
                            timePicker2.setHour(i6);
                            timePicker2.setMinute(i7);
                        } else if (i7 > 5) {
                            timePicker2.setHour(i6);
                            timePicker2.setMinute(i7);
                            View viewFindFocus = timePicker2.findFocus();
                            if (!(viewFindFocus instanceof EditText)) {
                                Log.e("RN-datetimepicker", "could not set selection on time picker, this is a known issue on some Huawei devices");
                            } else {
                                EditText editText = (EditText) viewFindFocus;
                                editText.setSelection(editText.getText().length());
                            }
                        }
                    }
                };
                this.runnable = r0;
                handler.postDelayed(r0, 500L);
                return;
            }
        }
        super.onTimeChanged(timePicker, i2, i3);
    }

    public final int snapRealMinutesToInterval(int i2) {
        int i3 = this.mTimePickerInterval;
        int iRound = Math.round(i2 / i3) * i3;
        return iRound == 60 ? iRound - i3 : iRound;
    }

    @Override // android.app.TimePickerDialog
    public final void updateTime(int i2, int i3) {
        int i4 = this.mTimePickerInterval;
        if (i4 == 1) {
            super.updateTime(i2, i3);
            return;
        }
        if (!isSpinner()) {
            super.updateTime(i2, snapRealMinutesToInterval(i3));
            return;
        }
        int iIntValue = this.mTimePicker.getCurrentMinute().intValue();
        if (isSpinner()) {
            iIntValue *= i4;
        }
        super.updateTime(i2, snapRealMinutesToInterval(iIntValue) / i4);
    }
}
