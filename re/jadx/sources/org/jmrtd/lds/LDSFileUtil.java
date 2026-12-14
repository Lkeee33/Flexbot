package org.jmrtd.lds;

import a.F$$ExternalSyntheticOutline3;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.error.ErrorCode;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jmrtd.PassportService;
import org.jmrtd.lds.icao.COMFile;
import org.jmrtd.lds.icao.DG11File;
import org.jmrtd.lds.icao.DG12File;
import org.jmrtd.lds.icao.DG14File;
import org.jmrtd.lds.icao.DG15File;
import org.jmrtd.lds.icao.DG1File;
import org.jmrtd.lds.icao.DG2File;
import org.jmrtd.lds.icao.DG3File;
import org.jmrtd.lds.icao.DG4File;
import org.jmrtd.lds.icao.DG5File;
import org.jmrtd.lds.icao.DG6File;
import org.jmrtd.lds.icao.DG7File;

/* JADX INFO: loaded from: classes21.dex */
public final class LDSFileUtil {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final Map<Short, Byte> FID_TO_SFI = createFIDToSFIMap();

    private LDSFileUtil() {
    }

    private static Map<Short, Byte> createFIDToSFIMap() {
        HashMap map = new HashMap(20);
        map.put(Short.valueOf(PassportService.EF_COM), (byte) 30);
        map.put(Short.valueOf(PassportService.EF_DG1), (byte) 1);
        map.put(Short.valueOf(PassportService.EF_DG2), (byte) 2);
        map.put(Short.valueOf(PassportService.EF_DG3), (byte) 3);
        map.put(Short.valueOf(PassportService.EF_DG4), (byte) 4);
        map.put(Short.valueOf(PassportService.EF_DG5), (byte) 5);
        map.put(Short.valueOf(PassportService.EF_DG6), (byte) 6);
        map.put(Short.valueOf(PassportService.EF_DG7), (byte) 7);
        map.put(Short.valueOf(PassportService.EF_DG8), (byte) 8);
        map.put(Short.valueOf(PassportService.EF_DG9), (byte) 9);
        map.put(Short.valueOf(PassportService.EF_DG10), (byte) 10);
        map.put(Short.valueOf(PassportService.EF_DG11), (byte) 11);
        map.put(Short.valueOf(PassportService.EF_DG12), (byte) 12);
        map.put(Short.valueOf(PassportService.EF_DG13), (byte) 13);
        map.put(Short.valueOf(PassportService.EF_DG14), (byte) 14);
        map.put(Short.valueOf(PassportService.EF_DG15), (byte) 15);
        map.put(Short.valueOf(PassportService.EF_DG16), (byte) 16);
        map.put((short) 285, (byte) 29);
        map.put((short) 284, (byte) 28);
        return Collections.unmodifiableMap(map);
    }

    public static COMFile getCOMFile(InputStream inputStream) throws IOException {
        return new COMFile(inputStream);
    }

    public static CVCAFile getCVCAFile(InputStream inputStream) throws IOException {
        return new CVCAFile(inputStream);
    }

    public static DG11File getDG11File(InputStream inputStream) throws IOException {
        return new DG11File(inputStream);
    }

    public static DG12File getDG12File(InputStream inputStream) throws IOException {
        return new DG12File(inputStream);
    }

    public static DG14File getDG14File(InputStream inputStream) throws IOException {
        return new DG14File(inputStream);
    }

    public static DG15File getDG15File(InputStream inputStream) throws IOException {
        return new DG15File(inputStream);
    }

    public static DG1File getDG1File(InputStream inputStream) throws IOException {
        return new DG1File(inputStream);
    }

    public static DG2File getDG2File(InputStream inputStream) throws IOException {
        return new DG2File(inputStream);
    }

    public static DG3File getDG3File(InputStream inputStream) throws IOException {
        return new DG3File(inputStream);
    }

    public static DG4File getDG4File(InputStream inputStream) throws IOException {
        return new DG4File(inputStream);
    }

    public static DG5File getDG5File(InputStream inputStream) throws IOException {
        return new DG5File(inputStream);
    }

    public static DG6File getDG6File(InputStream inputStream) throws IOException {
        return new DG6File(inputStream);
    }

    public static DG7File getDG7File(InputStream inputStream) throws IOException {
        return new DG7File(inputStream);
    }

