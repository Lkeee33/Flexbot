package androidx.compose.ui.input.pointer;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.facebook.react.uimanager.ViewProps;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InternalPointerInput.kt */
/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010\u001aJ\t\u0010/\u001a\u00020\u0005HÆ\u0003J\u0010\u00100\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b1\u0010\u001aJ\u0010\u00102\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b3\u0010\u001aJ\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003J\u0010\u00106\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b7\u0010$J\t\u00108\u001a\u00020\nHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u0010\u0010:\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b;\u0010\u001aJ\t\u0010<\u001a\u00020\fHÆ\u0003J\u0010\u0010=\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b>\u0010\u001aJ\u0010\u0010?\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b@\u0010\u001aJ\u0098\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0014\u0010D\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010F\u001a\u00020GHÖ\u0081\u0004J\n\u0010H\u001a\u00020IHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\b\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\r\u001a\u00020\u000e¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0013\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b)\u0010\u001aR\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0013\u0010\u0015\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b+\u0010\u001aR\u0013\u0010\u0016\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b,\u0010\u001a¨\u0006J"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventData;", "", "id", "Landroidx/compose/ui/input/pointer/PointerId;", "uptime", "", "positionOnScreen", "Landroidx/compose/ui/geometry/Offset;", ViewProps.POSITION, "down", "", KirchhoffDaoConstants.BAROMETER_COL_PRESSURE, "", "type", "Landroidx/compose/ui/input/pointer/PointerType;", "activeHover", "historical", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "scrollDelta", "scaleGestureFactor", "panGestureOffset", "originalEventPosition", "<init>", "(JJJJZFIZLjava/util/List;JFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId-J3iCeTQ", "()J", "J", "getUptime", "getPositionOnScreen-F1C5BW0", "getPosition-F1C5BW0", "getDown", "()Z", "getPressure", "()F", "getType-T8wyACA", "()I", "I", "getActiveHover", "getHistorical", "()Ljava/util/List;", "getScrollDelta-F1C5BW0", "getScaleGestureFactor", "getPanGestureOffset-F1C5BW0", "getOriginalEventPosition-F1C5BW0", "component1", "component1-J3iCeTQ", "component2", "component3", "component3-F1C5BW0", "component4", "component4-F1C5BW0", "component5", "component6", "component7", "component7-T8wyACA", "component8", "component9", "component10", "component10-F1C5BW0", "component11", "component12", "component12-F1C5BW0", "component13", "component13-F1C5BW0", "copy", "copy-hf9UmOk", "(JJJJZFIZLjava/util/List;JFJJ)Landroidx/compose/ui/input/pointer/PointerInputEventData;", "equals", "other", "hashCode", "", "toString", "", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PointerInputEventData {
    public static final int $stable = 8;
    private final boolean activeHover;
    private final boolean down;
    private final List<HistoricalChange> historical;
    private final long id;
    private final long originalEventPosition;
    private final long panGestureOffset;
    private final long position;
    private final long positionOnScreen;
    private final float pressure;
    private final float scaleGestureFactor;
    private final long scrollDelta;
    private final int type;
    private final long uptime;

    private PointerInputEventData(long j2, long j3, long j4, long j5, boolean z2, float f2, int i2, boolean z3, List<HistoricalChange> list, long j6, float f3, long j7, long j8) {
        this.id = j2;
        this.uptime = j3;
        this.positionOnScreen = j4;
        this.position = j5;
        this.down = z2;
        this.pressure = f2;
        this.type = i2;
        this.activeHover = z3;
        this.historical = list;
        this.scrollDelta = j6;
        this.scaleGestureFactor = f3;
        this.panGestureOffset = j7;
        this.originalEventPosition = j8;
    }

    public /* synthetic */ PointerInputEventData(long j2, long j3, long j4, long j5, boolean z2, float f2, int i2, boolean z3, List list, long j6, float f3, long j7, long j8, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, j4, j5, z2, f2, i2, (i3 & 128) != 0 ? false : z3, (i3 & 256) != 0 ? new ArrayList() : list, (i3 & 512) != 0 ? Offset.INSTANCE.m6375getZeroF1C5BW0() : j6, f3, j7, (i3 & 4096) != 0 ? Offset.INSTANCE.m6375getZeroF1C5BW0() : j8, null);
    }

    public /* synthetic */ PointerInputEventData(long j2, long j3, long j4, long j5, boolean z2, float f2, int i2, boolean z3, List list, long j6, float f3, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, j4, j5, z2, f2, i2, z3, list, j6, f3, j7, j8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-hf9UmOk$default, reason: not valid java name */
    public static /* synthetic */ PointerInputEventData m7954copyhf9UmOk$default(PointerInputEventData pointerInputEventData, long j2, long j3, long j4, long j5, boolean z2, float f2, int i2, boolean z3, List list, long j6, float f3, long j7, long j8, int i3, Object obj) {
        long j9;
        long j10;
        long j11 = (i3 & 1) != 0 ? pointerInputEventData.id : j2;
        long j12 = (i3 & 2) != 0 ? pointerInputEventData.uptime : j3;
        long j13 = (i3 & 4) != 0 ? pointerInputEventData.positionOnScreen : j4;
        long j14 = (i3 & 8) != 0 ? pointerInputEventData.position : j5;
        boolean z4 = (i3 & 16) != 0 ? pointerInputEventData.down : z2;
        float f4 = (i3 & 32) != 0 ? pointerInputEventData.pressure : f2;
        int i4 = (i3 & 64) != 0 ? pointerInputEventData.type : i2;
        boolean z5 = (i3 & 128) != 0 ? pointerInputEventData.activeHover : z3;
        List list2 = (i3 & 256) != 0 ? pointerInputEventData.historical : list;
        long j15 = (i3 & 512) != 0 ? pointerInputEventData.scrollDelta : j6;
        float f5 = (i3 & 1024) != 0 ? pointerInputEventData.scaleGestureFactor : f3;
        long j16 = (i3 & 2048) != 0 ? pointerInputEventData.panGestureOffset : j7;
        if ((i3 & 4096) != 0) {
            j10 = j16;
            j9 = pointerInputEventData.originalEventPosition;
        } else {
            j9 = j8;
            j10 = j16;
        }
        return pointerInputEventData.m7962copyhf9UmOk(j11, j12, j13, j14, z4, f4, i4, z5, list2, j15, f5, j10, j9);
    }

    /* JADX INFO: renamed from: component1-J3iCeTQ, reason: not valid java name and from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10-F1C5BW0, reason: not valid java name and from getter */
    public final long getScrollDelta() {
        return this.scrollDelta;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getScaleGestureFactor() {
        return this.scaleGestureFactor;
    }

    /* JADX INFO: renamed from: component12-F1C5BW0, reason: not valid java name and from getter */
    public final long getPanGestureOffset() {
        return this.panGestureOffset;
    }

    /* JADX INFO: renamed from: component13-F1C5BW0, reason: not valid java name and from getter */
    public final long getOriginalEventPosition() {
        return this.originalEventPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getUptime() {
        return this.uptime;
    }

    /* JADX INFO: renamed from: component3-F1C5BW0, reason: not valid java name and from getter */
    public final long getPositionOnScreen() {
        return this.positionOnScreen;
    }

    /* JADX INFO: renamed from: component4-F1C5BW0, reason: not valid java name and from getter */
    public final long getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDown() {
        return this.down;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getPressure() {
        return this.pressure;
    }

    /* JADX INFO: renamed from: component7-T8wyACA, reason: not valid java name and from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getActiveHover() {
        return this.activeHover;
    }

    public final List<HistoricalChange> component9() {
        return this.historical;
    }

    /* JADX INFO: renamed from: copy-hf9UmOk, reason: not valid java name */
    public final PointerInputEventData m7962copyhf9UmOk(long id, long uptime, long positionOnScreen, long position, boolean down, float pressure, int type, boolean activeHover, List<HistoricalChange> historical, long scrollDelta, float scaleGestureFactor, long panGestureOffset, long originalEventPosition) {
        return new PointerInputEventData(id, uptime, positionOnScreen, position, down, pressure, type, activeHover, historical, scrollDelta, scaleGestureFactor, panGestureOffset, originalEventPosition, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointerInputEventData)) {
            return false;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) other;
        return PointerId.m7927equalsimpl0(this.id, pointerInputEventData.id) && this.uptime == pointerInputEventData.uptime && Offset.m6356equalsimpl0(this.positionOnScreen, pointerInputEventData.positionOnScreen) && Offset.m6356equalsimpl0(this.position, pointerInputEventData.position) && this.down == pointerInputEventData.down && Float.compare(this.pressure, pointerInputEventData.pressure) == 0 && PointerType.m8021equalsimpl0(this.type, pointerInputEventData.type) && this.activeHover == pointerInputEventData.activeHover && Intrinsics.areEqual(this.historical, pointerInputEventData.historical) && Offset.m6356equalsimpl0(this.scrollDelta, pointerInputEventData.scrollDelta) && Float.compare(this.scaleGestureFactor, pointerInputEventData.scaleGestureFactor) == 0 && Offset.m6356equalsimpl0(this.panGestureOffset, pointerInputEventData.panGestureOffset) && Offset.m6356equalsimpl0(this.originalEventPosition, pointerInputEventData.originalEventPosition);
    }

    public final boolean getActiveHover() {
        return this.activeHover;
    }

    public final boolean getDown() {
        return this.down;
    }

    public final List<HistoricalChange> getHistorical() {
        return this.historical;
    }

    /* JADX INFO: renamed from: getId-J3iCeTQ, reason: not valid java name */
    public final long m7963getIdJ3iCeTQ() {
        return this.id;
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0, reason: not valid java name */
    public final long m7964getOriginalEventPositionF1C5BW0() {
        return this.originalEventPosition;
    }

    /* JADX INFO: renamed from: getPanGestureOffset-F1C5BW0, reason: not valid java name */
    public final long m7965getPanGestureOffsetF1C5BW0() {
        return this.panGestureOffset;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m7966getPositionF1C5BW0() {
        return this.position;
    }

    /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
    public final long m7967getPositionOnScreenF1C5BW0() {
        return this.positionOnScreen;
    }

    public final float getPressure() {
        return this.pressure;
    }

    public final float getScaleGestureFactor() {
        return this.scaleGestureFactor;
    }

    /* JADX INFO: renamed from: getScrollDelta-F1C5BW0, reason: not valid java name */
    public final long m7968getScrollDeltaF1C5BW0() {
        return this.scrollDelta;
    }

    /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
    public final int m7969getTypeT8wyACA() {
        return this.type;
    }

    public final long getUptime() {
        return this.uptime;
    }

    public int hashCode() {
        return Offset.m6361hashCodeimpl(this.originalEventPosition) + ((Offset.m6361hashCodeimpl(this.panGestureOffset) + MetricSchema$$ExternalSyntheticOutline1.m(this.scaleGestureFactor, (Offset.m6361hashCodeimpl(this.scrollDelta) + B$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((PointerType.m8022hashCodeimpl(this.type) + MetricSchema$$ExternalSyntheticOutline1.m(this.pressure, J$$ExternalSyntheticOutline0.m((Offset.m6361hashCodeimpl(this.position) + ((Offset.m6361hashCodeimpl(this.positionOnScreen) + F$$ExternalSyntheticOutline1.m(PointerId.m7928hashCodeimpl(this.id) * 31, 31, this.uptime)) * 31)) * 31, 31, this.down), 31)) * 31, 31, this.activeHover), 31, this.historical)) * 31, 31)) * 31);
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) PointerId.m7929toStringimpl(this.id)) + ", uptime=" + this.uptime + ", positionOnScreen=" + ((Object) Offset.m6367toStringimpl(this.positionOnScreen)) + ", position=" + ((Object) Offset.m6367toStringimpl(this.position)) + ", down=" + this.down + ", pressure=" + this.pressure + ", type=" + ((Object) PointerType.m8023toStringimpl(this.type)) + ", activeHover=" + this.activeHover + ", historical=" + this.historical + ", scrollDelta=" + ((Object) Offset.m6367toStringimpl(this.scrollDelta)) + ", scaleGestureFactor=" + this.scaleGestureFactor + ", panGestureOffset=" + ((Object) Offset.m6367toStringimpl(this.panGestureOffset)) + ", originalEventPosition=" + ((Object) Offset.m6367toStringimpl(this.originalEventPosition)) + ')';
    }
}
