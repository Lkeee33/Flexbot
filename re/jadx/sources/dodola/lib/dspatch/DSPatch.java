package dodola.lib.dspatch;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes19.dex */
public class DSPatch {
    public static final int RETURN_DIFF_FILE_ERR = 2;
    public static final int RETURN_NEW_FILE_ERR = 4;
    public static final int RETURN_OLD_FILE_ERR = 3;
    public static final int RETURN_SUCCESS = 1;

    public static int patchFast(File file, File file2, File file3, int i2) throws IOException {
        if (file == null || file.length() <= 0) {
            return 3;
        }
        if (file2 == null) {
            return 4;
        }
        if (file3 == null || file3.length() <= 0) {
            return 2;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        int length = (int) file3.length();
        byte[] bArr = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file3);
        try {
            BSUtil.readFromStream(fileInputStream, bArr, 0, length);
            fileInputStream.close();
            byte[] bArrPatchFast = patchFast(bufferedInputStream, (int) file.length(), bArr, i2);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArrPatchFast);
                return 1;
            } finally {
                fileOutputStream.close();
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    public static int patchFast(InputStream inputStream, InputStream inputStream2, File file) throws IOException {
        if (inputStream == null) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        if (inputStream2 == null) {
            return 2;
        }
        byte[] bArrInputStreamToByte = BSUtil.inputStreamToByte(inputStream);
        byte[] bArrInputStreamToByte2 = BSUtil.inputStreamToByte(inputStream2);
        byte[] bArrPatchFast = patchFast(bArrInputStreamToByte, bArrInputStreamToByte.length, bArrInputStreamToByte2, bArrInputStreamToByte2.length, 0);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArrPatchFast);
            return 1;
        } finally {
            fileOutputStream.close();
        }
    }

    public static byte[] patchFast(InputStream inputStream, int i2, byte[] bArr, int i3) throws IOException {
        byte[] bArr2 = new byte[i2];
        BSUtil.readFromStream(inputStream, bArr2, 0, i2);
        inputStream.close();
        return patchFast(bArr2, i2, bArr, bArr.length, i3);
    }

    public static byte[] patchFast(InputStream inputStream, InputStream inputStream2) throws IOException {
        if (inputStream == null || inputStream2 == null) {
            return null;
        }
        byte[] bArrInputStreamToByte = BSUtil.inputStreamToByte(inputStream);
        byte[] bArrInputStreamToByte2 = BSUtil.inputStreamToByte(inputStream2);
        return patchFast(bArrInputStreamToByte, bArrInputStreamToByte.length, bArrInputStreamToByte2, bArrInputStreamToByte2.length, 0);
    }

    public static byte[] patchFast(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) throws IOException {
        int i5;
        if (bArr2.length < 32) {
            throw new IOException("Header.len < 32");
        }
        int i6 = 0;
        if (bArr2[0] == 66) {
            char c2 = 1;
            if (bArr2[1] == 83) {
                int i7 = 2;
                if (bArr2[2] == 68 && bArr2[3] == 73 && bArr2[4] == 70 && bArr2[5] == 70 && bArr2[6] == 52 && bArr2[7] == 48) {
                    long jOfftin = BSUtil.offtin(bArr2, 8);
                    long jOfftin2 = BSUtil.offtin(bArr2, 16);
                    long jOfftin3 = BSUtil.offtin(bArr2, 24);
                    if (jOfftin < 0 || jOfftin2 < 0 || jOfftin3 < 0) {
                        throw new IOException("Invalid header lengths");
                    }
                    InputStream bzip2Data = BSUtil.readBzip2Data(bArr2, 32L, jOfftin);
                    long j2 = jOfftin + 32;
                    InputStream bzip2Data2 = BSUtil.readBzip2Data(bArr2, j2, jOfftin2);
                    InputStream bzip2Data3 = BSUtil.readBzip2Data(bArr2, j2 + jOfftin2, -1L);
                    byte[] bArr3 = new byte[(int) jOfftin3];
                    int[] iArr = new int[3];
                    byte[] bArr4 = new byte[8];
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < jOfftin3) {
                        int i10 = i6;
                        while (i10 <= i7) {
                            if (BSUtil.BZ2_bzRead(bzip2Data, bArr4, 0L, 8L) < 8) {
                                throw new IOException("Failed to read control data");
                            }
                            iArr[i10] = (int) BSUtil.offtin(bArr4, i6);
                            i10++;
                            c2 = c2;
                            i7 = i7;
                        }
                        char c3 = c2;
                        int i11 = i7;
                        int i12 = iArr[i6];
                        if (i8 + i12 > jOfftin3) {
                            throw new IOException("Corrupt by wrong patch file.");
                        }
                        if (!BSUtil.readFromStream(bzip2Data2, bArr3, i8, i12)) {
                            throw new IOException("Corrupt by wrong patch file.");
                        }
                        int i13 = i6;
                        while (true) {
                            i5 = iArr[i6];
                            if (i13 >= i5) {
                                break;
                            }
                            int i14 = i9 + i13;
                            if (i14 >= 0 && i14 < i2) {
                                int i15 = i8 + i13;
                                bArr3[i15] = (byte) (bArr3[i15] + bArr[i14]);
                            }
                            i13++;
                        }
                        int i16 = i8 + i5;
                        int i17 = i9 + i5;
                        int i18 = iArr[c3];
                        if (i16 + i18 > jOfftin3) {
                            throw new IOException("Corrupt by wrong patch file.");
                        }
                        if (!BSUtil.readFromStream(bzip2Data3, bArr3, i16, i18)) {
                            throw new IOException("Corrupt by wrong patch file.");
                        }
                        i8 = i16 + iArr[c3];
                        i9 = i17 + iArr[i11];
                        c2 = c3;
                        i7 = i11;
                        i6 = 0;
                    }
                    bzip2Data.close();
                    bzip2Data2.close();
                    bzip2Data3.close();
                    return bArr3;
                }
            }
        }
        throw new IOException("Invalid header signature");
    }

    public static int patchLessMemory(RandomAccessFile randomAccessFile, int i2, byte[] bArr, int i3, File file, int i4) throws IOException {
        if (randomAccessFile == null || i2 <= 0) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        int i5 = 2;
        if (bArr == null || i3 <= 0) {
            return 2;
        }
        int i6 = (i2 - i4) - 2;
        if (i6 <= 2) {
            return 3;
        }
        if (bArr.length < 32) {
            throw new IOException("Header.len < 32");
        }
        if (bArr[0] != 66 || bArr[1] != 83 || bArr[2] != 68 || bArr[3] != 73 || bArr[4] != 70 || bArr[5] != 70 || bArr[6] != 52 || bArr[7] != 48) {
            throw new IOException("Invalid header signature");
        }
        long jOfftin = BSUtil.offtin(bArr, 8);
        long jOfftin2 = BSUtil.offtin(bArr, 16);
        long jOfftin3 = BSUtil.offtin(bArr, 24);
        if (jOfftin < 0 || jOfftin2 < 0 || jOfftin3 < 0) {
            throw new IOException("Invalid header lengths");
        }
        InputStream bzip2Data = BSUtil.readBzip2Data(bArr, 32L, jOfftin);
        long j2 = jOfftin + 32;
        InputStream bzip2Data2 = BSUtil.readBzip2Data(bArr, j2, jOfftin2);
        InputStream bzip2Data3 = BSUtil.readBzip2Data(bArr, j2 + jOfftin2, -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            int[] iArr = new int[3];
            byte[] bArr2 = new byte[8];
            int i7 = 0;
            int i8 = 0;
            while (i7 < jOfftin3) {
                int i9 = 0;
                while (i9 <= i5) {
                    if (BSUtil.BZ2_bzRead(bzip2Data, bArr2, 0L, 8L) < 8) {
                        throw new IOException("Failed to read control data");
                    }
                    iArr[i9] = (int) BSUtil.offtin(bArr2, 0);
                    i9++;
                    i5 = i5;
                    i6 = i6;
                }
                int i10 = i5;
                int i11 = i6;
                int i12 = iArr[0];
                if (i7 + i12 > jOfftin3) {
                    fileOutputStream.close();
                } else {
                    byte[] bArr3 = new byte[i12];
                    if (BSUtil.readFromStream(bzip2Data2, bArr3, 0, i12)) {
                        int i13 = iArr[0];
                        byte[] bArr4 = new byte[i13];
                        byte b2 = 0;
                        if (randomAccessFile.read(bArr4, 0, i13) >= iArr[0]) {
                            int i14 = 0;
                            while (i14 < iArr[b2]) {
                                int i15 = i8 + i14;
                                int i16 = i10;
                                int i17 = i11;
                                if (i15 == i17) {
                                    bArr4[i14] = b2;
                                    bArr4[i14 + 1] = b2;
                                }
                                if (i15 >= 0 && i15 < i2) {
                                    bArr3[i14] = (byte) (bArr3[i14] + bArr4[i14]);
                                }
                                i14++;
                                i11 = i17;
                                b2 = 0;
                                i10 = i16;
                            }
                            int i18 = i10;
                            int i19 = i11;
                            fileOutputStream.write(bArr3);
                            int i20 = iArr[0];
                            int i21 = i7 + i20;
                            int i22 = i8 + i20;
                            int i23 = iArr[1];
                            if (i21 + i23 > jOfftin3) {
                                fileOutputStream.close();
                            } else {
                                byte[] bArr5 = new byte[i23];
                                if (BSUtil.readFromStream(bzip2Data3, bArr5, 0, i23)) {
                                    fileOutputStream.write(bArr5);
                                    fileOutputStream.flush();
                                    i7 = i21 + iArr[1];
                                    i8 = i22 + iArr[i18];
                                    randomAccessFile.seek(i8);
                                    i5 = i18;
                                    i6 = i19;
                                } else {
                                    fileOutputStream.close();
                                }
                            }
                            randomAccessFile.close();
                            fileOutputStream.close();
                            return i18;
                        }
                        fileOutputStream.close();
                    } else {
                        fileOutputStream.close();
                    }
                }
                randomAccessFile.close();
                fileOutputStream.close();
                return i10;
            }
            bzip2Data.close();
            bzip2Data2.close();
            bzip2Data3.close();
            randomAccessFile.close();
            fileOutputStream.close();
            return 1;
        } catch (Throwable th) {
            randomAccessFile.close();
            fileOutputStream.close();
            throw th;
        }
    }

    public static int patchLessMemory(RandomAccessFile randomAccessFile, File file, File file2, int i2) throws IOException {
        if (randomAccessFile == null || randomAccessFile.length() <= 0) {
            return 3;
        }
        if (file == null) {
            return 4;
        }
        if (file2 == null || file2.length() <= 0) {
            return 2;
        }
        int length = (int) file2.length();
        byte[] bArr = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            BSUtil.readFromStream(fileInputStream, bArr, 0, length);
            return patchLessMemory(randomAccessFile, (int) randomAccessFile.length(), bArr, length, file, i2);
        } finally {
            fileInputStream.close();
        }
    }
}