    public static List<Integer> getDataGroupNumbers(SODFile sODFile) {
        ArrayList arrayList = new ArrayList();
        if (sODFile == null) {
            return arrayList;
        }
        arrayList.addAll(sODFile.getDataGroupHashes().keySet());
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List<Integer> getDataGroupNumbers(COMFile cOMFile) {
        ArrayList arrayList = new ArrayList();
        if (cOMFile == null) {
            return arrayList;
        }
        arrayList.addAll(toDataGroupList(cOMFile.getTagList()));
        Collections.sort(arrayList);
        return arrayList;
    }

    public static AbstractLDSFile getLDSFile(short s2, InputStream inputStream) throws IOException {
        switch (s2) {
            case 257:
                return new DG1File(inputStream);
            case 258:
                return new DG2File(inputStream);
            case ErrorCode.TE_TSMS_GET_SESSION_GATEWAY /* 259 */:
                return new DG3File(inputStream);
            case ErrorCode.TE_PTRAS_BEGIN_TR_EXECUTION_GATEWAY /* 260 */:
                return new DG4File(inputStream);
            case ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION /* 261 */:
                return new DG5File(inputStream);
            case ErrorCode.TE_TCS_VERIFY_OTP /* 262 */:
                return new DG6File(inputStream);
            case ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS /* 263 */:
                return new DG7File(inputStream);
            case ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK /* 264 */:
                throw new IllegalArgumentException("DG8 files are not yet supported");
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_400 /* 265 */:
                throw new IllegalArgumentException("DG9 files are not yet supported");
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_5XX /* 266 */:
                throw new IllegalArgumentException("DG10 files are not yet supported");
            case 267:
                return new DG11File(inputStream);
            case 268:
                return new DG12File(inputStream);
            case 269:
                throw new IllegalArgumentException("DG13 files are not yet supported");
            case 270:
                return new DG14File(inputStream);
            case 271:
                return new DG15File(inputStream);
            case ErrorCode.TE_INSTANT_OFFER_EXPIRED /* 272 */:
                throw new IllegalArgumentException("DG16 files are not yet supported");
            default:
                switch (s2) {
                    case ErrorCode.TE_SCHEDULINGOFFER_THROTTLED /* 284 */:
                        return new CVCAFile(inputStream);
                    case 285:
                        return new SODFile(inputStream);
                    case ErrorCode.TE_RECORD_ITINERARY_ERROR /* 286 */:
                        return new COMFile(inputStream);
                    default:
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 37);
                        try {
                            bufferedInputStream.mark(37);
                            return new CVCAFile(s2, bufferedInputStream);
                        } catch (Exception e2) {
                            LOGGER.log(Level.WARNING, "Unknown file " + Integer.toHexString(s2), (Throwable) e2);
                            bufferedInputStream.reset();
                            throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(s2, new StringBuilder("Unknown file ")));
                        }
                }
        }
    }

    public static SODFile getSODFile(InputStream inputStream) throws IOException {
        return new SODFile(inputStream);
    }

    public static int lookupDataGroupNumberByFID(short s2) {
        switch (s2) {
            case 257:
                return 1;
            case 258:
                return 2;
            case ErrorCode.TE_TSMS_GET_SESSION_GATEWAY /* 259 */:
                return 3;
            case ErrorCode.TE_PTRAS_BEGIN_TR_EXECUTION_GATEWAY /* 260 */:
                return 4;
            case ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION /* 261 */:
                return 5;
            case ErrorCode.TE_TCS_VERIFY_OTP /* 262 */:
                return 6;
            case ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS /* 263 */:
                return 7;
            case ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK /* 264 */:
                return 8;
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_400 /* 265 */:
                return 9;
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_5XX /* 266 */:
                return 10;
            case 267:
                return 11;
            case 268:
                return 12;
            case 269:
                return 13;
            case 270:
                return 14;
            case 271:
                return 15;
            case ErrorCode.TE_INSTANT_OFFER_EXPIRED /* 272 */:
                return 16;
            default:
                throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(s2, new StringBuilder("Unknown fid ")));
        }
    }

    public static int lookupDataGroupNumberByTag(int i2) {
        if (i2 == 97) {
            return 1;
        }
        if (i2 == 99) {
            return 3;
        }
        if (i2 == 117) {
            return 2;
        }
        if (i2 == 118) {
            return 4;
        }
        switch (i2) {
            case 101:
                return 5;
            case 102:
                return 6;
            case 103:
                return 7;
            case 104:
                return 8;
            case 105:
                return 9;
            case 106:
                return 10;
            case 107:
                return 11;
            case 108:
                return 12;
            case 109:
                return 13;
            case 110:
                return 14;
            case 111:
                return 15;
            case 112:
                return 16;
            default:
                throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Unknown tag ")));
        }
    }

    public static short lookupFIDByDataGroupNumber(int i2) {
        switch (i2) {
            case 1:
                return PassportService.EF_DG1;
            case 2:
                return PassportService.EF_DG2;
            case 3:
                return PassportService.EF_DG3;
            case 4:
                return PassportService.EF_DG4;
            case 5:
                return PassportService.EF_DG5;
            case 6:
                return PassportService.EF_DG6;
            case 7:
                return PassportService.EF_DG7;
            case 8:
                return PassportService.EF_DG8;
            case 9:
                return PassportService.EF_DG9;
            case 10:
                return PassportService.EF_DG10;
            case 11:
                return PassportService.EF_DG11;
            case 12:
                return PassportService.EF_DG12;
            case 13:
                return PassportService.EF_DG13;
            case 14:
                return PassportService.EF_DG14;
            case 15:
                return PassportService.EF_DG15;
            case 16:
                return PassportService.EF_DG16;
            default:
                throw new NumberFormatException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown number "));
        }
    }

    public static short lookupFIDBySFI(byte b2) {
        switch (b2) {
            case 1:
                return PassportService.EF_DG1;
            case 2:
                return PassportService.EF_DG2;
            case 3:
                return PassportService.EF_DG3;
            case 4:
                return PassportService.EF_DG4;
            case 5:
                return PassportService.EF_DG5;
            case 6:
                return PassportService.EF_DG6;
            case 7:
                return PassportService.EF_DG7;
            case 8:
                return PassportService.EF_DG8;
            case 9:
                return PassportService.EF_DG9;
            case 10:
                return PassportService.EF_DG10;
            case 11:
                return PassportService.EF_DG11;
            case 12:
                return PassportService.EF_DG12;
            case 13:
                return PassportService.EF_DG13;
            case 14:
                return PassportService.EF_DG14;
            case 15:
                return PassportService.EF_DG15;
            case 16:
                return PassportService.EF_DG16;
            default:
                switch (b2) {
                    case 28:
                        return (short) 284;
                    case 29:
                        return (short) 285;
                    case 30:
                        return PassportService.EF_COM;
                    default:
                        throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(b2, new StringBuilder("Unknown SFI ")));
                }
        }
    }

    public static short lookupFIDByTag(int i2) {
        switch (i2) {
            case 96:
                return PassportService.EF_COM;
            case 97:
                return PassportService.EF_DG1;
            case 98:
            case 100:
            case 113:
            case 114:
            case 115:
            case 116:
            default:
                throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Unknown tag ")));
            case 99:
                return PassportService.EF_DG3;
            case 101:
                return PassportService.EF_DG5;
            case 102:
                return PassportService.EF_DG6;
            case 103:
                return PassportService.EF_DG7;
            case 104:
                return PassportService.EF_DG8;
            case 105:
                return PassportService.EF_DG9;
            case 106:
                return PassportService.EF_DG10;
            case 107:
                return PassportService.EF_DG11;
            case 108:
                return PassportService.EF_DG12;
            case 109:
                return PassportService.EF_DG13;
            case 110:
                return PassportService.EF_DG14;
            case 111:
                return PassportService.EF_DG15;
            case 112:
                return PassportService.EF_DG16;
            case 117:
                return PassportService.EF_DG2;
            case 118:
                return PassportService.EF_DG4;
            case 119:
                return (short) 285;
        }
    }

    public static String lookupFileNameByFID(int i2) {
        if (i2 == 285) {
            return "EF_SOD";
        }
        if (i2 == 286) {
            return "EF_COM";
        }
        switch (i2) {
            case 257:
                return "EF_DG1";
            case 258:
                return "EF_DG2";
            case ErrorCode.TE_TSMS_GET_SESSION_GATEWAY /* 259 */:
                return "EF_DG3";
            case ErrorCode.TE_PTRAS_BEGIN_TR_EXECUTION_GATEWAY /* 260 */:
                return "EF_DG4";
            case ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION /* 261 */:
                return "EF_DG5";
            case ErrorCode.TE_TCS_VERIFY_OTP /* 262 */:
                return "EF_DG6";
            case ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS /* 263 */:
                return "EF_DG7";
            case ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK /* 264 */:
                return "EF_DG8";
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_400 /* 265 */:
                return "EF_DG9";
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_5XX /* 266 */:
                return "EF_DG10";
            case 267:
                return "EF_DG11";
            case 268:
                return "EF_DG12";
            case 269:
                return "EF_DG13";
            case 270:
                return "EF_DG14";
            case 271:
                return "EF_DG15";
            case ErrorCode.TE_INSTANT_OFFER_EXPIRED /* 272 */:
                return "EF_DG16";
            default:
                return F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("File with FID 0x"));
        }
    }

    public static String lookupFileNameByTag(int i2) {
        switch (i2) {
            case 96:
                return "EF_COM";
            case 97:
                return "EF_DG1";
            case 98:
            case 100:
            case 113:
            case 114:
            case 115:
            case 116:
            default:
                return F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("File with tag 0x"));
            case 99:
                return "EF_DG3";
            case 101:
                return "EF_DG5";
            case 102:
                return "EF_DG6";
            case 103:
                return "EF_DG7";
            case 104:
                return "EF_DG8";
            case 105:
                return "EF_DG9";
            case 106:
                return "EF_DG10";
            case 107:
                return "EF_DG11";
            case 108:
                return "EF_DG12";
            case 109:
                return "EF_DG13";
            case 110:
                return "EF_DG14";
            case 111:
                return "EF_DG15";
            case 112:
                return "EF_DG16";
            case 117:
                return "EF_DG2";
            case 118:
                return "EF_DG4";
            case 119:
                return "EF_SOD";
        }
    }

    public static int lookupSFIByFID(short s2) {
        Byte b2 = FID_TO_SFI.get(Short.valueOf(s2));
        if (b2 != null) {
            return b2.byteValue() & 255;
        }
        throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(s2, new StringBuilder("Unknown FID ")));
    }

    public static int lookupTagByDataGroupNumber(int i2) {
        switch (i2) {
            case 1:
                return 97;
            case 2:
                return 117;
            case 3:
                return 99;
            case 4:
                return 118;
            case 5:
                return 101;
            case 6:
                return 102;
            case 7:
                return 103;
            case 8:
                return 104;
            case 9:
                return 105;
            case 10:
                return 106;
            case 11:
                return 107;
            case 12:
                return 108;
            case 13:
                return 109;
            case 14:
                return 110;
            case 15:
                return 111;
            case 16:
                return 112;
            default:
                throw new NumberFormatException(j$a$$ExternalSyntheticOutline1.m(i2, "Unknown number "));
        }
    }

    public static short lookupTagByFID(short s2) {
        if (s2 == 285) {
            return (short) 119;
        }
        if (s2 == 286) {
            return (short) 96;
        }
        switch (s2) {
            case 257:
                return (short) 97;
            case 258:
                return (short) 117;
            case ErrorCode.TE_TSMS_GET_SESSION_GATEWAY /* 259 */:
                return (short) 99;
            case ErrorCode.TE_PTRAS_BEGIN_TR_EXECUTION_GATEWAY /* 260 */:
                return (short) 118;
            case ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION /* 261 */:
                return (short) 101;
            case ErrorCode.TE_TCS_VERIFY_OTP /* 262 */:
                return (short) 102;
            case ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS /* 263 */:
                return (short) 103;
            case ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK /* 264 */:
                return (short) 104;
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_400 /* 265 */:
                return (short) 105;
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS_5XX /* 266 */:
                return (short) 106;
            case 267:
                return (short) 107;
            case 268:
                return (short) 108;
            case 269:
                return (short) 109;
            case 270:
                return (short) 110;
            case 271:
                return (short) 111;
            case ErrorCode.TE_INSTANT_OFFER_EXPIRED /* 272 */:
                return (short) 112;
            default:
                throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(s2, new StringBuilder("Unknown fid ")));
        }
    }

    private static List<Integer> toDataGroupList(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i2 : iArr) {
            try {
                arrayList.add(Integer.valueOf(lookupDataGroupNumberByTag(i2)));
            } catch (NumberFormatException e2) {
                LOGGER.log(Level.WARNING, "Could not find DG number for tag: " + Integer.toHexString(i2), (Throwable) e2);
            }
        }
        return arrayList;
    }
}
