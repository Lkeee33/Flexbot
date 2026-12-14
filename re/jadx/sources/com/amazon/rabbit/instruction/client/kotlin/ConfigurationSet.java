package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigurationSet.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet$Builder;)V", "appConfigTypeToProgramConfigurationMap", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration;", "getAppConfigTypeToProgramConfigurationMap", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConfigurationSet {
    private final Map<String, ProgramConfiguration> appConfigTypeToProgramConfigurationMap;

    /* JADX INFO: compiled from: ConfigurationSet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u00020\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005J\u0006\u0010\r\u001a\u00020\u000eR(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet$Builder;", "", "<init>", "()V", "internalappConfigTypeToProgramConfigurationMap", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ProgramConfiguration;", "getInternalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "appConfigTypeToProgramConfigurationMap", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<String, ProgramConfiguration> internalappConfigTypeToProgramConfigurationMap;

        public final Builder appConfigTypeToProgramConfigurationMap(Map<String, ProgramConfiguration> appConfigTypeToProgramConfigurationMap) {
            this.internalappConfigTypeToProgramConfigurationMap = appConfigTypeToProgramConfigurationMap;
            return this;
        }

        public final ConfigurationSet build() {
            return new ConfigurationSet(this, null);
        }

        public final Map<String, ProgramConfiguration> getInternalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalappConfigTypeToProgramConfigurationMap;
        }

        public final void setInternalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release(Map<String, ProgramConfiguration> map) {
            this.internalappConfigTypeToProgramConfigurationMap = map;
        }
    }

    private ConfigurationSet(Builder builder) {
        Map<String, ProgramConfiguration> internalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release);
        this.appConfigTypeToProgramConfigurationMap = internalappConfigTypeToProgramConfigurationMap$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ ConfigurationSet(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ConfigurationSet.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ConfigurationSet");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ConfigurationSet) other).hashCode()));
    }

    public final Map<String, ProgramConfiguration> getAppConfigTypeToProgramConfigurationMap() {
        return this.appConfigTypeToProgramConfigurationMap;
    }

    public int hashCode() {
        return this.appConfigTypeToProgramConfigurationMap.toString().hashCode();
    }
}
