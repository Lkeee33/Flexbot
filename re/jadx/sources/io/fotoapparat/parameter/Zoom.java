package io.fotoapparat.parameter;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Zoom.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lio/fotoapparat/parameter/Zoom;", "", "()V", "FixedZoom", "VariableZoom", "Lio/fotoapparat/parameter/Zoom$FixedZoom;", "Lio/fotoapparat/parameter/Zoom$VariableZoom;", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
public abstract class Zoom {

    /* JADX INFO: compiled from: Zoom.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/fotoapparat/parameter/Zoom$FixedZoom;", "Lio/fotoapparat/parameter/Zoom;", "()V", "fotoapparat_release"}, k = 1, mv = {1, 1, 13})
    public static final class FixedZoom extends Zoom {
        public static final FixedZoom INSTANCE = new FixedZoom();

        private FixedZoom() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: Zoom.kt */
    public static final class VariableZoom extends Zoom {
        public final int maxZoom;
        public final List<Integer> zoomRatios;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VariableZoom(int i2, List<Integer> zoomRatios) {
            super(0);
            Intrinsics.checkParameterIsNotNull(zoomRatios, "zoomRatios");
            this.maxZoom = i2;
            this.zoomRatios = zoomRatios;
        }

        public static VariableZoom copy$default(VariableZoom variableZoom, int i2, List zoomRatios, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = variableZoom.maxZoom;
            }
            if ((i3 & 2) != 0) {
                zoomRatios = variableZoom.zoomRatios;
            }
            variableZoom.getClass();
            Intrinsics.checkParameterIsNotNull(zoomRatios, "zoomRatios");
            return new VariableZoom(i2, zoomRatios);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VariableZoom)) {
                return false;
            }
            VariableZoom variableZoom = (VariableZoom) obj;
            return this.maxZoom == variableZoom.maxZoom && Intrinsics.areEqual(this.zoomRatios, variableZoom.zoomRatios);
        }

        public final int hashCode() {
            int i2 = this.maxZoom * 31;
            List<Integer> list = this.zoomRatios;
            return i2 + (list != null ? list.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VariableZoom(maxZoom=");
            sb.append(this.maxZoom);
            sb.append(", zoomRatios=");
            return D$$ExternalSyntheticOutline0.m(sb, this.zoomRatios, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private Zoom() {
    }

    public /* synthetic */ Zoom(int i2) {
        this();
    }
}
