package androidx.compose.foundation.layout;

import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalFlexBoxApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/layout/FlexAlignSelf;", "", "bits", "", "constructor-impl", "(I)I", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "", "other", "hashCode", "Companion", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class FlexAlignSelf {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int bits;

    /* JADX INFO: compiled from: FlexBox.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0012\u0010\f\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0012\u0010\u000e\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0012\u0010\u0010\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/layout/FlexAlignSelf$Companion;", "", "<init>", "()V", "Auto", "Landroidx/compose/foundation/layout/FlexAlignSelf;", "getAuto-_ov7Qcc", "()I", PickupPreReqMetricsDelegateImpl.START, "getStart-_ov7Qcc", "End", "getEnd-_ov7Qcc", "Center", "getCenter-_ov7Qcc", "Stretch", "getStretch-_ov7Qcc", "Baseline", "getBaseline-_ov7Qcc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAuto-_ov7Qcc, reason: not valid java name */
        public final int m1080getAuto_ov7Qcc() {
            return FlexAlignSelf.m1074constructorimpl(0);
        }

        /* JADX INFO: renamed from: getBaseline-_ov7Qcc, reason: not valid java name */
        public final int m1081getBaseline_ov7Qcc() {
            return FlexAlignSelf.m1074constructorimpl(5);
        }

        /* JADX INFO: renamed from: getCenter-_ov7Qcc, reason: not valid java name */
        public final int m1082getCenter_ov7Qcc() {
            return FlexAlignSelf.m1074constructorimpl(3);
        }

        /* JADX INFO: renamed from: getEnd-_ov7Qcc, reason: not valid java name */
        public final int m1083getEnd_ov7Qcc() {
            return FlexAlignSelf.m1074constructorimpl(2);
        }

        /* JADX INFO: renamed from: getStart-_ov7Qcc, reason: not valid java name */
        public final int m1084getStart_ov7Qcc() {
            return FlexAlignSelf.m1074constructorimpl(1);
        }

        /* JADX INFO: renamed from: getStretch-_ov7Qcc, reason: not valid java name */
        public final int m1085getStretch_ov7Qcc() {
            return FlexAlignSelf.m1074constructorimpl(4);
        }
    }

    private /* synthetic */ FlexAlignSelf(int i2) {
        this.bits = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FlexAlignSelf m1073boximpl(int i2) {
        return new FlexAlignSelf(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1074constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1075equalsimpl(int i2, Object obj) {
        return (obj instanceof FlexAlignSelf) && i2 == ((FlexAlignSelf) obj).getBits();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1076equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1077hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1078toStringimpl(int i2) {
        if (i2 == 0) {
            return "Auto";
        }
        if (i2 == 1) {
            return PickupPreReqMetricsDelegateImpl.START;
        }
        if (i2 == 2) {
            return "End";
        }
        if (i2 == 3) {
            return "Center";
        }
        if (i2 != 4) {
            return i2 != 5 ? "INVALID" : "Baseline";
        }
        return "Stretch";
    }

    public boolean equals(Object other) {
        return m1075equalsimpl(this.bits, other);
    }

    public int hashCode() {
        return m1077hashCodeimpl(this.bits);
    }

    public String toString() {
        return m1078toStringimpl(this.bits);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ int getBits() {
        return this.bits;
    }
}
