package com.nimbusds.jose.shaded.gson;

/* JADX INFO: loaded from: classes17.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.nimbusds.jose.shaded.gson.LongSerializationPolicy.1
        @Override // com.nimbusds.jose.shaded.gson.LongSerializationPolicy
        public JsonElement serialize(Long l2) {
            return l2 == null ? JsonNull.INSTANCE : new JsonPrimitive(l2);
        }
    },
    STRING { // from class: com.nimbusds.jose.shaded.gson.LongSerializationPolicy.2
        @Override // com.nimbusds.jose.shaded.gson.LongSerializationPolicy
        public JsonElement serialize(Long l2) {
            return l2 == null ? JsonNull.INSTANCE : new JsonPrimitive(l2.toString());
        }
    };

    public abstract JsonElement serialize(Long l2);
}
