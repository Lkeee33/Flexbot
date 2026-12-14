package com.scandit.datacapture.core.data;

import com.scandit.datacapture.core.common.graphic.ImageBuffer;
import com.scandit.datacapture.core.internal.sdk.data.NativeFrameData;

/* JADX INFO: loaded from: classes19.dex */
public interface FrameData {
    NativeFrameData _impl();

    ImageBuffer getImageBuffer();
}
