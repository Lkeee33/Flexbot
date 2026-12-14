package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.Quirk;
import com.amazon.bivisandroidkeyattestationsource.Constants;
import org.joda.time.DateTimeConstants;

/* JADX INFO: loaded from: classes.dex */
public class StretchedVideoResolutionQuirk implements Quirk {
    private static boolean isMotoE5Play() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean load() {
        return isMotoE5Play();
    }

    @Nullable
    public Size getAlternativeResolution(int i2) {
        if (i2 == 4) {
            return new Size(640, 480);
        }
        if (i2 == 5) {
            return new Size(960, Constants.KM_TAG_DEVICE_UNIQUE_ATTESTATION);
        }
        if (i2 != 6) {
            return null;
        }
        return new Size(DateTimeConstants.MINUTES_PER_DAY, 1080);
    }
}
