package com.amazon.rabbit.android.motivation.presentation;

import android.content.Context;
import com.amazon.rabbit.android.motivation.data.model.MotivationalScreenType;
import kotlin.Metadata;

/* JADX INFO: compiled from: TransporterMotivationFlowHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\f\u001a\u00020\u000bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/motivation/presentation/TransporterMotivationFlowHelper;", "", "startTransporterMotivation", "", "context", "Landroid/content/Context;", "screenType", "Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;", "shouldExecuteContinueOnDutyTask", "(Landroid/content/Context;Lcom/amazon/rabbit/android/motivation/data/model/MotivationalScreenType;Ljava/lang/Boolean;)Z", "startTransporterMotivationOrItineraryOverview", "", "resetFlowShown", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TransporterMotivationFlowHelper {

    /* JADX INFO: compiled from: TransporterMotivationFlowHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean startTransporterMotivation$default(TransporterMotivationFlowHelper transporterMotivationFlowHelper, Context context, MotivationalScreenType motivationalScreenType, Boolean bool, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startTransporterMotivation");
        }
        if ((i2 & 4) != 0) {
            bool = null;
        }
        return transporterMotivationFlowHelper.startTransporterMotivation(context, motivationalScreenType, bool);
    }

    void resetFlowShown();

    boolean startTransporterMotivation(Context context, MotivationalScreenType screenType, Boolean shouldExecuteContinueOnDutyTask);

    void startTransporterMotivationOrItineraryOverview(Context context, MotivationalScreenType screenType);
}
