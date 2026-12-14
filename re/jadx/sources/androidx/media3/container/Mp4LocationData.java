package androidx.media3.container;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Floats;
import org.maplibre.geojson.constants.GeoJsonConstants;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class Mp4LocationData implements Metadata.Entry {
    public final float latitude;
    public final float longitude;

    public Mp4LocationData(@FloatRange(from = GeoJsonConstants.MIN_LATITUDE, to = 90.0d) float f2, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = 180.0d) float f3) {
        Preconditions.checkArgument(f2 >= -90.0f && f2 <= 90.0f && f3 >= -180.0f && f3 <= 180.0f, "Invalid latitude or longitude");
        this.latitude = f2;
        this.longitude = f3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Mp4LocationData.class == obj.getClass()) {
            Mp4LocationData mp4LocationData = (Mp4LocationData) obj;
            if (this.latitude == mp4LocationData.latitude && this.longitude == mp4LocationData.longitude) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Floats.hashCode(this.longitude) + ((Floats.hashCode(this.latitude) + ErrorCode.SYNC_EES) * 31);
    }

    public String toString() {
        return "xyz: latitude=" + this.latitude + ", longitude=" + this.longitude;
    }
}
