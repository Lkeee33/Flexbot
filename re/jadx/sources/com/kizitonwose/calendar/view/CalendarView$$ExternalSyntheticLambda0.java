package com.kizitonwose.calendar.view;

import androidx.camera.video.internal.encoder.EncoderImpl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class CalendarView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CalendarView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                CalendarView.invalidateViewHolders$lambda$3((CalendarView) obj);
                break;
            default:
                ((EncoderImpl) obj).lambda$stop$3();
                break;
        }
    }
}
