package com.microblink.blinkid.core.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class DataMatchFieldState {
    public final DataMatchFieldType fieldType;
    public final DataMatchState state;

    public DataMatchFieldState(DataMatchFieldType fieldType, DataMatchState state) {
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(state, "state");
        this.fieldType = fieldType;
        this.state = state;
    }

    public static DataMatchFieldState copy$default(DataMatchFieldState dataMatchFieldState, DataMatchFieldType fieldType, DataMatchState state, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            fieldType = dataMatchFieldState.fieldType;
        }
        if ((i2 & 2) != 0) {
            state = dataMatchFieldState.state;
        }
        dataMatchFieldState.getClass();
        Intrinsics.checkNotNullParameter(fieldType, "fieldType");
        Intrinsics.checkNotNullParameter(state, "state");
        return new DataMatchFieldState(fieldType, state);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataMatchFieldState)) {
            return false;
        }
        DataMatchFieldState dataMatchFieldState = (DataMatchFieldState) obj;
        return this.fieldType == dataMatchFieldState.fieldType && this.state == dataMatchFieldState.state;
    }

    public final int hashCode() {
        return this.state.hashCode() + (this.fieldType.hashCode() * 31);
    }

    public final String toString() {
        return "DataMatchFieldState(fieldType=" + this.fieldType + ", state=" + this.state + ')';
    }
}
