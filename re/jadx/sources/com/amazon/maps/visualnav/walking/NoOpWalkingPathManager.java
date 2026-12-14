package com.amazon.maps.visualnav.walking;

import com.amazon.nav.walking.WalkingPath;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoOpWalkingPathManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/walking/NoOpWalkingPathManager;", "Lcom/amazon/maps/visualnav/walking/WalkingPathManager;", "<init>", "()V", "renderWalkingPaths", "Lcom/amazon/maps/visualnav/walking/WalkingPathOverlay;", "paths", "", "Lcom/amazon/nav/walking/WalkingPath;", "clearWalkingPaths", "", "EmptyOverlay", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpWalkingPathManager implements WalkingPathManager {

    /* JADX INFO: compiled from: NoOpWalkingPathManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/visualnav/walking/NoOpWalkingPathManager$EmptyOverlay;", "Lcom/amazon/maps/visualnav/walking/WalkingPathOverlay;", "<init>", "()V", "pathIds", "", "", "getPathIds", "()Ljava/util/Set;", "remove", "", SandboxScenarioBroadcastReceiver.EXTRA_PATH_ID, "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EmptyOverlay implements WalkingPathOverlay {
        public static final EmptyOverlay INSTANCE = new EmptyOverlay();
        private static final Set<String> pathIds = SetsKt__SetsKt.emptySet();

        private EmptyOverlay() {
        }

        @Override // com.amazon.maps.visualnav.walking.WalkingPathOverlay
        public Set<String> getPathIds() {
            return pathIds;
        }

        @Override // com.amazon.maps.visualnav.walking.WalkingPathOverlay
        public void remove() {
        }

        @Override // com.amazon.maps.visualnav.walking.WalkingPathOverlay
        public void remove(String pathId) {
            Intrinsics.checkNotNullParameter(pathId, "pathId");
        }
    }

    @Override // com.amazon.maps.visualnav.walking.WalkingPathManager
    public void clearWalkingPaths() {
    }

    @Override // com.amazon.maps.visualnav.walking.WalkingPathManager
    public WalkingPathOverlay renderWalkingPaths(List<WalkingPath> paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        return EmptyOverlay.INSTANCE;
    }
}
