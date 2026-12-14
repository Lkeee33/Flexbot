package com.bugsnag.android.internal;

import android.content.pm.ApplicationInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.io.CloseableKt;

/* JADX INFO: compiled from: DexBuildIdGenerator.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bugsnag/android/internal/DexBuildIdGenerator;", "", "<init>", "()V", "", "MAGIC_NUMBER_BYTE_COUNT", "I", "CHECKSUM_BYTE_COUNT", "SIGNATURE_START_BYTE", "SIGNATURE_BYTE_COUNT", "HEADER_SIZE", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DexBuildIdGenerator {
    private static final int CHECKSUM_BYTE_COUNT = 4;
    private static final int HEADER_SIZE = 32;
    public static final DexBuildIdGenerator INSTANCE = new DexBuildIdGenerator();
    private static final int MAGIC_NUMBER_BYTE_COUNT = 8;
    private static final int SIGNATURE_BYTE_COUNT = 20;
    private static final int SIGNATURE_START_BYTE = 12;

    private DexBuildIdGenerator() {
    }

    public static byte[] signatureFromZipEntry(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        byte[] bArrCopyOfRange;
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        try {
            byte[] bArr = new byte[32];
            if (inputStream.read(bArr, 0, 32) == 32) {
                INSTANCE.getClass();
                bArrCopyOfRange = ((bArr[0] & 255) == 100 && (bArr[1] & 255) == 101 && (bArr[2] & 255) == 120 && (bArr[3] & 255) == 10 && (bArr[7] & 255) == 0) ? ArraysKt___ArraysJvmKt.copyOfRange(bArr, 12, 32) : null;
            }
            CloseableKt.closeFinally(inputStream, null);
            return bArrCopyOfRange;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    public static byte[] unsafeGenerateBuildId(ApplicationInfo applicationInfo) throws Throwable {
        byte[] bArrSignatureFromZipEntry;
        File file = new File(applicationInfo.sourceDir);
        ZipFile zipFile = null;
        if (!file.canRead()) {
            return null;
        }
        try {
            ZipFile zipFile2 = new ZipFile(file, 1);
            try {
                ZipEntry entry = zipFile2.getEntry("classes.dex");
                if (entry == null) {
                    zipFile2.close();
                    return null;
                }
                byte[] bArrSignatureFromZipEntry2 = signatureFromZipEntry(zipFile2, entry);
                if (bArrSignatureFromZipEntry2 == null) {
                    zipFile2.close();
                    return null;
                }
                int i2 = 2;
                while (true) {
                    ZipEntry entry2 = zipFile2.getEntry("classes" + i2 + ".dex");
                    if (entry2 == null || (bArrSignatureFromZipEntry = signatureFromZipEntry(zipFile2, entry2)) == null) {
                        break;
                        break;
                    }
                    int length = bArrSignatureFromZipEntry2.length;
                    for (int i3 = 0; i3 < length; i3++) {
                        bArrSignatureFromZipEntry2[i3] = (byte) (bArrSignatureFromZipEntry2[i3] ^ bArrSignatureFromZipEntry[i3]);
                    }
                    i2++;
                }
                zipFile2.close();
                return bArrSignatureFromZipEntry2;
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                if (zipFile != null) {
                    zipFile.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
