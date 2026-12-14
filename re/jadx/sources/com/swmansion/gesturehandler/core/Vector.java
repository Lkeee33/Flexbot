package com.swmansion.gesturehandler.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Vector {
    private static final double MINIMAL_RECOGNIZABLE_MAGNITUDE = 0.1d;
    public final double magnitude;
    public final double unitX;
    public final double unitY;
    public static final Companion Companion = new Companion(0);
    private static final Vector VECTOR_LEFT = new Vector(-1.0d, 0.0d);
    private static final Vector VECTOR_RIGHT = new Vector(1.0d, 0.0d);
    private static final Vector VECTOR_UP = new Vector(0.0d, -1.0d);
    private static final Vector VECTOR_DOWN = new Vector(0.0d, 1.0d);
    private static final Vector VECTOR_RIGHT_UP = new Vector(1.0d, -1.0d);
    private static final Vector VECTOR_RIGHT_DOWN = new Vector(1.0d, 1.0d);
    private static final Vector VECTOR_LEFT_UP = new Vector(-1.0d, -1.0d);
    private static final Vector VECTOR_LEFT_DOWN = new Vector(-1.0d, 1.0d);
    private static final Vector VECTOR_ZERO = new Vector(0.0d, 0.0d);

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swmansion/gesturehandler/core/Vector$Companion;", "", "<init>", "()V", "Lcom/swmansion/gesturehandler/core/Vector;", "VECTOR_LEFT", "Lcom/swmansion/gesturehandler/core/Vector;", "VECTOR_RIGHT", "VECTOR_UP", "VECTOR_DOWN", "VECTOR_RIGHT_UP", "VECTOR_RIGHT_DOWN", "VECTOR_LEFT_UP", "VECTOR_LEFT_DOWN", "VECTOR_ZERO", "", "MINIMAL_RECOGNIZABLE_MAGNITUDE", "D", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public Vector(double d2, double d3) {
        double dHypot = Math.hypot(d2, d3);
        this.magnitude = dHypot;
        boolean z2 = dHypot > 0.1d;
        this.unitX = z2 ? d2 / dHypot : 0.0d;
        this.unitY = z2 ? d3 / dHypot : 0.0d;
    }
}
