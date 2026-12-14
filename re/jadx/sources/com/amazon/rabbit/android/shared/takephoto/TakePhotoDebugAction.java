package com.amazon.rabbit.android.shared.takephoto;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakePhotoDebugAction.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoDebugAction;", "", "onLongPress", "", "context", "Landroid/content/Context;", "isEnabledFor", "", "imageType", "", StandardDeliveryMetrics.NONE, "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TakePhotoDebugAction {

    /* JADX INFO: compiled from: TakePhotoDebugAction.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isEnabledFor(TakePhotoDebugAction takePhotoDebugAction, String str) {
            return TakePhotoDebugAction.super.isEnabledFor(str);
        }
    }

    /* JADX INFO: compiled from: TakePhotoDebugAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoDebugAction$None;", "Lcom/amazon/rabbit/android/shared/takephoto/TakePhotoDebugAction;", "<init>", "()V", "onLongPress", "", "context", "Landroid/content/Context;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class None implements TakePhotoDebugAction {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        private None() {
        }

        @Override // com.amazon.rabbit.android.shared.takephoto.TakePhotoDebugAction
        public /* bridge */ boolean isEnabledFor(String str) {
            return super.isEnabledFor(str);
        }

        @Override // com.amazon.rabbit.android.shared.takephoto.TakePhotoDebugAction
        public void onLongPress(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    default boolean isEnabledFor(String imageType) {
        return true;
    }

    void onLongPress(Context context);
}
