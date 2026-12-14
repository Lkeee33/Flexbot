package io.rsocket.kotlin;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.core.view.InputDeviceCompat;
import com.amazon.rabbit.android.error.ErrorCode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RSocketError.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RSocketErrorKt {
    public static final Throwable RSocketError(int i2, int i3, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i2 == 0) {
            if (i3 == 1) {
                return new RSocketError.Setup.Invalid(message);
            }
            if (i3 == 2) {
                return new RSocketError.Setup.Unsupported(message);
            }
            if (i3 == 3) {
                return new RSocketError.Setup.Rejected(message);
            }
            if (i3 == 4) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new RSocketError.RejectedResume(4, message);
            }
            if (i3 == 257) {
                return new RSocketError.ConnectionError(message);
            }
            if (i3 == 258) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new RSocketError.ConnectionClose(258, message);
            }
            return new IllegalArgumentException("Invalid Error frame in Stream ID 0: " + i3 + " '%" + message + '\'');
        }
        switch (i3) {
            case InputDeviceCompat.SOURCE_DPAD /* 513 */:
                Intrinsics.checkNotNullParameter(message, "message");
                return new RSocketError.ApplicationError(InputDeviceCompat.SOURCE_DPAD, message);
            case ErrorCode.SYNC_SUBSTITUTE_DRIVER /* 514 */:
                Intrinsics.checkNotNullParameter(message, "message");
                return new RSocketError.Rejected(ErrorCode.SYNC_SUBSTITUTE_DRIVER, message);
            case ErrorCode.SYNC_FETCH_SERVICE_AREA_INFO /* 515 */:
                Intrinsics.checkNotNullParameter(message, "message");
                return new RSocketError.Canceled(ErrorCode.SYNC_FETCH_SERVICE_AREA_INFO, message);
            case ErrorCode.SYNC_FETCH_REGION_INFO /* 516 */:
                return new RSocketError.Invalid(message);
            default:
                RSocketError.Custom.Companion.getClass();
                boolean z2 = 769 <= i3 || i3 <= -2;
                if (!z2) {
                    if (z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return new IllegalArgumentException(TwilightCalculator$$ExternalSyntheticOutline0.m('\'', message, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Invalid Error frame in Stream ID ", i2, ": ", i3, " '")));
                }
                Intrinsics.checkNotNullParameter(message, "message");
                RSocketError.Custom custom = new RSocketError.Custom(i3, message);
                if (769 <= i3 || i3 <= -2) {
                    return custom;
                }
                throw new IllegalArgumentException("Allowed errorCode value should be in range [0x00000301-0xFFFFFFFE]");
        }
    }
}
