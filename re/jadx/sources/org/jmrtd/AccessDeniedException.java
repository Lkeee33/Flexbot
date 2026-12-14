package org.jmrtd;

import net.sf.scuba.smartcards.CardServiceException;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public class AccessDeniedException extends CardServiceException {
    private static final long serialVersionUID = -7094953658210693249L;
    private final AccessKeySpec bacKey;

    public AccessDeniedException(String str, int i2) {
        this(str, null, i2);
    }

    public AccessDeniedException(String str, AccessKeySpec accessKeySpec, int i2) {
        super(str, i2);
        this.bacKey = accessKeySpec;
    }

    public AccessKeySpec getAccessKey() {
        return this.bacKey;
    }
}
