package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public class AudioSource extends MediaSource {
    public AudioSource(long j2) {
        super(j2);
    }

    public long getNativeAudioSource() {
        return getNativeMediaSource();
    }
}
