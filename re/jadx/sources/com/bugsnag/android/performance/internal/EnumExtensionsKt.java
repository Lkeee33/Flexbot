package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import com.amazon.rabbit.android.performance.TtidLifecycleHandler;
import com.bugsnag.android.performance.SpanKind;
import com.bugsnag.android.performance.ViewType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnumExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class EnumExtensionsKt {

    /* JADX INFO: compiled from: EnumExtensions.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ViewType.values().length];
            try {
                iArr[ViewType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewType.FRAGMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewType.COMPOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SpanKind.values().length];
            try {
                iArr2[SpanKind.INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SpanKind.SERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SpanKind.CLIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SpanKind.PRODUCER.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SpanKind.CONSUMER.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final String getOtelName(SpanKind spanKind) {
        Intrinsics.checkNotNullParameter(spanKind, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[spanKind.ordinal()];
        if (i2 == 1) {
            return "SPAN_KIND_INTERNAL";
        }
        if (i2 == 2) {
            return "SPAN_KIND_SERVER";
        }
        if (i2 == 3) {
            return "SPAN_KIND_CLIENT";
        }
        if (i2 == 4) {
            return "SPAN_KIND_PRODUCER";
        }
        if (i2 == 5) {
            return "SPAN_KIND_CONSUMER";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int getOtelOrdinal(SpanKind spanKind) {
        Intrinsics.checkNotNullParameter(spanKind, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[spanKind.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                i3 = 3;
                if (i2 != 3) {
                    i3 = 4;
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return 5;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        return i3;
    }

    public static final String getSpanName(ViewType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
        if (i2 == 1) {
            return "Activity";
        }
        if (i2 == 2) {
            return "Fragment";
        }
        if (i2 == 3) {
            return "Compose";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String getTypeName(ViewType viewType) {
        Intrinsics.checkNotNullParameter(viewType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
        if (i2 == 1) {
            return "activity";
        }
        if (i2 == 2) {
            return TtidLifecycleHandler.COMPONENT_FRAGMENT;
        }
        if (i2 == 3) {
            return "compose";
        }
        throw new NoWhenBranchMatchedException();
    }
}
