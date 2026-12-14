package com.amazon.rabbit.android.auth.ageVerification;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.identity.auth.device.api.MAPAgeClassificationManager;
import com.amazon.identity.auth.device.api.MAPRegulationConfig;
import com.google.android.play.agesignals.AgeSignalsManager;
import com.google.android.play.agesignals.AgeSignalsManagerFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgeVerificationComponent.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0017J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/auth/ageVerification/AgeVerificationComponent;", "", "provideMAPAgeClassificationManager", "Lcom/amazon/identity/auth/device/api/MAPAgeClassificationManager;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "provideMAPRegulationConfig", "Lcom/amazon/identity/auth/device/api/MAPRegulationConfig;", "provideAgeSignalsManager", "Lcom/google/android/play/agesignals/AgeSignalsManager;", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AgeVerificationComponent {

    /* JADX INFO: compiled from: AgeVerificationComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static AgeSignalsManager provideAgeSignalsManager(AgeVerificationComponent ageVerificationComponent, Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            return AgeVerificationComponent.super.provideAgeSignalsManager(application);
        }

        @Deprecated
        public static MAPAgeClassificationManager provideMAPAgeClassificationManager(AgeVerificationComponent ageVerificationComponent, Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            return AgeVerificationComponent.super.provideMAPAgeClassificationManager(application);
        }

        @Deprecated
        public static MAPRegulationConfig provideMAPRegulationConfig(AgeVerificationComponent ageVerificationComponent, Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            return AgeVerificationComponent.super.provideMAPRegulationConfig(application);
        }
    }

    default AgeSignalsManager provideAgeSignalsManager(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AgeSignalsManager ageSignalsManagerCreate = AgeSignalsManagerFactory.create(application);
        Intrinsics.checkNotNullExpressionValue(ageSignalsManagerCreate, "create(...)");
        return ageSignalsManagerCreate;
    }

    default MAPAgeClassificationManager provideMAPAgeClassificationManager(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new MAPAgeClassificationManager(application);
    }

    default MAPRegulationConfig provideMAPRegulationConfig(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new MAPRegulationConfig(application);
    }
}
