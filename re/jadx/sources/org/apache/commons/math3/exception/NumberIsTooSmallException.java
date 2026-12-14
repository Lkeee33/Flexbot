package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

/* JADX INFO: loaded from: classes20.dex */
public class NumberIsTooSmallException extends MathIllegalNumberException {
    private static final long serialVersionUID = -6100997100383932834L;

    public NumberIsTooSmallException(Number number, Integer num, boolean z2) {
        this(z2 ? LocalizedFormats.NUMBER_TOO_SMALL : LocalizedFormats.NUMBER_TOO_SMALL_BOUND_EXCLUDED, number, num);
    }

    public NumberIsTooSmallException(Localizable localizable, Number number, Number number2) {
        super(localizable, number, number2);
    }
}
