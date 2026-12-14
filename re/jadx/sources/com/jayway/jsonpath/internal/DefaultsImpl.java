package com.jayway.jsonpath.internal;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.spi.mapper.JsonSmartMappingProvider;

/* JADX INFO: loaded from: classes16.dex */
public final class DefaultsImpl implements Configuration.Defaults {
    public static final DefaultsImpl INSTANCE = new DefaultsImpl();
    public final JsonSmartMappingProvider mappingProvider = new JsonSmartMappingProvider();

    private DefaultsImpl() {
    }
}
