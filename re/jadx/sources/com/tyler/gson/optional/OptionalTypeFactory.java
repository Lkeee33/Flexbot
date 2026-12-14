package com.tyler.gson.optional;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.ParameterizedType;

/* JADX INFO: loaded from: classes19.dex */
public abstract class OptionalTypeFactory implements TypeAdapterFactory {
    public static final OptionalTypeFactory forGuava() {
        return new GuavaOptionalTypeFactory();
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        if (isOptionalType(typeToken)) {
            return newOptionalAdapter(gson.getAdapter(TypeToken.get(((ParameterizedType) typeToken.getType()).getActualTypeArguments()[0])));
        }
        return null;
    }

    public abstract <T> boolean isOptionalType(TypeToken<T> typeToken);

    public abstract GuavaOptionalTypeFactory.GuavaOptionalAdapter newOptionalAdapter(TypeAdapter typeAdapter);
}
