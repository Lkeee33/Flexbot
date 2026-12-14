package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.LocalizedFormats;

/* JADX INFO: loaded from: classes20.dex */
public final class NotPositiveException extends NumberIsTooSmallException {
    private static final long serialVersionUID = -2250556892093726375L;

    public NotPositiveException(Long l2) {
        super((Number) l2, MathIllegalNumberException.INTEGER_ZERO, true);
    }

    public NotPositiveException(LocalizedFormats localizedFormats, Integer num) {
        super(localizedFormats, num, MathIllegalNumberException.INTEGER_ZERO);
    }
}
