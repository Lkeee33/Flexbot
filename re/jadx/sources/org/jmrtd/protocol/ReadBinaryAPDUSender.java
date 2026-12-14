package org.jmrtd.protocol;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.APDUWrapper;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ResponseAPDU;
import net.sf.scuba.util.Hex;
import org.jmrtd.APDULevelReadBinaryCapable;

/* JADX INFO: loaded from: classes21.dex */
public class ReadBinaryAPDUSender implements APDULevelReadBinaryCapable {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd.protocol");
    private SecureMessagingAPDUSender secureMessagingSender;
    private CardService service;

    public ReadBinaryAPDUSender(CardService cardService) {
        this.service = cardService;
        this.secureMessagingSender = new SecureMessagingAPDUSender(cardService);
    }

    private static void checkStatusWordAfterFileOperation(CommandAPDU commandAPDU, ResponseAPDU responseAPDU) throws CardServiceException {
        if (responseAPDU == null) {
            throw new CardServiceException("No response APDU");
        }
        byte[] data = responseAPDU.getData();
        short sw = (short) responseAPDU.getSW();
        String str = "CAPDU = " + Hex.bytesToHexString(commandAPDU.getBytes()) + ", RAPDU = " + Hex.bytesToHexString(responseAPDU.getBytes());
        if ((sw & ISO7816.SW_WRONG_LENGTH) == 26368 && (data == null || data.length == 0)) {
            throw new CardServiceException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Wrong length, ", str), sw);
        }
        if (sw != -28672) {
            if (sw == 25218) {
                if (data == null || data.length == 0) {
                    throw new CardServiceException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("End of file, ", str), sw);
                }
            } else {
                if (sw != 27010) {
                    if (sw == 27266) {
                        throw new CardServiceException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("File not found, ", str), sw);
                    }
                    if (sw != 27013 && sw != 27014) {
                        throw new CardServiceException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Error occured, ", str), sw);
                    }
                }
                throw new CardServiceException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Access to file denied, ", str), sw);
            }
        }
    }

    private static byte[] getResponseData(ResponseAPDU responseAPDU, boolean z2) throws CardServiceException {
        if (responseAPDU == null) {
            return null;
        }
        byte[] data = responseAPDU.getData();
        if (data == null) {
            throw new CardServiceException("Malformed read binary long response data");
        }
        if (!z2) {
            return data;
        }
        if (data[0] != 83) {
            throw new CardServiceException("Malformed read binary long response data");
        }
        int i2 = data[1];
        int i3 = (((byte) (i2 & 128)) == -128 ? (i2 & 15) + 1 : 1) + 1;
        int length = data.length - i3;
        byte[] bArr = new byte[length];
        System.arraycopy(data, i3, bArr, 0, length);
        return bArr;
    }

    @Override // org.jmrtd.APDULevelReadBinaryCapable
    public synchronized byte[] sendReadBinary(APDUWrapper aPDUWrapper, int i2, int i3, int i4, boolean z2, boolean z3) throws CardServiceException {
        CommandAPDU commandAPDU;
        int i5;
        int sw;
        int i6;
        ResponseAPDU responseAPDUTransmit = null;
        if (i4 == 0) {
            return null;
        }
        byte b2 = (byte) ((65280 & i3) >> 8);
        byte b3 = (byte) (i3 & 255);
        try {
            if (z3) {
                if (i4 < 128) {
                    i6 = i4 + 2;
                } else {
                    i6 = i4 < 256 ? i4 + 3 : i4;
                }
                int i7 = i6 > 256 ? 256 : i6;
                commandAPDU = new CommandAPDU(0, -79, 0, 0, new byte[]{84, 2, b2, b3}, i7);
                i5 = i7;
            } else {
                commandAPDU = z2 ? new CommandAPDU(0, -80, (byte) i2, b3, i4) : new CommandAPDU(0, -80, b2, b3, i4);
                i5 = i4;
            }
            try {
                responseAPDUTransmit = this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU);
                sw = responseAPDUTransmit.getSW();
            } catch (CardServiceException e2) {
                if (this.service.isConnectionLost(e2)) {
                    throw e2;
                }
                LOGGER.log(Level.FINE, "Exception during READ BINARY", (Throwable) e2);
                sw = e2.getSW();
            }
            short s2 = (short) sw;
            byte[] responseData = getResponseData(responseAPDUTransmit, z3);
            if (responseData == null || responseData.length == 0) {
                LOGGER.warning("Empty response data: response APDU bytes = " + Arrays.toString(responseData) + ", le = " + i5 + ", sw = " + Integer.toHexString(s2));
            }
            checkStatusWordAfterFileOperation(commandAPDU, responseAPDUTransmit);
            return responseData;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.jmrtd.APDULevelReadBinaryCapable
    public synchronized void sendSelectApplet(APDUWrapper aPDUWrapper, byte[] bArr) throws CardServiceException {
        try {
            if (bArr == null) {
                throw new IllegalArgumentException("AID cannot be null");
            }
            CommandAPDU commandAPDU = new CommandAPDU(0, -92, 4, 12, bArr);
            checkStatusWordAfterFileOperation(commandAPDU, this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.jmrtd.APDULevelReadBinaryCapable
    public synchronized void sendSelectFile(APDUWrapper aPDUWrapper, short s2) throws CardServiceException {
        CommandAPDU commandAPDU = new CommandAPDU(0, -92, 2, 12, new byte[]{(byte) ((s2 >> 8) & 255), (byte) (s2 & 255)}, 0);
        ResponseAPDU responseAPDUTransmit = this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU);
        if (responseAPDUTransmit == null) {
            return;
        }
        checkStatusWordAfterFileOperation(commandAPDU, responseAPDUTransmit);
    }

    @Override // org.jmrtd.APDULevelReadBinaryCapable
    public synchronized void sendSelectMF() throws CardServiceException {
        CommandAPDU commandAPDU = new CommandAPDU(0, -92, 0, 12, new byte[]{63, 0});
        checkStatusWordAfterFileOperation(commandAPDU, this.secureMessagingSender.transmit(null, commandAPDU));
    }
}
