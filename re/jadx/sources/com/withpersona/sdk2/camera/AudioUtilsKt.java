package com.withpersona.sdk2.camera;

import android.media.AudioRecord;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: AudioUtils.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AudioUtilsKt {
    private static final List<Integer> SAMPLE_RATES = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{48000, 44100, 22050, 16000, 11025, 8000});

    public static final AudioConfiguration getValidAudioConfiguration() {
        Iterator<Integer> it = SAMPLE_RATES.iterator();
        while (true) {
            AudioRecord audioRecord = null;
            if (!it.hasNext()) {
                return null;
            }
            int iIntValue = it.next().intValue();
            try {
                int minBufferSize = AudioRecord.getMinBufferSize(iIntValue, 16, 2);
                if (minBufferSize != -2) {
                    audioRecord = new AudioRecord(1, iIntValue, 16, 2, minBufferSize);
                    if (audioRecord.getState() == 1) {
                        audioRecord.release();
                        AudioConfiguration audioConfiguration = new AudioConfiguration(iIntValue, 16, 2, minBufferSize, 2);
                        audioRecord.release();
                        return audioConfiguration;
                    }
                    audioRecord.release();
                }
            } catch (IllegalArgumentException unused) {
                if (audioRecord != null) {
                }
            } catch (SecurityException unused2) {
                if (audioRecord != null) {
                }
            } catch (Throwable th) {
                if (audioRecord != null) {
                    audioRecord.release();
                }
                throw th;
            }
        }
    }
}
