package com.tyler.gson.optional;

import com.google.common.base.Optional;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.ParameterizedType;

/* JADX INFO: loaded from: classes19.dex */
public class GuavaOptionalTypeFactory extends OptionalTypeFactory {

    public static class GuavaOptionalAdapter<T> extends OptionalTypeAdapter<Optional<T>, T> {
        @Override // com.tyler.gson.optional.OptionalTypeAdapter
        public final Optional emptyOptional$1() {
            return Optional.absent();
        }

        @Override // com.tyler.gson.optional.OptionalTypeAdapter
        public final Object getValue(Object obj) {
            return ((Optional) obj).get();
        }

        @Override // com.tyler.gson.optional.OptionalTypeAdapter
        public final boolean isPresent(Object obj) {
            return ((Optional) obj).isPresent();
        }

        @Override // com.tyler.gson.optional.OptionalTypeAdapter
        public final Optional presentOptional(Object obj) {
            return Optional.of(obj);
        }
    }

    @Override // com.tyler.gson.optional.OptionalTypeFactory
    public final <T> boolean isOptionalType(TypeToken<T> typeToken) {
        return typeToken.getRawType() == Optional.class && (typeToken.getType() instanceof ParameterizedType);
    }

    @Override // com.tyler.gson.optional.OptionalTypeFactory
    public final GuavaOptionalAdapter newOptionalAdapter(TypeAdapter typeAdapter) {
        return new GuavaOptionalAdapter(typeAdapter);
    }
}
