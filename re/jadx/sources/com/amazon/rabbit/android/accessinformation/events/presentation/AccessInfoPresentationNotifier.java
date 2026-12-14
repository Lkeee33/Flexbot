package com.amazon.rabbit.android.accessinformation.events.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.api.events.presentation.AccessInfoPresentationListener;
import com.amazon.rabbit.android.accessinformation.api.events.presentation.AccessInfoPresentationReporter;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessInfoPresentationNotifier.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\nH\u0016J\u0016\u0010\f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u0010\u000e\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/events/presentation/AccessInfoPresentationNotifier;", "Lcom/amazon/rabbit/android/accessinformation/api/events/presentation/AccessInfoPresentationReporter;", "Lcom/amazon/rabbit/android/accessinformation/api/events/presentation/AccessInfoPresentationListener;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", DeeplinkManagerKt.VALID_HOST, "", "Lkotlin/Function0;", "", "notifyAccessInfoAppeared", "setOnAccessInfoAppearedCallback", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "clearCallback", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AccessInfoPresentationNotifier implements AccessInfoPresentationReporter, AccessInfoPresentationListener {
    public static final int $stable = 8;
    private final Set<Function0<Unit>> callbacks;
    private final WeblabManager weblabManager;

    public AccessInfoPresentationNotifier(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
        this.callbacks = new LinkedHashSet();
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.events.presentation.AccessInfoPresentationListener
    public void clearCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callbacks.remove(callback);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.events.presentation.AccessInfoPresentationReporter
    public void notifyAccessInfoAppeared() {
        if (this.weblabManager.isTreatment(Weblab.AMAZON_ACCESS_AUTO_DISMISS_TOAST, new String[0])) {
            return;
        }
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.events.presentation.AccessInfoPresentationListener
    public void setOnAccessInfoAppearedCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callbacks.add(callback);
    }
}
