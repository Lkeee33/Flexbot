package com.withpersona.sdk2.commonmark.parser;

import com.amazon.lastmile.mobile.time.TrustedTimeSource;
import com.amazon.rabbit.android.log.RLog;
import com.google.android.gms.tasks.OnFailureListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class Parser$Builder$$ExternalSyntheticLambda0 implements OnFailureListener {
    public static void m(String str, String str2, boolean z2) {
        RLog.i(str2, str + z2);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        TrustedTimeSource.onEnterScope$lambda$2(exc);
    }
}
