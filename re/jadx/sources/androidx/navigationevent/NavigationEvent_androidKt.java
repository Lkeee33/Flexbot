package androidx.navigationevent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.window.BackEvent;
import androidx.annotation.RequiresApi;
import com.amazon.rabbitkirchhoff.consumers.rapidclassification.RAPIDClassification;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEvent.android.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¨\u0006\u0004"}, d2 = {RAPIDClassification.NAV_EVENT_FLOW_NAME, "Landroidx/navigationevent/NavigationEvent;", "backEvent", "Landroid/window/BackEvent;", "navigationevent"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NavigationEvent_androidKt {
    @RequiresApi(34)
    @SuppressLint({"WrongConstant"})
    public static final NavigationEvent NavigationEvent(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new NavigationEvent(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }
}
