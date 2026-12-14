package com.amazon.flex.scheduling.navigation;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.amazon.rabbit.brics.Router;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingSurfaceProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\"\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceProvider;", "", "createSurfaceView", "Landroid/view/View;", "context", "Landroid/content/Context;", "childRouter", "Lcom/amazon/rabbit/brics/Router;", "applyRoute", "", "route", "Lcom/amazon/flex/scheduling/navigation/SchedulingSurfaceRoute;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onSurfaceAttached", "", "onSurfaceDetached", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingSurfaceProvider {

    /* JADX INFO: compiled from: SchedulingSurfaceProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean applyRoute(SchedulingSurfaceProvider schedulingSurfaceProvider, SchedulingSurfaceRoute route) {
            Intrinsics.checkNotNullParameter(route, "route");
            return SchedulingSurfaceProvider.super.applyRoute(route);
        }

        @Deprecated
        public static Router<?> childRouter(SchedulingSurfaceProvider schedulingSurfaceProvider) {
            return SchedulingSurfaceProvider.super.childRouter();
        }

        @Deprecated
        public static boolean onActivityResult(SchedulingSurfaceProvider schedulingSurfaceProvider, int i2, int i3, Intent intent) {
            return SchedulingSurfaceProvider.super.onActivityResult(i2, i3, intent);
        }

        @Deprecated
        public static void onSurfaceAttached(SchedulingSurfaceProvider schedulingSurfaceProvider) {
            SchedulingSurfaceProvider.super.onSurfaceAttached();
        }

        @Deprecated
        public static void onSurfaceDetached(SchedulingSurfaceProvider schedulingSurfaceProvider) {
            SchedulingSurfaceProvider.super.onSurfaceDetached();
        }
    }

    default boolean applyRoute(SchedulingSurfaceRoute route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return false;
    }

    default Router<?> childRouter() {
        return null;
    }

    View createSurfaceView(Context context);

    default boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        return false;
    }

    default void onSurfaceAttached() {
    }

    default void onSurfaceDetached() {
    }
}
