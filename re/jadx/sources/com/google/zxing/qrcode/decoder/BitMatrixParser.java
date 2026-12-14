package com.google.zxing.qrcode.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes15.dex */
public final class BitMatrixParser {
    public final BitMatrix bitMatrix;
    public boolean mirror;
    public FormatInformation parsedFormatInfo;
    public Version parsedVersion;

    public BitMatrixParser(BitMatrix bitMatrix) throws FormatException {
        int i2 = bitMatrix.height;
        if (i2 < 21 || (i2 & 3) != 1) {
            throw FormatException.getFormatInstance();
        }
        this.bitMatrix = bitMatrix;
    }

    public final int copyBit(int i2, int i3, int i4) {
        boolean z2 = this.mirror;
        BitMatrix bitMatrix = this.bitMatrix;
        return z2 ? bitMatrix.get(i3, i2) : bitMatrix.get(i2, i3) ? (i4 << 1) | 1 : i4 << 1;
    }

    public final FormatInformation readFormatInformation() throws FormatException {
        FormatInformation formatInformation = this.parsedFormatInfo;
        if (formatInformation != null) {
            return formatInformation;
        }
        int iCopyBit = 0;
        int iCopyBit2 = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            iCopyBit2 = copyBit(i2, 8, iCopyBit2);
        }
        int iCopyBit3 = copyBit(8, 7, copyBit(8, 8, copyBit(7, 8, iCopyBit2)));
        for (int i3 = 5; i3 >= 0; i3--) {
            iCopyBit3 = copyBit(8, i3, iCopyBit3);
        }
        int i4 = this.bitMatrix.height;
        int i5 = i4 - 7;
        for (int i6 = i4 - 1; i6 >= i5; i6--) {
            iCopyBit = copyBit(8, i6, iCopyBit);
        }
        for (int i7 = i4 - 8; i7 < i4; i7++) {
            iCopyBit = copyBit(i7, 8, iCopyBit);
        }
        FormatInformation formatInformationDecodeFormatInformation = FormatInformation.decodeFormatInformation(iCopyBit3, iCopyBit);
        this.parsedFormatInfo = formatInformationDecodeFormatInformation;
        if (formatInformationDecodeFormatInformation != null) {
            return formatInformationDecodeFormatInformation;
        }
        throw FormatException.getFormatInstance();
    }

    public final Version readVersion() throws FormatException {
        Version version = this.parsedVersion;
        if (version != null) {
            return version;
        }
        int i2 = this.bitMatrix.height;
        int i3 = (i2 - 17) / 4;
        if (i3 <= 6) {
            return Version.getVersionForNumber(i3);
        }
        int i4 = i2 - 11;
        int iCopyBit = 0;
        int iCopyBit2 = 0;
        for (int i5 = 5; i5 >= 0; i5--) {
            for (int i6 = i2 - 9; i6 >= i4; i6--) {
                iCopyBit2 = copyBit(i6, i5, iCopyBit2);
            }
        }
        Version versionDecodeVersionInformation = Version.decodeVersionInformation(iCopyBit2);
        if (versionDecodeVersionInformation != null && (versionDecodeVersionInformation.versionNumber * 4) + 17 == i2) {
            this.parsedVersion = versionDecodeVersionInformation;
            return versionDecodeVersionInformation;
        }
        for (int i7 = 5; i7 >= 0; i7--) {
            for (int i8 = i2 - 9; i8 >= i4; i8--) {
                iCopyBit = copyBit(i7, i8, iCopyBit);
            }
        }
        Version versionDecodeVersionInformation2 = Version.decodeVersionInformation(iCopyBit);
        if (versionDecodeVersionInformation2 == null || (versionDecodeVersionInformation2.versionNumber * 4) + 17 != i2) {
            throw FormatException.getFormatInstance();
        }
        this.parsedVersion = versionDecodeVersionInformation2;
        return versionDecodeVersionInformation2;
    }
}
