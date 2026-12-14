package coil3.util;

import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import coil3.size.Size;

/* JADX INFO: compiled from: hardwareBitmaps.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface HardwareBitmapService {
    @MainThread
    boolean allowHardwareMainThread(Size size);

    @WorkerThread
    boolean allowHardwareWorkerThread();
}
