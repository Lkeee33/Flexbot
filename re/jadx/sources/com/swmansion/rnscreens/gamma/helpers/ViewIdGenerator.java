package com.swmansion.rnscreens.gamma.helpers;

import androidx.annotation.UiThread;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewIdHelpers.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/helpers/ViewIdGenerator;", "Lcom/swmansion/rnscreens/gamma/helpers/ViewIdProviding;", "<init>", "()V", "externalGenerator", "Lcom/swmansion/rnscreens/gamma/helpers/ViewIdProviding;", "getExternalGenerator", "()Lcom/swmansion/rnscreens/gamma/helpers/ViewIdProviding;", "setExternalGenerator", "(Lcom/swmansion/rnscreens/gamma/helpers/ViewIdProviding;)V", "defaultGenerator", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@UiThread
public final class ViewIdGenerator implements ViewIdProviding {
    public static final ViewIdGenerator INSTANCE = new ViewIdGenerator();
    private static final ViewIdProviding defaultGenerator = new NewArchAwareViewIdGenerator();
    private static ViewIdProviding externalGenerator;

    private ViewIdGenerator() {
    }

    @Override // com.swmansion.rnscreens.gamma.helpers.ViewIdProviding
    public final int generateViewId() {
        ViewIdProviding viewIdProviding = externalGenerator;
        return viewIdProviding != null ? viewIdProviding.generateViewId() : defaultGenerator.generateViewId();
    }
}
