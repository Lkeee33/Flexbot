package com.jayway.jsonpath;

import com.jayway.jsonpath.internal.DefaultsImpl;
import com.jayway.jsonpath.internal.Utils;
import com.jayway.jsonpath.spi.json.JsonProvider;
import com.jayway.jsonpath.spi.json.JsonSmartJsonProvider;
import com.jayway.jsonpath.spi.mapper.MappingProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes16.dex */
public final class Configuration {
    private static Defaults DEFAULTS;
    public final Collection<EvaluationListener> evaluationListeners;
    public final JsonProvider jsonProvider;
    public final MappingProvider mappingProvider;
    public final Set<Option> options;

    public static class ConfigurationBuilder {
        public JsonProvider jsonProvider;
        public MappingProvider mappingProvider;
        public final EnumSet<Option> options = EnumSet.noneOf(Option.class);
        public List evaluationListener = new ArrayList();

        public final Configuration build() {
            if (this.jsonProvider == null || this.mappingProvider == null) {
                Defaults effectiveDefaults = Configuration.getEffectiveDefaults();
                if (this.jsonProvider == null) {
                    ((DefaultsImpl) effectiveDefaults).getClass();
                    this.jsonProvider = new JsonSmartJsonProvider();
                }
                if (this.mappingProvider == null) {
                    this.mappingProvider = ((DefaultsImpl) effectiveDefaults).mappingProvider;
                }
            }
            return new Configuration(this.jsonProvider, this.mappingProvider, this.options, this.evaluationListener);
        }
    }

    public interface Defaults {
    }

    public Configuration() {
        throw null;
    }

    public Configuration(JsonProvider jsonProvider, MappingProvider mappingProvider, EnumSet enumSet, List list) {
        Utils.notNull(jsonProvider, "jsonProvider can not be null", new Object[0]);
        Utils.notNull(mappingProvider, "mappingProvider can not be null", new Object[0]);
        Utils.notNull(enumSet, "setOptions can not be null", new Object[0]);
        Utils.notNull(list, "evaluationListeners can not be null", new Object[0]);
        this.jsonProvider = jsonProvider;
        this.mappingProvider = mappingProvider;
        this.options = Collections.unmodifiableSet(enumSet);
        this.evaluationListeners = Collections.unmodifiableCollection(list);
    }

    public static ConfigurationBuilder builder() {
        return new ConfigurationBuilder();
    }

    public static Configuration defaultConfiguration() {
        Defaults effectiveDefaults = getEffectiveDefaults();
        ConfigurationBuilder configurationBuilderBuilder = builder();
        ((DefaultsImpl) effectiveDefaults).getClass();
        configurationBuilderBuilder.jsonProvider = new JsonSmartJsonProvider();
        configurationBuilderBuilder.options.addAll(EnumSet.noneOf(Option.class));
        return configurationBuilderBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Defaults getEffectiveDefaults() {
        Defaults defaults = DEFAULTS;
        return defaults == null ? DefaultsImpl.INSTANCE : defaults;
    }

    public static synchronized void setDefaults(Defaults defaults) {
        DEFAULTS = defaults;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Configuration.class == obj.getClass()) {
            Configuration configuration = (Configuration) obj;
            if (this.jsonProvider.getClass() == configuration.jsonProvider.getClass() && this.mappingProvider.getClass() == configuration.mappingProvider.getClass() && Objects.equals(this.options, configuration.options)) {
                return true;
            }
        }
        return false;
    }
}
