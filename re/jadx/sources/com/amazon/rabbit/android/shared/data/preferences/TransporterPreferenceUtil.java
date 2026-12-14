package com.amazon.rabbit.android.shared.data.preferences;

import androidx.compose.runtime.internal.StabilityInferred;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterPreferenceUtil.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/shared/data/preferences/TransporterPreferenceUtil;", "", "transporterPreferences", "Lcom/amazon/rabbit/android/shared/data/preferences/TransporterPreferences;", "<init>", "(Lcom/amazon/rabbit/android/shared/data/preferences/TransporterPreferences;)V", "setSkipStopsDialogTransporterPreference", "", "showSkipStopsDialog", "", "getSkipStopsDialogTransporterPreference", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TransporterPreferenceUtil {
    public static final int $stable = 8;
    private final TransporterPreferences transporterPreferences;

    @Inject
    public TransporterPreferenceUtil(TransporterPreferences transporterPreferences) {
        Intrinsics.checkNotNullParameter(transporterPreferences, "transporterPreferences");
        this.transporterPreferences = transporterPreferences;
    }

    public boolean getSkipStopsDialogTransporterPreference() {
        return this.transporterPreferences.get(TransporterPreference.SHOW_SKIP_STOPS_DIALOG);
    }

    public void setSkipStopsDialogTransporterPreference(boolean showSkipStopsDialog) {
        this.transporterPreferences.set(TransporterPreference.SHOW_SKIP_STOPS_DIALOG, showSkipStopsDialog);
    }
}
