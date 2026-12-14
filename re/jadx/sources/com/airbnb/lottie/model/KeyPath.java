package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes22.dex */
public final class KeyPath {
    public final List<String> keys;

    @Nullable
    public KeyPathElement resolvedElement;

    public KeyPath(KeyPath keyPath) {
        this.keys = new ArrayList(keyPath.keys);
        this.resolvedElement = keyPath.resolvedElement;
    }

    public KeyPath(String... strArr) {
        this.keys = Arrays.asList(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007e A[RETURN] */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean fullyResolvesTo(int i2, String str) {
        List<String> list = this.keys;
        if (i2 < list.size()) {
            boolean z2 = i2 == list.size() - 1;
            String str2 = list.get(i2);
            if (!str2.equals("**")) {
                boolean z3 = str2.equals(str) || str2.equals("*");
                if ((z2 || (i2 == list.size() - 2 && ((String) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, list)).equals("**"))) && z3) {
                    return true;
                }
            } else {
                if (z2 || !list.get(i2 + 1).equals(str)) {
                    if (!z2) {
                        int i3 = i2 + 1;
                        if (i3 >= list.size() - 1) {
                            return list.get(i3).equals(str);
                        }
                    }
                    return true;
                }
                if (i2 == list.size() - 2 || (i2 == list.size() - 3 && ((String) CascadingMenuPopup$$ExternalSyntheticOutline0.m(1, list)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final int incrementDepthBy(int i2, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List<String> list = this.keys;
        if (list.get(i2).equals("**")) {
            return (i2 != list.size() - 1 && list.get(i2 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean matches(int i2, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.keys;
        if (i2 >= list.size()) {
            return false;
        }
        return list.get(i2).equals(str) || list.get(i2).equals("**") || list.get(i2).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final boolean propagateToChildren(int i2, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.keys;
        return i2 < list.size() - 1 || list.get(i2).equals("**");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.keys);
        sb.append(",resolved=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(AbstractJsonLexerKt.END_OBJ, sb, this.resolvedElement != null);
    }
}
