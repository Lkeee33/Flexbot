package coil3.decode;

import kotlin.Metadata;

/* JADX INFO: compiled from: ExifUtils.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ExifData {
    public static final Companion Companion = new Companion(0);
    public static final ExifData NONE = new ExifData(false, 0);
    public final boolean isFlipped;
    public final int rotationDegrees;

    /* JADX INFO: compiled from: ExifUtils.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcoil3/decode/ExifData$Companion;", "", "<init>", "()V", "NONE", "Lcoil3/decode/ExifData;", "coil-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ExifData(boolean z2, int i2) {
        this.isFlipped = z2;
        this.rotationDegrees = i2;
    }
}
