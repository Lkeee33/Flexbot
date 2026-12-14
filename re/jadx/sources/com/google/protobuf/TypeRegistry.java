package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes15.dex */
public final class TypeRegistry {
    private static final Logger logger = Logger.getLogger(TypeRegistry.class.getName());
    public final Map<String, Descriptors.Descriptor> types = Collections.EMPTY_MAP;

    public static final class Builder {
        private Builder() {
            new HashSet();
            new HashMap();
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }
    }

    public static class EmptyTypeRegistryHolder {
        private static final TypeRegistry EMPTY;

        static {
            Map map = Collections.EMPTY_MAP;
            EMPTY = new TypeRegistry();
        }

        private EmptyTypeRegistryHolder() {
        }
    }

    public static TypeRegistry getEmptyTypeRegistry() {
        return EmptyTypeRegistryHolder.EMPTY;
    }

    private static String getTypeName(String str) throws InvalidProtocolBufferException {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length != 1) {
            return strArrSplit[strArrSplit.length - 1];
        }
        throw new InvalidProtocolBufferException("Invalid type url found: ".concat(str));
    }

    public static Builder newBuilder() {
        return new Builder(0);
    }

    public final Descriptors.Descriptor getDescriptorForTypeUrl(String str) throws InvalidProtocolBufferException {
        return this.types.get(getTypeName(str));
    }
}
