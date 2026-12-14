package androidx.media3.container;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes22.dex */
@UnstableApi
public final class Mp4OrientationData implements Metadata.Entry {
    public final int orientation;

    public Mp4OrientationData(int i2) {
        Preconditions.checkArgument(i2 == 0 || i2 == 90 || i2 == 180 || i2 == 270, "Unsupported orientation");
        this.orientation = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Mp4OrientationData) && this.orientation == ((Mp4OrientationData) obj).orientation;
    }

    public int hashCode() {
        return Integer.hashCode(this.orientation) + ErrorCode.SYNC_EES;
    }

    public String toString() {
        return "Orientation= " + this.orientation;
    }
}
