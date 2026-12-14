package org.jmrtd.protocol;

import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.APDUWrapper;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ResponseAPDU;
import net.sf.scuba.util.Hex;
import org.jmrtd.APDULevelAACapable;

/* JADX INFO: loaded from: classes21.dex */
public class AAAPDUSender implements APDULevelAACapable {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd.protocol");
    private SecureMessagingAPDUSender secureMessagingSender;

    public AAAPDUSender(CardService cardService) {
        this.secureMessagingSender = new SecureMessagingAPDUSender(cardService);
    }

    @Override // org.jmrtd.APDULevelAACapable
    public synchronized byte[] sendInternalAuthenticate(APDUWrapper aPDUWrapper, int i2, byte[] bArr) throws CardServiceException {
        ResponseAPDU responseAPDUTransmit;
        int sw;
        if (bArr != null) {
            if (bArr.length == 8) {
                int i3 = i2 <= 1848 ? 256 : 65536;
                CommandAPDU commandAPDU = new CommandAPDU(0, -120, 0, 0, bArr, i3);
                byte[] data = null;
                try {
                    responseAPDUTransmit = this.secureMessagingSender.transmit(aPDUWrapper, commandAPDU);
                    try {
                        sw = responseAPDUTransmit.getSW();
                    } catch (CardServiceException e2) {
                        e = e2;
                        LOGGER.log(Level.INFO, "Exception during transmission of command APDU = " + Hex.bytesToHexString(commandAPDU.getBytes()), (Throwable) e);
                        sw = e.getSW();
                    }
                } catch (CardServiceException e3) {
                    e = e3;
                    responseAPDUTransmit = null;
                }
                short s2 = (short) sw;
                if (s2 == -28672 && responseAPDUTransmit != null) {
                    return responseAPDUTransmit.getData();
                }
                if ((65280 & s2) != 24832 || i3 != 256) {
                    if (responseAPDUTransmit == null || responseAPDUTransmit.getData() == null) {
                        throw new CardServiceException("Internal Authenticate failed", s2);
                    }
                    LOGGER.warning("Internal Authenticate may not have succeeded, got status word " + Integer.toHexString(65535 & s2));
                    return responseAPDUTransmit.getData();
                }
                byte[] data2 = responseAPDUTransmit == null ? null : responseAPDUTransmit.getData();
                ResponseAPDU responseAPDUTransmit2 = this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(0, -120, 0, 0, bArr, 65536));
                if (responseAPDUTransmit2 != null) {
                    data = responseAPDUTransmit2.getData();
                }
                if (data2 == null && data == null) {
                    throw new CardServiceException("Internal Authenticate failed", s2);
                }
                if (data2 != null && data == null) {
                    return data2;
                }
                if (data2 != null || data == null) {
                    return data2.length > data.length ? data2 : data;
                }
                return data;
            }
        }
        throw new IllegalArgumentException("rndIFD wrong length");
    }
}
