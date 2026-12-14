package com.jayway.jsonpath.internal.function.latebinding;

import com.jayway.jsonpath.internal.function.Parameter;
import com.jayway.jsonpath.spi.json.JsonProvider;

/* JADX INFO: loaded from: classes16.dex */
public final class JsonLateBindingValue implements ILateBindingValue {
    public final Parameter jsonParameter;
    public final JsonProvider jsonProvider;

    public JsonLateBindingValue(JsonProvider jsonProvider, Parameter parameter) {
        this.jsonProvider = jsonProvider;
        this.jsonParameter = parameter;
    }

    @Override // com.jayway.jsonpath.internal.function.latebinding.ILateBindingValue
    public final Object get() {
        return this.jsonProvider.parse(this.jsonParameter.json);
    }
}
