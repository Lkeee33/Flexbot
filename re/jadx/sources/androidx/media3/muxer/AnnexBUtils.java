package androidx.media3.muxer;

import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes22.dex */
final class AnnexBUtils {
    private static final int THREE_BYTE_NAL_START_CODE_SIZE = 3;

    private AnnexBUtils() {
    }

    public static boolean doesSampleContainAnnexBNalUnits(Format format) {
        String str = format.sampleMimeType;
        Preconditions.checkNotNull(str);
        if (str.equals(MimeTypes.VIDEO_DOLBY_VISION)) {
            return ((Integer) ((Pair) Preconditions.checkNotNull(Boxes.getDolbyVisionProfileAndLevel(format))).first).intValue() != 10;
        }
        return str.equals(MimeTypes.VIDEO_H264) || str.equals(MimeTypes.VIDEO_H265);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
    
        if (r2 == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int findNalEndIndex(java.nio.ByteBuffer r4, int r5) {
        /*
        L0:
            int r0 = r4.limit()
            int r0 = r0 + (-4)
            r1 = 1
            if (r5 > r0) goto L34
            int r0 = r4.getInt(r5)
            r2 = r0 & (-256(0xffffffffffffff00, float:NaN))
            if (r2 == 0) goto L4c
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != r3) goto L16
            goto L4c
        L16:
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r2 = r2 & r0
            if (r2 == 0) goto L32
            if (r2 != r1) goto L1f
            goto L32
        L1f:
            r1 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            if (r1 != 0) goto L28
            int r5 = r5 + 2
            goto L0
        L28:
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 != 0) goto L2f
            int r5 = r5 + 3
            goto L0
        L2f:
            int r5 = r5 + 4
            goto L0
        L32:
            int r5 = r5 + r1
            return r5
        L34:
            int r0 = r4.limit()
            int r0 = r0 + (-3)
            if (r5 != r0) goto L4d
            short r0 = r4.getShort(r5)
            int r2 = r5 + 2
            byte r2 = r4.get(r2)
            if (r0 != 0) goto L4d
            if (r2 == 0) goto L4c
            if (r2 != r1) goto L4d
        L4c:
            return r5
        L4d:
            int r4 = r4.limit()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.muxer.AnnexBUtils.findNalEndIndex(java.nio.ByteBuffer, int):int");
    }

    public static ImmutableList<ByteBuffer> findNalUnits(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() == 0) {
            return ImmutableList.of();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        int iSkipLeadingZerosAndFindNalStartCodeIndex = skipLeadingZerosAndFindNalStartCodeIndex(byteBufferAsReadOnlyBuffer, byteBufferAsReadOnlyBuffer.position()) + 3;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int i2 = iSkipLeadingZerosAndFindNalStartCodeIndex;
        boolean z2 = true;
        while (iSkipLeadingZerosAndFindNalStartCodeIndex < byteBufferAsReadOnlyBuffer.limit()) {
            if (!z2) {
                int iSkipLeadingZerosAndFindNalStartCodeIndex2 = skipLeadingZerosAndFindNalStartCodeIndex(byteBufferAsReadOnlyBuffer, iSkipLeadingZerosAndFindNalStartCodeIndex);
                if (iSkipLeadingZerosAndFindNalStartCodeIndex2 == byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                i2 = iSkipLeadingZerosAndFindNalStartCodeIndex2 + 3;
                z2 = true;
                iSkipLeadingZerosAndFindNalStartCodeIndex = i2;
            } else {
                iSkipLeadingZerosAndFindNalStartCodeIndex = findNalEndIndex(byteBufferAsReadOnlyBuffer, iSkipLeadingZerosAndFindNalStartCodeIndex);
                builder.m20649add((Object) getBytes(byteBufferAsReadOnlyBuffer, i2, iSkipLeadingZerosAndFindNalStartCodeIndex - i2));
                z2 = false;
            }
        }
        return builder.build();
    }

    private static ByteBuffer getBytes(ByteBuffer byteBuffer, int i2, int i3) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i2);
        byteBufferDuplicate.limit(i2 + i3);
        return byteBufferDuplicate.slice();
    }

    private static int skipLeadingZerosAndFindNalStartCodeIndex(ByteBuffer byteBuffer, int i2) {
        while (true) {
            boolean z2 = false;
            if (i2 > byteBuffer.limit() - 4) {
                if (i2 <= byteBuffer.limit() - 3) {
                    Preconditions.checkState(byteBuffer.getShort(i2) == 0, "Invalid NAL units");
                    byte b2 = byteBuffer.get(i2 + 2);
                    if (b2 == 1) {
                        break;
                    }
                    Preconditions.checkState(b2 == 0, "Invalid NAL units");
                } else {
                    while (i2 < byteBuffer.limit()) {
                        Preconditions.checkState(byteBuffer.get(i2) == 0, "Invalid NAL units");
                        i2++;
                    }
                }
                return byteBuffer.limit();
            }
            int i3 = byteBuffer.getInt(i2);
            int i4 = i3 & (-256);
            if (i4 == 256) {
                break;
            }
            Preconditions.checkState(i4 == 0, "Invalid Nal units");
            int i5 = i3 & 255;
            if (i5 == 1) {
                return i2 + 1;
            }
            if (i5 == 0) {
                z2 = true;
            }
            Preconditions.checkState(z2, "Invalid Nal units");
            i2++;
        }
        return i2;
    }

    public static ByteBuffer stripEmulationPrevention(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit());
        int i2 = 0;
        for (int i3 = 0; i3 < byteBuffer.limit(); i3++) {
            if (byteBuffer.get(i3) != 3 || i2 < 2) {
                byteBufferAllocate.put(byteBuffer.get(i3));
            }
            i2 = byteBuffer.get(i3) == 0 ? i2 + 1 : 0;
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }
}
