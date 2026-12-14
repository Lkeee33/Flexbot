package com.google.protobuf;

import a.G$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes15.dex */
public final class MapEntry<K, V> extends AbstractMessage {
    public volatile int cachedSerializedSize;
    public final K key;
    public final Metadata<K, V> metadata;
    public final V value;

    public static class Builder<K, V> extends AbstractMessage.Builder<Builder<K, V>> {
        public boolean hasKey;
        public boolean hasValue;
        public K key;
        public final Metadata<K, V> metadata;
        public V value;

        public Builder(Metadata<K, V> metadata, K k2, V v2, boolean z2, boolean z3) {
            this.metadata = metadata;
            this.key = k2;
            this.value = v2;
            this.hasKey = z2;
            this.hasValue = z3;
        }

        @Override // com.google.protobuf.Message.Builder
        public final Message.Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MapEntry<K, V> build() {
            MapEntry<K, V> mapEntry = new MapEntry<>(this.metadata, this.key, this.value);
            if (mapEntry.isInitialized()) {
                return mapEntry;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) mapEntry);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final Message buildPartial() {
            return new MapEntry(this.metadata, this.key, this.value);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public final MessageLite buildPartial() {
            return new MapEntry(this.metadata, this.key, this.value);
        }

        public final void checkFieldDescriptor(Descriptors.FieldDescriptor fieldDescriptor) {
            Descriptors.Descriptor descriptor = fieldDescriptor.containingType;
            Metadata<K, V> metadata = this.metadata;
            if (descriptor == metadata.descriptor) {
                return;
            }
            throw new RuntimeException("Wrong FieldDescriptor \"" + fieldDescriptor.fullName + "\" used in message \"" + metadata.descriptor.fullName);
        }

        @Override // com.google.protobuf.Message.Builder
        public final Message.Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            checkFieldDescriptor(fieldDescriptor);
            int i2 = fieldDescriptor.proto.number_;
            Metadata<K, V> metadata = this.metadata;
            if (i2 == 1) {
                this.key = metadata.defaultKey;
                this.hasKey = false;
                return this;
            }
            this.value = metadata.defaultValue;
            this.hasValue = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public final Builder<K, V> mo10830clone() {
            return new Builder<>(this.metadata, this.key, this.value, this.hasKey, this.hasValue);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.MessageOrBuilder
        public final Map<Descriptors.FieldDescriptor, Object> getAllFields() {
            TreeMap treeMap = new TreeMap();
            for (Descriptors.FieldDescriptor fieldDescriptor : this.metadata.descriptor.getFields()) {
                if (hasField(fieldDescriptor)) {
                    treeMap.put(fieldDescriptor, getField(fieldDescriptor));
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final Message getDefaultInstanceForType() {
            Metadata<K, V> metadata = this.metadata;
            return new MapEntry(metadata, metadata.defaultKey, metadata.defaultValue);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final MessageLite getDefaultInstanceForType() {
            Metadata<K, V> metadata = this.metadata;
            return new MapEntry(metadata, metadata.defaultKey, metadata.defaultValue);
        }

        @Override // com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final Descriptors.Descriptor getDescriptorForType() {
            return this.metadata.descriptor;
        }

        @Override // com.google.protobuf.MessageOrBuilder
        public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
            checkFieldDescriptor(fieldDescriptor);
            Object obj = fieldDescriptor.proto.number_ == 1 ? this.key : this.value;
            return fieldDescriptor.type == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.getEnumType().findValueByNumberCreatingIfUnknown(((Integer) obj).intValue()) : obj;
        }

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return UnknownFieldSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.MessageOrBuilder
        public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
            checkFieldDescriptor(fieldDescriptor);
            return fieldDescriptor.proto.number_ == 1 ? this.hasKey : this.hasValue;
        }

        @Override // com.google.protobuf.Message.Builder
        public final Message.Builder newBuilderForField(Descriptors.FieldDescriptor fieldDescriptor) {
            checkFieldDescriptor(fieldDescriptor);
            if (fieldDescriptor.proto.number_ == 2 && fieldDescriptor.type.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                return ((Message) this.value).newBuilderForType();
            }
            throw new RuntimeException(G$$ExternalSyntheticOutline0.m(new StringBuilder(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR), fieldDescriptor.fullName, "\" is not a message value field."));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v12 */
        /* JADX WARN: Type inference failed for: r4v13 */
        /* JADX WARN: Type inference failed for: r4v3, types: [V] */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // com.google.protobuf.Message.Builder
        public final Message.Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            ?? r4;
            checkFieldDescriptor(fieldDescriptor);
            if (fieldDescriptor.proto.number_ == 1) {
                this.key = obj;
                this.hasKey = true;
                return this;
            }
            Descriptors.FieldDescriptor.Type type = fieldDescriptor.type;
            if (type == Descriptors.FieldDescriptor.Type.ENUM) {
                r4 = (V) Integer.valueOf(((Descriptors.EnumValueDescriptor) obj).proto.number_);
            } else {
                r4 = obj;
                r4 = obj;
                if (type == Descriptors.FieldDescriptor.Type.MESSAGE && obj != 0) {
                    Metadata<K, V> metadata = this.metadata;
                    boolean zIsInstance = metadata.defaultValue.getClass().isInstance(obj);
                    r4 = obj;
                    if (!zIsInstance) {
                        r4 = (V) ((Message) metadata.defaultValue).toBuilder().mergeFrom((Message) obj).build();
                    }
                }
            }
            this.value = (V) r4;
            this.hasValue = true;
            return this;
        }

        @Override // com.google.protobuf.Message.Builder
        public final Message.Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return this;
        }
    }

    public static final class Metadata<K, V> extends MapEntryLite.Metadata<K, V> {
        public final Descriptors.Descriptor descriptor;
        public final AnonymousClass1 parser;

        public Metadata(Descriptors.Descriptor descriptor, MapEntry<K, V> mapEntry, WireFormat.FieldType fieldType, WireFormat.FieldType fieldType2) {
            super(fieldType, mapEntry.key, fieldType2, mapEntry.value);
            this.descriptor = descriptor;
            this.parser = new AbstractParser<MapEntry<K, V>>() { // from class: com.google.protobuf.MapEntry.Metadata.1
                @Override // com.google.protobuf.Parser
                public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new MapEntry(Metadata.this, codedInputStream, extensionRegistryLite);
                }
            };
        }
    }

