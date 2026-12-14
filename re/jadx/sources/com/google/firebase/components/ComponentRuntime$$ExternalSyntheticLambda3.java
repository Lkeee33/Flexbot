package com.google.firebase.components;

import androidx.media3.common.util.BackgroundThreadStateHandler;
import com.google.firebase.inject.Provider;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class ComponentRuntime$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ComponentRuntime$$ExternalSyntheticLambda3(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((OptionalProvider) this.f$0).set((Provider) this.f$1);
                break;
            default:
                ((BackgroundThreadStateHandler) this.f$0).lambda$setStateInBackground$2(this.f$1);
                break;
        }
    }
}
