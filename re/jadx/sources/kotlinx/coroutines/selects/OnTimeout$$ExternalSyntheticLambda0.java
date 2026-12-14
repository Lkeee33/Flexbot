package kotlinx.coroutines.selects;

import com.amazon.rabbit.android.accessinformation.flooraccess.FloorAccessView;
import com.amazon.rabbit.android.accessinformation.flooraccess.FloorAccessViewState;
import com.amazon.rabbit.android.motivation.view.ElementSpacerView;
import org.maplibre.android.snapshotter.MapSnapshot;
import org.maplibre.android.snapshotter.MapSnapshotter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class OnTimeout$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ OnTimeout$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OnTimeout.register$lambda$0((SelectInstance) this.f$0, (OnTimeout) this.f$1);
                break;
            case 1:
                ((FloorAccessView) this.f$0).initSearchScene((FloorAccessViewState.Search) this.f$1);
                break;
            case 2:
                ElementSpacerView.AnonymousClass1.onGlobalLayout$lambda$0((ElementSpacerView.AnonymousClass1) this.f$0, (ElementSpacerView) this.f$1);
                break;
            default:
                MapSnapshotter.onSnapshotReady$lambda$1((MapSnapshotter) this.f$0, (MapSnapshot) this.f$1);
                break;
        }
    }
}
