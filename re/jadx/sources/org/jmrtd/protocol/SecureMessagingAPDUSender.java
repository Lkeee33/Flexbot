package org.jmrtd.protocol;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.APDUEvent;
import net.sf.scuba.smartcards.APDUListener;
import net.sf.scuba.smartcards.APDUWrapper;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ResponseAPDU;
import net.sf.scuba.util.Hex;
import org.jmrtd.Util;
import org.jmrtd.WrappedAPDUEvent;

/* JADX INFO: loaded from: classes21.dex */
public class SecureMessagingAPDUSender {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd.protocol");
    private int apduCount = 0;
    private CardService service;

    public SecureMessagingAPDUSender(CardService cardService) {
        this.service = cardService;
    }

    private byte[] continueSendingUsingResponseChaining(APDUWrapper aPDUWrapper, short s2, byte[] bArr) throws CardServiceException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while ((65280 & s2) == 24832) {
            try {
                try {
                    byteArrayOutputStream.write(bArr);
                    int i2 = s2 & 255;
                    if (i2 <= 0) {
                        break;
                    }
                    ResponseAPDU responseAPDUTransmit = transmit(aPDUWrapper, new CommandAPDU(0, -64, 0, 0, i2));
                    byte[] data = responseAPDUTransmit.getData();
                    s2 = (short) responseAPDUTransmit.getSW();
                    bArr = data;
                } catch (IOException e2) {
                    throw new CardServiceException("Could not write to stream", e2, s2);
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                    throw th;
                } catch (IOException e3) {
                    LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e3);
                    throw th;
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e4) {
            LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e4);
            return byteArray;
        }
    }

    private List<ResponseAPDU> sendUsingCommandChaining(CommandAPDU commandAPDU, int i2) throws CardServiceException {
        List<byte[]> listPartition = Util.partition(i2, commandAPDU.getData());
        ArrayList arrayList = new ArrayList(listPartition.size());
        int i3 = 0;
        for (byte[] bArr : listPartition) {
            i3++;
            boolean z2 = i3 >= listPartition.size();
            int cla = commandAPDU.getCLA();
            if (!z2) {
                cla |= 16;
            }
            arrayList.add(this.service.transmit(new CommandAPDU(cla, commandAPDU.getINS(), commandAPDU.getP1(), commandAPDU.getP2(), bArr, commandAPDU.getNe())));
        }
        return arrayList;
    }

    public void addAPDUListener(APDUListener aPDUListener) {
        this.service.addAPDUListener(aPDUListener);
    }

    public boolean isExtendedAPDULengthSupported() {
        return this.service.isExtendedAPDULengthSupported();
    }

    public void notifyExchangedAPDU(APDUEvent aPDUEvent) {
        Collection<APDUListener> aPDUListeners = this.service.getAPDUListeners();
        if (aPDUListeners == null || aPDUListeners.isEmpty()) {
            return;
        }
        Iterator<APDUListener> it = aPDUListeners.iterator();
        while (it.hasNext()) {
            it.next().exchangedAPDU(aPDUEvent);
        }
    }

    public void removeAPDUListener(APDUListener aPDUListener) {
        this.service.removeAPDUListener(aPDUListener);
    }

    public ResponseAPDU transmit(APDUWrapper aPDUWrapper, CommandAPDU commandAPDU) throws Throwable {
        CommandAPDU commandAPDUWrap = aPDUWrapper != null ? aPDUWrapper.wrap(commandAPDU) : commandAPDU;
        ResponseAPDU responseAPDUTransmit = this.service.transmit(commandAPDUWrap);
        short sw = (short) responseAPDUTransmit.getSW();
        if (aPDUWrapper == null) {
            int i2 = this.apduCount + 1;
            this.apduCount = i2;
            notifyExchangedAPDU(new APDUEvent(this, "PLAIN", i2, commandAPDUWrap, responseAPDUTransmit));
            return responseAPDUTransmit;
        }
        if ((sw & ISO7816.SW_WRONG_LENGTH) == 26368) {
            String type = aPDUWrapper.getType();
            int i3 = this.apduCount + 1;
            this.apduCount = i3;
            notifyExchangedAPDU(new WrappedAPDUEvent(this, type, i3, commandAPDU, responseAPDUTransmit, commandAPDUWrap, responseAPDUTransmit));
            return responseAPDUTransmit;
        }
        try {
            try {
                if (responseAPDUTransmit.getBytes().length <= 2) {
                    throw new CardServiceException("Exception during transmission of wrapped APDU, C=" + Hex.bytesToHexString(commandAPDU.getBytes()), sw);
                }
                try {
                    ResponseAPDU responseAPDUUnwrap = aPDUWrapper.unwrap(responseAPDUTransmit);
                    String type2 = aPDUWrapper.getType();
                    int i4 = this.apduCount + 1;
                    this.apduCount = i4;
                    notifyExchangedAPDU(new WrappedAPDUEvent(this, type2, i4, commandAPDU, responseAPDUUnwrap, commandAPDUWrap, responseAPDUTransmit));
                    return responseAPDUUnwrap;
                } catch (CardServiceException e2) {
                    e = e2;
                } catch (Exception e3) {
                    e = e3;
                    throw new CardServiceException("Exception during transmission of wrapped APDU, C=" + Hex.bytesToHexString(commandAPDU.getBytes()), e, sw);
                } catch (Throwable th) {
                    th = th;
                    responseAPDUTransmit = responseAPDUTransmit;
                    Throwable th2 = th;
                    String type3 = aPDUWrapper.getType();
                    int i5 = this.apduCount + 1;
                    this.apduCount = i5;
                    notifyExchangedAPDU(new WrappedAPDUEvent(this, type3, i5, commandAPDU, responseAPDUTransmit, commandAPDUWrap, responseAPDUTransmit));
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (CardServiceException e4) {
            e = e4;
        } catch (Exception e5) {
            e = e5;
        }
        throw e;
    }
}
