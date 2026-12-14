package com.jayway.jsonpath.spi.mapper;

import com.jayway.jsonpath.Configuration;

/* JADX INFO: loaded from: classes16.dex */
public interface MappingProvider {
    <T> T map(Object obj, Class<T> cls, Configuration configuration);
}