    public MapEntry() throws InvalidProtocolBufferException {
        throw null;
    }

    public MapEntry(Descriptors.Descriptor descriptor, WireFormat.FieldType fieldType, K k2, WireFormat.FieldType fieldType2, V v2) {
        this.cachedSerializedSize = -1;
        this.key = k2;
        this.value = v2;
        this.metadata = new Metadata<>(descriptor, this, fieldType, fieldType2);
    }

    public MapEntry(Metadata metadata, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this.cachedSerializedSize = -1;
        try {
            this.metadata = metadata;
            Map.Entry entry = MapEntryLite.parseEntry(codedInputStream, metadata, extensionRegistryLite);
            this.key = (K) entry.getKey();
            this.value = (V) entry.getValue();
        } catch (InvalidProtocolBufferException e2) {
            e2.unfinishedMessage = this;
            throw e2;
        } catch (IOException e3) {
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
            invalidProtocolBufferException.unfinishedMessage = this;
            throw invalidProtocolBufferException;
        }
    }

    public MapEntry(Metadata metadata, K k2, V v2) {
        this.cachedSerializedSize = -1;
        this.key = k2;
        this.value = v2;
        this.metadata = metadata;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> boolean isInitialized(Metadata metadata, V v2) {
        if (metadata.valueType.getJavaType() == WireFormat.JavaType.MESSAGE) {
            return ((MessageLite) v2).isInitialized();
        }
        return true;
    }

    public static <K, V> MapEntry<K, V> newDefaultInstance(Descriptors.Descriptor descriptor, WireFormat.FieldType fieldType, K k2, WireFormat.FieldType fieldType2, V v2) {
        return new MapEntry<>(descriptor, fieldType, k2, fieldType2, v2);
    }

    public final void checkFieldDescriptor$1(Descriptors.FieldDescriptor fieldDescriptor) {
        Descriptors.Descriptor descriptor = fieldDescriptor.containingType;
        Metadata<K, V> metadata = this.metadata;
        if (descriptor == metadata.descriptor) {
            return;
        }
        throw new RuntimeException("Wrong FieldDescriptor \"" + fieldDescriptor.fullName + "\" used in message \"" + metadata.descriptor.fullName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.MessageOrBuilder
    public final Map<Descriptors.FieldDescriptor, Object> getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (Descriptors.FieldDescriptor fieldDescriptor : this.metadata.descriptor.getFields()) {
            checkFieldDescriptor$1(fieldDescriptor);
            treeMap.put(fieldDescriptor, getField(fieldDescriptor));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final Message getDefaultInstanceForType() {
        Metadata<K, V> metadata = this.metadata;
        return new MapEntry(metadata, metadata.defaultKey, metadata.defaultValue);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final MessageLite getDefaultInstanceForType() {
        Metadata<K, V> metadata = this.metadata;
        return new MapEntry(metadata, metadata.defaultKey, metadata.defaultValue);
    }

    @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final Descriptors.Descriptor getDescriptorForType() {
        return this.metadata.descriptor;
    }

    @Override // com.google.protobuf.MessageOrBuilder
    public final Object getField(Descriptors.FieldDescriptor fieldDescriptor) {
        checkFieldDescriptor$1(fieldDescriptor);
        Object obj = fieldDescriptor.proto.number_ == 1 ? this.key : this.value;
        return fieldDescriptor.type == Descriptors.FieldDescriptor.Type.ENUM ? fieldDescriptor.getEnumType().findValueByNumberCreatingIfUnknown(((Integer) obj).intValue()) : obj;
    }

    @Override // com.google.protobuf.MessageLite
    public final Parser<MapEntry<K, V>> getParserForType() {
        return this.metadata.parser;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final int getSerializedSize() {
        if (this.cachedSerializedSize != -1) {
            return this.cachedSerializedSize;
        }
        int iComputeSerializedSize = MapEntryLite.computeSerializedSize(this.metadata, this.key, this.value);
        this.cachedSerializedSize = iComputeSerializedSize;
        return iComputeSerializedSize;
    }

    @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return UnknownFieldSet.getDefaultInstance();
    }

    @Override // com.google.protobuf.MessageOrBuilder
    public final boolean hasField(Descriptors.FieldDescriptor fieldDescriptor) {
        checkFieldDescriptor$1(fieldDescriptor);
        return true;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final boolean isInitialized() {
        return isInitialized(this.metadata, this.value);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Builder<K, V> newBuilderForType() {
        Metadata<K, V> metadata = this.metadata;
        return new Builder<>(metadata, metadata.defaultKey, metadata.defaultValue, false, false);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final Message.Builder toBuilder() {
        return new Builder(this.metadata, this.key, this.value, true, true);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public final MessageLite.Builder toBuilder() {
        return new Builder(this.metadata, this.key, this.value, true, true);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public final void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        MapEntryLite.writeTo(codedOutputStream, this.metadata, this.key, this.value);
    }
}
