package com.withpersona.sdk2.inquiry.shared.ui;

import androidx.camera.video.internal.audio.BufferedAudioStream;
import com.amazon.rabbit.android.routepause.business.BlockingEnforcementManagerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ViewUtilsKt$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ViewUtilsKt$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                ((BufferedAudioStream) obj).lambda$start$0();
                break;
            default:
                BlockingEnforcementManagerImpl.showPostBlockingAlert$lambda$0((BlockingEnforcementManagerImpl) obj);
                break;
        }
    }
}
