package com.amazon.lastmile.mobile.time;

import com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener;
import com.google.android.gms.time.trustedtime.TimeSignal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class TrustedTimeSource$$ExternalSyntheticLambda0 implements OnNewTimeSignalAvailableListener {
    @Override // com.google.android.gms.time.trustedtime.OnNewTimeSignalAvailableListener
    public final void onNewTimeSignalAvailable(TimeSignal timeSignal) {
        TrustedTimeSource.onEnterScope$lambda$0$0(timeSignal);
    }
}
