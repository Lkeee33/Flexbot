package net.sf.scuba.util;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes20.dex */
public final class Hex {
    private static final String HEXCHARS = "0123456789abcdefABCDEF";
    private static final boolean LEFT = true;
    private static final String PRINTABLE = " .,:;'`\"<>()[]{}?/\\!@#$%^&*_-=+|~0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final boolean RIGHT = false;

    private Hex() {
    }

    public static String byteToHexString(byte b2) {
        int i2 = b2 & 255;
        StringBuilder sb = new StringBuilder();
        sb.append(i2 < 16 ? WebrtcBuildVersion.maint_version : "");
        sb.append(Integer.toHexString(i2));
        return sb.toString().toUpperCase();
    }

    public static String bytesToASCIIString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            char c2 = (char) b2;
            if (PRINTABLE.indexOf(c2) < 0) {
                c2 = '.';
            }
            sb.append(Character.toString(c2));
        }
        return sb.toString();
    }

    public static String[] bytesToASCIIStrings(byte[] bArr, int i2) {
        byte[][] bArrSplit = split(bArr, i2);
        String[] strArr = new String[bArrSplit.length];
        for (int i3 = 0; i3 < bArrSplit.length; i3++) {
            strArr[i3] = bytesToASCIIString(bArrSplit[i3]);
        }
        return strArr;
    }

    public static String bytesToHexString(byte[] bArr) {
        return bytesToHexString(bArr, 1000);
    }

    public static String bytesToHexString(byte[] bArr, int i2) {
        return bArr == null ? "NULL" : bytesToHexString(bArr, 0, bArr.length, i2);
    }

    public static String bytesToHexString(byte[] bArr, int i2, int i3) {
        return bytesToHexString(bArr, i2, i3, 1000);
    }

    public static String bytesToHexString(byte[] bArr, int i2, int i3, int i4) {
        if (bArr == null) {
            return "NULL";
        }
        StringBuilder sb = new StringBuilder();
        for (int i5 = 0; i5 < i3; i5++) {
            if (i5 != 0 && i5 % i4 == 0) {
                sb.append("\n");
            }
            sb.append(byteToHexString(bArr[i2 + i5]));
        }
        return sb.toString();
    }

    public static String bytesToPrettyString(byte[] bArr) {
        return bytesToPrettyString(bArr, 16, true, 4, null, true);
    }

    public static String bytesToPrettyString(byte[] bArr, int i2, boolean z2, int i3, String str, boolean z3) {
        StringBuilder sb = new StringBuilder();
        String[] strArrBytesToSpacedHexStrings = bytesToSpacedHexStrings(bArr, i2, i2 * 3);
        String[] strArrBytesToASCIIStrings = bytesToASCIIStrings(bArr, i2);
        int i4 = 0;
        while (i4 < strArrBytesToSpacedHexStrings.length) {
            if (z2) {
                sb.append(pad(Integer.toHexString(i4 * i2).toUpperCase(), i3, '0', true) + ": ");
            } else {
                sb.append(pad(i4 == 0 ? str : "", i3, ' ', true) + " ");
            }
            sb.append(strArrBytesToSpacedHexStrings[i4]);
            if (z3) {
                sb.append(" " + strArrBytesToASCIIStrings[i4]);
            }
            sb.append("\n");
            i4++;
        }
        return sb.toString();
    }

    public static String bytesToSpacedHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < bArr.length) {
            sb.append(byteToHexString(bArr[i2]));
            sb.append(i2 < bArr.length + (-1) ? " " : "");
            i2++;
        }
        return sb.toString().toUpperCase();
    }

    private static String[] bytesToSpacedHexStrings(byte[] bArr, int i2, int i3) {
        byte[][] bArrSplit = split(bArr, i2);
        String[] strArr = new String[bArrSplit.length];
        for (int i4 = 0; i4 < bArrSplit.length; i4++) {
            strArr[i4] = pad(bytesToSpacedHexString(bArrSplit[i4]), i3, ' ', false);
        }
        return strArr;
    }

    public static int hexDigitToInt(char c2) throws NumberFormatException {
        switch (c2) {
            case '0':
                return 0;
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
                return 6;
            case '7':
                return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            default:
                switch (c2) {
                    case 'A':
                        return 10;
                    case 'B':
                        return 11;
                    case 'C':
                        return 12;
                    case 'D':
                        return 13;
                    case 'E':
                        return 14;
                    case 'F':
                        return 15;
                    default:
                        switch (c2) {
                            case 'a':
                                return 10;
                            case 'b':
                                return 11;
                            case 'c':
                                return 12;
                            case 'd':
                                return 13;
                            case 'e':
                                return 14;
                            case 'f':
                                return 15;
                            default:
                                throw new NumberFormatException();
                        }
                }
        }
    }

    public static byte hexStringToByte(String str) throws NumberFormatException {
        byte[] bArrHexStringToBytes = hexStringToBytes(str);
        if (bArrHexStringToBytes == null || bArrHexStringToBytes.length != 1) {
            throw new NumberFormatException();
        }
        return bArrHexStringToBytes[0];
    }

    public static byte[] hexStringToBytes(String str) throws NumberFormatException {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (!Character.isWhitespace(cCharAt)) {
                if (HEXCHARS.indexOf(cCharAt) < 0) {
                    throw new NumberFormatException();
                }
                sb.append(cCharAt);
            }
        }
        if (sb.length() % 2 != 0) {
            sb.insert(0, WebrtcBuildVersion.maint_version);
        }
        byte[] bArr = new byte[sb.length() / 2];
        for (int i3 = 0; i3 < sb.length(); i3 += 2) {
            bArr[i3 / 2] = (byte) (((hexDigitToInt(sb.charAt(i3)) & 255) << 4) | (hexDigitToInt(sb.charAt(i3 + 1)) & 255));
        }
        return bArr;
    }

    public static int hexStringToInt(String str) throws NumberFormatException {
        byte[] bArrHexStringToBytes = hexStringToBytes(str);
        if (bArrHexStringToBytes == null || bArrHexStringToBytes.length != 4) {
            throw new NumberFormatException();
        }
        return (bArrHexStringToBytes[3] & 255) | ((bArrHexStringToBytes[0] & 255) << 24) | ((bArrHexStringToBytes[1] & 255) << 16) | ((bArrHexStringToBytes[2] & 255) << 8);
    }

    public static short hexStringToShort(String str) throws NumberFormatException {
        byte[] bArrHexStringToBytes = hexStringToBytes(str);
        if (bArrHexStringToBytes == null || bArrHexStringToBytes.length != 2) {
            throw new NumberFormatException();
        }
        return (short) ((bArrHexStringToBytes[1] & 255) | ((bArrHexStringToBytes[0] & 255) << 8));
    }

    public static String intToHexString(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(i2 < 268435456 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 16777216 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 1048576 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 65536 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 4096 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 256 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 16 ? WebrtcBuildVersion.maint_version : "");
        sb.append(Integer.toHexString(i2));
        return sb.toString().toUpperCase();
    }

    private static String pad(String str, int i2, char c2, boolean z2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        if (length >= i2) {
            return str;
        }
        int i3 = i2 - length;
        for (int i4 = 0; i4 < i3; i4++) {
            sb.append(c2);
        }
        if (z2) {
            sb.append(str);
            return sb.toString();
        }
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        sbM.append(sb.toString());
        return sbM.toString();
    }

    public static String shortToHexString(short s2) {
        int i2 = 65535 & s2;
        StringBuilder sb = new StringBuilder();
        sb.append(i2 < 4096 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 256 ? WebrtcBuildVersion.maint_version : "");
        sb.append(i2 < 16 ? WebrtcBuildVersion.maint_version : "");
        sb.append(Integer.toHexString(s2));
        String string = sb.toString();
        if (string.length() > 4) {
            string = string.substring(string.length() - 4, string.length());
        }
        return string.toUpperCase();
    }

    public static byte[][] split(byte[] bArr, int i2) {
        int length = bArr.length / i2;
        int length2 = bArr.length % i2;
        byte[][] bArr2 = new byte[(length2 > 0 ? 1 : 0) + length][];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            byte[] bArr3 = new byte[i2];
            bArr2[i4] = bArr3;
            System.arraycopy(bArr, i3, bArr3, 0, i2);
            i3 += i2;
        }
        if (length2 > 0) {
            byte[] bArr4 = new byte[length2];
            bArr2[length] = bArr4;
            System.arraycopy(bArr, i3, bArr4, 0, length2);
        }
        return bArr2;
    }

    public static String toHexString(byte[] bArr) {
        return bytesToHexString(bArr, 0, bArr.length, 1000);
    }

    public static String toHexString(byte[] bArr, int i2) {
        return bytesToHexString(bArr, 0, bArr.length, i2);
    }
}
