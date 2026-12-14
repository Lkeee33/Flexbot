package io.fotoapparat.hardware.orientation;

import kotlin.Metadata;

/* JADX INFO: compiled from: Orientation.kt */
/* JADX INFO: loaded from: classes19.dex */
public abstract class Orientation {
    public final int degrees;

    /* JADX INFO: compiled from: Orientation.kt */
    public static abstract class Horizontal extends Orientation {

        /* JADX INFO: compiled from: Orientation.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/hardware/orientation/Orientation$Horizontal$Landscape;", "Lio/fotoapparat/hardware/orientation/Orientation$Horizontal;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
        public static final class Landscape extends Horizontal {
            public static final Landscape INSTANCE = new Landscape();

            private Landscape() {
                super(90);
            }
        }

        /* JADX INFO: compiled from: Orientation.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/hardware/orientation/Orientation$Horizontal$ReverseLandscape;", "Lio/fotoapparat/hardware/orientation/Orientation$Horizontal;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
        public static final class ReverseLandscape extends Horizontal {
            public static final ReverseLandscape INSTANCE = new ReverseLandscape();

            private ReverseLandscape() {
                super(270);
            }
        }
    }

    /* JADX INFO: compiled from: Orientation.kt */
    public static abstract class Vertical extends Orientation {

        /* JADX INFO: compiled from: Orientation.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/hardware/orientation/Orientation$Vertical$Portrait;", "Lio/fotoapparat/hardware/orientation/Orientation$Vertical;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
        public static final class Portrait extends Vertical {
            public static final Portrait INSTANCE = new Portrait();

            private Portrait() {
                super(0);
            }
        }

        /* JADX INFO: compiled from: Orientation.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/hardware/orientation/Orientation$Vertical$ReversePortrait;", "Lio/fotoapparat/hardware/orientation/Orientation$Vertical;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
        public static final class ReversePortrait extends Vertical {
            public static final ReversePortrait INSTANCE = new ReversePortrait();

            private ReversePortrait() {
                super(180);
            }
        }
    }

    public Orientation(int i2) {
        this.degrees = i2;
    }
}
