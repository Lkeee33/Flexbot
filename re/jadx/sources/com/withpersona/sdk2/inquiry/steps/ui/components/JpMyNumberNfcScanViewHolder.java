package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.widget.TextView;
import com.withpersona.sdk2.inquiry.shared.ui.ButtonWithLoadingIndicator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JpMyNumberNfcScanComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class JpMyNumberNfcScanViewHolder {
    public final TextView errorLabel;
    public final ButtonWithLoadingIndicator scanButton;

    public JpMyNumberNfcScanViewHolder(ButtonWithLoadingIndicator scanButton, TextView errorLabel) {
        Intrinsics.checkNotNullParameter(scanButton, "scanButton");
        Intrinsics.checkNotNullParameter(errorLabel, "errorLabel");
        this.scanButton = scanButton;
        this.errorLabel = errorLabel;
    }
}
