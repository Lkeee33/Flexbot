package org.webrtc;

import java.io.IOException;

/* JADX INFO: loaded from: classes21.dex */
interface MediaCodecWrapperFactory {
    MediaCodecWrapper createByCodecName(String str) throws IOException;
}
