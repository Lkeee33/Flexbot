package com.amazon.weblab.util;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: GenUtils.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/amazon/weblab/util/TestModeDetector;", "", "()V", "isInTestMode", "", "()Z", "isInTestMode$delegate", "Lkotlin/Lazy;", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TestModeDetector {
    public static final TestModeDetector INSTANCE = new TestModeDetector();

    /* JADX INFO: renamed from: isInTestMode$delegate, reason: from kotlin metadata */
    private static final Lazy isInTestMode = LazyKt.lazy(new Function0<Boolean>() { // from class: com.amazon.weblab.util.TestModeDetector.isInTestMode.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z2;
            try {
                Class.forName("androidx.test.core.app.ApplicationProvider");
                z2 = true;
            } catch (ClassNotFoundException unused) {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }
    });

    private TestModeDetector() {
    }

    public final boolean isInTestMode() {
        return ((Boolean) isInTestMode.getValue()).booleanValue();
    }
}
