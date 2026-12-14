package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MdocComponent.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class MdocComponentViewHolder {
    public final TextView errorLabel;
    public final View launchButton;

    public MdocComponentViewHolder(ConstraintLayout launchButton, TextView errorLabel) {
        Intrinsics.checkNotNullParameter(launchButton, "launchButton");
        Intrinsics.checkNotNullParameter(errorLabel, "errorLabel");
        this.launchButton = launchButton;
        this.errorLabel = errorLabel;
    }
}
