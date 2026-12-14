package kotlinx.io.bytestring;

import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ByteStringBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/io/bytestring/ByteStringBuilder;", "", "kotlinx-io-bytestring"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ByteStringBuilder {
    public byte[] buffer;
    public int offset;

    public ByteStringBuilder() {
        this(0);
    }

    public ByteStringBuilder(int i2) {
        this.buffer = new byte[i2];
    }

    public static /* synthetic */ void append$default(ByteStringBuilder byteStringBuilder, byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        byteStringBuilder.append(i2, i3, bArr);
    }

    public final void append(int i2, int i3, byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (i2 > i3) {
            throw new IllegalArgumentException(("startIndex (" + i2 + ") > endIndex (" + i3 + ')').toString());
        }
        if (i2 < 0 || i3 > array.length) {
            throw new IndexOutOfBoundsException(ExifInterface$$ExternalSyntheticOutline0.m(").", array.length, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("startIndex (", i2, ") and endIndex (", i3, ") represents an interval out of array's bounds [0..")));
        }
        int i4 = (this.offset + i3) - i2;
        byte[] bArr = this.buffer;
        if (bArr.length < i4) {
            byte[] bArr2 = new byte[Math.max(bArr.length == 0 ? 16 : (int) (((double) bArr.length) * 1.5d), i4)];
            ArraysKt___ArraysJvmKt.copyInto$default(this.buffer, bArr2, 0, 0, 0, 14, (Object) null);
            this.buffer = bArr2;
        }
        ArraysKt___ArraysJvmKt.copyInto(array, this.buffer, this.offset, i2, i3);
        this.offset = (i3 - i2) + this.offset;
    }
}
