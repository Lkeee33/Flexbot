package com.withpersona.sdk2.inquiry.featureflag;

import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeatureFlagModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\u0005H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007J\b\u0010\t\u001a\u00020\u0005H\u0007J\b\u0010\n\u001a\u00020\u0005H\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0007J\b\u0010\f\u001a\u00020\u0005H\u0007J\b\u0010\r\u001a\u00020\u0005H\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0007J\b\u0010\u000f\u001a\u00020\u0005H\u0007J\b\u0010\u0010\u001a\u00020\u0005H\u0007J\b\u0010\u0011\u001a\u00020\u0005H\u0007¨\u0006\u0012"}, d2 = {"Lcom/withpersona/sdk2/inquiry/featureflag/FeatureFlagModule;", "", "<init>", "()V", "selfieRedesignMobileSdkFeatureFlag", "Lcom/withpersona/sdk2/inquiry/featureflag/FeatureFlag;", "tipsFeatureFlag", "squareWorkflowsDisabledFlag", "useCameraXForVideoMobileSdkFeatureFlag", "enableTrackingEventsDebugModeFeatureFlag", "relaxedSidePoseDistanceFeatureFlag", "autoFlashOnSelfieManualCapture", "useImageReaderRecorder", "nfcBacFallbackReconnectFeatureFlag", "forceImageReaderRecorder", "networkTrackingMobileSdkFeatureFlag", "fullResolutionImageCaptureFeatureFlag", "enableAppdomeThreatEventsMobileSdkFeatureFlag", "feature-flag_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Module
public final class FeatureFlagModule {
    @Provides
    @IntoSet
    public final FeatureFlag autoFlashOnSelfieManualCapture() {
        return AutoFlashOnSelfieManualCapture.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag enableAppdomeThreatEventsMobileSdkFeatureFlag() {
        return EnableAppdomeThreatEventsMobileSdkFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag enableTrackingEventsDebugModeFeatureFlag() {
        return EnableTrackingEventsDebugModeFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag forceImageReaderRecorder() {
        return ForceImageReaderRecorder.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag fullResolutionImageCaptureFeatureFlag() {
        return FullResolutionImageCaptureFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag networkTrackingMobileSdkFeatureFlag() {
        return NetworkTrackingMobileSdkFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag nfcBacFallbackReconnectFeatureFlag() {
        return NfcBacFallbackReconnectFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag relaxedSidePoseDistanceFeatureFlag() {
        return RelaxedSidePoseDistanceFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag selfieRedesignMobileSdkFeatureFlag() {
        return SelfieRedesignMobileSdkFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag squareWorkflowsDisabledFlag() {
        return PersonaWorkflowsFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag tipsFeatureFlag() {
        return TipsFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag useCameraXForVideoMobileSdkFeatureFlag() {
        return UseCameraXForVideoMobileSdkFeatureFlag.INSTANCE;
    }

    @Provides
    @IntoSet
    public final FeatureFlag useImageReaderRecorder() {
        return UseImageReaderRecorder.INSTANCE;
    }
}
