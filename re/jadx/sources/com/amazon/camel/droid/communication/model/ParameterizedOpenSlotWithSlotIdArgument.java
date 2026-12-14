package com.amazon.camel.droid.communication.model;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes23.dex */
public class ParameterizedOpenSlotWithSlotIdArgument {

    @JsonProperty("a")
    private Integer slotId;

    public static class ParameterizedOpenSlotWithSlotIdArgumentBuilder {
        private Integer slotId;

        public ParameterizedOpenSlotWithSlotIdArgument build() {
            return new ParameterizedOpenSlotWithSlotIdArgument(this.slotId);
        }

        @JsonProperty("a")
        public ParameterizedOpenSlotWithSlotIdArgumentBuilder slotId(Integer num) {
            if (num == null) {
                throw new NullPointerException("slotId is marked non-null but is null");
            }
            this.slotId = num;
            return this;
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(new StringBuilder("ParameterizedOpenSlotWithSlotIdArgument.ParameterizedOpenSlotWithSlotIdArgumentBuilder(slotId="), this.slotId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public ParameterizedOpenSlotWithSlotIdArgument(Integer num) {
        if (num == null) {
            throw new NullPointerException("slotId is marked non-null but is null");
        }
        this.slotId = num;
    }

    public static ParameterizedOpenSlotWithSlotIdArgumentBuilder builder() {
        return new ParameterizedOpenSlotWithSlotIdArgumentBuilder();
    }

    public Integer getSlotId() {
        return this.slotId;
    }
}
