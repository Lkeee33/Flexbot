package com.withpersona.sdk2.jsonlogic.operations.array.occurence;

import androidx.camera.core.impl.AutoValue_Config_Option$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OccurrenceCheckInputData.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class OccurrenceCheckInputData {
    public final Map<String, Object> mappingOperation;
    public final List<Object> operationData;
    public final Object operationDefault;

    public OccurrenceCheckInputData(List<? extends Object> operationData, Map<String, ? extends Object> mappingOperation, Object obj) {
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(mappingOperation, "mappingOperation");
        this.operationData = operationData;
        this.mappingOperation = mappingOperation;
        this.operationDefault = obj;
    }

    public static OccurrenceCheckInputData copy$default(OccurrenceCheckInputData occurrenceCheckInputData, List operationData, Map mappingOperation, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            operationData = occurrenceCheckInputData.operationData;
        }
        if ((i2 & 2) != 0) {
            mappingOperation = occurrenceCheckInputData.mappingOperation;
        }
        if ((i2 & 4) != 0) {
            obj = occurrenceCheckInputData.operationDefault;
        }
        occurrenceCheckInputData.getClass();
        Intrinsics.checkNotNullParameter(operationData, "operationData");
        Intrinsics.checkNotNullParameter(mappingOperation, "mappingOperation");
        return new OccurrenceCheckInputData(operationData, mappingOperation, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OccurrenceCheckInputData)) {
            return false;
        }
        OccurrenceCheckInputData occurrenceCheckInputData = (OccurrenceCheckInputData) obj;
        return Intrinsics.areEqual(this.operationData, occurrenceCheckInputData.operationData) && Intrinsics.areEqual(this.mappingOperation, occurrenceCheckInputData.mappingOperation) && Intrinsics.areEqual(this.operationDefault, occurrenceCheckInputData.operationDefault);
    }

    public final int hashCode() {
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.mappingOperation, this.operationData.hashCode() * 31, 31);
        Object obj = this.operationDefault;
        return iM + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OccurrenceCheckInputData(operationData=");
        sb.append(this.operationData);
        sb.append(", mappingOperation=");
        sb.append(this.mappingOperation);
        sb.append(", operationDefault=");
        return AutoValue_Config_Option$$ExternalSyntheticOutline0.m(sb, this.operationDefault, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
