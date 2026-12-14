package org.bouncycastle.crypto.engines;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import kotlin.io.encoding.Base64;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.constraints.DefaultServiceProperties;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import org.jmrtd.lds.CVCAFile;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU7624Engine implements BlockCipher {
    private static final int ROUNDS_128 = 10;
    private static final int ROUNDS_256 = 14;
    private static final int ROUNDS_512 = 18;
    private static final byte[] S0 = {-88, 67, 95, 6, 107, 117, 108, 89, 113, -33, ISOFileInfo.FCI_EXT, -107, Ascii.ETB, -16, ISO7816.INS_LOAD_KEY_FILE, 9, 109, -13, 29, -53, -55, 77, ISO7816.INS_UNBLOCK_CHV, -81, CBORConstants.BYTE_STRING_2BYTE_LEN, ISO7816.INS_CREATE_FILE, -105, -3, ISOFileInfo.FCI_BYTE, 75, 69, 57, 62, -35, -93, 79, ISO7816.INS_READ_BINARY_STAMPED, ISO7816.INS_READ_RECORD_STAMPED, -102, 14, Ascii.US, -65, Ascii.NAK, -31, 73, ISO7816.INS_WRITE_RECORD, -109, -58, -110, 114, -98, 97, -47, 99, -6, -18, CBORConstants.BYTE_FALSE, Ascii.EM, -43, -83, 88, -92, ByteSourceJsonBootstrapper.UTF8_BOM_2, ISOFileInfo.A1, ISO7816.INS_UPDATE_RECORD, -14, ISOFileInfo.FILE_IDENTIFIER, 55, CVCAFile.CAR_TAG, ISO7816.INS_DELETE_FILE, 122, ISO7816.INS_INCREASE, -100, -52, -85, 74, -113, 110, 4, 39, 46, -25, ISO7816.INS_APPEND_RECORD, 90, -106, Ascii.SYN, 35, 43, -62, 101, 102, 15, PSSSigner.TRAILER_IMPLICIT, -87, 71, 65, ISO7816.INS_DECREASE_STAMPED, 72, -4, -73, 106, -120, ISOFileInfo.A5, 83, -122, -7, 91, -37, 56, 123, -61, 30, ISO7816.INS_MSE, 51, ISO7816.INS_CHANGE_CHV, 40, 54, -57, -78, 59, ISOFileInfo.CHANNEL_SECURITY, 119, -70, CBORConstants.BYTE_TRUE, Ascii.DC4, CBORConstants.BYTE_ARRAY_INDEFINITE, 8, 85, -101, 76, -2, CBORConstants.BYTE_EMPTY_STRING, 92, ISO7816.INS_PUT_DATA, Ascii.CAN, 70, -51, 125, 33, ISO7816.INS_READ_BINARY, 63, Ascii.ESC, -119, -1, -21, -124, 105, 58, -99, -41, -45, ISO7816.INS_MANAGE_CHANNEL, 103, 64, -75, -34, 93, ISO7816.INS_DECREASE, -111, ISO7816.INS_READ_BINARY2, CBORConstants.BYTE_STRING_1BYTE_LEN, 17, 1, -27, 0, 104, -104, ISOFileInfo.A0, CBORConstants.BYTE_TAG_BIGFLOAT, 2, -90, 116, 45, 11, -94, 118, ISO7816.INS_READ_RECORD2, -66, -50, -67, -82, -23, ISOFileInfo.LCS_BYTE, 49, 28, -20, -15, -103, -108, -86, -10, 38, 47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -24, ISOFileInfo.SECURITY_ATTR_COMPACT, 53, 3, -44, 127, -5, 5, -63, 94, -112, 32, Base64.padSymbol, -126, -9, -22, 10, 13, 126, -8, 80, 26, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 7, 87, -72, 60, ISOFileInfo.FCP_BYTE, -29, -56, -84, 82, ISOFileInfo.FMD_BYTE, 16, ISO7816.INS_WRITE_BINARY, -39, 19, 12, Ascii.DC2, 41, 81, -71, -49, ISO7816.INS_UPDATE_BINARY, 115, ISOFileInfo.ENV_TEMP_EF, ISOFileInfo.DATA_BYTES2, 84, -64, -19, 78, ISO7816.INS_REHABILITATE_CHV, -89, ISO7816.INS_PSO, ISOFileInfo.PROP_INFO, 37, -26, ISO7816.INS_GET_DATA, 124, ISOFileInfo.SECURITY_ATTR_EXP, 86, -128};
    private static final byte[] S1 = {-50, ByteSourceJsonBootstrapper.UTF8_BOM_2, -21, -110, -22, -53, 19, -63, -23, 58, ISO7816.INS_UPDATE_BINARY, -78, ISO7816.INS_WRITE_RECORD, -112, Ascii.ETB, -8, CVCAFile.CAR_TAG, Ascii.NAK, 86, ISO7816.INS_READ_BINARY_STAMPED, 101, 28, -120, 67, CBORConstants.BYTE_TAG_BIGFLOAT, 92, 54, -70, CBORConstants.BYTE_TRUE, 87, 103, ISOFileInfo.ENV_TEMP_EF, 49, -10, ISOFileInfo.FMD_BYTE, 88, -98, CBORConstants.BYTE_FALSE, ISO7816.INS_MSE, -86, 117, 15, 2, ISO7816.INS_READ_BINARY2, -33, 109, 115, 77, 124, 38, 46, -9, 8, 93, ISO7816.INS_REHABILITATE_CHV, 62, CBORConstants.BYTE_ARRAY_INDEFINITE, Ascii.DC4, -56, -82, 84, 16, ISO7816.INS_LOAD_KEY_FILE, PSSSigner.TRAILER_IMPLICIT, 26, 107, 105, -13, -67, 51, -85, -6, -47, -101, 104, 78, Ascii.SYN, -107, -111, -18, 76, 99, ISOFileInfo.CHANNEL_SECURITY, 91, -52, 60, Ascii.EM, ISOFileInfo.A1, ISOFileInfo.DATA_BYTES2, 73, 123, -39, ISOFileInfo.FCI_BYTE, 55, CBORConstants.BYTE_EMPTY_STRING, ISO7816.INS_GET_DATA, -25, 43, 72, -3, -106, 69, -4, 65, Ascii.DC2, 13, CBORConstants.BYTE_STRING_2BYTE_LEN, -27, -119, ISOFileInfo.SECURITY_ATTR_COMPACT, -29, 32, ISO7816.INS_DECREASE, ISO7816.INS_UPDATE_RECORD, -73, 108, 74, -75, 63, -105, -44, ISOFileInfo.FCP_BYTE, 45, 6, -92, ISOFileInfo.A5, ISOFileInfo.FILE_IDENTIFIER, 95, ISO7816.INS_PSO, ISO7816.INS_PUT_DATA, -55, 0, 126, -94, 85, -65, 17, -43, -100, -49, 14, 10, Base64.padSymbol, 81, 125, -109, Ascii.ESC, -2, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 71, 9, -122, 11, -113, -99, 106, 7, -71, ISO7816.INS_READ_BINARY, -104, Ascii.CAN, ISO7816.INS_INCREASE, 113, 75, ByteSourceJsonBootstrapper.UTF8_BOM_1, 59, ISO7816.INS_MANAGE_CHANNEL, ISOFileInfo.A0, ISO7816.INS_DELETE_FILE, 64, -1, -61, -87, -26, CBORConstants.BYTE_STRING_1BYTE_LEN, -7, ISOFileInfo.SECURITY_ATTR_EXP, 70, -128, 30, 56, -31, -72, -88, ISO7816.INS_CREATE_FILE, 12, 35, 118, 29, 37, ISO7816.INS_CHANGE_CHV, 5, -15, 110, -108, 40, -102, -124, -24, -93, 79, 119, -45, ISOFileInfo.PROP_INFO, ISO7816.INS_APPEND_RECORD, 82, -14, -126, 80, 122, 47, 116, 83, ISO7816.INS_READ_RECORD2, 97, -81, 57, 53, -34, -51, Ascii.US, -103, -84, -83, 114, ISO7816.INS_UNBLOCK_CHV, -35, ISO7816.INS_WRITE_BINARY, ISOFileInfo.FCI_EXT, -66, 94, -90, -20, 4, -58, 3, ISO7816.INS_DECREASE_STAMPED, -5, -37, 89, ISO7816.INS_READ_RECORD_STAMPED, -62, 1, -16, 90, -19, -89, 102, 33, 127, ISOFileInfo.LCS_BYTE, 39, -57, -64, 41, -41};
    private static final byte[] S2 = {-109, -39, -102, -75, -104, ISO7816.INS_MSE, 69, -4, -70, 106, -33, 2, CBORConstants.BYTE_ARRAY_INDEFINITE, ISO7816.INS_UPDATE_RECORD, 81, 89, 74, Ascii.ETB, 43, -62, -108, CBORConstants.BYTE_FALSE, ByteSourceJsonBootstrapper.UTF8_BOM_2, -93, ISOFileInfo.FCP_BYTE, ISO7816.INS_DELETE_FILE, 113, -44, -51, ISO7816.INS_MANAGE_CHANNEL, Ascii.SYN, -31, 73, 60, -64, ISO7816.INS_LOAD_KEY_FILE, 92, -101, -83, ISOFileInfo.PROP_INFO, 83, ISOFileInfo.A1, 122, -56, 45, ISO7816.INS_CREATE_FILE, -47, 114, -90, ISO7816.INS_UNBLOCK_CHV, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, -29, 118, CBORConstants.BYTE_STRING_1BYTE_LEN, -73, ISO7816.INS_READ_BINARY_STAMPED, 9, 59, 14, 65, 76, -34, -78, -112, 37, ISOFileInfo.A5, -41, 3, 17, 0, -61, 46, -110, ByteSourceJsonBootstrapper.UTF8_BOM_1, 78, Ascii.DC2, -99, 125, -53, 53, 16, -43, 79, -98, 77, -87, 85, -58, ISO7816.INS_WRITE_BINARY, 123, Ascii.CAN, -105, -45, 54, -26, 72, 86, ISOFileInfo.DATA_BYTES2, -113, 119, -52, -100, -71, ISO7816.INS_APPEND_RECORD, -84, -72, 47, Ascii.NAK, -92, 124, ISO7816.INS_PUT_DATA, 56, 30, 11, 5, ISO7816.INS_UPDATE_BINARY, Ascii.DC4, 110, 108, 126, 102, -3, ISO7816.INS_READ_BINARY2, -27, CBORConstants.BYTE_EMPTY_STRING, -81, 94, 51, ISOFileInfo.FCI_EXT, -55, -16, 93, 109, 63, -120, ISOFileInfo.ENV_TEMP_EF, -57, -9, 29, -23, -20, -19, -128, 41, 39, -49, -103, -88, 80, 15, 55, ISO7816.INS_CHANGE_CHV, 40, ISO7816.INS_DECREASE, -107, ISO7816.INS_WRITE_RECORD, 62, 91, 64, ISOFileInfo.FILE_IDENTIFIER, ISO7816.INS_READ_RECORD2, 105, 87, Ascii.US, 7, 28, ISOFileInfo.LCS_BYTE, PSSSigner.TRAILER_IMPLICIT, 32, -21, -50, ISOFileInfo.CHANNEL_SECURITY, -85, -18, 49, -94, 115, -7, ISO7816.INS_GET_DATA, 58, 26, -5, 13, -63, -2, -6, -14, ISOFileInfo.FCI_BYTE, -67, -106, -35, 67, 82, ISO7816.INS_READ_RECORD_STAMPED, 8, -13, -82, -66, Ascii.EM, -119, ISO7816.INS_INCREASE, 38, ISO7816.INS_READ_BINARY, -22, 75, ISOFileInfo.FMD_BYTE, -124, -126, 107, CBORConstants.BYTE_TRUE, CBORConstants.BYTE_STRING_2BYTE_LEN, -65, 1, 95, 117, 99, Ascii.ESC, 35, Base64.padSymbol, 104, ISO7816.INS_PSO, 101, -24, -111, -10, -1, 19, 88, -15, 71, 10, 127, CBORConstants.BYTE_TAG_BIGFLOAT, -89, -25, 97, 90, 6, 70, ISO7816.INS_REHABILITATE_CHV, CVCAFile.CAR_TAG, 4, ISOFileInfo.A0, -37, 57, -122, 84, -86, ISOFileInfo.SECURITY_ATTR_COMPACT, ISO7816.INS_DECREASE_STAMPED, 33, ISOFileInfo.SECURITY_ATTR_EXP, -8, 12, 116, 103};
    private static final byte[] S3 = {104, ISOFileInfo.ENV_TEMP_EF, ISO7816.INS_GET_DATA, 77, 115, 75, 78, ISO7816.INS_PSO, -44, 82, 38, ISO7816.INS_READ_RECORD2, 84, 30, Ascii.EM, Ascii.US, ISO7816.INS_MSE, 3, 70, Base64.padSymbol, 45, 74, 83, ISOFileInfo.FILE_IDENTIFIER, 19, ISOFileInfo.LCS_BYTE, -73, -43, 37, CBORConstants.BYTE_STRING_2BYTE_LEN, CBORConstants.BYTE_TRUE, -67, 88, 47, 13, 2, -19, 81, -98, 17, -14, 62, 85, 94, -47, Ascii.SYN, 60, 102, ISO7816.INS_MANAGE_CHANNEL, 93, -13, 69, 64, -52, -24, -108, 86, 8, -50, 26, 58, ISO7816.INS_WRITE_RECORD, -31, -33, -75, 56, 110, 14, -27, CBORConstants.BYTE_FALSE, -7, -122, -23, 79, ISO7816.INS_UPDATE_BINARY, ISOFileInfo.PROP_INFO, 35, -49, ISO7816.INS_INCREASE, -103, 49, Ascii.DC4, -82, -18, -56, 72, -45, ISO7816.INS_DECREASE, ISOFileInfo.A1, -110, 65, ISO7816.INS_READ_BINARY2, Ascii.CAN, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, ISO7816.INS_UNBLOCK_CHV, 113, 114, ISO7816.INS_REHABILITATE_CHV, Ascii.NAK, -3, 55, -66, 95, -86, -101, -120, ISO7816.INS_LOAD_KEY_FILE, -85, -119, -100, -6, CBORConstants.BYTE_EMPTY_STRING, -22, PSSSigner.TRAILER_IMPLICIT, ISOFileInfo.FCP_BYTE, 12, ISO7816.INS_CHANGE_CHV, -90, -88, -20, 103, 32, -37, 124, 40, -35, -84, 91, ISO7816.INS_DECREASE_STAMPED, 126, 16, -15, 123, -113, 99, ISOFileInfo.A0, 5, -102, 67, 119, 33, -65, 39, 9, -61, CBORConstants.BYTE_ARRAY_INDEFINITE, ISO7816.INS_READ_RECORD_STAMPED, -41, 41, -62, -21, -64, -92, ISOFileInfo.SECURITY_ATTR_EXP, ISOFileInfo.SECURITY_ATTR_COMPACT, 29, -5, -1, -63, -78, -105, 46, -8, 101, -10, 117, 7, 4, 73, 51, ISO7816.INS_DELETE_FILE, -39, -71, ISO7816.INS_WRITE_BINARY, CVCAFile.CAR_TAG, -57, 108, -112, 0, ISOFileInfo.CHANNEL_SECURITY, ISOFileInfo.FCI_BYTE, 80, 1, CBORConstants.BYTE_TAG_BIGFLOAT, ISO7816.INS_PUT_DATA, 71, 63, -51, 105, -94, ISO7816.INS_APPEND_RECORD, 122, -89, -58, -109, 15, 10, 6, -26, 43, -106, -93, 28, -81, 106, Ascii.DC2, -124, 57, -25, ISO7816.INS_READ_BINARY, -126, -9, -2, -99, ISOFileInfo.FCI_EXT, 92, ISOFileInfo.DATA_BYTES2, 53, -34, ISO7816.INS_READ_BINARY_STAMPED, ISOFileInfo.A5, -4, -128, ByteSourceJsonBootstrapper.UTF8_BOM_1, -53, ByteSourceJsonBootstrapper.UTF8_BOM_2, 107, 118, -70, 90, 125, CBORConstants.BYTE_STRING_1BYTE_LEN, 11, -107, -29, -83, 116, -104, 59, 54, ISOFileInfo.FMD_BYTE, 109, ISO7816.INS_UPDATE_RECORD, -16, 89, -87, 76, Ascii.ETB, 127, -111, -72, -55, 87, Ascii.ESC, ISO7816.INS_CREATE_FILE, 97};
    private static final byte[] T0 = {-92, -94, -87, CBORConstants.BYTE_TAG_BIGFLOAT, 78, -55, 3, -39, 126, 15, ISO7816.INS_WRITE_RECORD, -83, -25, -45, 39, 91, -29, ISOFileInfo.A1, -24, -26, 124, ISO7816.INS_PSO, 85, 12, -122, 57, -41, ISOFileInfo.ENV_TEMP_EF, -72, Ascii.DC2, ISOFileInfo.FCI_BYTE, 40, -51, ISOFileInfo.LCS_BYTE, ISO7816.INS_MANAGE_CHANNEL, 86, 114, -7, -65, 79, 115, -23, -9, 87, Ascii.SYN, -84, 80, -64, -99, -73, 71, 113, CBORConstants.BYTE_EMPTY_STRING, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 116, 67, 108, Ascii.US, -109, 119, ISO7816.INS_UPDATE_RECORD, -50, 32, ISOFileInfo.SECURITY_ATTR_COMPACT, -103, 95, ISO7816.INS_REHABILITATE_CHV, 1, CBORConstants.BYTE_TRUE, 30, ISOFileInfo.FCI_EXT, 94, 97, ISO7816.INS_UNBLOCK_CHV, 75, 29, ISOFileInfo.DATA_BYTES2, Ascii.NAK, CBORConstants.BYTE_FALSE, 35, ISO7816.INS_UPDATE_BINARY, -22, -31, 103, -15, 127, -2, ISO7816.INS_PUT_DATA, 60, 7, 83, 106, -124, -100, -53, 2, ISOFileInfo.FILE_IDENTIFIER, 51, -35, 53, ISO7816.INS_APPEND_RECORD, 89, 90, -104, ISOFileInfo.A5, -110, ISOFileInfo.FMD_BYTE, 4, 6, 16, 77, 28, -105, 8, 49, -18, -85, 5, -81, CBORConstants.BYTE_STRING_2BYTE_LEN, ISOFileInfo.A0, Ascii.CAN, 70, 109, -4, -119, -44, -57, -1, -16, -49, CVCAFile.CAR_TAG, -111, -8, 104, 10, 101, ISOFileInfo.CHANNEL_SECURITY, ISO7816.INS_READ_RECORD_STAMPED, -3, -61, ByteSourceJsonBootstrapper.UTF8_BOM_1, CBORConstants.BYTE_STRING_1BYTE_LEN, 76, -52, -98, ISO7816.INS_DECREASE, 46, PSSSigner.TRAILER_IMPLICIT, 11, 84, 26, -90, ByteSourceJsonBootstrapper.UTF8_BOM_2, 38, -128, 72, -108, ISO7816.INS_INCREASE, 125, -89, 63, -82, ISO7816.INS_MSE, Base64.padSymbol, 102, -86, -10, 0, 93, -67, 74, ISO7816.INS_CREATE_FILE, 59, ISO7816.INS_READ_BINARY_STAMPED, Ascii.ETB, ISOFileInfo.SECURITY_ATTR_EXP, CBORConstants.BYTE_ARRAY_INDEFINITE, 118, ISO7816.INS_READ_BINARY, ISO7816.INS_CHANGE_CHV, -102, 37, 99, -37, -21, 122, 62, 92, ISO7816.INS_READ_RECORD2, ISO7816.INS_READ_BINARY2, 41, -14, ISO7816.INS_GET_DATA, 88, 110, ISO7816.INS_LOAD_KEY_FILE, -88, 47, 117, -33, Ascii.DC4, -5, 19, 73, -120, -78, -20, ISO7816.INS_DELETE_FILE, ISO7816.INS_DECREASE_STAMPED, 45, -106, -58, 58, -19, -107, 14, -27, ISOFileInfo.PROP_INFO, 107, 64, 33, -101, 9, Ascii.EM, 43, 82, -34, 69, -93, -6, 81, -62, -75, -47, -112, -71, -13, 55, -63, 13, -70, 65, 17, 56, 123, -66, ISO7816.INS_WRITE_BINARY, -43, 105, 54, -56, ISOFileInfo.FCP_BYTE, Ascii.ESC, -126, -113};
    private static final byte[] T1 = {ISOFileInfo.FILE_IDENTIFIER, -14, ISO7816.INS_PSO, -21, -23, -65, 123, -100, ISO7816.INS_DECREASE_STAMPED, -106, ISOFileInfo.ENV_TEMP_EF, -104, -71, 105, ISOFileInfo.SECURITY_ATTR_COMPACT, 41, Base64.padSymbol, -120, 104, 6, 57, 17, 76, 14, ISOFileInfo.A0, 86, 64, -110, Ascii.NAK, PSSSigner.TRAILER_IMPLICIT, ISO7816.INS_READ_RECORD2, ISO7816.INS_UPDATE_RECORD, ISOFileInfo.FCI_BYTE, -8, 38, -70, -66, -67, 49, -5, -61, -2, -128, 97, -31, 122, ISO7816.INS_INCREASE, ISO7816.INS_WRITE_RECORD, ISO7816.INS_MANAGE_CHANNEL, 32, ISOFileInfo.A1, 69, -20, -39, 26, 93, ISO7816.INS_READ_BINARY_STAMPED, ISO7816.INS_LOAD_KEY_FILE, 9, ISOFileInfo.A5, 85, ISOFileInfo.CHANNEL_SECURITY, 55, 118, -87, 103, 16, Ascii.ETB, 54, 101, ISO7816.INS_READ_BINARY2, -107, ISOFileInfo.FCP_BYTE, 89, 116, -93, 80, 47, 75, -56, ISO7816.INS_WRITE_BINARY, -113, -51, -44, 60, -122, Ascii.DC2, 29, 35, ByteSourceJsonBootstrapper.UTF8_BOM_1, CBORConstants.BYTE_FALSE, 83, Ascii.EM, 53, -26, 127, 94, ISO7816.INS_UPDATE_BINARY, CBORConstants.BYTE_STRING_2BYTE_LEN, 81, ISO7816.INS_MSE, Ascii.DC4, -9, 30, 74, CVCAFile.CAR_TAG, -101, 65, 115, 45, -63, 92, -90, -94, ISO7816.INS_CREATE_FILE, 46, -45, 40, ByteSourceJsonBootstrapper.UTF8_BOM_2, -55, -82, 106, -47, 90, ISO7816.INS_DECREASE, -112, -124, -7, -78, 88, -49, 126, CBORConstants.BYTE_TAG_BIGFLOAT, -53, -105, ISO7816.INS_DELETE_FILE, Ascii.SYN, 108, -6, ISO7816.INS_READ_BINARY, 109, Ascii.US, 82, -103, 13, 78, 3, -111, -62, 77, ISOFileInfo.FMD_BYTE, 119, CBORConstants.BYTE_ARRAY_INDEFINITE, -35, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 73, ISOFileInfo.LCS_BYTE, -102, ISO7816.INS_CHANGE_CHV, 56, -89, 87, ISOFileInfo.PROP_INFO, -57, 124, 125, -25, -10, -73, -84, 39, 70, -34, -33, 59, -41, -98, 43, 11, -43, 19, 117, -16, 114, ISO7816.INS_READ_RECORD_STAMPED, -99, Ascii.ESC, 1, 63, ISO7816.INS_REHABILITATE_CHV, -27, ISOFileInfo.FCI_EXT, -3, 7, -15, -85, -108, Ascii.CAN, -22, -4, 58, -126, 95, 5, 84, -37, 0, ISOFileInfo.SECURITY_ATTR_EXP, -29, 72, 12, ISO7816.INS_GET_DATA, CBORConstants.BYTE_STRING_1BYTE_LEN, -119, 10, -1, 62, 91, ISOFileInfo.DATA_BYTES2, -18, 113, ISO7816.INS_APPEND_RECORD, ISO7816.INS_PUT_DATA, ISO7816.INS_UNBLOCK_CHV, -72, -75, -52, 110, -88, 107, -83, CBORConstants.BYTE_EMPTY_STRING, -58, 8, 4, 2, -24, CBORConstants.BYTE_TRUE, 79, -92, -13, -64, -50, 67, 37, 28, 33, 51, 15, -81, 71, -19, 102, 99, -109, -86};
    private static final byte[] T2 = {69, -44, 11, 67, -15, 114, -19, -92, -62, 56, -26, 113, -3, ISO7816.INS_READ_RECORD_STAMPED, 58, -107, 80, ISO7816.INS_REHABILITATE_CHV, 75, ISO7816.INS_APPEND_RECORD, 116, 107, 30, 17, 90, -58, ISO7816.INS_READ_BINARY_STAMPED, ISO7816.INS_LOAD_KEY_FILE, ISOFileInfo.A5, ISOFileInfo.LCS_BYTE, ISO7816.INS_MANAGE_CHANNEL, -93, -88, -6, 5, -39, -105, 64, -55, -112, -104, -113, ISO7816.INS_UPDATE_RECORD, Ascii.DC2, 49, ISO7816.INS_UNBLOCK_CHV, 71, 106, -103, -82, -56, 127, -7, 79, 93, -106, ISOFileInfo.FCI_BYTE, CBORConstants.BYTE_FALSE, ISO7816.INS_READ_RECORD2, 57, 33, ISO7816.INS_PUT_DATA, -100, ISOFileInfo.PROP_INFO, -98, 59, -16, -65, ByteSourceJsonBootstrapper.UTF8_BOM_1, 6, -18, -27, 95, 32, 16, -52, 60, 84, 74, 82, -108, 14, -64, 40, -10, 86, CBORConstants.BYTE_EMPTY_STRING, -94, -29, 15, -20, -99, ISO7816.INS_CHANGE_CHV, ISOFileInfo.FILE_IDENTIFIER, 126, -43, 124, -21, Ascii.CAN, -41, -51, -35, CBORConstants.BYTE_STRING_1BYTE_LEN, -1, -37, ISOFileInfo.A1, 9, ISO7816.INS_WRITE_BINARY, 118, -124, 117, ByteSourceJsonBootstrapper.UTF8_BOM_2, 29, 26, 47, ISO7816.INS_READ_BINARY, -2, ISO7816.INS_UPDATE_BINARY, ISO7816.INS_DECREASE_STAMPED, 99, 53, ISO7816.INS_WRITE_RECORD, ISO7816.INS_PSO, 89, 109, 77, 119, -25, ISOFileInfo.CHANNEL_SECURITY, 97, -49, CBORConstants.BYTE_ARRAY_INDEFINITE, -50, 39, CBORConstants.BYTE_TRUE, -128, -122, -57, -90, -5, -8, ISOFileInfo.FCI_EXT, -85, ISOFileInfo.FCP_BYTE, 63, -33, 72, 0, Ascii.DC4, -102, -67, 91, 4, -110, 2, 37, 101, 76, 83, 12, -14, 41, -81, Ascii.ETB, 108, 65, ISO7816.INS_DECREASE, -23, -109, 85, -9, -84, 104, 38, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 125, ISO7816.INS_GET_DATA, 122, 62, ISOFileInfo.A0, 55, 3, -63, 54, 105, 102, 8, Ascii.SYN, -89, PSSSigner.TRAILER_IMPLICIT, CBORConstants.BYTE_TAG_BIGFLOAT, -45, ISO7816.INS_MSE, -73, 19, 70, ISO7816.INS_INCREASE, -24, 87, -120, 43, ISOFileInfo.DATA_BYTES2, -78, 78, ISOFileInfo.FMD_BYTE, 28, -86, -111, 88, 46, -101, 92, Ascii.ESC, 81, 115, CVCAFile.CAR_TAG, 35, 1, 110, -13, 13, -66, Base64.padSymbol, 10, 45, Ascii.US, 103, 51, Ascii.EM, 123, 94, -22, -34, ISOFileInfo.SECURITY_ATTR_EXP, -53, -87, ISOFileInfo.SECURITY_ATTR_COMPACT, ISOFileInfo.ENV_TEMP_EF, -83, 73, -126, ISO7816.INS_DELETE_FILE, -70, -61, Ascii.NAK, -47, ISO7816.INS_CREATE_FILE, -119, -4, ISO7816.INS_READ_BINARY2, -71, -75, 7, CBORConstants.BYTE_STRING_2BYTE_LEN, -72, -31};
    private static final byte[] T3 = {-78, ISO7816.INS_READ_RECORD_STAMPED, 35, 17, -89, -120, CBORConstants.BYTE_TAG_BIGFLOAT, -90, 57, -113, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, -24, 115, ISO7816.INS_MSE, 67, -61, -126, 39, -51, Ascii.CAN, 81, ISOFileInfo.FCP_BYTE, 45, -9, 92, 14, 59, -3, ISO7816.INS_GET_DATA, -101, 13, 15, CBORConstants.BYTE_STRING_2BYTE_LEN, ISOFileInfo.SECURITY_ATTR_COMPACT, 16, 76, 116, 28, 10, ISOFileInfo.CHANNEL_SECURITY, 124, -108, 7, -57, 94, Ascii.DC4, ISOFileInfo.A1, 33, 87, 80, 78, -87, -128, -39, ByteSourceJsonBootstrapper.UTF8_BOM_1, ISOFileInfo.FMD_BYTE, 65, -49, 60, -18, 46, 19, 41, -70, ISO7816.INS_DECREASE_STAMPED, 90, -82, ISOFileInfo.LCS_BYTE, 97, 51, Ascii.DC2, -71, 85, -88, Ascii.NAK, 5, -10, 3, 6, 73, -75, 37, 9, Ascii.SYN, 12, ISO7816.INS_PSO, 56, -4, 32, CBORConstants.BYTE_FALSE, -27, 127, -41, 49, 43, 102, ISOFileInfo.FCI_BYTE, -1, 114, -122, -16, -93, 47, CBORConstants.BYTE_STRING_1BYTE_LEN, 0, PSSSigner.TRAILER_IMPLICIT, -52, ISO7816.INS_APPEND_RECORD, ISO7816.INS_READ_BINARY, -15, CVCAFile.CAR_TAG, ISO7816.INS_READ_BINARY_STAMPED, ISO7816.INS_DECREASE, 95, CBORConstants.BYTE_EMPTY_STRING, 4, -20, ISOFileInfo.A5, -29, ISOFileInfo.SECURITY_ATTR_EXP, -25, 29, -65, -124, 123, -26, ISOFileInfo.DATA_BYTES2, -8, -34, ISO7816.INS_LOAD_KEY_FILE, ISO7816.INS_WRITE_RECORD, Ascii.ETB, -50, 75, 71, ISO7816.INS_UPDATE_BINARY, 105, 108, Ascii.EM, -103, -102, 1, ISO7816.INS_READ_RECORD2, ISOFileInfo.PROP_INFO, ISO7816.INS_READ_BINARY2, -7, 89, -62, 55, -23, -56, ISOFileInfo.A0, -19, 79, -119, 104, 109, -43, 38, -111, ISOFileInfo.FCI_EXT, 88, -67, -55, -104, ISO7816.INS_UPDATE_RECORD, 117, -64, 118, CBORConstants.BYTE_TRUE, 103, 107, 126, -21, 82, -53, -47, 91, CBORConstants.BYTE_ARRAY_INDEFINITE, 11, -37, 64, -110, 26, -6, -84, ISO7816.INS_DELETE_FILE, -31, 113, Ascii.US, 101, ISOFileInfo.ENV_TEMP_EF, -105, -98, -107, -112, 93, -73, -63, -81, 84, -5, 2, ISO7816.INS_CREATE_FILE, 53, ByteSourceJsonBootstrapper.UTF8_BOM_2, 58, 77, -83, ISO7816.INS_UNBLOCK_CHV, Base64.padSymbol, 86, 8, Ascii.ESC, 74, -109, 106, -85, -72, 122, -14, 125, ISO7816.INS_PUT_DATA, 63, -2, 62, -66, -22, -86, ISO7816.INS_REHABILITATE_CHV, -58, ISO7816.INS_WRITE_BINARY, 54, 72, ISO7816.INS_MANAGE_CHANNEL, -106, 119, ISO7816.INS_CHANGE_CHV, 83, -33, -13, ISOFileInfo.FILE_IDENTIFIER, 40, ISO7816.INS_INCREASE, 69, 30, -92, -45, -94, 70, 110, -100, -35, 99, -44, -99};
    private boolean forEncryption;
    private long[] internalState;
    private long[][] roundKeys;
    private int roundsAmount;
    private int wordsInBlock;
    private int wordsInKey;
    private long[] workingKey;

    public DSTU7624Engine(int i2) throws IllegalArgumentException {
        if (i2 != 128 && i2 != 256 && i2 != 512) {
            throw new IllegalArgumentException("unsupported block length: only 128/256/512 are allowed");
        }
        int i3 = i2 >>> 6;
        this.wordsInBlock = i3;
        this.internalState = new long[i3];
    }

    private void addRoundKey(int i2) {
        long[] jArr = this.roundKeys[i2];
        for (int i3 = 0; i3 < this.wordsInBlock; i3++) {
            long[] jArr2 = this.internalState;
            jArr2[i3] = jArr2[i3] + jArr[i3];
        }
    }

    private void decryptBlock_128(byte[] bArr, int i2, byte[] bArr2, int i3) {
        long jLittleEndianToLong = Pack.littleEndianToLong(bArr, i2);
        long jLittleEndianToLong2 = Pack.littleEndianToLong(bArr, i2 + 8);
        long[][] jArr = this.roundKeys;
        int i4 = this.roundsAmount;
        long[] jArr2 = jArr[i4];
        char c2 = 0;
        long j2 = jLittleEndianToLong - jArr2[0];
        char c3 = 1;
        long j3 = jLittleEndianToLong2 - jArr2[1];
        while (true) {
            long jMixColumnInv = mixColumnInv(j2);
            long jMixColumnInv2 = mixColumnInv(j3);
            int i5 = (int) jMixColumnInv;
            int i6 = (int) (jMixColumnInv >>> 32);
            int i7 = (int) jMixColumnInv2;
            int i8 = (int) (jMixColumnInv2 >>> 32);
            byte[] bArr3 = T0;
            byte b2 = bArr3[i5 & 255];
            byte[] bArr4 = T1;
            byte b3 = bArr4[(i5 >>> 8) & 255];
            byte[] bArr5 = T2;
            char c4 = c2;
            byte b4 = bArr5[(i5 >>> 16) & 255];
            byte[] bArr6 = T3;
            char c5 = c3;
            long j4 = (((long) ((bArr6[i5 >>> 24] << Ascii.CAN) | ((b4 & 255) << 16) | (b2 & 255) | ((b3 & 255) << 8))) & 4294967295L) | (((long) ((bArr6[i8 >>> 24] << Ascii.CAN) | (((bArr3[i8 & 255] & 255) | ((bArr4[(i8 >>> 8) & 255] & 255) << 8)) | ((bArr5[(i8 >>> 16) & 255] & 255) << 16)))) << 32);
            long j5 = (((long) ((bArr6[i7 >>> 24] << Ascii.CAN) | (bArr3[i7 & 255] & 255) | ((bArr4[(i7 >>> 8) & 255] & 255) << 8) | ((bArr5[(i7 >>> 16) & 255] & 255) << 16))) & 4294967295L) | (((long) ((bArr6[i6 >>> 24] << Ascii.CAN) | (((bArr3[i6 & 255] & 255) | ((bArr4[(i6 >>> 8) & 255] & 255) << 8)) | ((bArr5[(i6 >>> 16) & 255] & 255) << 16)))) << 32);
            i4--;
            if (i4 == 0) {
                long[] jArr3 = this.roundKeys[c4];
                long j6 = j4 - jArr3[c4];
                long j7 = j5 - jArr3[c5];
                Pack.longToLittleEndian(j6, bArr2, i3);
                Pack.longToLittleEndian(j7, bArr2, i3 + 8);
                return;
            }
            long[] jArr4 = this.roundKeys[i4];
            long j8 = jArr4[c4] ^ j4;
            j3 = j5 ^ jArr4[c5];
            j2 = j8;
            c2 = c4;
            c3 = c5;
        }
    }

    private void encryptBlock_128(byte[] bArr, int i2, byte[] bArr2, int i3) {
        long jLittleEndianToLong = Pack.littleEndianToLong(bArr, i2);
        long jLittleEndianToLong2 = Pack.littleEndianToLong(bArr, i2 + 8);
        char c2 = 0;
        long[] jArr = this.roundKeys[0];
        long j2 = jLittleEndianToLong + jArr[0];
        char c3 = 1;
        long j3 = jLittleEndianToLong2 + jArr[1];
        int i4 = 0;
        while (true) {
            int i5 = (int) j2;
            int i6 = (int) (j2 >>> 32);
            int i7 = (int) j3;
            int i8 = (int) (j3 >>> 32);
            byte[] bArr3 = S0;
            byte b2 = bArr3[i5 & 255];
            byte[] bArr4 = S1;
            byte b3 = bArr4[(i5 >>> 8) & 255];
            byte[] bArr5 = S2;
            char c4 = c2;
            byte b4 = bArr5[(i5 >>> 16) & 255];
            byte[] bArr6 = S3;
            char c5 = c3;
            long j4 = (((long) (((b4 & 255) << 16) | (b2 & 255) | ((b3 & 255) << 8) | (bArr6[i5 >>> 24] << Ascii.CAN))) & 4294967295L) | (((long) ((bArr6[i8 >>> 24] << Ascii.CAN) | (((bArr3[i8 & 255] & 255) | ((bArr4[(i8 >>> 8) & 255] & 255) << 8)) | ((bArr5[(i8 >>> 16) & 255] & 255) << 16)))) << 32);
            long j5 = (((long) ((bArr6[i7 >>> 24] << Ascii.CAN) | (bArr3[i7 & 255] & 255) | ((bArr4[(i7 >>> 8) & 255] & 255) << 8) | ((bArr5[(i7 >>> 16) & 255] & 255) << 16))) & 4294967295L) | (((long) ((bArr6[i6 >>> 24] << Ascii.CAN) | (((bArr3[i6 & 255] & 255) | ((bArr4[(i6 >>> 8) & 255] & 255) << 8)) | ((bArr5[(i6 >>> 16) & 255] & 255) << 16)))) << 32);
            long jMixColumn = mixColumn(j4);
            long jMixColumn2 = mixColumn(j5);
            i4++;
            int i9 = this.roundsAmount;
            if (i4 == i9) {
                long[] jArr2 = this.roundKeys[i9];
                long j6 = jMixColumn + jArr2[c4];
                long j7 = jMixColumn2 + jArr2[c5];
                Pack.longToLittleEndian(j6, bArr2, i3);
                Pack.longToLittleEndian(j7, bArr2, i3 + 8);
                return;
            }
            long[] jArr3 = this.roundKeys[i4];
            long j8 = jMixColumn ^ jArr3[c4];
            j3 = jMixColumn2 ^ jArr3[c5];
            j2 = j8;
            c2 = c4;
            c3 = c5;
        }
    }

    private void invShiftRows() {
        int i2 = this.wordsInBlock;
        if (i2 == 2) {
            long[] jArr = this.internalState;
            long j2 = jArr[0];
            long j3 = jArr[1];
            long j4 = (j2 ^ j3) & (-4294967296L);
            jArr[0] = j2 ^ j4;
            jArr[1] = j4 ^ j3;
            return;
        }
        if (i2 == 4) {
            long[] jArr2 = this.internalState;
            long j5 = jArr2[0];
            long j6 = jArr2[1];
            long j7 = jArr2[2];
            long j8 = jArr2[3];
            long j9 = (j5 ^ j6) & (-281470681808896L);
            long j10 = j5 ^ j9;
            long j11 = j6 ^ j9;
            long j12 = (j7 ^ j8) & (-281470681808896L);
            long j13 = j7 ^ j12;
            long j14 = j8 ^ j12;
            long j15 = (j10 ^ j13) & (-4294967296L);
            long j16 = j10 ^ j15;
            long j17 = (j11 ^ j14) & 281474976645120L;
            jArr2[0] = j16;
            jArr2[1] = j11 ^ j17;
            jArr2[2] = j13 ^ j15;
            jArr2[3] = j17 ^ j14;
            return;
        }
        if (i2 != 8) {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
        long[] jArr3 = this.internalState;
        long j18 = jArr3[0];
        long j19 = jArr3[1];
        long j20 = jArr3[2];
        long j21 = jArr3[3];
        long j22 = jArr3[4];
        long j23 = jArr3[5];
        long j24 = jArr3[6];
        long j25 = jArr3[7];
        long j26 = (j18 ^ j19) & (-71777214294589696L);
        long j27 = j18 ^ j26;
        long j28 = j19 ^ j26;
        long j29 = (j20 ^ j21) & (-71777214294589696L);
        long j30 = j20 ^ j29;
        long j31 = j21 ^ j29;
        long j32 = (j22 ^ j23) & (-71777214294589696L);
        long j33 = j22 ^ j32;
        long j34 = j23 ^ j32;
        long j35 = (j24 ^ j25) & (-71777214294589696L);
        long j36 = j24 ^ j35;
        long j37 = j25 ^ j35;
        long j38 = (j27 ^ j30) & (-281470681808896L);
        long j39 = j27 ^ j38;
        long j40 = j30 ^ j38;
        long j41 = (j28 ^ j31) & 72056494543077120L;
        long j42 = j28 ^ j41;
        long j43 = j31 ^ j41;
        long j44 = (j33 ^ j36) & (-281470681808896L);
        long j45 = j33 ^ j44;
        long j46 = j36 ^ j44;
        long j47 = (j34 ^ j37) & 72056494543077120L;
        long j48 = j34 ^ j47;
        long j49 = j37 ^ j47;
        long j50 = (j39 ^ j45) & (-4294967296L);
        long j51 = j39 ^ j50;
        long j52 = j45 ^ j50;
        long j53 = (j42 ^ j48) & 72057594021150720L;
        long j54 = j42 ^ j53;
        long j55 = (j40 ^ j46) & 281474976645120L;
        long j56 = j40 ^ j55;
        long j57 = j55 ^ j46;
        long j58 = (j43 ^ j49) & 1099511627520L;
        jArr3[0] = j51;
        jArr3[1] = j54;
        jArr3[2] = j56;
        jArr3[3] = j43 ^ j58;
        jArr3[4] = j52;
        jArr3[5] = j48 ^ j53;
        jArr3[6] = j57;
        jArr3[7] = j49 ^ j58;
    }

    private void invSubBytes() {
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr = this.internalState;
            long j2 = jArr[i2];
            int i3 = (int) j2;
            int i4 = (int) (j2 >>> 32);
            byte[] bArr = T0;
            byte b2 = bArr[i3 & 255];
            byte[] bArr2 = T1;
            byte b3 = bArr2[(i3 >>> 8) & 255];
            byte[] bArr3 = T2;
            byte b4 = bArr3[(i3 >>> 16) & 255];
            byte[] bArr4 = T3;
            int i5 = (bArr4[i3 >>> 24] << Ascii.CAN) | (b2 & 255) | ((b3 & 255) << 8) | ((b4 & 255) << 16);
            byte b5 = bArr[i4 & 255];
            byte b6 = bArr2[(i4 >>> 8) & 255];
            byte b7 = bArr3[(i4 >>> 16) & 255];
            jArr[i2] = (((long) i5) & 4294967295L) | (((long) ((bArr4[i4 >>> 24] << Ascii.CAN) | (((b5 & 255) | ((b6 & 255) << 8)) | ((b7 & 255) << 16)))) << 32);
        }
    }

    private static long mixColumn(long j2) {
        long jMulX = mulX(j2);
        long jRotate = rotate(8, j2) ^ j2;
        long jRotate2 = (jRotate ^ rotate(16, jRotate)) ^ rotate(48, j2);
        return ((rotate(32, mulX2((j2 ^ jRotate2) ^ jMulX)) ^ jRotate2) ^ rotate(40, jMulX)) ^ rotate(48, jMulX);
    }

    private static long mixColumnInv(long j2) {
        long jRotate = rotate(8, j2) ^ j2;
        long jRotate2 = (jRotate ^ rotate(32, jRotate)) ^ rotate(48, j2);
        long j3 = jRotate2 ^ j2;
        long jRotate3 = rotate(48, j2);
        long jRotate4 = rotate(56, j2);
        long jMulX = mulX(j3 ^ jRotate4) ^ rotate(56, j3);
        long jMulX2 = mulX(rotate(40, mulX(jMulX) ^ j2) ^ (rotate(16, j3) ^ j2)) ^ (j3 ^ jRotate3);
        return mulX(rotate(40, ((j2 ^ rotate(32, j3)) ^ jRotate4) ^ mulX(((jRotate3 ^ (rotate(24, j2) ^ j3)) ^ jRotate4) ^ mulX(mulX(jMulX2) ^ rotate(16, jRotate2))))) ^ jRotate2;
    }

    private void mixColumns() {
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr = this.internalState;
            jArr[i2] = mixColumn(jArr[i2]);
        }
    }

    private void mixColumnsInv() {
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr = this.internalState;
            jArr[i2] = mixColumnInv(jArr[i2]);
        }
    }

    private static long mulX(long j2) {
        return (((j2 & (-9187201950435737472L)) >>> 7) * 29) ^ ((9187201950435737471L & j2) << 1);
    }

    private static long mulX2(long j2) {
        return (((j2 & 4629771061636907072L) >>> 6) * 29) ^ (((4557430888798830399L & j2) << 2) ^ ((((-9187201950435737472L) & j2) >>> 6) * 29));
    }

    private static long rotate(int i2, long j2) {
        return (j2 << (-i2)) | (j2 >>> i2);
    }

    private void rotateLeft(long[] jArr, long[] jArr2) {
        int i2 = this.wordsInBlock;
        if (i2 == 2) {
            long j2 = jArr[0];
            long j3 = jArr[1];
            jArr2[0] = (j2 >>> 56) | (j3 << 8);
            jArr2[1] = (j2 << 8) | (j3 >>> 56);
            return;
        }
        if (i2 == 4) {
            long j4 = jArr[0];
            long j5 = jArr[1];
            long j6 = jArr[2];
            long j7 = jArr[3];
            jArr2[0] = (j5 >>> 24) | (j6 << 40);
            jArr2[1] = (j6 >>> 24) | (j7 << 40);
            jArr2[2] = (j7 >>> 24) | (j4 << 40);
            jArr2[3] = (j4 >>> 24) | (j5 << 40);
            return;
        }
        if (i2 != 8) {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
        long j8 = jArr[0];
        long j9 = jArr[1];
        long j10 = jArr[2];
        long j11 = jArr[3];
        long j12 = jArr[4];
        long j13 = jArr[5];
        long j14 = jArr[6];
        long j15 = jArr[7];
        jArr2[0] = (j10 >>> 24) | (j11 << 40);
        jArr2[1] = (j11 >>> 24) | (j12 << 40);
        jArr2[2] = (j12 >>> 24) | (j13 << 40);
        jArr2[3] = (j13 >>> 24) | (j14 << 40);
        jArr2[4] = (j14 >>> 24) | (j15 << 40);
        jArr2[5] = (j15 >>> 24) | (j8 << 40);
        jArr2[6] = (j8 >>> 24) | (j9 << 40);
        jArr2[7] = (j9 >>> 24) | (j10 << 40);
    }

    private void shiftRows() {
        int i2 = this.wordsInBlock;
        if (i2 == 2) {
            long[] jArr = this.internalState;
            long j2 = jArr[0];
            long j3 = jArr[1];
            long j4 = (j2 ^ j3) & (-4294967296L);
            jArr[0] = j2 ^ j4;
            jArr[1] = j4 ^ j3;
            return;
        }
        if (i2 == 4) {
            long[] jArr2 = this.internalState;
            long j5 = jArr2[0];
            long j6 = jArr2[1];
            long j7 = jArr2[2];
            long j8 = jArr2[3];
            long j9 = (j5 ^ j7) & (-4294967296L);
            long j10 = j5 ^ j9;
            long j11 = j7 ^ j9;
            long j12 = (j6 ^ j8) & 281474976645120L;
            long j13 = j6 ^ j12;
            long j14 = j8 ^ j12;
            long j15 = (j10 ^ j13) & (-281470681808896L);
            long j16 = (j11 ^ j14) & (-281470681808896L);
            jArr2[0] = j10 ^ j15;
            jArr2[1] = j13 ^ j15;
            jArr2[2] = j11 ^ j16;
            jArr2[3] = j14 ^ j16;
            return;
        }
        if (i2 != 8) {
            throw new IllegalStateException("unsupported block length: only 128/256/512 are allowed");
        }
        long[] jArr3 = this.internalState;
        long j17 = jArr3[0];
        long j18 = jArr3[1];
        long j19 = jArr3[2];
        long j20 = jArr3[3];
        long j21 = jArr3[4];
        long j22 = jArr3[5];
        long j23 = jArr3[6];
        long j24 = jArr3[7];
        long j25 = (j17 ^ j21) & (-4294967296L);
        long j26 = j17 ^ j25;
        long j27 = j21 ^ j25;
        long j28 = (j18 ^ j22) & 72057594021150720L;
        long j29 = j18 ^ j28;
        long j30 = j22 ^ j28;
        long j31 = (j19 ^ j23) & 281474976645120L;
        long j32 = j19 ^ j31;
        long j33 = j23 ^ j31;
        long j34 = (j20 ^ j24) & 1099511627520L;
        long j35 = j20 ^ j34;
        long j36 = j24 ^ j34;
        long j37 = (j26 ^ j32) & (-281470681808896L);
        long j38 = j26 ^ j37;
        long j39 = j32 ^ j37;
        long j40 = (j29 ^ j35) & 72056494543077120L;
        long j41 = j29 ^ j40;
        long j42 = j35 ^ j40;
        long j43 = (j27 ^ j33) & (-281470681808896L);
        long j44 = j27 ^ j43;
        long j45 = j33 ^ j43;
        long j46 = (j30 ^ j36) & 72056494543077120L;
        long j47 = j30 ^ j46;
        long j48 = j36 ^ j46;
        long j49 = (j38 ^ j41) & (-71777214294589696L);
        long j50 = j38 ^ j49;
        long j51 = j41 ^ j49;
        long j52 = (j39 ^ j42) & (-71777214294589696L);
        long j53 = j39 ^ j52;
        long j54 = j42 ^ j52;
        long j55 = (j44 ^ j47) & (-71777214294589696L);
        long j56 = j44 ^ j55;
        long j57 = j47 ^ j55;
        long j58 = (j45 ^ j48) & (-71777214294589696L);
        jArr3[0] = j50;
        jArr3[1] = j51;
        jArr3[2] = j53;
        jArr3[3] = j54;
        jArr3[4] = j56;
        jArr3[5] = j57;
        jArr3[6] = j45 ^ j58;
        jArr3[7] = j48 ^ j58;
    }

    private void subBytes() {
        for (int i2 = 0; i2 < this.wordsInBlock; i2++) {
            long[] jArr = this.internalState;
            long j2 = jArr[i2];
            int i3 = (int) j2;
            int i4 = (int) (j2 >>> 32);
            byte[] bArr = S0;
            byte b2 = bArr[i3 & 255];
            byte[] bArr2 = S1;
            byte b3 = bArr2[(i3 >>> 8) & 255];
            byte[] bArr3 = S2;
            byte b4 = bArr3[(i3 >>> 16) & 255];
            byte[] bArr4 = S3;
            int i5 = (bArr4[i3 >>> 24] << Ascii.CAN) | (b2 & 255) | ((b3 & 255) << 8) | ((b4 & 255) << 16);
            byte b5 = bArr[i4 & 255];
            byte b6 = bArr2[(i4 >>> 8) & 255];
            byte b7 = bArr3[(i4 >>> 16) & 255];
            jArr[i2] = (((long) i5) & 4294967295L) | (((long) ((bArr4[i4 >>> 24] << Ascii.CAN) | (((b5 & 255) | ((b6 & 255) << 8)) | ((b7 & 255) << 16)))) << 32);
        }
    }

    private void subRoundKey(int i2) {
        long[] jArr = this.roundKeys[i2];
        for (int i3 = 0; i3 < this.wordsInBlock; i3++) {
            long[] jArr2 = this.internalState;
            jArr2[i3] = jArr2[i3] - jArr[i3];
        }
    }

    private void workingKeyExpandEven(long[] jArr, long[] jArr2) {
        int i2;
        int i3;
        int i4 = this.wordsInKey;
        long[] jArr3 = new long[i4];
        long[] jArr4 = new long[this.wordsInBlock];
        System.arraycopy(jArr, 0, jArr3, 0, i4);
        long j2 = 281479271743489L;
        int i5 = 0;
        while (true) {
            for (int i6 = 0; i6 < this.wordsInBlock; i6++) {
                jArr4[i6] = jArr2[i6] + j2;
            }
            for (int i7 = 0; i7 < this.wordsInBlock; i7++) {
                this.internalState[i7] = jArr3[i7] + jArr4[i7];
            }
            subBytes();
            shiftRows();
            mixColumns();
            for (int i8 = 0; i8 < this.wordsInBlock; i8++) {
                long[] jArr5 = this.internalState;
                jArr5[i8] = jArr5[i8] ^ jArr4[i8];
            }
            subBytes();
            shiftRows();
            mixColumns();
            int i9 = 0;
            while (true) {
                i2 = this.wordsInBlock;
                if (i9 >= i2) {
                    break;
                }
                long[] jArr6 = this.internalState;
                jArr6[i9] = jArr6[i9] + jArr4[i9];
                i9++;
            }
            System.arraycopy(this.internalState, 0, this.roundKeys[i5], 0, i2);
            if (this.roundsAmount == i5) {
                return;
            }
            if (this.wordsInBlock != this.wordsInKey) {
                i5 += 2;
                j2 <<= 1;
                for (int i10 = 0; i10 < this.wordsInBlock; i10++) {
                    jArr4[i10] = jArr2[i10] + j2;
                }
                int i11 = 0;
                while (true) {
                    int i12 = this.wordsInBlock;
                    if (i11 >= i12) {
                        break;
                    }
                    this.internalState[i11] = jArr3[i12 + i11] + jArr4[i11];
                    i11++;
                }
                subBytes();
                shiftRows();
                mixColumns();
                for (int i13 = 0; i13 < this.wordsInBlock; i13++) {
                    long[] jArr7 = this.internalState;
                    jArr7[i13] = jArr7[i13] ^ jArr4[i13];
                }
                subBytes();
                shiftRows();
                mixColumns();
                int i14 = 0;
                while (true) {
                    i3 = this.wordsInBlock;
                    if (i14 >= i3) {
                        break;
                    }
                    long[] jArr8 = this.internalState;
                    jArr8[i14] = jArr8[i14] + jArr4[i14];
                    i14++;
                }
                System.arraycopy(this.internalState, 0, this.roundKeys[i5], 0, i3);
                if (this.roundsAmount == i5) {
                    return;
                }
            }
            i5 += 2;
            j2 <<= 1;
            long j3 = jArr3[0];
            for (int i15 = 1; i15 < i4; i15++) {
                jArr3[i15 - 1] = jArr3[i15];
            }
            jArr3[i4 - 1] = j3;
        }
    }

    private void workingKeyExpandKT(long[] jArr, long[] jArr2) {
        int i2 = this.wordsInBlock;
        long[] jArr3 = new long[i2];
        long[] jArr4 = new long[i2];
        long[] jArr5 = new long[i2];
        this.internalState = jArr5;
        long j2 = jArr5[0];
        int i3 = this.wordsInKey;
        jArr5[0] = j2 + ((long) (i2 + i3 + 1));
        System.arraycopy(jArr, 0, jArr3, 0, i2);
        if (i2 == i3) {
            System.arraycopy(jArr, 0, jArr4, 0, i2);
        } else {
            int i4 = this.wordsInBlock;
            System.arraycopy(jArr, i4, jArr4, 0, i4);
        }
        int i5 = 0;
        while (true) {
            long[] jArr6 = this.internalState;
            if (i5 >= jArr6.length) {
                break;
            }
            jArr6[i5] = jArr6[i5] + jArr3[i5];
            i5++;
        }
        subBytes();
        shiftRows();
        mixColumns();
        int i6 = 0;
        while (true) {
            long[] jArr7 = this.internalState;
            if (i6 >= jArr7.length) {
                break;
            }
            jArr7[i6] = jArr7[i6] ^ jArr4[i6];
            i6++;
        }
        subBytes();
        shiftRows();
        mixColumns();
        int i7 = 0;
        while (true) {
            long[] jArr8 = this.internalState;
            if (i7 >= jArr8.length) {
                subBytes();
                shiftRows();
                mixColumns();
                System.arraycopy(this.internalState, 0, jArr2, 0, this.wordsInBlock);
                return;
            }
            jArr8[i7] = jArr8[i7] + jArr3[i7];
            i7++;
        }
    }

    private void workingKeyExpandOdd() {
        for (int i2 = 1; i2 < this.roundsAmount; i2 += 2) {
            long[][] jArr = this.roundKeys;
            rotateLeft(jArr[i2 - 1], jArr[i2]);
        }
    }

    private void xorRoundKey(int i2) {
        long[] jArr = this.roundKeys[i2];
        for (int i3 = 0; i3 < this.wordsInBlock; i3++) {
            long[] jArr2 = this.internalState;
            jArr2[i3] = jArr2[i3] ^ jArr[i3];
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "DSTU7624";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.wordsInBlock << 3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b A[LOOP:0: B:26:0x0086->B:28:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[EDGE_INSN: B:37:0x0094->B:29:0x0094 BREAK  A[LOOP:0: B:26:0x0086->B:28:0x008b], SYNTHETIC] */
    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z2, CipherParameters cipherParameters) throws IllegalArgumentException {
        DefaultServiceProperties defaultServiceProperties;
        int i2;
        long[][] jArr;
        long[] jArr2;
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("Invalid parameter passed to DSTU7624Engine init");
        }
        this.forEncryption = z2;
        byte[] key = ((KeyParameter) cipherParameters).getKey();
        int length = key.length << 3;
        int i3 = this.wordsInBlock << 6;
        if (length != 128 && length != 256 && length != 512) {
            throw new IllegalArgumentException("unsupported key length: only 128/256/512 are allowed");
        }
        if (length != i3 && length != i3 * 2) {
            throw new IllegalArgumentException("Unsupported key length");
        }
        if (length == 128) {
            this.roundsAmount = 10;
            defaultServiceProperties = new DefaultServiceProperties(getAlgorithmName(), 128, cipherParameters, Utils.getPurpose(z2));
        } else {
            if (length != 256) {
                if (length == 512) {
                    this.roundsAmount = 18;
                    defaultServiceProperties = new DefaultServiceProperties(getAlgorithmName(), 256, cipherParameters, Utils.getPurpose(z2));
                }
                this.wordsInKey = length >>> 6;
                this.roundKeys = new long[this.roundsAmount + 1][];
                i2 = 0;
                while (true) {
                    jArr = this.roundKeys;
                    if (i2 < jArr.length) {
                        break;
                    }
                    jArr[i2] = new long[this.wordsInBlock];
                    i2++;
                }
                jArr2 = new long[this.wordsInKey];
                this.workingKey = jArr2;
                if (key.length == (length >>> 3)) {
                    throw new IllegalArgumentException("Invalid key parameter passed to DSTU7624Engine init");
                }
                Pack.littleEndianToLong(key, 0, jArr2);
                long[] jArr3 = new long[this.wordsInBlock];
                workingKeyExpandKT(this.workingKey, jArr3);
                workingKeyExpandEven(this.workingKey, jArr3);
                workingKeyExpandOdd();
            }
            this.roundsAmount = 14;
            defaultServiceProperties = new DefaultServiceProperties(getAlgorithmName(), 256, cipherParameters, Utils.getPurpose(z2));
        }
        CryptoServicesRegistrar.checkConstraints(defaultServiceProperties);
        this.wordsInKey = length >>> 6;
        this.roundKeys = new long[this.roundsAmount + 1][];
        i2 = 0;
        while (true) {
            jArr = this.roundKeys;
            if (i2 < jArr.length) {
                break;
                break;
            } else {
                jArr[i2] = new long[this.wordsInBlock];
                i2++;
            }
        }
        jArr2 = new long[this.wordsInKey];
        this.workingKey = jArr2;
        if (key.length == (length >>> 3)) {
            throw new IllegalArgumentException("Invalid key parameter passed to DSTU7624Engine init");
        }
        Pack.littleEndianToLong(key, 0, jArr2);
        long[] jArr4 = new long[this.wordsInBlock];
        workingKeyExpandKT(this.workingKey, jArr4);
        workingKeyExpandEven(this.workingKey, jArr4);
        workingKeyExpandOdd();
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i2, byte[] bArr2, int i3) throws IllegalStateException, DataLengthException {
        int i4;
        if (this.workingKey == null) {
            throw new IllegalStateException("DSTU7624Engine not initialised");
        }
        if (getBlockSize() + i2 > bArr.length) {
            throw new DataLengthException("Input buffer too short");
        }
        if (getBlockSize() + i3 > bArr2.length) {
            throw new OutputLengthException("Output buffer too short");
        }
        int i5 = 0;
        if (this.forEncryption) {
            if (this.wordsInBlock != 2) {
                Pack.littleEndianToLong(bArr, i2, this.internalState);
                addRoundKey(0);
                while (true) {
                    subBytes();
                    shiftRows();
                    mixColumns();
                    i5++;
                    i4 = this.roundsAmount;
                    if (i5 == i4) {
                        break;
                    }
                    xorRoundKey(i5);
                }
                addRoundKey(i4);
                Pack.longToLittleEndian(this.internalState, bArr2, i3);
            } else {
                encryptBlock_128(bArr, i2, bArr2, i3);
            }
        } else if (this.wordsInBlock != 2) {
            Pack.littleEndianToLong(bArr, i2, this.internalState);
            subRoundKey(this.roundsAmount);
            int i6 = this.roundsAmount;
            while (true) {
                mixColumnsInv();
                invShiftRows();
                invSubBytes();
                i6--;
                if (i6 == 0) {
                    break;
                }
                xorRoundKey(i6);
            }
            subRoundKey(0);
            Pack.longToLittleEndian(this.internalState, bArr2, i3);
        } else {
            decryptBlock_128(bArr, i2, bArr2, i3);
        }
        return getBlockSize();
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
        Arrays.fill(this.internalState, 0L);
    }
}
