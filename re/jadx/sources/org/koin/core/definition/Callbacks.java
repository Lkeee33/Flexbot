package org.koin.core.definition;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Callbacks.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lorg/koin/core/definition/Callbacks;", ExifInterface.GPS_DIRECTION_TRUE, "", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Callbacks<T> {
    public final Function1<T, Unit> onClose;

    public Callbacks() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Callbacks(Function1<? super T, Unit> function1) {
        this.onClose = function1;
    }

    public static Callbacks copy$default(Callbacks callbacks, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = callbacks.onClose;
        }
        callbacks.getClass();
        return new Callbacks(function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Callbacks) && Intrinsics.areEqual(this.onClose, ((Callbacks) obj).onClose);
    }

    public final int hashCode() {
        Function1<T, Unit> function1 = this.onClose;
        if (function1 == null) {
            return 0;
        }
        return function1.hashCode();
    }

    public final String toString() {
        return "Callbacks(onClose=" + this.onClose + ')';
    }
}
