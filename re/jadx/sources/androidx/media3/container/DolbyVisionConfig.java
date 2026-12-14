package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class DolbyVisionConfig {
    public final String codecs;
    public final int level;
    public final int profile;

    private DolbyVisionConfig(int i2, int i3, String str) {
        this.profile = i2;
        this.level = i3;
        this.codecs = str;
    }

    @Nullable
    public static DolbyVisionConfig parse(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = unsignedByte >> 1;
        int unsignedByte2 = ((parsableByteArray.readUnsignedByte() >> 3) & 31) | ((unsignedByte & 1) << 5);
        if (i2 == 4 || i2 == 5 || i2 == 7 || i2 == 8) {
            str = "dvhe";
        } else if (i2 == 9) {
            str = "dvav";
        } else {
            if (i2 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        String str2 = InstructionFileId.DOT;
        sbM.append(i2 < 10 ? ".0" : InstructionFileId.DOT);
        sbM.append(i2);
        if (unsignedByte2 < 10) {
            str2 = ".0";
        }
        return new DolbyVisionConfig(i2, unsignedByte2, Util$$ExternalSyntheticOutline0.m(str2, unsignedByte2, sbM));
    }
}
