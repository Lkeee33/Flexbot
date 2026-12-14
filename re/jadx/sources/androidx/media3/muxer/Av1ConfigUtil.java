package androidx.media3.muxer;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.container.ObuParser;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import net.sf.scuba.smartcards.ISOFileInfo;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
final class Av1ConfigUtil {
    private static final int MAX_AV1_CONFIG_RECORD_SIZE_BYTES = 4;
    private static final int MAX_HEADER_AND_LENGTH_SIZE_BYTES = 9;
    private static final int MAX_LEB128_SIZE_BYTES = 8;
    private static final int OBU_HAS_SIZE_FIELD_BYTES = 2;

    private Av1ConfigUtil() {
    }

    public static byte[] createAv1CodecConfigurationRecord(ByteBuffer byteBuffer) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferConcatenateBuffers = null;
        ByteBuffer configFromSeqHeader = null;
        for (ObuParser.Obu obu : ObuParser.split(byteBuffer)) {
            int i2 = obu.type;
            if (i2 == 5) {
                arrayList.add(getConfigObuWithHeaderAndLength(obu));
            } else if (i2 == 1 && byteBufferConcatenateBuffers == null) {
                byteBufferConcatenateBuffers = getConfigObuWithHeaderAndLength(obu);
                configFromSeqHeader = parseConfigFromSeqHeader(obu);
            }
        }
        Preconditions.checkNotNull(byteBufferConcatenateBuffers, "No sequence header available.");
        ByteBuffer byteBufferConcatenateBuffers2 = BoxUtils.concatenateBuffers((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0]));
        if (byteBufferConcatenateBuffers2 != null) {
            byteBufferConcatenateBuffers = BoxUtils.concatenateBuffers(byteBufferConcatenateBuffers, byteBufferConcatenateBuffers2);
        }
        return BoxUtils.concatenateBuffers((ByteBuffer) Preconditions.checkNotNull(configFromSeqHeader, "csdHeader is null."), byteBufferConcatenateBuffers).array();
    }

    private static ByteBuffer getConfigObuWithHeaderAndLength(ObuParser.Obu obu) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(obu.payload.remaining() + 9);
        byteBufferAllocate.put(obuHeader(obu.type));
        byteBufferAllocate.put(lebEncode(obu.payload.remaining()));
        byteBufferAllocate.put(obu.payload.duplicate());
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private static ByteBuffer lebEncode(int i2) {
        Preconditions.checkArgument(i2 > 0);
        int iLebSizeInBytes = lebSizeInBytes(i2);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iLebSizeInBytes);
        Preconditions.checkState(iLebSizeInBytes < 8);
        for (int i3 = 0; i3 < iLebSizeInBytes; i3++) {
            int i4 = (byte) (i2 & 127);
            i2 >>= 7;
            if (i2 != 0) {
                i4 |= 128;
            }
            byteBufferAllocate.put((byte) i4);
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private static int lebSizeInBytes(int i2) {
        int i3 = 0;
        do {
            i3++;
            i2 >>= 7;
        } while (i2 != 0);
        return i3;
    }

    private static byte obuHeader(int i2) {
        return (byte) ((i2 << 3) | 2);
    }

    private static ByteBuffer parseConfigFromSeqHeader(ObuParser.Obu obu) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.put(ISOFileInfo.DATA_BYTES2);
        ObuParser.SequenceHeader sequenceHeader = ObuParser.SequenceHeader.parse(obu);
        Preconditions.checkNotNull(sequenceHeader, "No sequence header available.");
        byteBufferAllocate.put((byte) ((sequenceHeader.seqProfile << 5) | sequenceHeader.seqLevelIdx0));
        byteBufferAllocate.put((byte) ((sequenceHeader.subsamplingY ? 4 : 0) | (sequenceHeader.seqTier0 > 0 ? 128 : 0) | (sequenceHeader.highBitdepth ? 64 : 0) | (sequenceHeader.twelveBit ? 32 : 0) | (sequenceHeader.monochrome ? 16 : 0) | (sequenceHeader.subsamplingX ? 8 : 0) | sequenceHeader.chromaSamplePosition));
        boolean z2 = sequenceHeader.initialDisplayDelayPresentFlag;
        byteBufferAllocate.put((byte) ((z2 ? 16 : 0) | (z2 ? sequenceHeader.initialDisplayDelayMinus1 & 15 : 0)));
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }
}
