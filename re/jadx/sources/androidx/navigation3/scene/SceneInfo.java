package androidx.navigation3.scene;

import androidx.compose.runtime.Immutable;
import androidx.exifinterface.media.ExifInterface;
import androidx.navigationevent.NavigationEventInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SceneInfo.kt */
/* JADX INFO: loaded from: classes22.dex */
@Immutable
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Landroidx/navigation3/scene/SceneInfo;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroidx/navigationevent/NavigationEventInfo;", "scene", "Landroidx/navigation3/scene/Scene;", "<init>", "(Landroidx/navigation3/scene/Scene;)V", "getScene", "()Landroidx/navigation3/scene/Scene;", "equals", "", "other", "hashCode", "", "toString", "", "navigation3-ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SceneInfo<T> extends NavigationEventInfo {
    public static final int $stable = 0;
    private final Scene<T> scene;

    public SceneInfo(Scene<T> scene) {
        this.scene = scene;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || SceneInfo.class != other.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.scene, ((SceneInfo) other).scene);
    }

    public final Scene<T> getScene() {
        return this.scene;
    }

    public int hashCode() {
        return this.scene.hashCode();
    }

    public String toString() {
        return "SceneInfo(scene=" + this.scene + ')';
    }
}
