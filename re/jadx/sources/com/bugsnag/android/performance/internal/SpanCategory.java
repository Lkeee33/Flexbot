package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanCategory.kt */
/* JADX INFO: loaded from: classes27.dex */
@JvmInline
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SpanCategory {
    public static final String CATEGORY_CUSTOM = "custom";
    public static final String CATEGORY_NETWORK = "network";
    public final String category;
    public static final Companion Companion = new Companion(0);
    private static final String CUSTOM = m20260constructorimpl("custom");
    public static final String CATEGORY_VIEW_LOAD = "view_load";
    private static final String VIEW_LOAD = m20260constructorimpl(CATEGORY_VIEW_LOAD);
    public static final String CATEGORY_VIEW_LOAD_PHASE = "view_load_phase";
    private static final String VIEW_LOAD_PHASE = m20260constructorimpl(CATEGORY_VIEW_LOAD_PHASE);
    private static final String NETWORK = m20260constructorimpl("network");
    public static final String CATEGORY_APP_START = "app_start";
    private static final String APP_START = m20260constructorimpl(CATEGORY_APP_START);
    public static final String CATEGORY_APP_START_PHASE = "app_start_phase";
    private static final String APP_START_PHASE = m20260constructorimpl(CATEGORY_APP_START_PHASE);

    /* JADX INFO: compiled from: SpanCategory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/performance/internal/SpanCategory$Companion;", "", "<init>", "()V", "", "CATEGORY_APP_START", "Ljava/lang/String;", "CATEGORY_APP_START_PHASE", "CATEGORY_CUSTOM", "CATEGORY_NETWORK", "CATEGORY_VIEW_LOAD", "CATEGORY_VIEW_LOAD_PHASE", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ SpanCategory(String str) {
        this.category = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SpanCategory m20259boximpl(String str) {
        return new SpanCategory(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m20260constructorimpl(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return category;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m20261equalsimpl(String str, Object obj) {
        return (obj instanceof SpanCategory) && Intrinsics.areEqual(str, ((SpanCategory) obj).category);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m20262equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m20263hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m20264toStringimpl(String str) {
        return MinervaWrapper$$ExternalSyntheticLambda3.m("SpanCategory(category=", str, ')');
    }

    public final boolean equals(Object obj) {
        return m20261equalsimpl(this.category, obj);
    }

    public final int hashCode() {
        return m20263hashCodeimpl(this.category);
    }

    public final String toString() {
        return m20264toStringimpl(this.category);
    }
}
