package com.amazon.rabbit.android.onroad.core.hazardfeedback;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: DogHazardFeedbackLauncher.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/hazardfeedback/DogHazardFeedbackLauncher;", "", "launchDogHazardFeedback", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "launchDogHazardFeedbackWithCurrentStop", "currentStopPrimaryKey", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DogHazardFeedbackLauncher {

    /* JADX INFO: compiled from: DogHazardFeedbackLauncher.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void launchDogHazardFeedbackWithCurrentStop$default(DogHazardFeedbackLauncher dogHazardFeedbackLauncher, AppCompatActivity appCompatActivity, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launchDogHazardFeedbackWithCurrentStop");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        dogHazardFeedbackLauncher.launchDogHazardFeedbackWithCurrentStop(appCompatActivity, str);
    }

    void launchDogHazardFeedback(AppCompatActivity activity);

    void launchDogHazardFeedbackWithCurrentStop(AppCompatActivity activity, String currentStopPrimaryKey);
}
