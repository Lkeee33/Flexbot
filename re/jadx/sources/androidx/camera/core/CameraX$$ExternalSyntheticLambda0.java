package androidx.camera.core;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.rabbit.android.accessinformation.flooraccess.FloorAccessView;
import com.amazon.rabbit.android.accessinformation.flooraccess.FloorAccessViewState;
import com.amazonaws.mobileconnectors.remoteconfiguration.ConfigurationSyncCallback;
import com.amazonaws.mobileconnectors.remoteconfiguration.RemoteConfigurationManager;
import org.maplibre.android.offline.OfflineRegion;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CameraX$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ CameraX$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((CameraX) this.f$0).lambda$shutdownInternal$3((CallbackToFutureAdapter.Completer) this.f$1);
                break;
            case 1:
                ((FloorAccessView) this.f$0).initStartScene((FloorAccessViewState.Start) this.f$1);
                break;
            case 2:
                ((RemoteConfigurationManager) this.f$0).lambda$validateAndSyncOnNewThread$0((ConfigurationSyncCallback) this.f$1);
                break;
            default:
                ((OfflineRegion.OfflineRegionUpdateMetadataCallback) this.f$0).onError((String) this.f$1);
                break;
        }
    }
}
