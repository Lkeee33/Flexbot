package com.bugsnag.android.performance.internal;

import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import com.amazon.rabbit.communication.homescreen.brics.newsfeed.utils.NewsfeedEventUtils;
import com.amazon.transportstops.model.TransportVectorState;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpanImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@JvmInline
public final class SpanState {
    public static final Companion Companion = new Companion(0);
    public static final int DISCARDED = -2;
    public static final int ENDED = -6;
    public static final int ENDED_BLOCKED = -7;
    public static final int ENDING = -4;
    public static final int ENDING_BLOCKED = -5;
    public static final int OPEN = -1;
    public static final int OPEN_BLOCKED = -3;
    public static final int PROCESSED = -8;
    public final AtomicInteger state;

    /* JADX INFO: compiled from: SpanImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bugsnag/android/performance/internal/SpanState$Companion;", "", "()V", "DISCARDED", "", "ENDED", "ENDED_BLOCKED", "ENDING", "ENDING_BLOCKED", TransportVectorState.OPEN, "OPEN_BLOCKED", NewsfeedEventUtils.EVENT_ACTION_PROCESSED, "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ SpanState(AtomicInteger atomicInteger) {
        this.state = atomicInteger;
    }

    /* JADX INFO: renamed from: block-impl, reason: not valid java name */
    public static final boolean m20266blockimpl(AtomicInteger atomicInteger) {
        while (true) {
            int i2 = atomicInteger.get();
            if (i2 != -4) {
                if (i2 != -1) {
                    return i2 == -3 || i2 == -5 || i2 == -7;
                }
                if (atomicInteger.compareAndSet(i2, -3)) {
                    return true;
                }
            } else if (atomicInteger.compareAndSet(i2, -5)) {
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SpanState m20267boximpl(AtomicInteger atomicInteger) {
        return new SpanState(atomicInteger);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static AtomicInteger m20268constructorimpl() {
        return m20269constructorimpl(new AtomicInteger(-1));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static AtomicInteger m20269constructorimpl(AtomicInteger atomicInteger) {
        return atomicInteger;
    }

    /* JADX INFO: renamed from: discard-impl, reason: not valid java name */
    public static final boolean m20270discardimpl(AtomicInteger atomicInteger) {
        int i2;
        do {
            i2 = atomicInteger.get();
            if (i2 != -5 && i2 != -4 && i2 != -3 && i2 != -1) {
                return i2 == -2;
            }
        } while (!atomicInteger.compareAndSet(i2, -2));
        return true;
    }

    /* JADX INFO: renamed from: end-impl, reason: not valid java name */
    public static final boolean m20271endimpl(AtomicInteger atomicInteger) {
        while (true) {
            int i2 = atomicInteger.get();
            if (i2 != -5) {
                if (i2 != -4) {
                    if (i2 != -3) {
                        if (i2 != -1) {
                            return false;
                        }
                    }
                }
                if (atomicInteger.compareAndSet(i2, -6)) {
                    return true;
                }
            }
            if (atomicInteger.compareAndSet(i2, -7)) {
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: ending-impl, reason: not valid java name */
    public static final boolean m20272endingimpl(AtomicInteger atomicInteger) {
        while (true) {
            int i2 = atomicInteger.get();
            if (i2 != -3) {
                if (i2 != -1) {
                    return false;
                }
                if (atomicInteger.compareAndSet(i2, -4)) {
                    return true;
                }
            } else if (atomicInteger.compareAndSet(i2, -5)) {
                return true;
            }
        }
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m20273equalsimpl(AtomicInteger atomicInteger, Object obj) {
        return (obj instanceof SpanState) && Intrinsics.areEqual(atomicInteger, ((SpanState) obj).state);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m20274equalsimpl0(AtomicInteger atomicInteger, AtomicInteger atomicInteger2) {
        return Intrinsics.areEqual(atomicInteger, atomicInteger2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m20275hashCodeimpl(AtomicInteger atomicInteger) {
        return atomicInteger.hashCode();
    }

    /* JADX INFO: renamed from: isBlocked-impl, reason: not valid java name */
    public static final boolean m20276isBlockedimpl(AtomicInteger atomicInteger) {
        int i2 = atomicInteger.get();
        return i2 == -3 || i2 == -5 || i2 == -7;
    }

    /* JADX INFO: renamed from: isDiscarded-impl, reason: not valid java name */
    public static final boolean m20277isDiscardedimpl(AtomicInteger atomicInteger) {
        return atomicInteger.get() == -2;
    }

    /* JADX INFO: renamed from: isOpen-impl, reason: not valid java name */
    public static final boolean m20278isOpenimpl(AtomicInteger atomicInteger) {
        int i2 = atomicInteger.get();
        return i2 == -1 || i2 == -3;
    }

    /* JADX INFO: renamed from: process-impl, reason: not valid java name */
    public static final boolean m20279processimpl(AtomicInteger atomicInteger) {
        int i2;
        do {
            i2 = atomicInteger.get();
            if (i2 == -8 || i2 == -2) {
                return false;
            }
        } while (!atomicInteger.compareAndSet(i2, -8));
        return true;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m20280toStringimpl(AtomicInteger atomicInteger) {
        int i2 = atomicInteger.get();
        if (i2 == -3) {
            return "blocked";
        }
        if (i2 != -2) {
            return i2 != -1 ? "ended" : FSMConstants.SNOW_APP_HOST;
        }
        return "discarded";
    }

    public final boolean equals(Object obj) {
        return m20273equalsimpl(this.state, obj);
    }

    public final int hashCode() {
        return m20275hashCodeimpl(this.state);
    }

    public final String toString() {
        return m20280toStringimpl(this.state);
    }
}
