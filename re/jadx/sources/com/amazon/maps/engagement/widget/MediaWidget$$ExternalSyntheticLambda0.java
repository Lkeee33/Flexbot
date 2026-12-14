package com.amazon.maps.engagement.widget;

import android.media.MediaCodec;
import android.net.Uri;
import com.amazon.maps.engagement.model.MediaMetadata;
import com.withpersona.sdk2.camera.camera2.recorder.ImageReaderRecorder;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaWidget$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaWidget$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i2) {
            case 0:
                return MediaWidget.setupButtons$lambda$0$0((MediaWidget) obj3, (Uri) obj, (MediaMetadata) obj2);
            default:
                return ImageReaderRecorder.start_d1pmJ48$lambda$9$lambda$2((ImageReaderRecorder) obj3, (ByteBuffer) obj, (MediaCodec.BufferInfo) obj2);
        }
    }
}
