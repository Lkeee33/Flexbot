package androidx.camera.core;

import androidx.room.QueryInterceptorDatabase;
import com.amazon.rabbit.android.presentation.scan.ItineraryListSearchBaseFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Preview$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Preview$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((Preview.SurfaceProvider) this.f$0).onSurfaceRequested((SurfaceRequest) this.f$1);
                break;
            case 1:
                QueryInterceptorDatabase.query$lambda$6((QueryInterceptorDatabase) this.f$0, (String) this.f$1);
                break;
            default:
                ((ItineraryListSearchBaseFragment) this.f$0).lambda$recordScanEvidenceIfEnabled$0((String) this.f$1);
                break;
        }
    }
}
