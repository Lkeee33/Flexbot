package com.google.androidbrowserhelper.trusted;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public interface ExtraCommandHandler {
    public static final String EXTRA_COMMAND_SUCCESS = "success";

    @NonNull
    Bundle handleExtraCommand(DelegationService delegationService, String str, Bundle bundle);
}
