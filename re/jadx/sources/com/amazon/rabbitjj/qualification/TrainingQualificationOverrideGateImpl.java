package com.amazon.rabbitjj.qualification;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.maps.engagement.fragment.HoursSheetFragment$$ExternalSyntheticLambda3;
import com.amazon.rabbit.android.flavor.AppFlavor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrainingQualificationOverrideGate.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbitjj/qualification/TrainingQualificationOverrideGateImpl;", "Lcom/amazon/rabbitjj/qualification/TrainingQualificationOverrideGate;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "appFlavor", "Lcom/amazon/rabbit/android/flavor/AppFlavor;", "<init>", "(Landroid/app/Application;Lcom/amazon/rabbit/android/flavor/AppFlavor;)V", "isSupportedBuild", "", "()Z", "isSupportedBuild$delegate", "Lkotlin/Lazy;", "isEnabled", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrainingQualificationOverrideGateImpl implements TrainingQualificationOverrideGate {
    private final AppFlavor appFlavor;
    private final Application application;

    /* JADX INFO: renamed from: isSupportedBuild$delegate, reason: from kotlin metadata */
    private final Lazy isSupportedBuild;

    public TrainingQualificationOverrideGateImpl(Application application, AppFlavor appFlavor) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appFlavor, "appFlavor");
        this.application = application;
        this.appFlavor = appFlavor;
        this.isSupportedBuild = LazyKt.lazy(new HoursSheetFragment$$ExternalSyntheticLambda3(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSupportedBuild_delegate$lambda$0(TrainingQualificationOverrideGateImpl trainingQualificationOverrideGateImpl) {
        return (trainingQualificationOverrideGateImpl.application.getApplicationInfo().flags & 2) != 0;
    }

    @Override // com.amazon.rabbitjj.qualification.TrainingQualificationOverrideGate
    public boolean isEnabled() {
        return isSupportedBuild() && !this.appFlavor.isProdFlavor();
    }

    @Override // com.amazon.rabbitjj.qualification.TrainingQualificationOverrideGate
    public boolean isSupportedBuild() {
        return ((Boolean) this.isSupportedBuild.getValue()).booleanValue();
    }
}
