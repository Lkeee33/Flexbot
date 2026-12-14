package kotlin.reflect.jvm.internal.impl.km;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class KmPropertyAccessorAttributes {
    public final ArrayList annotations;
    public int flags;

    public KmPropertyAccessorAttributes() {
        this(0);
    }

    public KmPropertyAccessorAttributes(int i2) {
        this.flags = i2;
        this.annotations = new ArrayList(0);
    }

    public final List<KmAnnotation> getAnnotations() {
        return this.annotations;
    }

    public final int getFlags$kotlin_metadata() {
        return this.flags;
    }

    public final void setFlags$kotlin_metadata(int i2) {
        this.flags = i2;
    }
}
