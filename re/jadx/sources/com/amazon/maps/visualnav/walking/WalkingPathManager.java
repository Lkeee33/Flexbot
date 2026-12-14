package com.amazon.maps.visualnav.walking;

import com.amazon.nav.walking.WalkingPath;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WalkingPathManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/walking/WalkingPathManager;", "", "renderWalkingPaths", "Lcom/amazon/maps/visualnav/walking/WalkingPathOverlay;", "paths", "", "Lcom/amazon/nav/walking/WalkingPath;", "clearWalkingPaths", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WalkingPathManager {
    void clearWalkingPaths();

    WalkingPathOverlay renderWalkingPaths(List<WalkingPath> paths);
}
