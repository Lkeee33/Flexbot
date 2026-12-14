package com.scandit.datacapture.core.ui.gesture;

import com.scandit.datacapture.core.internal.module.ui.NativeFocusGesture;
import com.scandit.datacapture.core.internal.module.ui.NativeTapToFocus;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/scandit/datacapture/core/ui/gesture/TapToFocus;", "Lcom/scandit/datacapture/core/ui/gesture/FocusGesture;", "", "<init>", "()V", "com/scandit/datacapture/core/ui/gesture/c", "scandit-capture-core"}, k = 1, mv = {1, 9, 0})
public final class TapToFocus implements FocusGesture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TapToFocusProxyAdapter f7524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f7525b;

    public TapToFocus() {
        NativeTapToFocus impl = NativeTapToFocus.create(true);
        Intrinsics.checkNotNullExpressionValue(impl, "create(...)");
        Intrinsics.checkNotNullParameter(impl, "impl");
        TapToFocusProxyAdapter tapToFocusProxyAdapter = new TapToFocusProxyAdapter(impl);
        this.f7524a = tapToFocusProxyAdapter;
        this.f7525b = new CopyOnWriteArraySet();
        tapToFocusProxyAdapter.f7526a.addListener(new FocusGestureListenerReversedAdapter(new c(this), this));
    }

    @Override // com.scandit.datacapture.core.ui.gesture.FocusGesture
    public final NativeFocusGesture _focusGestureImpl() {
        return this.f7524a.f7527c;
    }
}
