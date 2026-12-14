package com.amazon.rabbit.android.presentation.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.AnyThread;
import androidx.annotation.UiThread;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.shared.R;

/* JADX INFO: loaded from: classes27.dex */
public class RProgressDialog extends AlertDialog {
    private static final String TAG = "RProgressDialog";
    private static int dismissDialogCounter;
    private static int showDialogCounter;
    private String mMessage;
    private TextView mMessageTextView;
    private boolean mTransparent;

    public RProgressDialog(Context context) {
        super(context);
        this.mTransparent = false;
    }

    public RProgressDialog(Context context, int i2) {
        super(context, i2);
        this.mTransparent = false;
    }

    public RProgressDialog(Context context, int i2, boolean z2) {
        super(context, i2);
        this.mTransparent = z2;
    }

    private void resizeWindowToFullScreen() {
        getWindow().clearFlags(2);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(getWindow().getAttributes());
        layoutParams.width = -1;
        layoutParams.height = -1;
        getWindow().setAttributes(layoutParams);
    }

    @UiThread
    public static RProgressDialog show(Context context) {
        return show(context, null);
    }

    @UiThread
    public static RProgressDialog show(Context context, String str) {
        return show(context, str, false);
    }

    @UiThread
    public static RProgressDialog show(Context context, String str, boolean z2) {
        return show(context, str, z2, false);
    }

    @UiThread
    public static RProgressDialog show(Context context, String str, boolean z2, boolean z3) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                RProgressDialog rProgressDialog = new RProgressDialog(context, R.style.Dialog_Translucent_Fullscreen, z3);
                rProgressDialog.setMessage(str);
                rProgressDialog.setCancelable(z2);
                try {
                    rProgressDialog.show();
                    int i2 = showDialogCounter + 1;
                    showDialogCounter = i2;
                    RLog.i(TAG, "Dialog show counter: %s %s", Integer.valueOf(i2), rProgressDialog);
                    return rProgressDialog;
                } catch (WindowManager.BadTokenException e2) {
                    RLog.w(TAG, "Could not show dialog because the activity window token is invalid", e2);
                }
            }
        }
        return null;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    @AnyThread
    public void dismiss() {
        try {
            super.dismiss();
            int i2 = dismissDialogCounter + 1;
            dismissDialogCounter = i2;
            RLog.i(TAG, "Dialog dismiss counter: %s %s", Integer.valueOf(i2), this);
        } catch (Exception e2) {
            RLog.i(TAG, "Could not dismiss dialog " + this, e2);
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        resizeWindowToFullScreen();
        setContentView(R.layout.dialog_progress);
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R.attr.meridianThemePalette300, typedValue, true)) {
            findViewById(R.id.dialog_progress).setBackgroundColor(getContext().getResources().getColor(typedValue.resourceId));
        }
        if (this.mTransparent) {
            findViewById(R.id.dialog_progress).setBackgroundColor(getContext().getResources().getColor(R.color.transparent));
        }
        TextView textView = (TextView) findViewById(R.id.progress_text);
        this.mMessageTextView = textView;
        String str = this.mMessage;
        if (str != null) {
            textView.setText(str);
        }
    }

    public void setMessage(String str) {
        this.mMessage = str;
        TextView textView = this.mMessageTextView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.Dialog
    @UiThread
    public void show() {
        super.show();
    }
}
