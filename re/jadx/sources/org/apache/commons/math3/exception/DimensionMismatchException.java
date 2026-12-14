package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.LocalizedFormats;

/* JADX INFO: loaded from: classes20.dex */
public final class DimensionMismatchException extends MathIllegalNumberException {
    private static final long serialVersionUID = -8415396756375798143L;

    public DimensionMismatchException(int i2, int i3) {
        this(LocalizedFormats.DIMENSIONS_MISMATCH_SIMPLE, i2, i3);
    }

    public DimensionMismatchException(LocalizedFormats localizedFormats, int i2, int i3) {
        super(localizedFormats, Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
