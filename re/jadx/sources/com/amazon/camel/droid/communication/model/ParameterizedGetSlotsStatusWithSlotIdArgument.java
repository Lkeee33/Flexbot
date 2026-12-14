package com.amazon.camel.droid.communication.model;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes23.dex */
public class ParameterizedGetSlotsStatusWithSlotIdArgument {

    @JsonProperty("a")
    private int slotIdsVector;

    public static class ParameterizedGetSlotsStatusWithSlotIdArgumentBuilder {
        private int slotIdsVector;

        public ParameterizedGetSlotsStatusWithSlotIdArgument build() {
            return new ParameterizedGetSlotsStatusWithSlotIdArgument(this.slotIdsVector);
        }

        @JsonProperty("a")
        public ParameterizedGetSlotsStatusWithSlotIdArgumentBuilder slotIdsVector(int i2) {
            this.slotIdsVector = i2;
            return this;
        }

        public String toString() {
            return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.slotIdsVector, new StringBuilder("ParameterizedGetSlotsStatusWithSlotIdArgument.ParameterizedGetSlotsStatusWithSlotIdArgumentBuilder(slotIdsVector="));
        }
    }

    public ParameterizedGetSlotsStatusWithSlotIdArgument(int i2) {
        this.slotIdsVector = i2;
    }

    public static ParameterizedGetSlotsStatusWithSlotIdArgumentBuilder builder() {
        return new ParameterizedGetSlotsStatusWithSlotIdArgumentBuilder();
    }

    public int getSlotIdsVector() {
        return this.slotIdsVector;
    }
}
