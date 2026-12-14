package com.withpersona.sdk2.markwon;

import a.G$$ExternalSyntheticOutline0;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes19.dex */
public final class Prop<T> {
    public final String name;

    public Prop(@NonNull String str) {
        this.name = str;
    }

    @NonNull
    public static <T> Prop<T> of(@NonNull Class<T> cls, @NonNull String str) {
        return new Prop<>(str);
    }

    @NonNull
    public static <T> Prop<T> of(@NonNull String str) {
        return new Prop<>(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Prop.class != obj.getClass()) {
            return false;
        }
        return this.name.equals(((Prop) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    @NonNull
    public final T require(@NonNull RenderPropsImpl renderPropsImpl) {
        T t2 = (T) renderPropsImpl.values.get(this);
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(this.name);
    }

    public final void set(@NonNull RenderPropsImpl renderPropsImpl, @Nullable T t2) {
        HashMap map = renderPropsImpl.values;
        if (t2 == null) {
            map.remove(this);
        } else {
            map.put(this, t2);
        }
    }

    public final String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("Prop{name='"), this.name, "'}");
    }
}
