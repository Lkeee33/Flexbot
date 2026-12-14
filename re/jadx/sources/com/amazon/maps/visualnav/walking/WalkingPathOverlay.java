package com.amazon.maps.visualnav.walking;

import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: WalkingPathOverlay.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/walking/WalkingPathOverlay;", "", "pathIds", "", "", "getPathIds", "()Ljava/util/Set;", "remove", "", SandboxScenarioBroadcastReceiver.EXTRA_PATH_ID, "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WalkingPathOverlay {
    Set<String> getPathIds();

    void remove();

    void remove(String pathId);
}
