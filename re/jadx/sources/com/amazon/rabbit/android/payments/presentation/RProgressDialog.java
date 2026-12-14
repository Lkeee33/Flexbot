package com.amazon.rabbit.android.payments.presentation;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.TextView;
import com.amazon.rabbit.android.payments.R;
import com.amazon.rabbit.android.payments.log.PLog;

/* JADX INFO: loaded from: classes9.dex */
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

    public static RProgressDialog show(Context context) {
        return show(context, null);
    }

    public static RProgressDialog show(Context context, String str) {
        return show(context, str, false);
    }

    public static RProgressDialog show(Context context, String str, boolean z2) {
        return show(context, str, z2, false);
    }

    public static RProgressDialog show(Context context, String str, boolean z2, boolean z3) {
        RProgressDialog rProgressDialog = new RProgressDialog(context, R.style.Dialog_Translucent_Fullscreen, z3);
        rProgressDialog.setMessage(str);
        rProgressDialog.setCancelable(z2);
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                int i2 = showDialogCounter + 1;
                showDialogCounter = i2;
                PLog.i(TAG, "Dialog show counter: %d", Integer.valueOf(i2));
                rProgressDialog.show();
            }
        }
        return rProgressDialog;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        int i2 = dismissDialogCounter + 1;
        dismissDialogCounter = i2;
        PLog.i(TAG, "Dialog dismiss counter: %d", Integer.valueOf(i2));
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        resizeWindowToFullScreen();
        setContentView(R.layout.dialog_progress);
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
    public void show() {
        super.show();
    }
}
