package androidx.navigation3.scene;

import androidx.exifinterface.media.ExifInterface;
import androidx.navigation3.runtime.NavEntry;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: OverlayScene.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003R\u001e\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/navigation3/scene/OverlayScene;", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroidx/navigation3/scene/Scene;", "overlaidEntries", "", "Landroidx/navigation3/runtime/NavEntry;", "getOverlaidEntries", "()Ljava/util/List;", "navigation3-ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface OverlayScene<T> extends Scene<T> {
    List<NavEntry<T>> getOverlaidEntries();
}
