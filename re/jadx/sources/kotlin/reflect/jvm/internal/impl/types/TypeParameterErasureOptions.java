package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: TypeParameterErasureOptions.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class TypeParameterErasureOptions {
    public final boolean intersectUpperBounds;
    public final boolean leaveNonTypeParameterTypes;

    public TypeParameterErasureOptions(boolean z2, boolean z3) {
        this.leaveNonTypeParameterTypes = z2;
        this.intersectUpperBounds = z3;
    }

    public final boolean getIntersectUpperBounds() {
        return this.intersectUpperBounds;
    }

    public final boolean getLeaveNonTypeParameterTypes() {
        return this.leaveNonTypeParameterTypes;
    }
}
