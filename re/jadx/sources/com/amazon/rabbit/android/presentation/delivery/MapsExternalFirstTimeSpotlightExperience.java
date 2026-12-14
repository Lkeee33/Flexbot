package com.amazon.rabbit.android.presentation.delivery;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.R;
import com.amazon.rabbit.android.presentation.dialog.modal.FirstTimeSpotlightExperience;
import com.amazon.rabbit.android.shared.view.SpotlightDialog;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsExternalFirstTimeSpotlightExperience.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/MapsExternalFirstTimeSpotlightExperience;", "Lcom/amazon/rabbit/android/presentation/dialog/modal/FirstTimeSpotlightExperience;", "<init>", "()V", "spotlightDialog", "Lcom/amazon/rabbit/android/shared/view/SpotlightDialog;", "sharedPrefKey", "", "getSharedPrefKey", "()Ljava/lang/String;", "MAPS_EXTERNAL_BUTTON_SPOTLIGHT", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsExternalFirstTimeSpotlightExperience implements FirstTimeSpotlightExperience {
    public static final int $stable = 0;
    public static final MapsExternalFirstTimeSpotlightExperience INSTANCE = new MapsExternalFirstTimeSpotlightExperience();
    public static final String MAPS_EXTERNAL_BUTTON_SPOTLIGHT = "maps_external_button_spotlight";

    private MapsExternalFirstTimeSpotlightExperience() {
    }

    @Override // com.amazon.rabbit.android.presentation.dialog.modal.FirstTimeSpotlightExperience
    public String getSharedPrefKey() {
        return MAPS_EXTERNAL_BUTTON_SPOTLIGHT;
    }

    @Override // com.amazon.rabbit.android.presentation.dialog.modal.FirstTimeSpotlightExperience
    public SpotlightDialog spotlightDialog() {
        return SpotlightDialog.Builder.description$default(SpotlightDialog.Builder.anchor$default(new SpotlightDialog.Builder(), R.id.navigation_launch_maps_external_button, 0.0f, 0.0f, 6, null), R.layout.maps_external_spotlight, null, null, null, null, 30, null).dismissButton(R.id.maps_external_spotlight_button).build();
    }
}
