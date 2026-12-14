package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: classes15.dex */
public abstract class DataMask {
    private static final DataMask[] DATA_MASKS;

    public static final class DataMask000 extends DataMask {
        private DataMask000() {
            super(0);
        }

        public /* synthetic */ DataMask000(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            return ((i2 + i3) & 1) == 0;
        }
    }

    public static final class DataMask001 extends DataMask {
        private DataMask001() {
            super(0);
        }

        public /* synthetic */ DataMask001(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            return (i2 & 1) == 0;
        }
    }

    public static final class DataMask010 extends DataMask {
        private DataMask010() {
            super(0);
        }

        public /* synthetic */ DataMask010(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            return i3 % 3 == 0;
        }
    }

    public static final class DataMask011 extends DataMask {
        private DataMask011() {
            super(0);
        }

        public /* synthetic */ DataMask011(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            return (i2 + i3) % 3 == 0;
        }
    }

    public static final class DataMask100 extends DataMask {
        private DataMask100() {
            super(0);
        }

        public /* synthetic */ DataMask100(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            return (((i3 / 3) + (i2 / 2)) & 1) == 0;
        }
    }

    public static final class DataMask101 extends DataMask {
        private DataMask101() {
            super(0);
        }

        public /* synthetic */ DataMask101(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            int i4 = i2 * i3;
            return (i4 % 3) + (i4 & 1) == 0;
        }
    }

    public static final class DataMask110 extends DataMask {
        private DataMask110() {
            super(0);
        }

        public /* synthetic */ DataMask110(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            int i4 = i2 * i3;
            return (((i4 % 3) + (i4 & 1)) & 1) == 0;
        }
    }

    public static final class DataMask111 extends DataMask {
        private DataMask111() {
            super(0);
        }

        public /* synthetic */ DataMask111(int i2) {
            this();
        }

        @Override // com.google.zxing.qrcode.decoder.DataMask
        public final boolean isMasked(int i2, int i3) {
            return ((((i2 * i3) % 3) + ((i2 + i3) & 1)) & 1) == 0;
        }
    }

    static {
        int i2 = 0;
        DATA_MASKS = new DataMask[]{new DataMask000(i2), new DataMask001(i2), new DataMask010(i2), new DataMask011(i2), new DataMask100(i2), new DataMask101(i2), new DataMask110(i2), new DataMask111(i2)};
    }

    private DataMask() {
    }

    public /* synthetic */ DataMask(int i2) {
        this();
    }

    public static DataMask forReference(int i2) {
        if (i2 < 0 || i2 > 7) {
            throw new IllegalArgumentException();
        }
        return DATA_MASKS[i2];
    }

    public abstract boolean isMasked(int i2, int i3);
}
