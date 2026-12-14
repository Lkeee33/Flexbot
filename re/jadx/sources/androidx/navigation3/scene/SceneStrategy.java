package androidx.navigation3.scene;

import androidx.compose.runtime.Immutable;
import androidx.exifinterface.media.ExifInterface;
import androidx.navigation3.runtime.NavEntry;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SceneStrategy.kt */
/* JADX INFO: loaded from: classes22.dex */
@Immutable
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002J.\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007H&J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0096\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/navigation3/scene/SceneStrategy;", ExifInterface.GPS_DIRECTION_TRUE, "", "calculateScene", "Landroidx/navigation3/scene/Scene;", "Landroidx/navigation3/scene/SceneStrategyScope;", "entries", "", "Landroidx/navigation3/runtime/NavEntry;", "then", "sceneStrategy", "navigation3-ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SceneStrategy<T> {
    /* JADX INFO: Access modifiers changed from: private */
    static Scene then$lambda$0(SceneStrategy sceneStrategy, SceneStrategy sceneStrategy2, SceneStrategyScope sceneStrategyScope, List list) {
        Scene<T> sceneCalculateScene = sceneStrategy.calculateScene(sceneStrategyScope, list);
        return sceneCalculateScene == null ? sceneStrategy2.calculateScene(sceneStrategyScope, list) : sceneCalculateScene;
    }

    Scene<T> calculateScene(SceneStrategyScope<T> sceneStrategyScope, List<NavEntry<T>> list);

    default SceneStrategy<T> then(SceneStrategy<T> sceneStrategy) {
        return new SceneStrategy$$ExternalSyntheticLambda0(this, sceneStrategy);
    }
}
