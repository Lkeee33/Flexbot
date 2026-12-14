package com.amazon.rabbit.android.data.manager;

import com.amazon.rabbit.android.presentation.workhour.WorkHoursExceededFragment;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ImageDownloadManagerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ImageDownloadManagerImpl$$ExternalSyntheticLambda2(Object obj, Object obj2, int i2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ImageDownloadManagerImpl.areImagesAvailable$lambda$0((List) this.f$0, (ImageStatusAvailableListener) this.f$1, (ImageDownloadManagerImpl) this.f$2);
                break;
            default:
                WorkHoursExceededFragment.AnonymousClass1.onCompletion$lambda$0((WorkHoursExceededFragment.AnonymousClass1) this.f$0, (WorkHoursExceededFragment) this.f$1, this.f$2);
                break;
        }
    }
}
