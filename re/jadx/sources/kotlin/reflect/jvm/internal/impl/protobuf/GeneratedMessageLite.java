package kotlin.reflect.jvm.internal.impl.protobuf;

import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes20.dex */
public abstract class GeneratedMessageLite extends AbstractMessageLite implements Serializable {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType;

        static {
            int[] iArr = new int[WireFormat.JavaType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = iArr;
            try {
                iArr[WireFormat.JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$JavaType[WireFormat.JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class Builder<MessageType extends GeneratedMessageLite, BuilderType extends Builder> extends AbstractMessageLite.Builder<BuilderType> {
        public ByteString unknownFields = ByteString.EMPTY;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public BuilderType mo22715clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder
        public abstract MessageType getDefaultInstanceForType();

        public final ByteString getUnknownFields() {
            return this.unknownFields;
        }

        public abstract BuilderType mergeFrom(MessageType messagetype);

        public final BuilderType setUnknownFields(ByteString byteString) {
            this.unknownFields = byteString;
            return this;
        }
    }

    public static abstract class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType> {
        public FieldSet<ExtensionDescriptor> extensions = FieldSet.emptySet();
        public boolean extensionsIsMutable;

        public static FieldSet access$000(ExtendableBuilder extendableBuilder) {
            extendableBuilder.extensions.makeImmutable();
            extendableBuilder.extensionsIsMutable = false;
            return extendableBuilder.extensions;
        }

        public final <Type> BuilderType addExtension(GeneratedExtension<MessageType, List<Type>> generatedExtension, Type type) {
            if (generatedExtension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
            if (!this.extensionsIsMutable) {
                this.extensions = this.extensions.clone();
                this.extensionsIsMutable = true;
            }
            this.extensions.addRepeatedField(generatedExtension.descriptor, generatedExtension.singularToFieldSetType(type));
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder, kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public BuilderType mo22715clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final void mergeExtensionFields(MessageType messagetype) {
            SmallSortedMap<FieldDescriptorType, Object> smallSortedMap;
            if (!this.extensionsIsMutable) {
                this.extensions = this.extensions.clone();
                this.extensionsIsMutable = true;
            }
            FieldSet<ExtensionDescriptor> fieldSet = this.extensions;
            FieldSet fieldSet2 = messagetype.extensions;
            fieldSet.getClass();
            int i2 = 0;
            while (true) {
                smallSortedMap = fieldSet2.fields;
                if (i2 >= smallSortedMap.entryList.size()) {
                    break;
                }
                fieldSet.mergeFromField(smallSortedMap.entryList.get(i2));
                i2++;
            }
            Iterator it = smallSortedMap.getOverflowEntries().iterator();
            while (it.hasNext()) {
                fieldSet.mergeFromField((Map.Entry) it.next());
            }
        }

        public final <Type> BuilderType setExtension(GeneratedExtension<MessageType, Type> generatedExtension, Type type) {
            if (generatedExtension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
            if (!this.extensionsIsMutable) {
                this.extensions = this.extensions.clone();
                this.extensionsIsMutable = true;
            }
            FieldSet<ExtensionDescriptor> fieldSet = this.extensions;
            ExtensionDescriptor extensionDescriptor = generatedExtension.descriptor;
            if (!extensionDescriptor.isRepeated) {
                type = (Type) generatedExtension.singularToFieldSetType(type);
            } else if (extensionDescriptor.type.getJavaType() == WireFormat.JavaType.ENUM) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) type).iterator();
                while (it.hasNext()) {
                    arrayList.add(generatedExtension.singularToFieldSetType(it.next()));
                }
                type = (Type) arrayList;
            }
            fieldSet.setField(extensionDescriptor, type);
            return this;
        }
    }

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType>> extends GeneratedMessageLite implements ExtendableMessageOrBuilder<MessageType> {
        public final FieldSet<ExtensionDescriptor> extensions;

        public class ExtensionWriter {
            public final Iterator<Map.Entry<ExtensionDescriptor, Object>> iter;
            public Map.Entry<ExtensionDescriptor, Object> next;

            public ExtensionWriter(ExtendableMessage extendableMessage) {
                Iterator<Map.Entry<ExtensionDescriptor, Object>> it;
                FieldSet fieldSet = extendableMessage.extensions;
                AbstractMap abstractMap = fieldSet.fields;
                if (fieldSet.hasLazyField) {
                    Iterator<Map.Entry<K, Object>> it2 = ((SmallSortedMap.EntrySet) abstractMap.entrySet()).iterator();
                    LazyField.LazyIterator lazyIterator = new LazyField.LazyIterator();
                    lazyIterator.iterator = it2;
                    it = lazyIterator;
                } else {
                    it = ((SmallSortedMap.EntrySet) abstractMap.entrySet()).iterator();
                }
                this.iter = it;
                if (it.hasNext()) {
                    this.next = it.next();
                }
            }

            public void writeUntil(int i2, CodedOutputStream codedOutputStream) throws IOException {
                while (true) {
                    Map.Entry<ExtensionDescriptor, Object> entry = this.next;
                    if (entry == null || entry.getKey().number >= i2) {
                        return;
                    }
                    FieldSet.writeField(this.next.getKey(), this.next.getValue(), codedOutputStream);
                    Iterator<Map.Entry<ExtensionDescriptor, Object>> it = this.iter;
                    if (it.hasNext()) {
                        this.next = it.next();
                    } else {
                        this.next = null;
                    }
                }
            }
        }

        public ExtendableMessage() {
            this.extensions = FieldSet.newFieldSet();
        }

        public ExtendableMessage(ExtendableBuilder<MessageType, ?> extendableBuilder) {
            this.extensions = ExtendableBuilder.access$000(extendableBuilder);
        }

        public final int extensionsSerializedSize() {
            SmallSortedMap<FieldDescriptorType, Object> smallSortedMap = this.extensions.fields;
            int iComputeFieldSize = 0;
            for (int i2 = 0; i2 < smallSortedMap.entryList.size(); i2++) {
                SmallSortedMap<K, V>.Entry entry = smallSortedMap.entryList.get(i2);
                iComputeFieldSize += FieldSet.computeFieldSize((FieldSet.FieldDescriptorLite) entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : smallSortedMap.getOverflowEntries()) {
                iComputeFieldSize += FieldSet.computeFieldSize((FieldSet.FieldDescriptorLite) entry2.getKey(), entry2.getValue());
            }
            return iComputeFieldSize;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [Type, java.util.ArrayList] */
        public final <Type> Type getExtension(GeneratedExtension<MessageType, Type> generatedExtension) {
            verifyExtensionContainingType$1(generatedExtension);
            ExtensionDescriptor extensionDescriptor = generatedExtension.descriptor;
            Type type = (Type) this.extensions.getField(extensionDescriptor);
            if (type == null) {
                return generatedExtension.defaultValue;
            }
            if (!extensionDescriptor.isRepeated) {
                return (Type) generatedExtension.singularFromFieldSetType(type);
            }
            if (extensionDescriptor.type.getJavaType() != WireFormat.JavaType.ENUM) {
                return type;
            }
            ?? r0 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r0.add(generatedExtension.singularFromFieldSetType(it.next()));
            }
            return r0;
        }

        public final <Type> Type getExtension(GeneratedExtension<MessageType, List<Type>> generatedExtension, int i2) {
            verifyExtensionContainingType$1(generatedExtension);
            ExtensionDescriptor extensionDescriptor = generatedExtension.descriptor;
            FieldSet<ExtensionDescriptor> fieldSet = this.extensions;
            fieldSet.getClass();
            if (!extensionDescriptor.isRepeated) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object field = fieldSet.getField(extensionDescriptor);
            if (field != null) {
                return (Type) generatedExtension.singularFromFieldSetType(((List) field).get(i2));
            }
            throw new IndexOutOfBoundsException();
        }

        public final <Type> int getExtensionCount(GeneratedExtension<MessageType, List<Type>> generatedExtension) {
            verifyExtensionContainingType$1(generatedExtension);
            ExtensionDescriptor extensionDescriptor = generatedExtension.descriptor;
            FieldSet<ExtensionDescriptor> fieldSet = this.extensions;
            fieldSet.getClass();
            if (!extensionDescriptor.isRepeated) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object field = fieldSet.getField(extensionDescriptor);
            if (field == null) {
                return 0;
            }
            return ((List) field).size();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean hasExtension(GeneratedExtension<MessageType, Type> generatedExtension) {
            verifyExtensionContainingType$1(generatedExtension);
            ExtensionDescriptor extensionDescriptor = generatedExtension.descriptor;
            FieldSet<ExtensionDescriptor> fieldSet = this.extensions;
            fieldSet.getClass();
            if (extensionDescriptor.isRepeated) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return fieldSet.fields.get(extensionDescriptor) != null;
        }

        public final void makeExtensionsImmutable() {
            this.extensions.makeImmutable();
        }

        public final boolean parseUnknownField(CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i2) throws IOException {
            return GeneratedMessageLite.parseUnknownField(this.extensions, getDefaultInstanceForType(), codedInputStream, codedOutputStream, extensionRegistryLite, i2);
        }

        public final void verifyExtensionContainingType$1(GeneratedExtension<MessageType, ?> generatedExtension) {
            if (generatedExtension.getContainingTypeDefaultInstance() != getDefaultInstanceForType()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }
    }

    public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageLiteOrBuilder {
    }

    public static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {
        public final Internal.EnumLiteMap<?> enumTypeMap;
        public final boolean isPacked;
        public final boolean isRepeated;
        public final int number;
        public final WireFormat.FieldType type;

        public ExtensionDescriptor(Internal.EnumLiteMap<?> enumLiteMap, int i2, WireFormat.FieldType fieldType, boolean z2, boolean z3) {
            this.enumTypeMap = enumLiteMap;
            this.number = i2;
            this.type = fieldType;
            this.isRepeated = z2;
            this.isPacked = z3;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.number - ((ExtensionDescriptor) obj).number;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public final WireFormat.JavaType getLiteJavaType() {
            return this.type.getJavaType();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public final WireFormat.FieldType getLiteType() {
            return this.type;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public final int getNumber() {
            return this.number;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public final MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Builder) builder).mergeFrom((GeneratedMessageLite) messageLite);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public final boolean isPacked() {
            return this.isPacked;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite
        public final boolean isRepeated() {
            return this.isRepeated;
        }
    }

    public static class GeneratedExtension<ContainingType extends MessageLite, Type> {
        public final ContainingType containingTypeDefaultInstance;
        public final Type defaultValue;
        public final ExtensionDescriptor descriptor;
        public final Method enumValueOf;
        public final MessageLite messageDefaultInstance;

        public GeneratedExtension(ContainingType containingtype, Type type, MessageLite messageLite, ExtensionDescriptor extensionDescriptor, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (extensionDescriptor.type == WireFormat.FieldType.MESSAGE && messageLite == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.containingTypeDefaultInstance = containingtype;
            this.defaultValue = type;
            this.messageDefaultInstance = messageLite;
            this.descriptor = extensionDescriptor;
            if (Internal.EnumLite.class.isAssignableFrom(cls)) {
                this.enumValueOf = GeneratedMessageLite.getMethodOrDie(cls, "valueOf", Integer.TYPE);
            } else {
                this.enumValueOf = null;
            }
        }

        public ContainingType getContainingTypeDefaultInstance() {
            return this.containingTypeDefaultInstance;
        }

        public MessageLite getMessageDefaultInstance() {
            return this.messageDefaultInstance;
        }

        public int getNumber() {
            return this.descriptor.number;
        }

        public final Object singularFromFieldSetType(Object obj) {
            if (this.descriptor.type.getJavaType() != WireFormat.JavaType.ENUM) {
                return obj;
            }
            return GeneratedMessageLite.invokeOrDie(this.enumValueOf, null, (Integer) obj);
        }

        public final Object singularToFieldSetType(Object obj) {
            return this.descriptor.type.getJavaType() == WireFormat.JavaType.ENUM ? Integer.valueOf(((Internal.EnumLite) obj).getNumber()) : obj;
        }
    }

    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb = new StringBuilder(strValueOf.length() + name.length() + 45);
            MetricSchema$$ExternalSyntheticOutline3.m(sb, "Generated message class \"", name, "\" missing method \"", strValueOf);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType containingtype, MessageLite messageLite, Internal.EnumLiteMap<?> enumLiteMap, int i2, WireFormat.FieldType fieldType, boolean z2, Class cls) {
        return new GeneratedExtension<>(containingtype, Collections.EMPTY_LIST, messageLite, new ExtensionDescriptor(enumLiteMap, i2, fieldType, true, z2), cls);
    }

    public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> newSingularGeneratedExtension(ContainingType containingtype, Type type, MessageLite messageLite, Internal.EnumLiteMap<?> enumLiteMap, int i2, WireFormat.FieldType fieldType, Class cls) {
        return new GeneratedExtension<>(containingtype, type, messageLite, new ExtensionDescriptor(enumLiteMap, i2, fieldType, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    public static <MessageType extends MessageLite> boolean parseUnknownField(FieldSet<ExtensionDescriptor> fieldSet, MessageType messagetype, CodedInputStream codedInputStream, CodedOutputStream codedOutputStream, ExtensionRegistryLite extensionRegistryLite, int i2) throws IOException {
        boolean z2;
        boolean z3;
        Object objBuild;
        MessageLite messageLite;
        int tagWireType = WireFormat.getTagWireType(i2);
        GeneratedExtension generatedExtensionFindLiteExtensionByNumber = extensionRegistryLite.findLiteExtensionByNumber(messagetype, WireFormat.getTagFieldNumber(i2));
        if (generatedExtensionFindLiteExtensionByNumber == null) {
            z3 = true;
            z2 = false;
        } else {
            ExtensionDescriptor extensionDescriptor = generatedExtensionFindLiteExtensionByNumber.descriptor;
            WireFormat.FieldType fieldType = extensionDescriptor.type;
            WireFormat.FieldType fieldType2 = extensionDescriptor.type;
            if (tagWireType == FieldSet.getWireFormatForFieldType(fieldType, false)) {
                z3 = false;
                z2 = false;
            } else if (extensionDescriptor.isRepeated && fieldType2.isPackable() && tagWireType == FieldSet.getWireFormatForFieldType(fieldType2, true)) {
                z2 = true;
                z3 = false;
            } else {
                z3 = true;
                z2 = false;
            }
        }
        if (z3) {
            return codedInputStream.skipField(i2, codedOutputStream);
        }
        if (z2) {
            int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
            ExtensionDescriptor extensionDescriptor2 = generatedExtensionFindLiteExtensionByNumber.descriptor;
            if (extensionDescriptor2.type == WireFormat.FieldType.ENUM) {
                while (codedInputStream.getBytesUntilLimit() > 0) {
                    Internal.EnumLite enumLiteFindValueByNumber = extensionDescriptor2.enumTypeMap.findValueByNumber(codedInputStream.readEnum());
                    if (enumLiteFindValueByNumber == null) {
                        return true;
                    }
                    fieldSet.addRepeatedField(extensionDescriptor2, generatedExtensionFindLiteExtensionByNumber.singularToFieldSetType(enumLiteFindValueByNumber));
                }
            } else {
                while (codedInputStream.getBytesUntilLimit() > 0) {
                    fieldSet.addRepeatedField(extensionDescriptor2, FieldSet.readPrimitiveField(codedInputStream, extensionDescriptor2.type, false));
                }
            }
            codedInputStream.popLimit(iPushLimit);
            return true;
        }
        int[] iArr = AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType;
        ExtensionDescriptor extensionDescriptor3 = generatedExtensionFindLiteExtensionByNumber.descriptor;
        int i3 = iArr[extensionDescriptor3.type.getJavaType().ordinal()];
        if (i3 == 1) {
            MessageLite.Builder builder = (extensionDescriptor3.isRepeated || (messageLite = (MessageLite) fieldSet.getField(extensionDescriptor3)) == null) ? null : messageLite.toBuilder();
            if (builder == null) {
                builder = generatedExtensionFindLiteExtensionByNumber.getMessageDefaultInstance().newBuilderForType();
            }
            if (extensionDescriptor3.type == WireFormat.FieldType.GROUP) {
                codedInputStream.readGroup(generatedExtensionFindLiteExtensionByNumber.getNumber(), builder, extensionRegistryLite);
            } else {
                codedInputStream.readMessage(builder, extensionRegistryLite);
            }
            objBuild = builder.build();
        } else if (i3 != 2) {
            objBuild = FieldSet.readPrimitiveField(codedInputStream, extensionDescriptor3.type, false);
        } else {
            int i4 = codedInputStream.readEnum();
            Internal.EnumLite enumLiteFindValueByNumber2 = extensionDescriptor3.enumTypeMap.findValueByNumber(i4);
            if (enumLiteFindValueByNumber2 == null) {
                codedOutputStream.writeRawVarint32(i2);
                codedOutputStream.writeUInt32NoTag(i4);
                return true;
            }
            objBuild = enumLiteFindValueByNumber2;
        }
        if (extensionDescriptor3.isRepeated) {
            fieldSet.addRepeatedField(extensionDescriptor3, generatedExtensionFindLiteExtensionByNumber.singularToFieldSetType(objBuild));
            return true;
        }
        fieldSet.setField(extensionDescriptor3, generatedExtensionFindLiteExtensionByNumber.singularToFieldSetType(objBuild));
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
    public Parser<? extends MessageLite> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }
}
