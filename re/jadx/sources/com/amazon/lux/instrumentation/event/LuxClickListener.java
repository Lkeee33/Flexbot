package com.amazon.lux.instrumentation.event;

import android.view.View;
import com.amazon.lux.api.LuxComponent;
import com.amazon.lux.api.LuxPublisher;
import com.amazon.lux.api.model.LuxSession;
import com.amazon.lux.api.model.events.ClickEvent;
import com.facebook.react.uimanager.ViewProps;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxClickListener.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tJ\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/lux/instrumentation/event/LuxClickListener;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "clientListener", "session", "Lcom/amazon/lux/api/model/LuxSession;", "weakComponent", "Ljava/lang/ref/WeakReference;", "Lcom/amazon/lux/api/LuxComponent;", "setClientListener", "", "listener", "setSession", "setLuxComponent", "component", ViewProps.ON_CLICK, "v", "Landroid/view/View;", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LuxClickListener implements View.OnClickListener {
    private View.OnClickListener clientListener;
    private LuxSession session;
    private WeakReference<LuxComponent> weakComponent = new WeakReference<>(null);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        LuxComponent luxComponent = this.weakComponent.get();
        if (luxComponent != null && luxComponent.getIsInstrumented()) {
            LuxSession luxSession = this.session;
            LuxSession luxSession2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (luxSession == null) {
                Intrinsics.throwUninitializedPropertyAccessException("session");
                luxSession = null;
            }
            LuxPublisher<?> publisher = luxSession.getPublisher();
            ClickEvent clickEvent = new ClickEvent(objArr2 == true ? 1 : 0, 1, objArr == true ? 1 : 0);
            LuxSession luxSession3 = this.session;
            if (luxSession3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("session");
            } else {
                luxSession2 = luxSession3;
            }
            publisher.publish(clickEvent, luxComponent, luxSession2);
        }
        View.OnClickListener onClickListener = this.clientListener;
        if (onClickListener != null) {
            onClickListener.onClick(v2);
        }
    }

    public final void setClientListener(View.OnClickListener listener) {
        this.clientListener = listener;
    }

    public final void setLuxComponent(LuxComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.weakComponent = new WeakReference<>(component);
    }

    public final void setSession(LuxSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
    }
}
