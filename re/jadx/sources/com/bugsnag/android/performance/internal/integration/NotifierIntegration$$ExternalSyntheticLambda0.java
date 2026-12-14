package com.bugsnag.android.performance.internal.integration;

import com.bugsnag.android.Event;
import com.bugsnag.android.OnErrorCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class NotifierIntegration$$ExternalSyntheticLambda0 implements OnErrorCallback {
    @Override // com.bugsnag.android.OnErrorCallback
    public final boolean onError(Event event) {
        return NotifierIntegration.link$lambda$1(event);
    }
}
