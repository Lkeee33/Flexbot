package com.amazon.rabbit.android.keyforbusiness.lockbox.common.nfc;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: NfcContactDetectionService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\bH'¢\u0006\u0002\u0010\tJ-\u0010\n\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00040\bH'¢\u0006\u0002\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/nfc/NfcContactDetectionService;", "", "enableForegroundDispatch", "", ExifInterface.GPS_DIRECTION_TRUE, "Landroid/app/Activity;", "activity", "clazz", "Ljava/lang/Class;", "(Landroid/app/Activity;Ljava/lang/Class;)V", "disableForegroundDispatch", "resumeSilentNfcScanInterception", "pauseSilentNfcScanInterception", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NfcContactDetectionService {
    @MainThread
    <T extends Activity> void disableForegroundDispatch(T activity, Class<T> clazz);

    @MainThread
    <T extends Activity> void enableForegroundDispatch(T activity, Class<T> clazz);

    @MainThread
    void pauseSilentNfcScanInterception(Activity activity);

    @MainThread
    void resumeSilentNfcScanInterception(Activity activity);
}
