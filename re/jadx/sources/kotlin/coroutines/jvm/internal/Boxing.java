package kotlin.coroutines.jvm.internal;

/* JADX INFO: compiled from: boxing.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class Boxing {
    public static final Boolean boxBoolean(boolean z2) {
        return Boolean.valueOf(z2);
    }

    public static final Byte boxByte(byte b2) {
        return Byte.valueOf(b2);
    }

    public static final Character boxChar(char c2) {
        return new Character(c2);
    }

    public static final Double boxDouble(double d2) {
        return new Double(d2);
    }

    public static final Float boxFloat(float f2) {
        return new Float(f2);
    }

    public static final Integer boxInt(int i2) {
        return new Integer(i2);
    }

    public static final Long boxLong(long j2) {
        return new Long(j2);
    }

    public static final Short boxShort(short s2) {
        return new Short(s2);
    }
}
