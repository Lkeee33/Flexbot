package com.amazon.rabbit.android.pod.showphotocaptureftux;

import android.content.res.Resources;
import com.amazon.rabbit.android.presentation.displayactionablecontent.DisplayActionableContentContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoCaptureFTUXConfig.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pod/showphotocaptureftux/PhotoCaptureFTUXConfig;", "", "contract", "Lcom/amazon/rabbit/android/presentation/displayactionablecontent/DisplayActionableContentContract;", "resources", "Landroid/content/res/Resources;", "sharedPrefKey", "", "getSharedPrefKey", "()Ljava/lang/String;", "dialogType", "getDialogType", "alwaysShow", "", "getAlwaysShow", "()Z", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoCaptureFTUXConfig {

    /* JADX INFO: compiled from: PhotoCaptureFTUXConfig.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean getAlwaysShow(PhotoCaptureFTUXConfig photoCaptureFTUXConfig) {
            return PhotoCaptureFTUXConfig.super.getAlwaysShow();
        }
    }

    DisplayActionableContentContract contract(Resources resources);

    default boolean getAlwaysShow() {
        return false;
    }

    String getDialogType();

    String getSharedPrefKey();
}
