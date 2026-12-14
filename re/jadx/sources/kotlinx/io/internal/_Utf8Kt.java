package kotlinx.io.internal;

import com.google.common.base.Ascii;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: -Utf8.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class _Utf8Kt {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final String commonToUtf8String(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = i2;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (i9 < 0 || i3 > bArr.length || i9 > i3) {
            StringBuilder sb = new StringBuilder("size=");
            MetricSchema$$ExternalSyntheticOutline1.m(bArr.length, i9, " beginIndex=", " endIndex=", sb);
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        char[] cArr = new char[i3 - i9];
        int i10 = 0;
        while (i9 < i3) {
            byte b2 = bArr[i9];
            if (b2 >= 0) {
                i4 = i10 + 1;
                cArr[i10] = (char) b2;
                i9++;
                while (i9 < i3) {
                    byte b3 = bArr[i9];
                    if (b3 < 0) {
                        break;
                    }
                    i9++;
                    cArr[i4] = (char) b3;
                    i4++;
                }
                Unit unit = Unit.INSTANCE;
            } else if ((b2 >> 5) == -2) {
                int i11 = i9 + 1;
                if (i3 <= i11) {
                    i4 = i10 + 1;
                    cArr[i10] = (char) 65533;
                } else {
                    byte b4 = bArr[i11];
                    if ((b4 & 192) == 128) {
                        int i12 = (b2 << 6) ^ (b4 ^ 3968);
                        if (i12 < 128) {
                            i4 = i10 + 1;
                            cArr[i10] = (char) 65533;
                        } else {
                            i4 = i10 + 1;
                            cArr[i10] = (char) i12;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        i9 += i5;
                    } else {
                        i4 = i10 + 1;
                        cArr[i10] = (char) 65533;
                    }
                }
                Unit unit3 = Unit.INSTANCE;
                i9 += i5;
            } else if ((b2 >> 4) == -2) {
                int i13 = i9 + 2;
                if (i3 <= i13) {
                    i4 = i10 + 1;
                    cArr[i10] = (char) 65533;
                    Unit unit4 = Unit.INSTANCE;
                    int i14 = i9 + 1;
                    i5 = (i3 <= i14 || (bArr[i14] & 192) != 128) ? 1 : 2;
                } else {
                    byte b5 = bArr[i9 + 1];
                    if ((b5 & 192) == 128) {
                        byte b6 = bArr[i13];
                        if ((b6 & 192) == 128) {
                            int i15 = (b2 << 12) ^ ((b6 ^ (-123008)) ^ (b5 << 6));
                            if (i15 < 2048) {
                                i4 = i10 + 1;
                                cArr[i10] = (char) 65533;
                            } else if (55296 > i15 || i15 >= 57344) {
                                i4 = i10 + 1;
                                cArr[i10] = (char) i15;
                            } else {
                                i4 = i10 + 1;
                                cArr[i10] = (char) 65533;
                            }
                            Unit unit5 = Unit.INSTANCE;
                            i5 = 3;
                        } else {
                            i4 = i10 + 1;
                            cArr[i10] = (char) 65533;
                            Unit unit6 = Unit.INSTANCE;
                        }
                    } else {
                        i4 = i10 + 1;
                        cArr[i10] = (char) 65533;
                        Unit unit7 = Unit.INSTANCE;
                    }
                }
                i9 += i5;
            } else {
                if ((b2 >> 3) == -2) {
                    int i16 = i9 + 3;
                    if (i3 <= i16) {
                        i6 = i10 + 1;
                        cArr[i10] = 65533;
                        Unit unit8 = Unit.INSTANCE;
                        int i17 = i9 + 1;
                        if (i3 <= i17 || (bArr[i17] & 192) != 128) {
                            i8 = 1;
                        } else {
                            int i18 = i9 + 2;
                            i8 = (i3 <= i18 || (bArr[i18] & 192) != 128) ? 2 : 3;
                        }
                    } else {
                        byte b7 = bArr[i9 + 1];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i9 + 2];
                            if ((b8 & 192) == 128) {
                                byte b9 = bArr[i16];
                                if ((b9 & 192) == 128) {
                                    int i19 = (b2 << Ascii.DC2) ^ (((b9 ^ 3678080) ^ (b8 << 6)) ^ (b7 << 12));
                                    if (i19 > 1114111) {
                                        i6 = i10 + 1;
                                        cArr[i10] = 65533;
                                    } else {
                                        if ((55296 > i19 || i19 >= 57344) && i19 >= 65536) {
                                            if (i19 != 65533) {
                                                cArr[i10] = (char) ((i19 >>> 10) + 55232);
                                                i7 = i10 + 2;
                                                cArr[i10 + 1] = (char) ((i19 & 1023) + 56320);
                                            } else {
                                                cArr[i10] = 65533;
                                                i7 = i10 + 1;
                                            }
                                            Unit unit9 = Unit.INSTANCE;
                                            i6 = i7;
                                        } else {
                                            i6 = i10 + 1;
                                            cArr[i10] = 65533;
                                        }
                                        i8 = 4;
                                    }
                                    Unit unit10 = Unit.INSTANCE;
                                    i8 = 4;
                                } else {
                                    i6 = i10 + 1;
                                    cArr[i10] = 65533;
                                    Unit unit11 = Unit.INSTANCE;
                                }
                            } else {
                                i6 = i10 + 1;
                                cArr[i10] = 65533;
                                Unit unit12 = Unit.INSTANCE;
                            }
                        } else {
                            i6 = i10 + 1;
                            cArr[i10] = 65533;
                            Unit unit13 = Unit.INSTANCE;
                            i8 = 1;
                        }
                    }
                    i9 += i8;
                } else {
                    i6 = i10 + 1;
                    cArr[i10] = 65533;
                    i9++;
                }
                i10 = i6;
            }
            i10 = i4;
        }
        return StringsKt__StringsJVMKt.concatToString(cArr, 0, i10);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = bArr.length;
        }
        return commonToUtf8String(bArr, i2, i3);
    }

    public static final boolean isIsoControl(int i2) {
        if (i2 < 0 || i2 >= 32) {
            return 127 <= i2 && i2 < 160;
        }
        return true;
    }

    public static final boolean isUtf8Continuation(byte b2) {
        return (b2 & 192) == 128;
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i2, int i3, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i4 = i2 + 1;
        if (i3 <= i4) {
            yield.invoke(65533);
            return 1;
        }
        byte b2 = bArr[i2];
        byte b3 = bArr[i4];
        if ((b3 & 192) != 128) {
            yield.invoke(65533);
            return 1;
        }
        int i5 = (b3 ^ 3968) ^ (b2 << 6);
        if (i5 < 128) {
            yield.invoke(65533);
            return 2;
        }
        yield.invoke(Integer.valueOf(i5));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i2, int i3, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i4 = i2 + 2;
        if (i3 <= i4) {
            yield.invoke(65533);
            int i5 = i2 + 1;
            return (i3 <= i5 || (bArr[i5] & 192) != 128) ? 1 : 2;
        }
        byte b2 = bArr[i2];
        byte b3 = bArr[i2 + 1];
        if ((b3 & 192) != 128) {
            yield.invoke(65533);
            return 1;
        }
        byte b4 = bArr[i4];
        if ((b4 & 192) != 128) {
            yield.invoke(65533);
            return 2;
        }
        int i6 = ((b4 ^ (-123008)) ^ (b3 << 6)) ^ (b2 << 12);
        if (i6 < 2048) {
            yield.invoke(65533);
            return 3;
        }
        if (55296 > i6 || i6 >= 57344) {
            yield.invoke(Integer.valueOf(i6));
            return 3;
        }
        yield.invoke(65533);
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i2, int i3, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        int i4 = i2 + 3;
        if (i3 <= i4) {
            yield.invoke(65533);
            int i5 = i2 + 1;
            if (i3 <= i5 || (bArr[i5] & 192) != 128) {
                return 1;
            }
            int i6 = i2 + 2;
            return (i3 <= i6 || (bArr[i6] & 192) != 128) ? 2 : 3;
        }
        byte b2 = bArr[i2];
        byte b3 = bArr[i2 + 1];
        if ((b3 & 192) != 128) {
            yield.invoke(65533);
            return 1;
        }
        byte b4 = bArr[i2 + 2];
        if ((b4 & 192) != 128) {
            yield.invoke(65533);
            return 2;
        }
        byte b5 = bArr[i4];
        if ((b5 & 192) != 128) {
            yield.invoke(65533);
            return 3;
        }
        int i7 = (((b5 ^ 3678080) ^ (b4 << 6)) ^ (b3 << 12)) ^ (b2 << Ascii.DC2);
        if (i7 > 1114111) {
            yield.invoke(65533);
            return 4;
        }
        if (55296 <= i7 && i7 < 57344) {
            yield.invoke(65533);
            return 4;
        }
        if (i7 < 65536) {
            yield.invoke(65533);
            return 4;
        }
        yield.invoke(Integer.valueOf(i7));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    public static final void processUtf16Chars(byte[] bArr, int i2, int i3, Function1<? super Character, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        while (i2 < i3) {
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                yield.invoke(Character.valueOf((char) b2));
                i2++;
                while (i2 < i3) {
                    byte b3 = bArr[i2];
                    if (b3 < 0) {
                        break;
                    }
                    i2++;
                    yield.invoke(Character.valueOf((char) b3));
                }
            } else {
                int i4 = 2;
                if ((b2 >> 5) == -2) {
                    int i5 = i2 + 1;
                    if (i3 > i5) {
                        byte b4 = bArr[i5];
                        if ((b4 & 192) == 128) {
                            int i6 = (b2 << 6) ^ (b4 ^ 3968);
                            yield.invoke(Character.valueOf(i6 < 128 ? (char) 65533 : (char) i6));
                            Unit unit = Unit.INSTANCE;
                        }
                        i2 += i4;
                    }
                    yield.invoke(Character.valueOf((char) 65533));
                    Unit unit2 = Unit.INSTANCE;
                    i4 = 1;
                    i2 += i4;
                } else if ((b2 >> 4) == -2) {
                    int i7 = i2 + 2;
                    if (i3 <= i7) {
                        yield.invoke(Character.valueOf((char) 65533));
                        Unit unit3 = Unit.INSTANCE;
                        int i8 = i2 + 1;
                        if (i3 <= i8 || (bArr[i8] & 192) != 128) {
                            i4 = 1;
                        }
                    } else {
                        byte b5 = bArr[i2 + 1];
                        if ((b5 & 192) == 128) {
                            byte b6 = bArr[i7];
                            if ((b6 & 192) == 128) {
                                int i9 = (b2 << 12) ^ ((b6 ^ (-123008)) ^ (b5 << 6));
                                yield.invoke(Character.valueOf((i9 >= 2048 && (55296 > i9 || i9 >= 57344)) ? (char) i9 : (char) 65533));
                                Unit unit4 = Unit.INSTANCE;
                                i4 = 3;
                            } else {
                                yield.invoke(Character.valueOf((char) 65533));
                                Unit unit5 = Unit.INSTANCE;
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) 65533));
                            Unit unit6 = Unit.INSTANCE;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else if ((b2 >> 3) == -2) {
                    int i10 = i2 + 3;
                    if (i3 <= i10) {
                        yield.invoke((char) 65533);
                        Unit unit7 = Unit.INSTANCE;
                        int i11 = i2 + 1;
                        if (i3 <= i11 || (bArr[i11] & 192) != 128) {
                            i4 = 1;
                        } else {
                            int i12 = i2 + 2;
                            if (i3 > i12 && (bArr[i12] & 192) == 128) {
                                i4 = 3;
                            }
                        }
                    } else {
                        byte b7 = bArr[i2 + 1];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i2 + 2];
                            if ((b8 & 192) == 128) {
                                byte b9 = bArr[i10];
                                if ((b9 & 192) == 128) {
                                    int i13 = (b2 << Ascii.DC2) ^ (((b9 ^ 3678080) ^ (b8 << 6)) ^ (b7 << 12));
                                    if (i13 <= 1114111 && ((55296 > i13 || i13 >= 57344) && i13 >= 65536 && i13 != 65533)) {
                                        yield.invoke(Character.valueOf((char) ((i13 >>> 10) + 55232)));
                                        yield.invoke(Character.valueOf((char) ((i13 & 1023) + 56320)));
                                    } else {
                                        yield.invoke((char) 65533);
                                    }
                                    Unit unit8 = Unit.INSTANCE;
                                    i4 = 4;
                                } else {
                                    yield.invoke((char) 65533);
                                    Unit unit9 = Unit.INSTANCE;
                                    i4 = 3;
                                }
                            } else {
                                yield.invoke((char) 65533);
                                Unit unit10 = Unit.INSTANCE;
                            }
                        } else {
                            yield.invoke((char) 65533);
                            Unit unit11 = Unit.INSTANCE;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else {
                    yield.invoke((char) 65533);
                    i2++;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    public static final void processUtf8CodePoints(byte[] bArr, int i2, int i3, Function1<? super Integer, Unit> yield) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(yield, "yield");
        while (i2 < i3) {
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                yield.invoke(Integer.valueOf(b2));
                i2++;
                while (i2 < i3) {
                    byte b3 = bArr[i2];
                    if (b3 < 0) {
                        break;
                    }
                    i2++;
                    yield.invoke(Integer.valueOf(b3));
                }
            } else {
                int i4 = 2;
                if ((b2 >> 5) == -2) {
                    int i5 = i2 + 1;
                    if (i3 > i5) {
                        byte b4 = bArr[i5];
                        if ((b4 & 192) == 128) {
                            int i6 = (b2 << 6) ^ (b4 ^ 3968);
                            if (i6 < 128) {
                                yield.invoke(65533);
                            } else {
                                yield.invoke(Integer.valueOf(i6));
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        i2 += i4;
                    }
                    yield.invoke(65533);
                    Unit unit2 = Unit.INSTANCE;
                    i4 = 1;
                    i2 += i4;
                } else if ((b2 >> 4) == -2) {
                    int i7 = i2 + 2;
                    if (i3 <= i7) {
                        yield.invoke(65533);
                        Unit unit3 = Unit.INSTANCE;
                        int i8 = i2 + 1;
                        if (i3 <= i8 || (bArr[i8] & 192) != 128) {
                            i4 = 1;
                        }
                    } else {
                        byte b5 = bArr[i2 + 1];
                        if ((b5 & 192) == 128) {
                            byte b6 = bArr[i7];
                            if ((b6 & 192) == 128) {
                                int i9 = (b2 << 12) ^ ((b6 ^ (-123008)) ^ (b5 << 6));
                                if (i9 >= 2048 && (55296 > i9 || i9 >= 57344)) {
                                    yield.invoke(Integer.valueOf(i9));
                                } else {
                                    yield.invoke(65533);
                                }
                                Unit unit4 = Unit.INSTANCE;
                                i4 = 3;
                            } else {
                                yield.invoke(65533);
                                Unit unit5 = Unit.INSTANCE;
                            }
                        } else {
                            yield.invoke(65533);
                            Unit unit6 = Unit.INSTANCE;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else if ((b2 >> 3) == -2) {
                    int i10 = i2 + 3;
                    if (i3 <= i10) {
                        yield.invoke(65533);
                        Unit unit7 = Unit.INSTANCE;
                        int i11 = i2 + 1;
                        if (i3 <= i11 || (bArr[i11] & 192) != 128) {
                            i4 = 1;
                        } else {
                            int i12 = i2 + 2;
                            if (i3 > i12 && (bArr[i12] & 192) == 128) {
                                i4 = 3;
                            }
                        }
                    } else {
                        byte b7 = bArr[i2 + 1];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i2 + 2];
                            if ((b8 & 192) == 128) {
                                byte b9 = bArr[i10];
                                if ((b9 & 192) == 128) {
                                    int i13 = (b2 << Ascii.DC2) ^ (((b9 ^ 3678080) ^ (b8 << 6)) ^ (b7 << 12));
                                    if (i13 <= 1114111 && ((55296 > i13 || i13 >= 57344) && i13 >= 65536)) {
                                        yield.invoke(Integer.valueOf(i13));
                                    } else {
                                        yield.invoke(65533);
                                    }
                                    Unit unit8 = Unit.INSTANCE;
                                    i4 = 4;
                                } else {
                                    yield.invoke(65533);
                                    Unit unit9 = Unit.INSTANCE;
                                    i4 = 3;
                                }
                            } else {
                                yield.invoke(65533);
                                Unit unit10 = Unit.INSTANCE;
                            }
                        } else {
                            yield.invoke(65533);
                            Unit unit11 = Unit.INSTANCE;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else {
                    yield.invoke(65533);
                    i2++;
                }
            }
        }
    }
}
