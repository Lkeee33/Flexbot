package com.scandit.datacapture.id.internal.module.isomdl;

import android.widget.TextView;
import com.amazon.rabbit.android.presentation.returns.revy.ADOLSelectionMapActivity;
import java.io.IOException;
import org.maplibre.android.maps.renderer.surfaceview.MapLibreSurfaceView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class IsoMdlBleReader$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ IsoMdlBleReader$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.$r8$classId) {
            case 0:
                IsoMdlBleReader.onIncomingChunk$lambda$4((IsoMdlBleReader) this.f$0, (byte[]) this.f$1);
                break;
            case 1:
                ADOLSelectionMapActivity.onCreate$lambda$1$1((TextView) this.f$0, (ADOLSelectionMapActivity) this.f$1);
                break;
            default:
                MapLibreSurfaceView.RenderThread.lambda$requestRenderAndNotify$0((Runnable) this.f$0, (Runnable) this.f$1);
                break;
        }
    }
}
