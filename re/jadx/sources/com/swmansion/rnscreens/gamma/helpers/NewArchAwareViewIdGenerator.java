package com.swmansion.rnscreens.gamma.helpers;

import androidx.annotation.UiThread;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewIdHelpers.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swmansion/rnscreens/gamma/helpers/NewArchAwareViewIdGenerator;", "Lcom/swmansion/rnscreens/gamma/helpers/ViewIdProviding;", "<init>", "()V", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@UiThread
public final class NewArchAwareViewIdGenerator implements ViewIdProviding {
    public int nextId = 3;

    @Override // com.swmansion.rnscreens.gamma.helpers.ViewIdProviding
    public final int generateViewId() {
        int i2 = this.nextId;
        int i3 = i2 + 2;
        this.nextId = i3;
        if (i3 % 10 == 1) {
            this.nextId = i2 + 4;
        }
        return i2;
    }
}
