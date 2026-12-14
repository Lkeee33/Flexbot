package androidx.profileinstaller;

import android.content.Context;
import com.amplifyframework.api.aws.MultiAuthAppSyncGraphQLOperation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ProfileInstallerInitializer$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ProfileInstallerInitializer$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ProfileInstaller.writeProfile((Context) obj);
                break;
            default:
                ((MultiAuthAppSyncGraphQLOperation) obj).dispatchRequest();
                break;
        }
    }
}
