package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public class ExtensionRegistry extends ExtensionRegistryLite {
    public static final /* synthetic */ int $r8$clinit = 0;
    static final ExtensionRegistry EMPTY_REGISTRY = new ExtensionRegistry(0);
    public final Map<String, ExtensionInfo> immutableExtensionsByName;
    public final Map<DescriptorIntPair, ExtensionInfo> immutableExtensionsByNumber;
    public final Map<String, ExtensionInfo> mutableExtensionsByName;
    public final Map<DescriptorIntPair, ExtensionInfo> mutableExtensionsByNumber;

    public static final class DescriptorIntPair {
        public final Descriptors.Descriptor descriptor;
        public final int number;

        public DescriptorIntPair(Descriptors.Descriptor descriptor, int i2) {
            this.descriptor = descriptor;
            this.number = i2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof DescriptorIntPair)) {
                return false;
            }
            DescriptorIntPair descriptorIntPair = (DescriptorIntPair) obj;
            return this.descriptor == descriptorIntPair.descriptor && this.number == descriptorIntPair.number;
        }

        public final int hashCode() {
            return (this.descriptor.hashCode() * 65535) + this.number;
        }
    }

    public static final class ExtensionInfo {
        public final Message defaultInstance;
        public final Descriptors.FieldDescriptor descriptor;

        public ExtensionInfo(Descriptors.FieldDescriptor fieldDescriptor, Message message) {
            this.descriptor = fieldDescriptor;
            this.defaultInstance = message;
        }
    }

    private ExtensionRegistry() {
        this.immutableExtensionsByName = new HashMap();
        new HashMap();
        this.immutableExtensionsByNumber = new HashMap();
        new HashMap();
    }

    public ExtensionRegistry(int i2) {
        super(ExtensionRegistryLite.EMPTY_REGISTRY_LITE);
        Map map = Collections.EMPTY_MAP;
        this.immutableExtensionsByName = map;
        this.mutableExtensionsByName = map;
        this.immutableExtensionsByNumber = map;
        this.mutableExtensionsByNumber = map;
    }

    public static ExtensionRegistry getEmptyRegistry() {
        return EMPTY_REGISTRY;
    }

    public static ExtensionInfo newExtensionInfo(Extension<?, ?> extension) {
        if (extension.getDescriptor().type.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return new ExtensionInfo(extension.getDescriptor(), null);
        }
        if (extension.getMessageDefaultInstance() != null) {
            return new ExtensionInfo(extension.getDescriptor(), extension.getMessageDefaultInstance());
        }
        throw new IllegalStateException("Registered message-type extension had null default instance: " + extension.getDescriptor().fullName);
    }

    public static ExtensionRegistry newInstance() {
        return new ExtensionRegistry();
    }
}
