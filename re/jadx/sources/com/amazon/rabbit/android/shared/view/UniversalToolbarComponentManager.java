package com.amazon.rabbit.android.shared.view;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.switchyard.logging.javax.inject.Singleton;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: UniversalToolbarComponentManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/shared/view/UniversalToolbarComponentManager;", "", "<init>", "()V", "universalToolbarComponents", "", "", "getUniversalToolbarComponents", "()Ljava/util/Set;", "addUniversalToolbarComponent", "", "universalToolbarComponent", "removeUniversalToolbarComponent", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UniversalToolbarComponentManager {
    public static final int $stable = 8;
    private final Set<Integer> universalToolbarComponents = new LinkedHashSet();

    public final void addUniversalToolbarComponent(int universalToolbarComponent) {
        this.universalToolbarComponents.add(Integer.valueOf(universalToolbarComponent));
    }

    public final Set<Integer> getUniversalToolbarComponents() {
        return this.universalToolbarComponents;
    }

    public final void removeUniversalToolbarComponent(int universalToolbarComponent) {
        this.universalToolbarComponents.remove(Integer.valueOf(universalToolbarComponent));
    }
}
