package com.withpersona.sdk2.jsonlogic.operations.array;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayOperationInputData.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ArrayOperationInputData {
    public final java.util.Map<String, Object> mappingOperation;
    public final List<Object> operationData;
    public final Object operationDefault;

    public ArrayOperationInputData(List<? extends Object> list, java.util.Map<String, ? extends Object> map, Object obj) {
        this.operationData = list;
        this.mappingOperation = map;
        this.operationDefault = obj;
    }

    public static ArrayOperationInputData copy$default(ArrayOperationInputData arrayOperationInputData, List list, java.util.Map map, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            list = arrayOperationInputData.operationData;
        }
        if ((i2 & 2) != 0) {
            map = arrayOperationInputData.mappingOperation;
        }
        if ((i2 & 4) != 0) {
            obj = arrayOperationInputData.operationDefault;
        }
        arrayOperationInputData.getClass();
        return new ArrayOperationInputData(list, map, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArrayOperationInputData)) {
            return false;
        }
        ArrayOperationInputData arrayOperationInputData = (ArrayOperationInputData) obj;
        return Intrinsics.areEqual(this.operationData, arrayOperationInputData.operationData) && Intrinsics.areEqual(this.mappingOperation, arrayOperationInputData.mappingOperation) && Intrinsics.areEqual(this.operationDefault, arrayOperationInputData.operationDefault);
    }

    public final int hashCode() {
        List<Object> list = this.operationData;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        java.util.Map<String, Object> map = this.mappingOperation;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.operationDefault;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArrayOperationInputData(operationData=");
        sb.append(this.operationData);
        sb.append(", mappingOperation=");
        sb.append(this.mappingOperation);
        sb.append(", operationDefault=");
        return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(sb, this.operationDefault, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
