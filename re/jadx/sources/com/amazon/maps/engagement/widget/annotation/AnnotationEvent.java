package com.amazon.maps.engagement.widget.annotation;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnnotationEvent.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent;", "", "<init>", "()V", "Drawn", "Repositioned", "Rescaled", "Deleted", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Deleted;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Drawn;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Repositioned;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Rescaled;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AnnotationEvent {

    /* JADX INFO: compiled from: AnnotationEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Deleted;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent;", "id", "", "<init>", "(I)V", "getId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Deleted extends AnnotationEvent {
        private final int id;

        public Deleted(int i2) {
            super(null);
            this.id = i2;
        }

        public static /* synthetic */ Deleted copy$default(Deleted deleted, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = deleted.id;
            }
            return deleted.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final Deleted copy(int id) {
            return new Deleted(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Deleted) && this.id == ((Deleted) other).id;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.id, "Deleted(id=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AnnotationEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Drawn;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent;", "id", "", "<init>", "(I)V", "getId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Drawn extends AnnotationEvent {
        private final int id;

        public Drawn(int i2) {
            super(null);
            this.id = i2;
        }

        public static /* synthetic */ Drawn copy$default(Drawn drawn, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = drawn.id;
            }
            return drawn.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final Drawn copy(int id) {
            return new Drawn(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Drawn) && this.id == ((Drawn) other).id;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.id, "Drawn(id=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: AnnotationEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Repositioned;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent;", "container", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationFrameLayout;", "id", "", "x", "", "y", "<init>", "(Lcom/amazon/maps/engagement/widget/annotation/AnnotationFrameLayout;IFF)V", "getContainer", "()Lcom/amazon/maps/engagement/widget/annotation/AnnotationFrameLayout;", "getId", "()I", "getX", "()F", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Repositioned extends AnnotationEvent {
        private final AnnotationFrameLayout container;
        private final int id;
        private final float x;
        private final float y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Repositioned(AnnotationFrameLayout container, int i2, float f2, float f3) {
            super(null);
            Intrinsics.checkNotNullParameter(container, "container");
            this.container = container;
            this.id = i2;
            this.x = f2;
            this.y = f3;
        }

        public static /* synthetic */ Repositioned copy$default(Repositioned repositioned, AnnotationFrameLayout annotationFrameLayout, int i2, float f2, float f3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                annotationFrameLayout = repositioned.container;
            }
            if ((i3 & 2) != 0) {
                i2 = repositioned.id;
            }
            if ((i3 & 4) != 0) {
                f2 = repositioned.x;
            }
            if ((i3 & 8) != 0) {
                f3 = repositioned.y;
            }
            return repositioned.copy(annotationFrameLayout, i2, f2, f3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AnnotationFrameLayout getContainer() {
            return this.container;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getY() {
            return this.y;
        }

        public final Repositioned copy(AnnotationFrameLayout container, int id, float x2, float y2) {
            Intrinsics.checkNotNullParameter(container, "container");
            return new Repositioned(container, id, x2, y2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Repositioned)) {
                return false;
            }
            Repositioned repositioned = (Repositioned) other;
            return Intrinsics.areEqual(this.container, repositioned.container) && this.id == repositioned.id && Float.compare(this.x, repositioned.x) == 0 && Float.compare(this.y, repositioned.y) == 0;
        }

        public final AnnotationFrameLayout getContainer() {
            return this.container;
        }

        public final int getId() {
            return this.id;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public int hashCode() {
            return Float.hashCode(this.y) + MetricSchema$$ExternalSyntheticOutline1.m(this.x, F$$ExternalSyntheticOutline0.m(this.id, this.container.hashCode() * 31, 31), 31);
        }

        public String toString() {
            return "Repositioned(container=" + this.container + ", id=" + this.id + ", x=" + this.x + ", y=" + this.y + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AnnotationEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent$Rescaled;", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationEvent;", "container", "Lcom/amazon/maps/engagement/widget/annotation/AnnotationFrameLayout;", "id", "", "x", "", "y", "width", "height", "<init>", "(Lcom/amazon/maps/engagement/widget/annotation/AnnotationFrameLayout;IFFII)V", "getContainer", "()Lcom/amazon/maps/engagement/widget/annotation/AnnotationFrameLayout;", "getId", "()I", "getX", "()F", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Rescaled extends AnnotationEvent {
        private final AnnotationFrameLayout container;
        private final int height;
        private final int id;
        private final int width;
        private final float x;
        private final float y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rescaled(AnnotationFrameLayout container, int i2, float f2, float f3, int i3, int i4) {
            super(null);
            Intrinsics.checkNotNullParameter(container, "container");
            this.container = container;
            this.id = i2;
            this.x = f2;
            this.y = f3;
            this.width = i3;
            this.height = i4;
        }

        public static /* synthetic */ Rescaled copy$default(Rescaled rescaled, AnnotationFrameLayout annotationFrameLayout, int i2, float f2, float f3, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                annotationFrameLayout = rescaled.container;
            }
            if ((i5 & 2) != 0) {
                i2 = rescaled.id;
            }
            if ((i5 & 4) != 0) {
                f2 = rescaled.x;
            }
            if ((i5 & 8) != 0) {
                f3 = rescaled.y;
            }
            if ((i5 & 16) != 0) {
                i3 = rescaled.width;
            }
            if ((i5 & 32) != 0) {
                i4 = rescaled.height;
            }
            int i6 = i3;
            int i7 = i4;
            return rescaled.copy(annotationFrameLayout, i2, f2, f3, i6, i7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AnnotationFrameLayout getContainer() {
            return this.container;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getY() {
            return this.y;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final Rescaled copy(AnnotationFrameLayout container, int id, float x2, float y2, int width, int height) {
            Intrinsics.checkNotNullParameter(container, "container");
            return new Rescaled(container, id, x2, y2, width, height);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rescaled)) {
                return false;
            }
            Rescaled rescaled = (Rescaled) other;
            return Intrinsics.areEqual(this.container, rescaled.container) && this.id == rescaled.id && Float.compare(this.x, rescaled.x) == 0 && Float.compare(this.y, rescaled.y) == 0 && this.width == rescaled.width && this.height == rescaled.height;
        }

        public final AnnotationFrameLayout getContainer() {
            return this.container;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getId() {
            return this.id;
        }

        public final int getWidth() {
            return this.width;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public int hashCode() {
            return Integer.hashCode(this.height) + F$$ExternalSyntheticOutline0.m(this.width, MetricSchema$$ExternalSyntheticOutline1.m(this.y, MetricSchema$$ExternalSyntheticOutline1.m(this.x, F$$ExternalSyntheticOutline0.m(this.id, this.container.hashCode() * 31, 31), 31), 31), 31);
        }

        public String toString() {
            AnnotationFrameLayout annotationFrameLayout = this.container;
            int i2 = this.id;
            float f2 = this.x;
            float f3 = this.y;
            int i3 = this.width;
            int i4 = this.height;
            StringBuilder sb = new StringBuilder("Rescaled(container=");
            sb.append(annotationFrameLayout);
            sb.append(", id=");
            sb.append(i2);
            sb.append(", x=");
            GraphLocation$$ExternalSyntheticOutline0.m(sb, f2, ", y=", f3, ", width=");
            return BackEventCompat$$ExternalSyntheticOutline3.m(i3, i4, ", height=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
        }
    }

    private AnnotationEvent() {
    }

    public /* synthetic */ AnnotationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
