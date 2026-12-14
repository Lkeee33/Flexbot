package com.google.zxing.datamatrix.encoder;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.zxing.Dimension;

/* JADX INFO: loaded from: classes15.dex */
public class SymbolInfo {
    static final SymbolInfo[] PROD_SYMBOLS;
    private static SymbolInfo[] symbols;
    public final int dataCapacity;
    public final int dataRegions;
    public final int errorCodewords;
    public final int matrixHeight;
    public final int matrixWidth;
    public final boolean rectangular;
    public final int rsBlockData;
    public final int rsBlockError;

    static {
        SymbolInfo[] symbolInfoArr = {new SymbolInfo(3, 5, 8, 8, 1, 3, 5, false), new SymbolInfo(5, 7, 10, 10, 1, 5, 7, false), new SymbolInfo(5, 7, 16, 6, 1, 5, 7, true), new SymbolInfo(8, 10, 12, 12, 1, 8, 10, false), new SymbolInfo(10, 11, 14, 6, 2, 10, 11, true), new SymbolInfo(12, 12, 14, 14, 1, 12, 12, false), new SymbolInfo(16, 14, 24, 10, 1, 16, 14, true), new SymbolInfo(18, 14, 16, 16, 1, 18, 14, false), new SymbolInfo(22, 18, 18, 18, 1, 22, 18, false), new SymbolInfo(22, 18, 16, 10, 2, 22, 18, true), new SymbolInfo(30, 20, 20, 20, 1, 30, 20, false), new SymbolInfo(32, 24, 16, 14, 2, 32, 24, true), new SymbolInfo(36, 24, 22, 22, 1, 36, 24, false), new SymbolInfo(44, 28, 24, 24, 1, 44, 28, false), new SymbolInfo(49, 28, 22, 14, 2, 49, 28, true), new SymbolInfo(62, 36, 14, 14, 4, 62, 36, false), new SymbolInfo(86, 42, 16, 16, 4, 86, 42, false), new SymbolInfo(114, 48, 18, 18, 4, 114, 48, false), new SymbolInfo(144, 56, 20, 20, 4, 144, 56, false), new SymbolInfo(174, 68, 22, 22, 4, 174, 68, false), new SymbolInfo(204, 84, 24, 24, 4, 102, 42, false), new SymbolInfo(ErrorCode.TE_REJECT_INSTANTOFFER_NOT_AVAILABLE, 112, 14, 14, 16, 140, 56, false), new SymbolInfo(368, 144, 16, 16, 16, 92, 36, false), new SymbolInfo(456, 192, 18, 18, 16, 114, 48, false), new SymbolInfo(576, 224, 20, 20, 16, 144, 56, false), new SymbolInfo(696, ErrorCode.TE_INSTANT_OFFER_EXPIRED, 22, 22, 16, 174, 68, false), new SymbolInfo(816, 336, 24, 24, 16, 136, 56, false), new SymbolInfo(1050, 408, 18, 18, 36, 175, 68, false), new SymbolInfo(1304, 496, 20, 20, 36, 163, 62, false), new DataMatrixSymbolInfo144()};
        PROD_SYMBOLS = symbolInfoArr;
        symbols = symbolInfoArr;
    }

    public SymbolInfo(int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
        this.rectangular = z2;
        this.dataCapacity = i2;
        this.errorCodewords = i3;
        this.matrixWidth = i4;
        this.matrixHeight = i5;
        this.dataRegions = i6;
        this.rsBlockData = i7;
        this.rsBlockError = i8;
    }

    public static SymbolInfo lookup(int i2) {
        return lookup(i2, SymbolShapeHint.FORCE_NONE, true);
    }

    public static SymbolInfo lookup(int i2, SymbolShapeHint symbolShapeHint) {
        return lookup(i2, symbolShapeHint, true);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0051 A[SYNTHETIC] */
    public static SymbolInfo lookup(int i2, SymbolShapeHint symbolShapeHint, Dimension dimension, Dimension dimension2, boolean z2) {
        for (SymbolInfo symbolInfo : symbols) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !symbolInfo.rectangular) && (symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || symbolInfo.rectangular)) {
                if (dimension == null) {
                    if (dimension2 == null) {
                        if (i2 <= symbolInfo.dataCapacity) {
                            return symbolInfo;
                        }
                    } else if (symbolInfo.getSymbolWidth() <= 0) {
                        if ((symbolInfo.getVerticalDataRegions() * 2) + (symbolInfo.getVerticalDataRegions() * symbolInfo.matrixHeight) > 0) {
                            continue;
                        } else if (i2 <= symbolInfo.dataCapacity) {
                            return symbolInfo;
                        }
                    } else {
                        continue;
                    }
                } else if (symbolInfo.getSymbolWidth() >= 0) {
                    if ((symbolInfo.getVerticalDataRegions() * 2) + (symbolInfo.getVerticalDataRegions() * symbolInfo.matrixHeight) < 0) {
                        continue;
                    } else if (dimension2 == null) {
                        if (i2 <= symbolInfo.dataCapacity) {
                            return symbolInfo;
                        }
                    } else if (symbolInfo.getSymbolWidth() <= 0) {
                        if ((symbolInfo.getVerticalDataRegions() * 2) + (symbolInfo.getVerticalDataRegions() * symbolInfo.matrixHeight) > 0) {
                            continue;
                        } else if (i2 <= symbolInfo.dataCapacity) {
                            return symbolInfo;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z2) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Can't find a symbol arrangement that matches the message. Data codewords: "));
        }
        return null;
    }

    private static SymbolInfo lookup(int i2, SymbolShapeHint symbolShapeHint, boolean z2) {
        return lookup(i2, symbolShapeHint, null, null, z2);
    }

    public static SymbolInfo lookup(int i2, boolean z2, boolean z3) {
        return lookup(i2, z2 ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z3);
    }

    public static void overrideSymbolSet(SymbolInfo[] symbolInfoArr) {
        symbols = symbolInfoArr;
    }

    public int getDataLengthForInterleavedBlock(int i2) {
        return this.rsBlockData;
    }

    public final int getHorizontalDataRegions() {
        int i2 = this.dataRegions;
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2 && i2 != 4) {
                if (i2 == 16) {
                    return 4;
                }
                if (i2 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i3;
    }

    public int getInterleavedBlockCount() {
        return this.dataCapacity / this.rsBlockData;
    }

    public final int getSymbolWidth() {
        return (getHorizontalDataRegions() * 2) + (getHorizontalDataRegions() * this.matrixWidth);
    }

    public final int getVerticalDataRegions() {
        int i2 = this.dataRegions;
        if (i2 == 1 || i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.rectangular ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        int i2 = this.matrixWidth;
        sb.append(i2);
        sb.append('x');
        int i3 = this.matrixHeight;
        sb.append(i3);
        sb.append(", symbol size ");
        sb.append(getSymbolWidth());
        sb.append('x');
        sb.append((getVerticalDataRegions() * 2) + (getVerticalDataRegions() * i3));
        sb.append(", symbol data size ");
        sb.append(getHorizontalDataRegions() * i2);
        sb.append('x');
        sb.append(getVerticalDataRegions() * i3);
        sb.append(", codewords ");
        sb.append(this.dataCapacity);
        sb.append('+');
        sb.append(this.errorCodewords);
        return sb.toString();
    }
}
