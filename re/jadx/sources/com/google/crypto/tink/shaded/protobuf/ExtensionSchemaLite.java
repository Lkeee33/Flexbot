package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.ExtensionSchemaLite$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final int extensionNumber(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).number;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final GeneratedMessageLite.GeneratedExtension findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i2) {
        return extensionRegistryLite.extensionsByNumber.get(new ExtensionRegistryLite.ObjectIntPair(i2, messageLite));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final FieldSet<GeneratedMessageLite.ExtensionDescriptor> getExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final FieldSet<GeneratedMessageLite.ExtensionDescriptor> getMutableExtensions(Object obj) {
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet = extendableMessage.extensions;
        if (fieldSet.isImmutable) {
            extendableMessage.extensions = fieldSet.m20673clone();
        }
        return extendableMessage.extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final boolean hasExtensions(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final void makeImmutable(Object obj) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions.makeImmutable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final Object parseExtension(Object obj, CodedInputStreamReader codedInputStreamReader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj3, UnknownFieldSchema unknownFieldSchema) throws IOException {
        Object objValueOf;
        Object objNewInstance;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj2;
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = generatedExtension.descriptor;
        MessageLite messageLite = generatedExtension.messageDefaultInstance;
        int i2 = extensionDescriptor.number;
        WireFormat.FieldType fieldType = extensionDescriptor.type;
        if (extensionDescriptor.isRepeated && extensionDescriptor.isPacked) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    codedInputStreamReader.readEnumList(arrayList);
                    obj3 = SchemaUtil.filterUnknownEnumList(obj, i2, arrayList, extensionDescriptor.enumTypeMap, obj3, (UnknownFieldSchema<UT, Object>) unknownFieldSchema);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + extensionDescriptor.type);
            }
            fieldSet.setField(extensionDescriptor, arrayList);
            return obj3;
        }
        if (fieldType != WireFormat.FieldType.ENUM) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
                case 1:
                    codedInputStreamReader.requireWireType(1);
                    objValueOf = Double.valueOf(codedInputStreamReader.input.readDouble());
                    break;
                case 2:
                    codedInputStreamReader.requireWireType(5);
                    objValueOf = Float.valueOf(codedInputStreamReader.input.readFloat());
                    break;
                case 3:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Long.valueOf(codedInputStreamReader.input.readInt64());
                    break;
                case 4:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Long.valueOf(codedInputStreamReader.input.readUInt64());
                    break;
                case 5:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Integer.valueOf(codedInputStreamReader.input.readInt32());
                    break;
                case 6:
                    codedInputStreamReader.requireWireType(1);
                    objValueOf = Long.valueOf(codedInputStreamReader.input.readFixed64());
                    break;
                case 7:
                    codedInputStreamReader.requireWireType(5);
                    objValueOf = Integer.valueOf(codedInputStreamReader.input.readFixed32());
                    break;
                case 8:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Boolean.valueOf(codedInputStreamReader.input.readBool());
                    break;
                case 9:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Integer.valueOf(codedInputStreamReader.input.readUInt32());
                    break;
                case 10:
                    codedInputStreamReader.requireWireType(5);
                    objValueOf = Integer.valueOf(codedInputStreamReader.input.readSFixed32());
                    break;
                case 11:
                    codedInputStreamReader.requireWireType(1);
                    objValueOf = Long.valueOf(codedInputStreamReader.input.readSFixed64());
                    break;
                case 12:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Integer.valueOf(codedInputStreamReader.input.readSInt32());
                    break;
                case 13:
                    codedInputStreamReader.requireWireType(0);
                    objValueOf = Long.valueOf(codedInputStreamReader.input.readSInt64());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = codedInputStreamReader.readBytes();
                    break;
                case 16:
                    codedInputStreamReader.requireWireType(2);
                    objValueOf = codedInputStreamReader.input.readString();
                    break;
                case 17:
                    if (!extensionDescriptor.isRepeated) {
                        Object field2 = fieldSet.getField(extensionDescriptor);
                        if (field2 instanceof GeneratedMessageLite) {
                            Protobuf protobuf = Protobuf.getInstance();
                            protobuf.getClass();
                            Schema schemaSchemaFor = protobuf.schemaFor(field2.getClass());
                            if (!((GeneratedMessageLite) field2).isMutable()) {
                                Object objNewInstance2 = schemaSchemaFor.newInstance();
                                schemaSchemaFor.mergeFrom(objNewInstance2, field2);
                                fieldSet.setField(extensionDescriptor, objNewInstance2);
                                field2 = objNewInstance2;
                            }
                            codedInputStreamReader.requireWireType(3);
                            codedInputStreamReader.mergeGroupFieldInternal(field2, schemaSchemaFor, extensionRegistryLite);
                            return obj3;
                        }
                    }
                    Class<?> cls = messageLite.getClass();
                    codedInputStreamReader.requireWireType(3);
                    Schema schemaSchemaFor2 = Protobuf.getInstance().schemaFor(cls);
                    objNewInstance = schemaSchemaFor2.newInstance();
                    codedInputStreamReader.mergeGroupFieldInternal(objNewInstance, schemaSchemaFor2, extensionRegistryLite);
                    schemaSchemaFor2.makeImmutable(objNewInstance);
                    objValueOf = objNewInstance;
                    break;
                case 18:
                    if (!extensionDescriptor.isRepeated) {
                        Object field3 = fieldSet.getField(extensionDescriptor);
                        if (field3 instanceof GeneratedMessageLite) {
                            Protobuf protobuf2 = Protobuf.getInstance();
                            protobuf2.getClass();
                            Schema schemaSchemaFor3 = protobuf2.schemaFor(field3.getClass());
                            if (!((GeneratedMessageLite) field3).isMutable()) {
                                Object objNewInstance3 = schemaSchemaFor3.newInstance();
                                schemaSchemaFor3.mergeFrom(objNewInstance3, field3);
                                fieldSet.setField(extensionDescriptor, objNewInstance3);
                                field3 = objNewInstance3;
                            }
                            codedInputStreamReader.requireWireType(2);
                            codedInputStreamReader.mergeMessageFieldInternal(field3, schemaSchemaFor3, extensionRegistryLite);
                            return obj3;
                        }
                    }
                    Class<?> cls2 = messageLite.getClass();
                    codedInputStreamReader.requireWireType(2);
                    Schema schemaSchemaFor4 = Protobuf.getInstance().schemaFor(cls2);
                    objNewInstance = schemaSchemaFor4.newInstance();
                    codedInputStreamReader.mergeMessageFieldInternal(objNewInstance, schemaSchemaFor4, extensionRegistryLite);
                    schemaSchemaFor4.makeImmutable(objNewInstance);
                    objValueOf = objNewInstance;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            codedInputStreamReader.requireWireType(0);
            int int32 = codedInputStreamReader.input.readInt32();
            if (extensionDescriptor.enumTypeMap.findValueByNumber(int32) == null) {
                return SchemaUtil.storeUnknownEnum(obj, i2, int32, obj3, unknownFieldSchema);
            }
            objValueOf = Integer.valueOf(int32);
        }
        if (extensionDescriptor.isRepeated) {
            fieldSet.addRepeatedField(extensionDescriptor, objValueOf);
            return obj3;
        }
        int i3 = AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[extensionDescriptor.type.ordinal()];
        if ((i3 == 17 || i3 == 18) && (field = fieldSet.getField(extensionDescriptor)) != null) {
            objValueOf = Internal.mergeMessage(field, objValueOf);
        }
        fieldSet.setField(extensionDescriptor, objValueOf);
        return obj3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final void parseLengthPrefixedMessageSetItem(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        Class<?> cls = generatedExtension.messageDefaultInstance.getClass();
        CodedInputStreamReader codedInputStreamReader = (CodedInputStreamReader) reader;
        codedInputStreamReader.requireWireType(2);
        Schema schemaSchemaFor = Protobuf.getInstance().schemaFor(cls);
        Object objNewInstance = schemaSchemaFor.newInstance();
        codedInputStreamReader.mergeMessageFieldInternal(objNewInstance, schemaSchemaFor, extensionRegistryLite);
        schemaSchemaFor.makeImmutable(objNewInstance);
        fieldSet.setField(generatedExtension.descriptor, objNewInstance);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final void parseMessageSetItem(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        GeneratedMessageLite.Builder builderNewBuilderForType = generatedExtension.messageDefaultInstance.newBuilderForType();
        CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
        builderNewBuilderForType.mergeFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
        fieldSet.setField(generatedExtension.descriptor, builderNewBuilderForType.buildPartial());
        codedInputStreamNewCodedInput.checkLastTagWas(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ExtensionSchema
    public final void serializeExtension(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = (GeneratedMessageLite.ExtensionDescriptor) entry.getKey();
        boolean z2 = extensionDescriptor.isRepeated;
        WireFormat.FieldType fieldType = extensionDescriptor.type;
        boolean z3 = extensionDescriptor.isPacked;
        int i2 = extensionDescriptor.number;
        if (z2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
                case 1:
                    SchemaUtil.writeDoubleList(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 2:
                    SchemaUtil.writeFloatList(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 3:
                    SchemaUtil.writeInt64List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 4:
                    SchemaUtil.writeUInt64List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 5:
                    SchemaUtil.writeInt32List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 6:
                    SchemaUtil.writeFixed64List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 7:
                    SchemaUtil.writeFixed32List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 8:
                    SchemaUtil.writeBoolList(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 9:
                    SchemaUtil.writeUInt32List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 10:
                    SchemaUtil.writeSFixed32List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 11:
                    SchemaUtil.writeSFixed64List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 12:
                    SchemaUtil.writeSInt32List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 13:
                    SchemaUtil.writeSInt64List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 14:
                    SchemaUtil.writeInt32List(i2, (List) entry.getValue(), writer, z3);
                    break;
                case 15:
                    SchemaUtil.writeBytesList(i2, (List) entry.getValue(), writer);
                    break;
                case 16:
                    SchemaUtil.writeStringList(i2, (List) entry.getValue(), writer);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        SchemaUtil.writeGroupList(i2, (List) entry.getValue(), writer, Protobuf.getInstance().schemaFor(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        SchemaUtil.writeMessageList(i2, (List) entry.getValue(), writer, Protobuf.getInstance().schemaFor(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                ((CodedOutputStreamWriter) writer).writeDouble(i2, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((CodedOutputStreamWriter) writer).writeFloat(i2, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                ((CodedOutputStreamWriter) writer).writeInt64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((CodedOutputStreamWriter) writer).writeUInt64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((CodedOutputStreamWriter) writer).writeInt32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((CodedOutputStreamWriter) writer).writeFixed64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((CodedOutputStreamWriter) writer).writeFixed32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((CodedOutputStreamWriter) writer).writeBool(i2, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((CodedOutputStreamWriter) writer).writeUInt32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((CodedOutputStreamWriter) writer).writeSFixed32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((CodedOutputStreamWriter) writer).writeSFixed64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((CodedOutputStreamWriter) writer).writeSInt32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((CodedOutputStreamWriter) writer).writeSInt64(i2, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((CodedOutputStreamWriter) writer).writeInt32(i2, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((CodedOutputStreamWriter) writer).writeBytes(i2, (ByteString) entry.getValue());
                break;
            case 16:
                ((CodedOutputStreamWriter) writer).output.writeString(i2, (String) entry.getValue());
                break;
            case 17:
                ((CodedOutputStreamWriter) writer).writeGroup(i2, entry.getValue(), Protobuf.getInstance().schemaFor(entry.getValue().getClass()));
                break;
            case 18:
                ((CodedOutputStreamWriter) writer).writeMessage(i2, entry.getValue(), Protobuf.getInstance().schemaFor(entry.getValue().getClass()));
                break;
        }
    }
}
