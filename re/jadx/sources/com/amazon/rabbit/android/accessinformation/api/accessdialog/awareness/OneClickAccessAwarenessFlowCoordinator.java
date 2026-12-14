package com.amazon.rabbit.android.accessinformation.api.accessdialog.awareness;

import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneClickAccessAwarenessFlowCoordinator.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J(\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/accessdialog/awareness/OneClickAccessAwarenessFlowCoordinator;", "", "shouldShowContinue", "", MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/lasthundredyards/models/Substop;", "primaryStopKey", "", "shouldShowOneClickAccessAwareness", "substopKeys", "isPreScan", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OneClickAccessAwarenessFlowCoordinator {

    /* JADX INFO: compiled from: OneClickAccessAwarenessFlowCoordinator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ boolean shouldShowOneClickAccessAwareness$default(OneClickAccessAwarenessFlowCoordinator oneClickAccessAwarenessFlowCoordinator, List list, String str, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldShowOneClickAccessAwareness");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return oneClickAccessAwarenessFlowCoordinator.shouldShowOneClickAccessAwareness(list, str, z2);
    }

    boolean shouldShowContinue(List<? extends Substop> substops, String primaryStopKey);

    boolean shouldShowOneClickAccessAwareness(List<String> substopKeys, String primaryStopKey, boolean isPreScan);
}
