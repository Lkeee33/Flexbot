package com.scandit.datacapture.id.internal.module.viz;

import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.id.data.IdSide;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VizBackendExtensions.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class Field<T> {
    public final Quadrilateral bounds;
    public final IdSide side;
    public final T value;

    public Field(T t2, Quadrilateral quadrilateral, IdSide idSide) {
        this.value = t2;
        this.bounds = quadrilateral;
        this.side = idSide;
    }

    public static Field copy$default(Field field, Object obj, Quadrilateral quadrilateral, IdSide idSide, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = field.value;
        }
        if ((i2 & 2) != 0) {
            quadrilateral = field.bounds;
        }
        if ((i2 & 4) != 0) {
            idSide = field.side;
        }
        field.getClass();
        return new Field(obj, quadrilateral, idSide);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Field)) {
            return false;
        }
        Field field = (Field) obj;
        return Intrinsics.areEqual(this.value, field.value) && Intrinsics.areEqual(this.bounds, field.bounds) && this.side == field.side;
    }

    public final int hashCode() {
        T t2 = this.value;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        Quadrilateral quadrilateral = this.bounds;
        int iHashCode2 = (iHashCode + (quadrilateral == null ? 0 : quadrilateral.hashCode())) * 31;
        IdSide idSide = this.side;
        return iHashCode2 + (idSide != null ? idSide.hashCode() : 0);
    }

    public final String toString() {
        return "Field(value=" + this.value + ", bounds=" + this.bounds + ", side=" + this.side + ')';
    }
}
