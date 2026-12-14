package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.LocalizedFormats;

/* JADX INFO: loaded from: classes20.dex */
public final class NumberIsTooLargeException extends MathIllegalNumberException {
    private static final long serialVersionUID = 4330003017885151975L;

    public NumberIsTooLargeException(LocalizedFormats localizedFormats, Integer num, Integer num2) {
        super(localizedFormats, num, num2);
    }
}
