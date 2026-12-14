package io.fotoapparat.parameter;

import kotlin.Metadata;

/* JADX INFO: compiled from: FocusMode.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lio/fotoapparat/parameter/FocusMode;", "Lio/fotoapparat/parameter/Parameter;", "()V", "Auto", "ContinuousFocusPicture", "ContinuousFocusVideo", "Edof", "Fixed", "Infinity", "Macro", "Lio/fotoapparat/parameter/FocusMode$Fixed;", "Lio/fotoapparat/parameter/FocusMode$Infinity;", "Lio/fotoapparat/parameter/FocusMode$Macro;", "Lio/fotoapparat/parameter/FocusMode$Auto;", "Lio/fotoapparat/parameter/FocusMode$ContinuousFocusPicture;", "Lio/fotoapparat/parameter/FocusMode$ContinuousFocusVideo;", "Lio/fotoapparat/parameter/FocusMode$Edof;", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
public abstract class FocusMode implements Parameter {

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$Auto;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Auto extends FocusMode {
        public static final Auto INSTANCE = new Auto();

        private Auto() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$ContinuousFocusPicture;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class ContinuousFocusPicture extends FocusMode {
        public static final ContinuousFocusPicture INSTANCE = new ContinuousFocusPicture();

        private ContinuousFocusPicture() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$ContinuousFocusVideo;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class ContinuousFocusVideo extends FocusMode {
        public static final ContinuousFocusVideo INSTANCE = new ContinuousFocusVideo();

        private ContinuousFocusVideo() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$Edof;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Edof extends FocusMode {
        public static final Edof INSTANCE = new Edof();

        private Edof() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$Fixed;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Fixed extends FocusMode {
        public static final Fixed INSTANCE = new Fixed();

        private Fixed() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$Infinity;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Infinity extends FocusMode {
        public static final Infinity INSTANCE = new Infinity();

        private Infinity() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: FocusMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/FocusMode$Macro;", "Lio/fotoapparat/parameter/FocusMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Macro extends FocusMode {
        public static final Macro INSTANCE = new Macro();

        private Macro() {
            super(0);
        }
    }

    private FocusMode() {
    }

    public /* synthetic */ FocusMode(int i2) {
        this();
    }
}
