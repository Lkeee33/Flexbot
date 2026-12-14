package androidx.navigation3.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Immutable;
import androidx.exifinterface.media.ExifInterface;
import androidx.navigation3.runtime.NavEntry;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Scene.kt */
/* JADX INFO: loaded from: classes22.dex */
@Immutable
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0002X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u001d\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/navigation3/scene/Scene;", ExifInterface.GPS_DIRECTION_TRUE, "", "key", "getKey", "()Ljava/lang/Object;", "entries", "", "Landroidx/navigation3/runtime/NavEntry;", "getEntries", "()Ljava/util/List;", "previousEntries", "getPreviousEntries", "content", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "getContent", "()Lkotlin/jvm/functions/Function2;", "metadata", "", "", "getMetadata", "()Ljava/util/Map;", "navigation3-ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Scene<T> {
    Function2<Composer, Integer, Unit> getContent();

    List<NavEntry<T>> getEntries();

    Object getKey();

    default Map<String, Object> getMetadata() {
        Map<String, Object> metadata;
        NavEntry navEntry = (NavEntry) CollectionsKt___CollectionsKt.lastOrNull((List) getEntries());
        return (navEntry == null || (metadata = navEntry.getMetadata()) == null) ? MapsKt__MapsKt.emptyMap() : metadata;
    }

    List<NavEntry<T>> getPreviousEntries();
}
