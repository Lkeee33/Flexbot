package com.amazon.lmmaps.poisearch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/lmmaps/poisearch/BoundingCriteria;", "", "<init>", "()V", "BoundingBox", "Lcom/amazon/lmmaps/poisearch/BoundingCriteria$BoundingBox;", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BoundingCriteria {

    /* JADX INFO: compiled from: PoiSearchService.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/lmmaps/poisearch/BoundingCriteria$BoundingBox;", "Lcom/amazon/lmmaps/poisearch/BoundingCriteria;", "bounds", "Lcom/amazon/lmmaps/poisearch/CoordinateBoundingBox;", "<init>", "(Lcom/amazon/lmmaps/poisearch/CoordinateBoundingBox;)V", "getBounds", "()Lcom/amazon/lmmaps/poisearch/CoordinateBoundingBox;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BoundingBox extends BoundingCriteria {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final CoordinateBoundingBox bounds;

        /* JADX INFO: compiled from: PoiSearchService.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/lmmaps/poisearch/BoundingCriteria$BoundingBox$Companion;", "", "<init>", "()V", "containing", "Lcom/amazon/lmmaps/poisearch/BoundingCriteria$BoundingBox;", "corner1", "Lcom/amazon/lmmaps/poisearch/Coordinate;", "corner2", "bufferRatio", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ BoundingBox containing$default(Companion companion, Coordinate coordinate, Coordinate coordinate2, double d2, int i2, Object obj) {
                if ((i2 & 4) != 0) {
                    d2 = 1.0d;
                }
                return companion.containing(coordinate, coordinate2, d2);
            }

            public final BoundingBox containing(Coordinate corner1, Coordinate corner2, double bufferRatio) {
                Intrinsics.checkNotNullParameter(corner1, "corner1");
                Intrinsics.checkNotNullParameter(corner2, "corner2");
                return new BoundingBox(CoordinateBoundingBox.INSTANCE.containing(corner1, corner2, bufferRatio));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BoundingBox(CoordinateBoundingBox bounds) {
            super(null);
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.bounds = bounds;
        }

        public static /* synthetic */ BoundingBox copy$default(BoundingBox boundingBox, CoordinateBoundingBox coordinateBoundingBox, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                coordinateBoundingBox = boundingBox.bounds;
            }
            return boundingBox.copy(coordinateBoundingBox);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CoordinateBoundingBox getBounds() {
            return this.bounds;
        }

        public final BoundingBox copy(CoordinateBoundingBox bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            return new BoundingBox(bounds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BoundingBox) && Intrinsics.areEqual(this.bounds, ((BoundingBox) other).bounds);
        }

        public final CoordinateBoundingBox getBounds() {
            return this.bounds;
        }

        public int hashCode() {
            return this.bounds.hashCode();
        }

        public String toString() {
            return "BoundingBox(bounds=" + this.bounds + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private BoundingCriteria() {
    }

    public /* synthetic */ BoundingCriteria(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
