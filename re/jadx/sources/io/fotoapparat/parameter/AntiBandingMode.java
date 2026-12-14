package io.fotoapparat.parameter;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: AntiBandingMode.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lio/fotoapparat/parameter/AntiBandingMode;", "Lio/fotoapparat/parameter/Parameter;", "()V", "Auto", "HZ50", "HZ60", StandardDeliveryMetrics.NONE, "Lio/fotoapparat/parameter/AntiBandingMode$Auto;", "Lio/fotoapparat/parameter/AntiBandingMode$HZ50;", "Lio/fotoapparat/parameter/AntiBandingMode$HZ60;", "Lio/fotoapparat/parameter/AntiBandingMode$None;", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
public abstract class AntiBandingMode implements Parameter {

    /* JADX INFO: compiled from: AntiBandingMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/AntiBandingMode$Auto;", "Lio/fotoapparat/parameter/AntiBandingMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Auto extends AntiBandingMode {
        public static final Auto INSTANCE = new Auto();

        private Auto() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: AntiBandingMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/AntiBandingMode$HZ50;", "Lio/fotoapparat/parameter/AntiBandingMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class HZ50 extends AntiBandingMode {
        public static final HZ50 INSTANCE = new HZ50();

        private HZ50() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: AntiBandingMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/AntiBandingMode$HZ60;", "Lio/fotoapparat/parameter/AntiBandingMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class HZ60 extends AntiBandingMode {
        public static final HZ60 INSTANCE = new HZ60();

        private HZ60() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: AntiBandingMode.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/AntiBandingMode$None;", "Lio/fotoapparat/parameter/AntiBandingMode;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class None extends AntiBandingMode {
        public static final None INSTANCE = new None();

        private None() {
            super(0);
        }
    }

    private AntiBandingMode() {
    }

    public /* synthetic */ AntiBandingMode(int i2) {
        this();
    }
}
