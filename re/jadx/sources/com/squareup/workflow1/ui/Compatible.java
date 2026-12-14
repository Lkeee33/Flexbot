package com.squareup.workflow1.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Compatible.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface Compatible {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Compatible.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/squareup/workflow1/ui/Compatible$Companion;", "", "<init>", "()V", "wf1-core-common"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public static String keyFor(Object value, String name) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(name, "name");
            Compatible compatible = value instanceof Compatible ? (Compatible) value : null;
            String compatibilityKey = compatible != null ? compatible.getCompatibilityKey() : null;
            if (compatibilityKey == null) {
                compatibilityKey = value.getClass().getName();
            }
            return Intrinsics.stringPlus(compatibilityKey, name.length() == 0 ? "" : Intrinsics.stringPlus("+", name));
        }

        public static /* synthetic */ String keyFor$default(Companion companion, Object obj, String str, int i2, Object obj2) {
            if ((i2 & 2) != 0) {
                str = "";
            }
            companion.getClass();
            return keyFor(obj, str);
        }
    }

    String getCompatibilityKey();
}
