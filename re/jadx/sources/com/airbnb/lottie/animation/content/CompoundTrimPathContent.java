package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.utils.Utils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes22.dex */
public class CompoundTrimPathContent {
    public final ArrayList contents = new ArrayList();

    public final void apply(Path path) {
        ArrayList arrayList = this.contents;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Utils.applyTrimPathIfNeeded(path, (TrimPathContent) arrayList.get(size));
        }
    }
}
