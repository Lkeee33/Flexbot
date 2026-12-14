package org.jmrtd;

import net.sf.scuba.smartcards.CardServiceException;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public class BACDeniedException extends CardServiceException {
    private static final long serialVersionUID = -7094953658210693249L;
    private final BACKeySpec bacKey;

    public BACDeniedException(String str, BACKeySpec bACKeySpec, int i2) {
        super(str, i2);
        this.bacKey = bACKeySpec;
    }

    public BACKeySpec getBACKey() {
        return this.bacKey;
    }
}
