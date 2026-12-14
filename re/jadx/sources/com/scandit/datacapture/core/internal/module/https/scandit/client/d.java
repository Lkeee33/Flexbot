package com.scandit.datacapture.core.internal.module.https.scandit.client;

import com.scandit.datacapture.core.internal.module.https.scandit.AbstractC3105k;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes19.dex */
public final class d extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3105k f6358a;

    public d(AbstractC3105k abstractC3105k) {
        this.f6358a = abstractC3105k;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f6358a.cancel();
    }
}
