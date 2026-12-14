package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppConfiguration.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AppConfiguration;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/AppConfiguration$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/AppConfiguration$Builder;)V", "countryCodeToConfigurationSetMap", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet;", "getCountryCodeToConfigurationSetMap", "()Ljava/util/Map;", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppConfiguration {
    private final Map<String, ConfigurationSet> countryCodeToConfigurationSetMap;

    /* JADX INFO: compiled from: AppConfiguration.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\f\u001a\u00020\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005J\u0006\u0010\r\u001a\u00020\u000eR(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/AppConfiguration$Builder;", "", "<init>", "()V", "internalcountryCodeToConfigurationSetMap", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ConfigurationSet;", "getInternalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "countryCodeToConfigurationSetMap", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/AppConfiguration;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<String, ConfigurationSet> internalcountryCodeToConfigurationSetMap;

        public final AppConfiguration build() {
            return new AppConfiguration(this, null);
        }

        public final Builder countryCodeToConfigurationSetMap(Map<String, ConfigurationSet> countryCodeToConfigurationSetMap) {
            this.internalcountryCodeToConfigurationSetMap = countryCodeToConfigurationSetMap;
            return this;
        }

        public final Map<String, ConfigurationSet> getInternalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalcountryCodeToConfigurationSetMap;
        }

        public final void setInternalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release(Map<String, ConfigurationSet> map) {
            this.internalcountryCodeToConfigurationSetMap = map;
        }
    }

    private AppConfiguration(Builder builder) {
        Map<String, ConfigurationSet> internalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release);
        this.countryCodeToConfigurationSetMap = internalcountryCodeToConfigurationSetMap$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ AppConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, AppConfiguration.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.AppConfiguration");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((AppConfiguration) other).hashCode()));
    }

    public final Map<String, ConfigurationSet> getCountryCodeToConfigurationSetMap() {
        return this.countryCodeToConfigurationSetMap;
    }

    public int hashCode() {
        return this.countryCodeToConfigurationSetMap.toString().hashCode();
    }
}
