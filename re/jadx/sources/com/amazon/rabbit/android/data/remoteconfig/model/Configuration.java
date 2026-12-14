package com.amazon.rabbit.android.data.remoteconfig.model;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Configuration {
    private final List<ConfigSpecifications> configs;
    private final String version;

    public static class RemoteConfigurationBuilder {
        private List<ConfigSpecifications> configs;
        private String version;

        public Configuration build() {
            return new Configuration(this, 0);
        }

        public RemoteConfigurationBuilder withConfigs(List<ConfigSpecifications> list) {
            this.configs = list;
            return this;
        }

        public RemoteConfigurationBuilder withVersion(String str) {
            this.version = str;
            return this;
        }
    }

    private Configuration(RemoteConfigurationBuilder remoteConfigurationBuilder) {
        this.configs = remoteConfigurationBuilder.configs;
        this.version = remoteConfigurationBuilder.version;
    }

    public /* synthetic */ Configuration(RemoteConfigurationBuilder remoteConfigurationBuilder, int i2) {
        this(remoteConfigurationBuilder);
    }

    public List<ConfigSpecifications> getConfigs() {
        return this.configs;
    }

    public String getVersion() {
        return this.version;
    }
}
