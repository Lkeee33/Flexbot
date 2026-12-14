package androidx.compose.ui.hapticfeedback;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HapticFeedbackType.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "", "value", "", "constructor-impl", "(I)I", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "", "other", "hashCode", "Companion", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class HapticFeedbackType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: compiled from: HapticFeedbackType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007¨\u0006\""}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType$Companion;", "", "<init>", "()V", "Confirm", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "getConfirm-5zf0vsI", "()I", "ContextClick", "getContextClick-5zf0vsI", "GestureEnd", "getGestureEnd-5zf0vsI", "GestureThresholdActivate", "getGestureThresholdActivate-5zf0vsI", "KeyboardTap", "getKeyboardTap-5zf0vsI", "LongPress", "getLongPress-5zf0vsI", "Reject", "getReject-5zf0vsI", "SegmentFrequentTick", "getSegmentFrequentTick-5zf0vsI", "SegmentTick", "getSegmentTick-5zf0vsI", "TextHandleMove", "getTextHandleMove-5zf0vsI", "ToggleOff", "getToggleOff-5zf0vsI", "ToggleOn", "getToggleOn-5zf0vsI", "VirtualKey", "getVirtualKey-5zf0vsI", "values", "", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getConfirm-5zf0vsI, reason: not valid java name */
        public final int m7388getConfirm5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7401getConfirm5zf0vsI();
        }

        /* JADX INFO: renamed from: getContextClick-5zf0vsI, reason: not valid java name */
        public final int m7389getContextClick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7402getContextClick5zf0vsI();
        }

        /* JADX INFO: renamed from: getGestureEnd-5zf0vsI, reason: not valid java name */
        public final int m7390getGestureEnd5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7403getGestureEnd5zf0vsI();
        }

        /* JADX INFO: renamed from: getGestureThresholdActivate-5zf0vsI, reason: not valid java name */
        public final int m7391getGestureThresholdActivate5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7404getGestureThresholdActivate5zf0vsI();
        }

        /* JADX INFO: renamed from: getKeyboardTap-5zf0vsI, reason: not valid java name */
        public final int m7392getKeyboardTap5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7405getKeyboardTap5zf0vsI();
        }

        /* JADX INFO: renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m7393getLongPress5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7406getLongPress5zf0vsI();
        }

        /* JADX INFO: renamed from: getReject-5zf0vsI, reason: not valid java name */
        public final int m7394getReject5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7407getReject5zf0vsI();
        }

        /* JADX INFO: renamed from: getSegmentFrequentTick-5zf0vsI, reason: not valid java name */
        public final int m7395getSegmentFrequentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7408getSegmentFrequentTick5zf0vsI();
        }

        /* JADX INFO: renamed from: getSegmentTick-5zf0vsI, reason: not valid java name */
        public final int m7396getSegmentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7409getSegmentTick5zf0vsI();
        }

        /* JADX INFO: renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m7397getTextHandleMove5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7410getTextHandleMove5zf0vsI();
        }

        /* JADX INFO: renamed from: getToggleOff-5zf0vsI, reason: not valid java name */
        public final int m7398getToggleOff5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7411getToggleOff5zf0vsI();
        }

        /* JADX INFO: renamed from: getToggleOn-5zf0vsI, reason: not valid java name */
        public final int m7399getToggleOn5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7412getToggleOn5zf0vsI();
        }

        /* JADX INFO: renamed from: getVirtualKey-5zf0vsI, reason: not valid java name */
        public final int m7400getVirtualKey5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7413getVirtualKey5zf0vsI();
        }

        public final List<HapticFeedbackType> values() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new HapticFeedbackType[]{HapticFeedbackType.m7381boximpl(m7388getConfirm5zf0vsI()), HapticFeedbackType.m7381boximpl(m7389getContextClick5zf0vsI()), HapticFeedbackType.m7381boximpl(m7390getGestureEnd5zf0vsI()), HapticFeedbackType.m7381boximpl(m7391getGestureThresholdActivate5zf0vsI()), HapticFeedbackType.m7381boximpl(m7392getKeyboardTap5zf0vsI()), HapticFeedbackType.m7381boximpl(m7393getLongPress5zf0vsI()), HapticFeedbackType.m7381boximpl(m7394getReject5zf0vsI()), HapticFeedbackType.m7381boximpl(m7395getSegmentFrequentTick5zf0vsI()), HapticFeedbackType.m7381boximpl(m7396getSegmentTick5zf0vsI()), HapticFeedbackType.m7381boximpl(m7397getTextHandleMove5zf0vsI()), HapticFeedbackType.m7381boximpl(m7398getToggleOff5zf0vsI()), HapticFeedbackType.m7381boximpl(m7399getToggleOn5zf0vsI()), HapticFeedbackType.m7381boximpl(m7400getVirtualKey5zf0vsI())});
        }
    }

    private /* synthetic */ HapticFeedbackType(int i2) {
        this.value = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ HapticFeedbackType m7381boximpl(int i2) {
        return new HapticFeedbackType(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m7382constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m7383equalsimpl(int i2, Object obj) {
        return (obj instanceof HapticFeedbackType) && i2 == ((HapticFeedbackType) obj).getValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m7384equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m7385hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m7386toStringimpl(int i2) {
        Companion companion = INSTANCE;
        if (m7384equalsimpl0(i2, companion.m7388getConfirm5zf0vsI())) {
            return "Confirm";
        }
        if (m7384equalsimpl0(i2, companion.m7389getContextClick5zf0vsI())) {
            return "ContextClick";
        }
        if (m7384equalsimpl0(i2, companion.m7390getGestureEnd5zf0vsI())) {
            return "GestureEnd";
        }
        if (m7384equalsimpl0(i2, companion.m7391getGestureThresholdActivate5zf0vsI())) {
            return "GestureThresholdActivate";
        }
        if (m7384equalsimpl0(i2, companion.m7392getKeyboardTap5zf0vsI())) {
            return "KeyboardTap";
        }
        if (m7384equalsimpl0(i2, companion.m7393getLongPress5zf0vsI())) {
            return "LongPress";
        }
        if (m7384equalsimpl0(i2, companion.m7394getReject5zf0vsI())) {
            return "Reject";
        }
        if (m7384equalsimpl0(i2, companion.m7395getSegmentFrequentTick5zf0vsI())) {
            return "SegmentFrequentTick";
        }
        if (m7384equalsimpl0(i2, companion.m7396getSegmentTick5zf0vsI())) {
            return "SegmentTick";
        }
        if (m7384equalsimpl0(i2, companion.m7397getTextHandleMove5zf0vsI())) {
            return "TextHandleMove";
        }
        if (m7384equalsimpl0(i2, companion.m7398getToggleOff5zf0vsI())) {
            return "ToggleOff";
        }
        if (m7384equalsimpl0(i2, companion.m7399getToggleOn5zf0vsI())) {
            return "ToggleOn";
        }
        return m7384equalsimpl0(i2, companion.m7400getVirtualKey5zf0vsI()) ? "VirtualKey" : "Invalid";
    }

    public boolean equals(Object other) {
        return m7383equalsimpl(this.value, other);
    }

    public int hashCode() {
        return m7385hashCodeimpl(this.value);
    }

    public String toString() {
        return m7386toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }
}
