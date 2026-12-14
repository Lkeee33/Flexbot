package org.webrtc;

import com.withpersona.sdk2.commonmark.internal.util.Escaping;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class EglThread$$ExternalSyntheticLambda1 implements Escaping.Replacer, EglThread.ReleaseMonitor {
    @Override // org.webrtc.EglThread.ReleaseMonitor
    public boolean onRelease(EglThread eglThread) {
        return EglThread.lambda$create$1(eglThread);
    }

    @Override // com.withpersona.sdk2.commonmark.internal.util.Escaping.Replacer
    public void replace(String str, StringBuilder sb) {
        Escaping.lambda$static$0(str, sb);
    }
}
