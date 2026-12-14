package com.fasterxml.jackson.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ObjectCodec extends TreeCodec implements Versioned {
    public abstract <T extends TreeNode> T readTree(JsonParser jsonParser) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, Class<T> cls) throws IOException;

    public abstract <T> T treeToValue(TreeNode treeNode, Class<T> cls) throws JsonProcessingException;

    public abstract void writeValue(JsonGenerator jsonGenerator, Object obj) throws IOException;
}
