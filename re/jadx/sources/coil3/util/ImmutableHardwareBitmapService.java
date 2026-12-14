package coil3.util;

import coil3.size.Size;

/* JADX INFO: compiled from: hardwareBitmaps.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImmutableHardwareBitmapService implements HardwareBitmapService {
    public final boolean allowHardware;

    public ImmutableHardwareBitmapService(boolean z2) {
        this.allowHardware = z2;
    }

    @Override // coil3.util.HardwareBitmapService
    public final boolean allowHardwareMainThread(Size size) {
        return this.allowHardware;
    }

    @Override // coil3.util.HardwareBitmapService
    public final boolean allowHardwareWorkerThread() {
        return this.allowHardware;
    }
}
