package com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.amazon.rabbit.android.accesspoints.R;
import com.amazon.simplex.EventDispatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterManualLockerCheckoutDialog.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0000¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/EnterManualLockerCheckoutDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "bind", "", "json", "", "dispatcher", "Lcom/amazon/simplex/EventDispatcher;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutEvent;", "bind$RabbitAndroidAccessPoints_release", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnterManualLockerCheckoutDialog extends Dialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterManualLockerCheckoutDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setContentView(R.layout.dialog_manual_locker_checkout_entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(EventDispatcher eventDispatcher, EditText editText, EnterManualLockerCheckoutDialog enterManualLockerCheckoutDialog, View view) {
        eventDispatcher.dispatchEvent(new ScanLockerCheckoutEvent.QRCodeScanned(editText.getText().toString()));
        enterManualLockerCheckoutDialog.dismiss();
    }

    public final void bind$RabbitAndroidAccessPoints_release(String json, final EventDispatcher<? super ScanLockerCheckoutEvent> dispatcher) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        final EditText editText = (EditText) findViewById(R.id.manual_locker_checkout_edit);
        editText.setText(json, TextView.BufferType.EDITABLE);
        ((Button) findViewById(R.id.manual_locker_checkout_submit)).setOnClickListener(new View.OnClickListener() { // from class: com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout.EnterManualLockerCheckoutDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterManualLockerCheckoutDialog.bind$lambda$0(dispatcher, editText, this, view);
            }
        });
    }
}
