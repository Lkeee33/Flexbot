package com.withpersona.sdk2.camera;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;

/* JADX INFO: compiled from: AudioConfiguration.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class AudioConfiguration {
    public final int audioFormat;
    public final int bytesPerFrame;
    public final int channelConfig;
    public final int minBufferSizeInBytes;
    public final int sampleRateInHz;

    public AudioConfiguration(int i2, int i3, int i4, int i5, int i6) {
        this.sampleRateInHz = i2;
        this.channelConfig = i3;
        this.audioFormat = i4;
        this.minBufferSizeInBytes = i5;
        this.bytesPerFrame = i6;
    }

    public static AudioConfiguration copy$default(AudioConfiguration audioConfiguration, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i2 = audioConfiguration.sampleRateInHz;
        }
        if ((i7 & 2) != 0) {
            i3 = audioConfiguration.channelConfig;
        }
        if ((i7 & 4) != 0) {
            i4 = audioConfiguration.audioFormat;
        }
        if ((i7 & 8) != 0) {
            i5 = audioConfiguration.minBufferSizeInBytes;
        }
        if ((i7 & 16) != 0) {
            i6 = audioConfiguration.bytesPerFrame;
        }
        int i8 = i6;
        audioConfiguration.getClass();
        int i9 = i4;
        return new AudioConfiguration(i2, i3, i9, i5, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioConfiguration)) {
            return false;
        }
        AudioConfiguration audioConfiguration = (AudioConfiguration) obj;
        return this.sampleRateInHz == audioConfiguration.sampleRateInHz && this.channelConfig == audioConfiguration.channelConfig && this.audioFormat == audioConfiguration.audioFormat && this.minBufferSizeInBytes == audioConfiguration.minBufferSizeInBytes && this.bytesPerFrame == audioConfiguration.bytesPerFrame;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bytesPerFrame) + F$$ExternalSyntheticOutline0.m(this.minBufferSizeInBytes, F$$ExternalSyntheticOutline0.m(this.audioFormat, F$$ExternalSyntheticOutline0.m(this.channelConfig, Integer.hashCode(this.sampleRateInHz) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("AudioConfiguration(sampleRateInHz=", this.sampleRateInHz, ", channelConfig=", this.channelConfig, ", audioFormat=");
        MetricSchema$$ExternalSyntheticOutline1.m(this.audioFormat, this.minBufferSizeInBytes, ", minBufferSizeInBytes=", ", bytesPerFrame=", sbM);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.bytesPerFrame, sbM);
    }
}
