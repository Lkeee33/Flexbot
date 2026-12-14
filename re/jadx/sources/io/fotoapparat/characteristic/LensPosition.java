package io.fotoapparat.characteristic;

import kotlin.Metadata;

/* JADX INFO: compiled from: LensPosition.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lio/fotoapparat/characteristic/LensPosition;", "", "<init>", "()V", "Back", "External", "Front", "Lio/fotoapparat/characteristic/LensPosition$Back;", "Lio/fotoapparat/characteristic/LensPosition$Front;", "Lio/fotoapparat/characteristic/LensPosition$External;", "fotoapparat_release"}, k = 1, mv = {1, 4, 0})
public abstract class LensPosition {

    /* JADX INFO: compiled from: LensPosition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/characteristic/LensPosition$Back;", "Lio/fotoapparat/characteristic/LensPosition;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Back extends LensPosition {
        public static final Back INSTANCE = new Back();

        private Back() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: LensPosition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/characteristic/LensPosition$External;", "Lio/fotoapparat/characteristic/LensPosition;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class External extends LensPosition {
        public static final External INSTANCE = new External();

        private External() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: LensPosition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/characteristic/LensPosition$Front;", "Lio/fotoapparat/characteristic/LensPosition;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class Front extends LensPosition {
        public static final Front INSTANCE = new Front();

        private Front() {
            super(0);
        }
    }

    private LensPosition() {
    }

    public /* synthetic */ LensPosition(int i2) {
        this();
    }
}
