package com.amazon.weblab.mobile.migrationhelper;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.muxer.WebmConstants;
import aws.smithy.kotlin.runtime.auth.awssigning.SigV4aSignatureCalculatorKt;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amplifyframework.ui.liveness.state.FreshnessState;
import com.facebook.imageutils.JfifUtil;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import com.google.mlkit.common.MlKitException;
import kotlin.io.encoding.Base64;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.asn1.eac.EACTags;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.jmrtd.PassportService;
import org.jmrtd.lds.CVCAFile;

/* JADX INFO: loaded from: classes18.dex */
public class TreatmentConversionHelper {
    private static final String[] ASSIGNMENT_STRINGS = {"C", "T1", "T2", "T3", "T4", "T5", WeblabId.TREATMENT_SIXTH_VARIATION, WeblabId.TREATMENT_SEVENTH_VARIATION, WeblabId.TREATMENT_EIGHTH_VARIATION, "T9", "T10", "T11", "T12", "T13", "T14", "T15", "T16", "T17", "T18", "T19", "T20", "T21", "T22", "T23", "T24", "T25", "T26", "T27", "T28", "T29", "T30", "T31", "T32", "T33", "T34", "T35", "T36", "T37", "T38", "T39", "T40", "T41", "T42", "T43", "T44", "T45", "T46", "T47", "T48", "T49", "T50", "T51", "T52", "T53", "T54", "T55", "T56", "T57", "T58", "T59", "T60", "T61", "T62", "T63", "T64", "T65", "T66", "T67", "T68", "T69", "T70", "T71", "T72", "T73", "T74", "T75", "T76", "T77", "T78", "T79", "T80", "T81", "T82", "T83", "T84", "T85", "T86", "T87", "T88", "T89", "T90", "T91", "T92", "T93", "T94", "T95", "T96", "T97", "T98", "T99", "T100", "T101", "T102", "T103", "T104", "T105", "T106", "T107", "T108", "T109", "T110", "T111", "T112", "T113", "T114", "T115", "T116", "T117", "T118", "T119", "T120", "T121", "T122", "T123", "T124", "T125", "T126", "T127", "T128", "T129", "T130", "T131", "T132", "T133", "T134", "T135", "T136", "T137", "T138", "T139", "T140", "T141", "T142", "T143", "T144", "T145", "T146", "T147", "T148", "T149", "T150", "T151", "T152", "T153", "T154", "T155", "T156", "T157", "T158", "T159", "T160", "T161", "T162", "T163", "T164", "T165", "T166", "T167", "T168", "T169", "T170", "T171", "T172", "T173", "T174", "T175", "T176", "T177", "T178", "T179", "T180", "T181", "T182", "T183", "T184", "T185", "T186", "T187", "T188", "T189", "T190", "T191", "T192", "T193", "T194", "T195", "T196", "T197", "T198", "T199", "T200", "T201", "T202", "T203", "T204", "T205", "T206", "T207", "T208", "T209", "T210", "T211", "T212", "T213", "T214", "T215", "T216", "T217", "T218", "T219", "T220", "T221", "T222", "T223", "T224", "T225", "T226", "T227", "T228", "T229", "T230", "T231", "T232", "T233", "T234", "T235", "T236", "T237", "T238", "T239", "T240", "T241", "T242", "T243", "T244", "T245", "T246", "T247", "T248", "T249", "T250", "T251", "T252", "T253", "T254"};

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int numericTreatment(String str) {
        byte b2;
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case 67:
                b2 = !str.equals("C") ? (byte) -1 : (byte) 0;
                break;
            case 2653:
                b2 = !str.equals("T1") ? (byte) -1 : (byte) 1;
                break;
            case 2654:
                b2 = !str.equals("T2") ? (byte) -1 : (byte) 2;
                break;
            case 2655:
                b2 = !str.equals("T3") ? (byte) -1 : (byte) 3;
                break;
            case 2656:
                b2 = !str.equals("T4") ? (byte) -1 : (byte) 4;
                break;
            case 2657:
                b2 = !str.equals("T5") ? (byte) -1 : (byte) 5;
                break;
            case 2658:
                b2 = !str.equals(WeblabId.TREATMENT_SIXTH_VARIATION) ? (byte) -1 : (byte) 6;
                break;
            case 2659:
                b2 = !str.equals(WeblabId.TREATMENT_SEVENTH_VARIATION) ? (byte) -1 : (byte) 7;
                break;
            case 2660:
                b2 = !str.equals(WeblabId.TREATMENT_EIGHTH_VARIATION) ? (byte) -1 : (byte) 8;
                break;
            case 2661:
                b2 = !str.equals("T9") ? (byte) -1 : (byte) 9;
                break;
            case 82291:
                b2 = !str.equals("T10") ? (byte) -1 : (byte) 10;
                break;
            case 82292:
                b2 = !str.equals("T11") ? (byte) -1 : (byte) 11;
                break;
            case 82293:
                b2 = !str.equals("T12") ? (byte) -1 : (byte) 12;
                break;
            case 82294:
                b2 = !str.equals("T13") ? (byte) -1 : (byte) 13;
                break;
            case 82295:
                b2 = !str.equals("T14") ? (byte) -1 : (byte) 14;
                break;
            case 82296:
                b2 = !str.equals("T15") ? (byte) -1 : (byte) 15;
                break;
            case 82297:
                b2 = !str.equals("T16") ? (byte) -1 : (byte) 16;
                break;
            case 82298:
                b2 = !str.equals("T17") ? (byte) -1 : (byte) 17;
                break;
            case 82299:
                b2 = !str.equals("T18") ? (byte) -1 : (byte) 18;
                break;
            case 82300:
                b2 = !str.equals("T19") ? (byte) -1 : (byte) 19;
                break;
            case 82322:
                b2 = !str.equals("T20") ? (byte) -1 : Ascii.DC4;
                break;
            case 82323:
                b2 = !str.equals("T21") ? (byte) -1 : Ascii.NAK;
                break;
            case 82324:
                b2 = !str.equals("T22") ? (byte) -1 : Ascii.SYN;
                break;
            case 82325:
                b2 = !str.equals("T23") ? (byte) -1 : Ascii.ETB;
                break;
            case 82326:
                b2 = !str.equals("T24") ? (byte) -1 : Ascii.CAN;
                break;
            case 82327:
                b2 = !str.equals("T25") ? (byte) -1 : Ascii.EM;
                break;
            case 82328:
                b2 = !str.equals("T26") ? (byte) -1 : (byte) 26;
                break;
            case 82329:
                b2 = !str.equals("T27") ? (byte) -1 : Ascii.ESC;
                break;
            case 82330:
                b2 = !str.equals("T28") ? (byte) -1 : (byte) 28;
                break;
            case 82331:
                b2 = !str.equals("T29") ? (byte) -1 : (byte) 29;
                break;
            case 82353:
                b2 = !str.equals("T30") ? (byte) -1 : (byte) 30;
                break;
            case 82354:
                b2 = !str.equals("T31") ? (byte) -1 : Ascii.US;
                break;
            case 82355:
                b2 = !str.equals("T32") ? (byte) -1 : (byte) 32;
                break;
            case 82356:
                b2 = !str.equals("T33") ? (byte) -1 : (byte) 33;
                break;
            case 82357:
                b2 = !str.equals("T34") ? (byte) -1 : ISO7816.INS_MSE;
                break;
            case 82358:
                b2 = !str.equals("T35") ? (byte) -1 : (byte) 35;
                break;
            case 82359:
                b2 = !str.equals("T36") ? (byte) -1 : ISO7816.INS_CHANGE_CHV;
                break;
            case 82360:
                b2 = !str.equals("T37") ? (byte) -1 : (byte) 37;
                break;
            case 82361:
                b2 = !str.equals("T38") ? (byte) -1 : (byte) 38;
                break;
            case 82362:
                b2 = !str.equals("T39") ? (byte) -1 : (byte) 39;
                break;
            case 82384:
                b2 = !str.equals("T40") ? (byte) -1 : (byte) 40;
                break;
            case 82385:
                b2 = !str.equals("T41") ? (byte) -1 : (byte) 41;
                break;
            case 82386:
                b2 = !str.equals("T42") ? (byte) -1 : ISO7816.INS_PSO;
                break;
            case 82387:
                b2 = !str.equals("T43") ? (byte) -1 : (byte) 43;
                break;
            case 82388:
                b2 = !str.equals("T44") ? (byte) -1 : ISO7816.INS_UNBLOCK_CHV;
                break;
            case 82389:
                b2 = !str.equals("T45") ? (byte) -1 : (byte) 45;
                break;
            case 82390:
                b2 = !str.equals("T46") ? (byte) -1 : (byte) 46;
                break;
            case 82391:
                b2 = !str.equals("T47") ? (byte) -1 : (byte) 47;
                break;
            case 82392:
                b2 = !str.equals("T48") ? (byte) -1 : ISO7816.INS_DECREASE;
                break;
            case 82393:
                b2 = !str.equals("T49") ? (byte) -1 : (byte) 49;
                break;
            case 82415:
                b2 = !str.equals("T50") ? (byte) -1 : ISO7816.INS_INCREASE;
                break;
            case 82416:
                b2 = !str.equals("T51") ? (byte) -1 : (byte) 51;
                break;
            case 82417:
                b2 = !str.equals("T52") ? (byte) -1 : ISO7816.INS_DECREASE_STAMPED;
                break;
            case 82418:
                b2 = !str.equals("T53") ? (byte) -1 : (byte) 53;
                break;
            case 82419:
                b2 = !str.equals("T54") ? (byte) -1 : (byte) 54;
                break;
            case 82420:
                b2 = !str.equals("T55") ? (byte) -1 : (byte) 55;
                break;
            case 82421:
                b2 = !str.equals("T56") ? (byte) -1 : (byte) 56;
                break;
            case 82422:
                b2 = !str.equals("T57") ? (byte) -1 : (byte) 57;
                break;
            case 82423:
                b2 = !str.equals("T58") ? (byte) -1 : (byte) 58;
                break;
            case 82424:
                b2 = !str.equals("T59") ? (byte) -1 : (byte) 59;
                break;
            case 82446:
                b2 = !str.equals("T60") ? (byte) -1 : (byte) 60;
                break;
            case 82447:
                b2 = !str.equals("T61") ? (byte) -1 : Base64.padSymbol;
                break;
            case 82448:
                b2 = !str.equals("T62") ? (byte) -1 : (byte) 62;
                break;
            case 82449:
                b2 = !str.equals("T63") ? (byte) -1 : (byte) 63;
                break;
            case 82450:
                b2 = !str.equals("T64") ? (byte) -1 : (byte) 64;
                break;
            case 82451:
                b2 = !str.equals("T65") ? (byte) -1 : (byte) 65;
                break;
            case 82452:
                b2 = !str.equals("T66") ? (byte) -1 : CVCAFile.CAR_TAG;
                break;
            case 82453:
                b2 = !str.equals("T67") ? (byte) -1 : (byte) 67;
                break;
            case 82454:
                b2 = !str.equals("T68") ? (byte) -1 : ISO7816.INS_REHABILITATE_CHV;
                break;
            case 82455:
                b2 = !str.equals("T69") ? (byte) -1 : (byte) 69;
                break;
            case 82477:
                b2 = !str.equals("T70") ? (byte) -1 : (byte) 70;
                break;
            case 82478:
                b2 = !str.equals("T71") ? (byte) -1 : (byte) 71;
                break;
            case 82479:
                b2 = !str.equals("T72") ? (byte) -1 : (byte) 72;
                break;
            case 82480:
                b2 = !str.equals("T73") ? (byte) -1 : (byte) 73;
                break;
            case 82481:
                b2 = !str.equals("T74") ? (byte) -1 : (byte) 74;
                break;
            case 82482:
                b2 = !str.equals("T75") ? (byte) -1 : (byte) 75;
                break;
            case 82483:
                b2 = !str.equals("T76") ? (byte) -1 : (byte) 76;
                break;
            case 82484:
                b2 = !str.equals("T77") ? (byte) -1 : (byte) 77;
                break;
            case 82485:
                b2 = !str.equals("T78") ? (byte) -1 : (byte) 78;
                break;
            case 82486:
                b2 = !str.equals("T79") ? (byte) -1 : (byte) 79;
                break;
            case 82508:
                b2 = !str.equals("T80") ? (byte) -1 : (byte) 80;
                break;
            case 82509:
                b2 = !str.equals("T81") ? (byte) -1 : (byte) 81;
                break;
            case 82510:
                b2 = !str.equals("T82") ? (byte) -1 : (byte) 82;
                break;
            case 82511:
                b2 = !str.equals("T83") ? (byte) -1 : (byte) 83;
                break;
            case 82512:
                b2 = !str.equals("T84") ? (byte) -1 : (byte) 84;
                break;
            case 82513:
                b2 = !str.equals("T85") ? (byte) -1 : (byte) 85;
                break;
            case 82514:
                b2 = !str.equals("T86") ? (byte) -1 : (byte) 86;
                break;
            case 82515:
                b2 = !str.equals("T87") ? (byte) -1 : (byte) 87;
                break;
            case 82516:
                b2 = !str.equals("T88") ? (byte) -1 : (byte) 88;
                break;
            case 82517:
                b2 = !str.equals("T89") ? (byte) -1 : (byte) 89;
                break;
            case 82539:
                b2 = !str.equals("T90") ? (byte) -1 : (byte) 90;
                break;
            case 82540:
                b2 = !str.equals("T91") ? (byte) -1 : (byte) 91;
                break;
            case 82541:
                b2 = !str.equals("T92") ? (byte) -1 : (byte) 92;
                break;
            case 82542:
                b2 = !str.equals("T93") ? (byte) -1 : (byte) 93;
                break;
            case 82543:
                b2 = !str.equals("T94") ? (byte) -1 : (byte) 94;
                break;
            case 82544:
                b2 = !str.equals("T95") ? (byte) -1 : (byte) 95;
                break;
            case 82545:
                b2 = !str.equals("T96") ? (byte) -1 : CBORConstants.BYTE_EMPTY_STRING;
                break;
            case 82546:
                b2 = !str.equals("T97") ? (byte) -1 : (byte) 97;
                break;
            case 82547:
                b2 = !str.equals("T98") ? (byte) -1 : ISOFileInfo.FCP_BYTE;
                break;
            case 82548:
                b2 = !str.equals("T99") ? (byte) -1 : (byte) 99;
                break;
            case 2551069:
                b2 = !str.equals("T100") ? (byte) -1 : ISOFileInfo.FMD_BYTE;
                break;
            case 2551070:
                b2 = !str.equals("T101") ? (byte) -1 : (byte) 101;
                break;
            case 2551071:
                b2 = !str.equals("T102") ? (byte) -1 : (byte) 102;
                break;
            case 2551072:
                b2 = !str.equals("T103") ? (byte) -1 : (byte) 103;
                break;
            case 2551073:
                b2 = !str.equals("T104") ? (byte) -1 : (byte) 104;
                break;
            case 2551074:
                b2 = !str.equals("T105") ? (byte) -1 : (byte) 105;
                break;
            case 2551075:
                b2 = !str.equals("T106") ? (byte) -1 : (byte) 106;
                break;
            case 2551076:
                b2 = !str.equals("T107") ? (byte) -1 : (byte) 107;
                break;
            case 2551077:
                b2 = !str.equals("T108") ? (byte) -1 : (byte) 108;
                break;
            case 2551078:
                b2 = !str.equals("T109") ? (byte) -1 : (byte) 109;
                break;
            case 2551100:
                b2 = !str.equals("T110") ? (byte) -1 : (byte) 110;
                break;
            case 2551101:
                b2 = !str.equals("T111") ? (byte) -1 : ISOFileInfo.FCI_BYTE;
                break;
            case 2551102:
                b2 = !str.equals("T112") ? (byte) -1 : ISO7816.INS_MANAGE_CHANNEL;
                break;
            case 2551103:
                b2 = !str.equals("T113") ? (byte) -1 : (byte) 113;
                break;
            case 2551104:
                b2 = !str.equals("T114") ? (byte) -1 : (byte) 114;
                break;
            case 2551105:
                b2 = !str.equals("T115") ? (byte) -1 : (byte) 115;
                break;
            case 2551106:
                b2 = !str.equals("T116") ? (byte) -1 : (byte) 116;
                break;
            case 2551107:
                b2 = !str.equals("T117") ? (byte) -1 : (byte) 117;
                break;
            case 2551108:
                b2 = !str.equals("T118") ? (byte) -1 : (byte) 118;
                break;
            case 2551109:
                b2 = !str.equals("T119") ? (byte) -1 : (byte) 119;
                break;
            case 2551131:
                b2 = !str.equals("T120") ? (byte) -1 : CBORConstants.BYTE_STRING_1BYTE_LEN;
                break;
            case 2551132:
                b2 = !str.equals("T121") ? (byte) -1 : CBORConstants.BYTE_STRING_2BYTE_LEN;
                break;
            case 2551133:
                b2 = !str.equals("T122") ? (byte) -1 : (byte) 122;
                break;
            case 2551134:
                b2 = !str.equals("T123") ? (byte) -1 : (byte) 123;
                break;
            case 2551135:
                b2 = !str.equals("T124") ? (byte) -1 : (byte) 124;
                break;
            case 2551136:
                b2 = !str.equals("T125") ? (byte) -1 : (byte) 125;
                break;
            case 2551137:
                b2 = !str.equals("T126") ? (byte) -1 : (byte) 126;
                break;
            case 2551138:
                b2 = !str.equals("T127") ? (byte) -1 : (byte) 127;
                break;
            case 2551139:
                b2 = !str.equals("T128") ? (byte) -1 : (byte) 128;
                break;
            case 2551140:
                b2 = !str.equals("T129") ? (byte) -1 : ISOFileInfo.DATA_BYTES2;
                break;
            case 2551162:
                b2 = !str.equals("T130") ? (byte) -1 : (byte) 130;
                break;
            case 2551163:
                b2 = !str.equals("T131") ? (byte) -1 : ISOFileInfo.FILE_IDENTIFIER;
                break;
            case 2551164:
                b2 = !str.equals("T132") ? (byte) -1 : (byte) 132;
                break;
            case 2551165:
                b2 = !str.equals("T133") ? (byte) -1 : ISOFileInfo.PROP_INFO;
                break;
            case 2551166:
                b2 = !str.equals("T134") ? (byte) -1 : (byte) 134;
                break;
            case 2551167:
                b2 = !str.equals("T135") ? (byte) -1 : ISOFileInfo.FCI_EXT;
                break;
            case 2551168:
                b2 = !str.equals("T136") ? (byte) -1 : (byte) 136;
                break;
            case 2551169:
                b2 = !str.equals("T137") ? (byte) -1 : (byte) 137;
                break;
            case 2551170:
                b2 = !str.equals("T138") ? (byte) -1 : ISOFileInfo.LCS_BYTE;
                break;
            case 2551171:
                b2 = !str.equals("T139") ? (byte) -1 : ISOFileInfo.SECURITY_ATTR_EXP;
                break;
            case 2551193:
                b2 = !str.equals("T140") ? (byte) -1 : ISOFileInfo.SECURITY_ATTR_COMPACT;
                break;
            case 2551194:
                b2 = !str.equals("T141") ? (byte) -1 : ISOFileInfo.ENV_TEMP_EF;
                break;
            case 2551195:
                b2 = !str.equals("T142") ? (byte) -1 : ISOFileInfo.CHANNEL_SECURITY;
                break;
            case 2551196:
                b2 = !str.equals("T143") ? (byte) -1 : (byte) 143;
                break;
            case 2551197:
                b2 = !str.equals("T144") ? (byte) -1 : (byte) 144;
                break;
            case 2551198:
                b2 = !str.equals("T145") ? (byte) -1 : (byte) 145;
                break;
            case 2551199:
                b2 = !str.equals("T146") ? (byte) -1 : (byte) 146;
                break;
            case 2551200:
                b2 = !str.equals("T147") ? (byte) -1 : (byte) 147;
                break;
            case 2551201:
                b2 = !str.equals("T148") ? (byte) -1 : (byte) 148;
                break;
            case 2551202:
                b2 = !str.equals("T149") ? (byte) -1 : (byte) 149;
                break;
            case 2551224:
                b2 = !str.equals("T150") ? (byte) -1 : (byte) 150;
                break;
            case 2551225:
                b2 = !str.equals("T151") ? (byte) -1 : (byte) 151;
                break;
            case 2551226:
                b2 = !str.equals("T152") ? (byte) -1 : (byte) 152;
                break;
            case 2551227:
                b2 = !str.equals("T153") ? (byte) -1 : (byte) 153;
                break;
            case 2551228:
                b2 = !str.equals("T154") ? (byte) -1 : (byte) 154;
                break;
            case 2551229:
                b2 = !str.equals("T155") ? (byte) -1 : (byte) 155;
                break;
            case 2551230:
                b2 = !str.equals("T156") ? (byte) -1 : (byte) 156;
                break;
            case 2551231:
                b2 = !str.equals("T157") ? (byte) -1 : (byte) 157;
                break;
            case 2551232:
                b2 = !str.equals("T158") ? (byte) -1 : (byte) 158;
                break;
            case 2551233:
                b2 = !str.equals("T159") ? (byte) -1 : CBORConstants.BYTE_ARRAY_INDEFINITE;
                break;
            case 2551255:
                b2 = !str.equals("T160") ? (byte) -1 : ISOFileInfo.A0;
                break;
            case 2551256:
                b2 = !str.equals("T161") ? (byte) -1 : ISOFileInfo.A1;
                break;
            case 2551257:
                b2 = !str.equals("T162") ? (byte) -1 : (byte) 162;
                break;
            case 2551258:
                b2 = !str.equals("T163") ? (byte) -1 : (byte) 163;
                break;
            case 2551259:
                b2 = !str.equals("T164") ? (byte) -1 : (byte) 164;
                break;
            case 2551260:
                b2 = !str.equals("T165") ? (byte) -1 : ISOFileInfo.A5;
                break;
            case 2551261:
                b2 = !str.equals("T166") ? (byte) -1 : (byte) 166;
                break;
            case 2551262:
                b2 = !str.equals("T167") ? (byte) -1 : (byte) 167;
                break;
            case 2551263:
                b2 = !str.equals("T168") ? (byte) -1 : (byte) 168;
                break;
            case 2551264:
                b2 = !str.equals("T169") ? (byte) -1 : (byte) 169;
                break;
            case 2551286:
                b2 = !str.equals("T170") ? (byte) -1 : (byte) 170;
                break;
            case 2551287:
                b2 = !str.equals("T171") ? (byte) -1 : (byte) 171;
                break;
            case 2551288:
                b2 = !str.equals("T172") ? (byte) -1 : (byte) 172;
                break;
            case 2551289:
                b2 = !str.equals("T173") ? (byte) -1 : (byte) 173;
                break;
            case 2551290:
                b2 = !str.equals("T174") ? (byte) -1 : (byte) 174;
                break;
            case 2551291:
                b2 = !str.equals("T175") ? (byte) -1 : (byte) 175;
                break;
            case 2551292:
                b2 = !str.equals("T176") ? (byte) -1 : ISO7816.INS_READ_BINARY;
                break;
            case 2551293:
                b2 = !str.equals("T177") ? (byte) -1 : ISO7816.INS_READ_BINARY2;
                break;
            case 2551294:
                b2 = !str.equals("T178") ? (byte) -1 : (byte) 178;
                break;
            case 2551295:
                b2 = !str.equals("T179") ? (byte) -1 : ISO7816.INS_READ_RECORD2;
                break;
            case 2551317:
                b2 = !str.equals("T180") ? (byte) -1 : ISO7816.INS_READ_BINARY_STAMPED;
                break;
            case 2551318:
                b2 = !str.equals("T181") ? (byte) -1 : (byte) 181;
                break;
            case 2551319:
                b2 = !str.equals("T182") ? (byte) -1 : ISO7816.INS_READ_RECORD_STAMPED;
                break;
            case 2551320:
                b2 = !str.equals("T183") ? (byte) -1 : (byte) 183;
                break;
            case 2551321:
                b2 = !str.equals("T184") ? (byte) -1 : (byte) 184;
                break;
            case 2551322:
                b2 = !str.equals("T185") ? (byte) -1 : (byte) 185;
                break;
            case 2551323:
                b2 = !str.equals("T186") ? (byte) -1 : (byte) 186;
                break;
            case 2551324:
                b2 = !str.equals("T187") ? (byte) -1 : ByteSourceJsonBootstrapper.UTF8_BOM_2;
                break;
            case 2551325:
                b2 = !str.equals("T188") ? (byte) -1 : PSSSigner.TRAILER_IMPLICIT;
                break;
            case 2551326:
                b2 = !str.equals("T189") ? (byte) -1 : (byte) 189;
                break;
            case 2551348:
                b2 = !str.equals("T190") ? (byte) -1 : (byte) 190;
                break;
            case 2551349:
                b2 = !str.equals("T191") ? (byte) -1 : (byte) 191;
                break;
            case 2551350:
                b2 = !str.equals("T192") ? (byte) -1 : (byte) 192;
                break;
            case 2551351:
                b2 = !str.equals("T193") ? (byte) -1 : (byte) 193;
                break;
            case 2551352:
                b2 = !str.equals("T194") ? (byte) -1 : (byte) 194;
                break;
            case 2551353:
                b2 = !str.equals("T195") ? (byte) -1 : (byte) 195;
                break;
            case 2551354:
                b2 = !str.equals("T196") ? (byte) -1 : CBORConstants.BYTE_TAG_DECIMAL_FRACTION;
                break;
            case 2551355:
                b2 = !str.equals("T197") ? (byte) -1 : CBORConstants.BYTE_TAG_BIGFLOAT;
                break;
            case 2551356:
                b2 = !str.equals("T198") ? (byte) -1 : (byte) 198;
                break;
            case 2551357:
                b2 = !str.equals("T199") ? (byte) -1 : (byte) 199;
                break;
            case 2552030:
                b2 = !str.equals("T200") ? (byte) -1 : (byte) 200;
                break;
            case 2552031:
                b2 = !str.equals("T201") ? (byte) -1 : (byte) 201;
                break;
            case 2552032:
                b2 = !str.equals("T202") ? (byte) -1 : ISO7816.INS_GET_DATA;
                break;
            case 2552033:
                b2 = !str.equals("T203") ? (byte) -1 : (byte) 203;
                break;
            case 2552034:
                b2 = !str.equals("T204") ? (byte) -1 : (byte) 204;
                break;
            case 2552035:
                b2 = !str.equals("T205") ? (byte) -1 : (byte) 205;
                break;
            case 2552036:
                b2 = !str.equals("T206") ? (byte) -1 : (byte) 206;
                break;
            case 2552037:
                b2 = !str.equals("T207") ? (byte) -1 : (byte) 207;
                break;
            case 2552038:
                b2 = !str.equals("T208") ? (byte) -1 : ISO7816.INS_WRITE_BINARY;
                break;
            case 2552039:
                b2 = !str.equals("T209") ? (byte) -1 : (byte) 209;
                break;
            case 2552061:
                b2 = !str.equals("T210") ? (byte) -1 : ISO7816.INS_WRITE_RECORD;
                break;
            case 2552062:
                b2 = !str.equals("T211") ? (byte) -1 : (byte) 211;
                break;
            case 2552063:
                b2 = !str.equals("T212") ? (byte) -1 : (byte) 212;
                break;
            case 2552064:
                b2 = !str.equals("T213") ? (byte) -1 : (byte) 213;
                break;
            case 2552065:
                b2 = !str.equals("T214") ? (byte) -1 : ISO7816.INS_UPDATE_BINARY;
                break;
            case 2552066:
                b2 = !str.equals("T215") ? (byte) -1 : (byte) 215;
                break;
            case 2552067:
                b2 = !str.equals("T216") ? (byte) -1 : ISO7816.INS_LOAD_KEY_FILE;
                break;
            case 2552068:
                b2 = !str.equals("T217") ? (byte) -1 : (byte) 217;
                break;
            case 2552069:
                b2 = !str.equals("T218") ? (byte) -1 : ISO7816.INS_PUT_DATA;
                break;
            case 2552070:
                b2 = !str.equals("T219") ? (byte) -1 : (byte) 219;
                break;
            case 2552092:
                b2 = !str.equals("T220") ? (byte) -1 : ISO7816.INS_UPDATE_RECORD;
                break;
            case 2552093:
                b2 = !str.equals("T221") ? (byte) -1 : (byte) 221;
                break;
            case 2552094:
                b2 = !str.equals("T222") ? (byte) -1 : (byte) 222;
                break;
            case 2552095:
                b2 = !str.equals("T223") ? (byte) -1 : (byte) 223;
                break;
            case 2552096:
                b2 = !str.equals("T224") ? (byte) -1 : ISO7816.INS_CREATE_FILE;
                break;
            case 2552097:
                b2 = !str.equals("T225") ? (byte) -1 : (byte) 225;
                break;
            case 2552098:
                b2 = !str.equals("T226") ? (byte) -1 : ISO7816.INS_APPEND_RECORD;
                break;
            case 2552099:
                b2 = !str.equals("T227") ? (byte) -1 : (byte) 227;
                break;
            case 2552100:
                b2 = !str.equals("T228") ? (byte) -1 : ISO7816.INS_DELETE_FILE;
                break;
            case 2552101:
                b2 = !str.equals("T229") ? (byte) -1 : (byte) 229;
                break;
            case 2552123:
                b2 = !str.equals("T230") ? (byte) -1 : (byte) 230;
                break;
            case 2552124:
                b2 = !str.equals("T231") ? (byte) -1 : (byte) 231;
                break;
            case 2552125:
                b2 = !str.equals("T232") ? (byte) -1 : (byte) 232;
                break;
            case 2552126:
                b2 = !str.equals("T233") ? (byte) -1 : (byte) 233;
                break;
            case 2552127:
                b2 = !str.equals("T234") ? (byte) -1 : (byte) 234;
                break;
            case 2552128:
                b2 = !str.equals("T235") ? (byte) -1 : (byte) 235;
                break;
            case 2552129:
                b2 = !str.equals("T236") ? (byte) -1 : (byte) 236;
                break;
            case 2552130:
                b2 = !str.equals("T237") ? (byte) -1 : (byte) 237;
                break;
            case 2552131:
                b2 = !str.equals("T238") ? (byte) -1 : (byte) 238;
                break;
            case 2552132:
                b2 = !str.equals("T239") ? (byte) -1 : ByteSourceJsonBootstrapper.UTF8_BOM_1;
                break;
            case 2552154:
                b2 = !str.equals("T240") ? (byte) -1 : (byte) 240;
                break;
            case 2552155:
                b2 = !str.equals("T241") ? (byte) -1 : (byte) 241;
                break;
            case 2552156:
                b2 = !str.equals("T242") ? (byte) -1 : (byte) 242;
                break;
            case 2552157:
                b2 = !str.equals("T243") ? (byte) -1 : (byte) 243;
                break;
            case 2552158:
                b2 = !str.equals("T244") ? (byte) -1 : CBORConstants.BYTE_FALSE;
                break;
            case 2552159:
                b2 = !str.equals("T245") ? (byte) -1 : CBORConstants.BYTE_TRUE;
                break;
            case 2552160:
                b2 = !str.equals("T246") ? (byte) -1 : CBORConstants.BYTE_NULL;
                break;
            case 2552161:
                b2 = !str.equals("T247") ? (byte) -1 : (byte) 247;
                break;
            case 2552162:
                b2 = !str.equals("T248") ? (byte) -1 : (byte) 248;
                break;
            case 2552163:
                b2 = !str.equals("T249") ? (byte) -1 : CBORConstants.BYTE_FLOAT16;
                break;
            case 2552185:
                b2 = !str.equals("T250") ? (byte) -1 : CBORConstants.BYTE_FLOAT32;
                break;
            case 2552186:
                b2 = !str.equals("T251") ? (byte) -1 : CBORConstants.BYTE_FLOAT64;
                break;
            case 2552187:
                b2 = !str.equals("T252") ? (byte) -1 : (byte) 252;
                break;
            case 2552188:
                b2 = !str.equals("T253") ? (byte) -1 : (byte) 253;
                break;
            case 2552189:
                b2 = !str.equals("T254") ? (byte) -1 : SigV4aSignatureCalculatorKt.MAX_KDF_COUNTER_ITERATIONS;
                break;
            case 2552190:
                b2 = !str.equals("T255") ? (byte) -1 : (byte) 255;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 15;
            case 16:
                return 16;
            case 17:
                return 17;
            case 18:
                return 18;
            case 19:
                return 19;
            case 20:
                return 20;
            case 21:
                return 21;
            case 22:
                return 22;
            case 23:
                return 23;
            case 24:
                return 24;
            case 25:
                return 25;
            case 26:
                return 26;
            case 27:
                return 27;
            case 28:
                return 28;
            case 29:
                return 29;
            case 30:
                return 30;
            case 31:
                return 31;
            case 32:
                return 32;
            case 33:
                return 33;
            case 34:
                return 34;
            case 35:
                return 35;
            case 36:
                return 36;
            case 37:
                return 37;
            case 38:
                return 38;
            case 39:
                return 39;
            case 40:
                return 40;
            case 41:
                return 41;
            case 42:
                return 42;
            case 43:
                return 43;
            case 44:
                return 44;
            case 45:
                return 45;
            case 46:
                return 46;
            case 47:
                return 47;
            case 48:
                return 48;
            case 49:
                return 49;
            case 50:
                return 50;
            case 51:
                return 51;
            case 52:
                return 52;
            case 53:
                return 53;
            case 54:
                return 54;
            case 55:
                return 55;
            case 56:
                return 56;
            case 57:
                return 57;
            case 58:
                return 58;
            case 59:
                return 59;
            case 60:
                return 60;
            case 61:
                return 61;
            case 62:
                return 62;
            case 63:
                return 63;
            case 64:
                return 64;
            case 65:
                return 65;
            case 66:
                return 66;
            case 67:
                return 67;
            case 68:
                return 68;
            case 69:
                return 69;
            case 70:
                return 70;
            case 71:
                return 71;
            case 72:
                return 72;
            case 73:
                return 73;
            case 74:
                return 74;
            case 75:
                return 75;
            case 76:
                return 76;
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                return 77;
            case 78:
                return 78;
            case 79:
                return 79;
            case 80:
                return 80;
            case 81:
                return 81;
            case 82:
                return 82;
            case 83:
                return 83;
            case 84:
                return 84;
            case 85:
                return 85;
            case 86:
                return 86;
            case 87:
                return 87;
            case 88:
                return 88;
            case 89:
                return 89;
            case 90:
                return 90;
            case 91:
                return 91;
            case 92:
                return 92;
            case 93:
                return 93;
            case 94:
                return 94;
            case 95:
                return 95;
            case 96:
                return 96;
            case 97:
                return 97;
            case 98:
                return 98;
            case 99:
                return 99;
            case 100:
                return 100;
            case 101:
                return 101;
            case 102:
                return 102;
            case 103:
                return 103;
            case 104:
                return 104;
            case 105:
                return 105;
            case 106:
                return 106;
            case 107:
                return 107;
            case 108:
                return 108;
            case 109:
                return 109;
            case 110:
                return 110;
            case 111:
                return 111;
            case 112:
                return 112;
            case 113:
                return 113;
            case 114:
                return 114;
            case 115:
                return 115;
            case 116:
                return 116;
            case 117:
                return 117;
            case 118:
                return 118;
            case 119:
                return 119;
            case 120:
                return 120;
            case 121:
                return 121;
            case 122:
                return 122;
            case 123:
                return 123;
            case 124:
                return 124;
            case 125:
                return 125;
            case 126:
                return 126;
            case 127:
                return 127;
            case 128:
                return 128;
            case 129:
                return 129;
            case 130:
                return 130;
            case 131:
                return 131;
            case 132:
                return 132;
            case 133:
                return 133;
            case 134:
                return 134;
            case 135:
                return 135;
            case 136:
                return 136;
            case 137:
                return 137;
            case 138:
                return 138;
            case 139:
                return 139;
            case 140:
                return 140;
            case 141:
                return 141;
            case 142:
                return 142;
            case 143:
                return 143;
            case 144:
                return 144;
            case 145:
                return 145;
            case 146:
                return 146;
            case 147:
                return 147;
            case 148:
                return 148;
            case 149:
                return 149;
            case 150:
                return 150;
            case 151:
                return 151;
            case 152:
                return 152;
            case 153:
                return 153;
            case 154:
                return 154;
            case 155:
                return 155;
            case 156:
                return 156;
            case 157:
                return 157;
            case 158:
                return 158;
            case 159:
                return 159;
            case 160:
                return 160;
            case 161:
                return 161;
            case 162:
                return 162;
            case 163:
                return 163;
            case 164:
                return 164;
            case 165:
                return 165;
            case 166:
                return 166;
            case 167:
                return 167;
            case 168:
                return 168;
            case 169:
                return 169;
            case 170:
                return 170;
            case 171:
                return 171;
            case 172:
                return 172;
            case 173:
                return 173;
            case 174:
                return 174;
            case 175:
                return 175;
            case 176:
                return 176;
            case 177:
                return 177;
            case 178:
                return 178;
            case 179:
                return 179;
            case 180:
                return 180;
            case 181:
                return 181;
            case 182:
                return 182;
            case 183:
                return 183;
            case 184:
                return 184;
            case 185:
                return 185;
            case 186:
                return 186;
            case 187:
                return 187;
            case 188:
                return 188;
            case 189:
                return 189;
            case 190:
                return 190;
            case 191:
                return 191;
            case 192:
                return 192;
            case 193:
                return 193;
            case 194:
                return 194;
            case 195:
                return 195;
            case 196:
                return 196;
            case 197:
                return 197;
            case 198:
                return 198;
            case 199:
                return 199;
            case 200:
                return 200;
            case 201:
                return 201;
            case 202:
                return 202;
            case 203:
                return 203;
            case 204:
                return 204;
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                return MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR;
            case 206:
                return 206;
            case 207:
                return 207;
            case 208:
                return 208;
            case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                return ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS;
            case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                return ErrorCode.TE_GET_AVAILABLE_REGIONS;
            case 211:
                return 211;
            case 212:
                return 212;
            case 213:
                return 213;
            case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
                return ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS;
            case 215:
                return 215;
            case 216:
                return 216;
            case JfifUtil.MARKER_EOI /* 217 */:
                return JfifUtil.MARKER_EOI;
            case JfifUtil.MARKER_SOS /* 218 */:
                return JfifUtil.MARKER_SOS;
            case 219:
                return 219;
            case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
                return ErrorCode.TE_UPDATE_TRANSPORTATION_MODE;
            case 221:
                return 221;
            case ErrorCode.TE_UPLOAD_PHONE_NUMBER /* 222 */:
                return ErrorCode.TE_UPLOAD_PHONE_NUMBER;
            case PassportService.DEFAULT_MAX_BLOCKSIZE /* 223 */:
                return PassportService.DEFAULT_MAX_BLOCKSIZE;
            case 224:
                return 224;
            case 225:
                return 225;
            case 226:
                return 226;
            case 227:
                return 227;
            case 228:
                return 228;
            case FreshnessState.FIRST_SCENE_ALPHA /* 229 */:
                return FreshnessState.FIRST_SCENE_ALPHA;
            case ErrorCode.TE_GET_TRANSPORTER_DETAILS /* 230 */:
                return ErrorCode.TE_GET_TRANSPORTER_DETAILS;
            case 231:
                return 231;
            case 232:
                return 232;
            case 233:
                return 233;
            case 234:
                return 234;
            case ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED /* 235 */:
                return ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED;
            case 236:
                return 236;
            case ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR /* 237 */:
                return ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR;
            case 238:
                return 238;
            case ErrorCode.TE_FORFEIT_SCHEDULINGOFFER /* 239 */:
                return ErrorCode.TE_FORFEIT_SCHEDULINGOFFER;
            case 240:
                return 240;
            case 241:
                return 241;
            case ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED /* 242 */:
                return ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED;
            case ErrorCode.TE_REJECT_SCHEDULINGOFFER_NOT_AVAILABLE /* 243 */:
                return ErrorCode.TE_REJECT_SCHEDULINGOFFER_NOT_AVAILABLE;
            case ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC /* 244 */:
                return ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC;
            case ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION /* 245 */:
                return ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION;
            case 246:
                return 246;
            case WebmConstants.MkvEbmlElement.CUE_TRACK /* 247 */:
                return WebmConstants.MkvEbmlElement.CUE_TRACK;
            case 248:
                return 248;
            case 249:
                return 249;
            case 250:
                return 250;
            case 251:
                return 251;
            case ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC /* 252 */:
                return ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC;
            case ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY /* 253 */:
                return ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY;
            case 254:
                return 254;
            case 255:
                return 255;
            default:
                if (!str.isEmpty() && str.charAt(0) == 'T') {
                    try {
                        return Integer.parseInt(str.substring(1));
                    } catch (NumberFormatException unused) {
                    }
                }
                return -1;
        }
    }

    public static String stringTreatment(int i2) {
        if (i2 < 0) {
            return null;
        }
        return i2 >= 255 ? j$a$$ExternalSyntheticOutline1.m(i2, ExifInterface.GPS_DIRECTION_TRUE) : ASSIGNMENT_STRINGS[i2];
    }
}
