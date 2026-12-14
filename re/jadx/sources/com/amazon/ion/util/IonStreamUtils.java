package com.amazon.ion.util;

import com.amazon.ion.IonException;
import com.amazon.ion.IonType;
import com.amazon.ion.IonWriter;
import com.amazon.ion.impl._Private_IonConstants;
import com.amazon.ion.impl._Private_ListWriter;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes24.dex */
public class IonStreamUtils {
    private static boolean cookieMatches(byte[] bArr, byte[] bArr2, int i2, int i3) {
        if (bArr2 == null || i3 < bArr.length) {
            return false;
        }
        for (int i4 = 0; i4 < bArr.length; i4++) {
            if (bArr[i4] != bArr2[i2 + i4]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isGzip(byte[] bArr, int i2, int i3) {
        return cookieMatches(GzipOrRawInputStream.GZIP_HEADER, bArr, i2, i3);
    }

    public static boolean isIonBinary(byte[] bArr) {
        return bArr != null && isIonBinary(bArr, 0, bArr.length);
    }

    public static boolean isIonBinary(byte[] bArr, int i2, int i3) {
        return cookieMatches(_Private_IonConstants.BINARY_VERSION_MARKER_1_0, bArr, i2, i3);
    }

    public static void throwAsIonException(Exception exc) {
        throw new IonException(exc);
    }

    public static InputStream unGzip(InputStream inputStream) throws IOException {
        return new GzipOrRawInputStream(inputStream);
    }

    public static void writeBoolList(IonWriter ionWriter, boolean[] zArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeBoolList(zArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (boolean z2 : zArr) {
            ionWriter.writeBool(z2);
        }
        ionWriter.stepOut();
    }

    public static void writeFloatList(IonWriter ionWriter, double[] dArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeFloatList(dArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (double d2 : dArr) {
            ionWriter.writeFloat(d2);
        }
        ionWriter.stepOut();
    }

    public static void writeFloatList(IonWriter ionWriter, float[] fArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeFloatList(fArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (float f2 : fArr) {
            ionWriter.writeFloat(f2);
        }
        ionWriter.stepOut();
    }

    public static void writeIntList(IonWriter ionWriter, byte[] bArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeIntList(bArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (byte b2 : bArr) {
            ionWriter.writeInt(b2);
        }
        ionWriter.stepOut();
    }

    public static void writeIntList(IonWriter ionWriter, int[] iArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeIntList(iArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (int i2 : iArr) {
            ionWriter.writeInt(i2);
        }
        ionWriter.stepOut();
    }

    public static void writeIntList(IonWriter ionWriter, long[] jArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeIntList(jArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (long j2 : jArr) {
            ionWriter.writeInt(j2);
        }
        ionWriter.stepOut();
    }

    public static void writeIntList(IonWriter ionWriter, short[] sArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeIntList(sArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (short s2 : sArr) {
            ionWriter.writeInt(s2);
        }
        ionWriter.stepOut();
    }

    public static void writeStringList(IonWriter ionWriter, String[] strArr) throws IOException {
        if (ionWriter instanceof _Private_ListWriter) {
            ((_Private_ListWriter) ionWriter).writeStringList(strArr);
            return;
        }
        ionWriter.stepIn(IonType.LIST);
        for (String str : strArr) {
            ionWriter.writeString(str);
        }
        ionWriter.stepOut();
    }
}
