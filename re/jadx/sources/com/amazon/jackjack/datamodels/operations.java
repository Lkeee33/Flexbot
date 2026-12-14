package com.amazon.jackjack.datamodels;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes25.dex */
public final class operations {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0010operations.proto\u0012\u001ecom.amazon.jackjack.datamodels\"\u0092\u0002\n\rJackJackEvent\u0012\u0012\n\nevent_type\u0018\u0001 \u0001(\t\u0012\u0014\n\ftimestamp_ms\u0018\u0002 \u0001(\u0003\u0012\u0010\n\bevent_id\u0018\u0003 \u0001(\t\u0012Q\n\nattributes\u0018\u0004 \u0003(\u000b2=.com.amazon.jackjack.datamodels.JackJackEvent.AttributesEntry\u0012?\n\bcategory\u0018\u0005 \u0001(\u000e2-.com.amazon.jackjack.datamodels.EventCategory\u001a1\n\u000fAttributesEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001*\u009c\u0001\n\rEventCategory\u0012\f\n\bDELIVERY\u0010\u0000\u0012\b\n\u0004SCAN\u0010\u0001\u0012\u000e\n\nNAVIGATION\u0010\u0002\u0012\u0007\n\u0003POD\u0010\u0003\u0012 \n\u001cDELIVERY_REASON_CODE_CHANGED\u0010\u0004\u0012\u000f\n\u000bUSER_ACTION\u0010\u0005\u0012\u0010\n\fDEVICE_STATE\u0010\u0006\u0012\t\n\u0005ERROR\u0010\u0007\u0012\n\n\u0006SYSTEM\u0010\bB\fB\noperationsb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_amazon_jackjack_datamodels_JackJackEvent_AttributesEntry_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_jackjack_datamodels_JackJackEvent_AttributesEntry_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_jackjack_datamodels_JackJackEvent_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_jackjack_datamodels_JackJackEvent_fieldAccessorTable;

    public enum EventCategory implements ProtocolMessageEnum {
        DELIVERY(0),
        SCAN(1),
        NAVIGATION(2),
        POD(3),
        DELIVERY_REASON_CODE_CHANGED(4),
        USER_ACTION(5),
        DEVICE_STATE(6),
        ERROR(7),
        SYSTEM(8),
        UNRECOGNIZED(-1);

        public static final int DELIVERY_REASON_CODE_CHANGED_VALUE = 4;
        public static final int DELIVERY_VALUE = 0;
        public static final int DEVICE_STATE_VALUE = 6;
        public static final int ERROR_VALUE = 7;
        public static final int NAVIGATION_VALUE = 2;
        public static final int POD_VALUE = 3;
        public static final int SCAN_VALUE = 1;
        public static final int SYSTEM_VALUE = 8;
        public static final int USER_ACTION_VALUE = 5;
        private final int value;
        private static final Internal.EnumLiteMap<EventCategory> internalValueMap = new Internal.EnumLiteMap<EventCategory>() { // from class: com.amazon.jackjack.datamodels.operations.EventCategory.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EventCategory findValueByNumber(int i2) {
                return EventCategory.forNumber(i2);
            }
        };
        private static final EventCategory[] VALUES = values();

        EventCategory(int i2) {
            this.value = i2;
        }

        public static EventCategory forNumber(int i2) {
            switch (i2) {
                case 0:
                    return DELIVERY;
                case 1:
                    return SCAN;
                case 2:
                    return NAVIGATION;
                case 3:
                    return POD;
                case 4:
                    return DELIVERY_REASON_CODE_CHANGED;
                case 5:
                    return USER_ACTION;
                case 6:
                    return DEVICE_STATE;
                case 7:
                    return ERROR;
                case 8:
                    return SYSTEM;
                default:
                    return null;
            }
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return operations.getDescriptor().getEnumTypes().get(0);
        }

        public static Internal.EnumLiteMap<EventCategory> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static EventCategory valueOf(int i2) {
            return forNumber(i2);
        }

        public static EventCategory valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.type != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            int i2 = enumValueDescriptor.index;
            return i2 == -1 ? UNRECOGNIZED : VALUES[i2];
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return getDescriptor().getValues().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }
    }

    public static final class JackJackEvent extends GeneratedMessageV3 implements JackJackEventOrBuilder {
        public static final int ATTRIBUTES_FIELD_NUMBER = 4;
        public static final int CATEGORY_FIELD_NUMBER = 5;
        public static final int EVENT_ID_FIELD_NUMBER = 3;
        public static final int EVENT_TYPE_FIELD_NUMBER = 1;
        public static final int TIMESTAMP_MS_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private MapField<String, String> attributes_;
        private int category_;
        private volatile Object eventId_;
        private volatile Object eventType_;
        private byte memoizedIsInitialized;
        private long timestampMs_;
        private static final JackJackEvent DEFAULT_INSTANCE = new JackJackEvent();
        private static final Parser<JackJackEvent> PARSER = new AbstractParser<JackJackEvent>() { // from class: com.amazon.jackjack.datamodels.operations.JackJackEvent.1
            @Override // com.google.protobuf.Parser
            public JackJackEvent parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new JackJackEvent(codedInputStream, extensionRegistryLite, 0);
            }
        };

        public static final class AttributesDefaultEntryHolder {
            static final MapEntry<String, String> defaultEntry;

            static {
                Descriptors.Descriptor descriptor = operations.internal_static_com_amazon_jackjack_datamodels_JackJackEvent_AttributesEntry_descriptor;
                WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
                defaultEntry = MapEntry.newDefaultInstance(descriptor, fieldType, "", fieldType, "");
            }

            private AttributesDefaultEntryHolder() {
            }
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements operationsDslBuilder, JackJackEventOrBuilder {
            private MapField<String, String> attributes_;
            private int bitField0_;
            private int category_;
            private Object eventId_;
            private Object eventType_;
            private long timestampMs_;

            private Builder() {
                this.eventType_ = "";
                this.eventId_ = "";
                this.category_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.eventType_ = "";
                this.eventId_ = "";
                this.category_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return operations.internal_static_com_amazon_jackjack_datamodels_JackJackEvent_descriptor;
            }

            private MapField<String, String> internalGetAttributes() {
                MapField<String, String> mapField = this.attributes_;
                return mapField == null ? MapField.emptyMapField(AttributesDefaultEntryHolder.defaultEntry) : mapField;
            }

            private MapField<String, String> internalGetMutableAttributes() {
                onChanged();
                if (this.attributes_ == null) {
                    this.attributes_ = MapField.newMapField(AttributesDefaultEntryHolder.defaultEntry);
                }
                if (!this.attributes_.isMutable) {
                    this.attributes_ = this.attributes_.copy();
                }
                return this.attributes_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public JackJackEvent build() {
                JackJackEvent jackJackEventBuildPartial = buildPartial();
                if (jackJackEventBuildPartial.isInitialized()) {
                    return jackJackEventBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) jackJackEventBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public JackJackEvent buildPartial() {
                JackJackEvent jackJackEvent = new JackJackEvent(this);
                jackJackEvent.eventType_ = this.eventType_;
                jackJackEvent.timestampMs_ = this.timestampMs_;
                jackJackEvent.eventId_ = this.eventId_;
                jackJackEvent.attributes_ = internalGetAttributes();
                jackJackEvent.attributes_.isMutable = false;
                jackJackEvent.category_ = this.category_;
                onBuilt();
                return jackJackEvent;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.eventType_ = "";
                this.timestampMs_ = 0L;
                this.eventId_ = "";
                internalGetMutableAttributes().clear();
                this.category_ = 0;
                return this;
            }

            public Builder clearAttributes() {
                internalGetMutableAttributes().getMutableMap().clear();
                return this;
            }

            public Builder clearCategory() {
                this.category_ = 0;
                onChanged();
                return this;
            }

            public Builder clearEventId() {
                this.eventId_ = JackJackEvent.getDefaultInstance().getEventId();
                onChanged();
                return this;
            }

            public Builder clearEventType() {
                this.eventType_ = JackJackEvent.getDefaultInstance().getEventType();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            public Builder clearTimestampMs() {
                this.timestampMs_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public boolean containsAttributes(String str) {
                str.getClass();
                return internalGetAttributes().getMap().containsKey(str);
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            @Deprecated
            public Map<String, String> getAttributes() {
                return getAttributesMap();
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public int getAttributesCount() {
                return internalGetAttributes().getMap().size();
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public Map<String, String> getAttributesMap() {
                return internalGetAttributes().getMap();
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public String getAttributesOrDefault(String str, String str2) {
                str.getClass();
                Map<String, String> map = internalGetAttributes().getMap();
                return map.containsKey(str) ? map.get(str) : str2;
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public String getAttributesOrThrow(String str) {
                str.getClass();
                Map<String, String> map = internalGetAttributes().getMap();
                if (map.containsKey(str)) {
                    return map.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public EventCategory getCategory() {
                EventCategory eventCategoryValueOf = EventCategory.valueOf(this.category_);
                return eventCategoryValueOf == null ? EventCategory.UNRECOGNIZED : eventCategoryValueOf;
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public int getCategoryValue() {
                return this.category_;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public JackJackEvent getDefaultInstanceForType() {
                return JackJackEvent.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return operations.internal_static_com_amazon_jackjack_datamodels_JackJackEvent_descriptor;
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public String getEventId() {
                Object obj = this.eventId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.eventId_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public ByteString getEventIdBytes() {
                Object obj = this.eventId_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.eventId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public String getEventType() {
                Object obj = this.eventType_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.eventType_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public ByteString getEventTypeBytes() {
                Object obj = this.eventType_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.eventType_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Deprecated
            public Map<String, String> getMutableAttributes() {
                return internalGetMutableAttributes().getMutableMap();
            }

            @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
            public long getTimestampMs() {
                return this.timestampMs_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = operations.internal_static_com_amazon_jackjack_datamodels_JackJackEvent_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(JackJackEvent.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public MapField internalGetMapField(int i2) {
                if (i2 == 4) {
                    return internalGetAttributes();
                }
                throw new RuntimeException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid map field number: "));
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public MapField internalGetMutableMapField(int i2) {
                if (i2 == 4) {
                    return internalGetMutableAttributes();
                }
                throw new RuntimeException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid map field number: "));
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(JackJackEvent jackJackEvent) {
                if (jackJackEvent == JackJackEvent.getDefaultInstance()) {
                    return this;
                }
                if (!jackJackEvent.getEventType().isEmpty()) {
                    this.eventType_ = jackJackEvent.eventType_;
                    onChanged();
                }
                if (jackJackEvent.getTimestampMs() != 0) {
                    setTimestampMs(jackJackEvent.getTimestampMs());
                }
                if (!jackJackEvent.getEventId().isEmpty()) {
                    this.eventId_ = jackJackEvent.eventId_;
                    onChanged();
                }
                internalGetMutableAttributes().mergeFrom(jackJackEvent.internalGetAttributes());
                if (jackJackEvent.category_ != 0) {
                    setCategoryValue(jackJackEvent.getCategoryValue());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) jackJackEvent).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                JackJackEvent jackJackEvent = null;
                try {
                    try {
                        JackJackEvent jackJackEvent2 = (JackJackEvent) JackJackEvent.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (jackJackEvent2 != null) {
                            mergeFrom(jackJackEvent2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        JackJackEvent jackJackEvent3 = (JackJackEvent) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            jackJackEvent = jackJackEvent3;
                            if (jackJackEvent != null) {
                                mergeFrom(jackJackEvent);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (jackJackEvent != null) {
                        mergeFrom(jackJackEvent);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof JackJackEvent) {
                    return mergeFrom((JackJackEvent) message);
                }
                super.mergeFrom(message);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder putAllAttributes(Map<String, String> map) {
                internalGetMutableAttributes().getMutableMap().putAll(map);
                return this;
            }

            public Builder putAttributes(String str, String str2) {
                str.getClass();
                str2.getClass();
                internalGetMutableAttributes().getMutableMap().put(str, str2);
                return this;
            }

            public Builder removeAttributes(String str) {
                str.getClass();
                internalGetMutableAttributes().getMutableMap().remove(str);
                return this;
            }

            public Builder setCategory(EventCategory eventCategory) {
                eventCategory.getClass();
                this.category_ = eventCategory.getNumber();
                onChanged();
                return this;
            }

            public Builder setCategoryValue(int i2) {
                this.category_ = i2;
                onChanged();
                return this;
            }

            public Builder setEventId(String str) {
                str.getClass();
                this.eventId_ = str;
                onChanged();
                return this;
            }

            public Builder setEventIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.eventId_ = byteString;
                onChanged();
                return this;
            }

            public Builder setEventType(String str) {
                str.getClass();
                this.eventType_ = str;
                onChanged();
                return this;
            }

            public Builder setEventTypeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.eventType_ = byteString;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            public Builder setTimestampMs(long j2) {
                this.timestampMs_ = j2;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private JackJackEvent() {
            this.memoizedIsInitialized = (byte) -1;
            this.eventType_ = "";
            this.eventId_ = "";
            this.category_ = 0;
        }

        public /* synthetic */ JackJackEvent(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private JackJackEvent(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            boolean z3 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.eventType_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 16) {
                                this.timestampMs_ = codedInputStream.readInt64();
                            } else if (tag == 26) {
                                this.eventId_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 34) {
                                if (!z3) {
                                    this.attributes_ = MapField.newMapField(AttributesDefaultEntryHolder.defaultEntry);
                                    z3 = true;
                                }
                                MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(AttributesDefaultEntryHolder.defaultEntry.metadata.parser, extensionRegistryLite);
                                this.attributes_.getMutableMap().put((String) mapEntry.key, (String) mapEntry.value);
                            } else if (tag == 40) {
                                this.category_ = codedInputStream.readEnum();
                            } else if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                            }
                        }
                        z2 = true;
                    } catch (InvalidProtocolBufferException e2) {
                        e2.unfinishedMessage = this;
                        throw e2;
                    } catch (IOException e3) {
                        InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
                        invalidProtocolBufferException.unfinishedMessage = this;
                        throw invalidProtocolBufferException;
                    }
                } catch (Throwable th) {
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public /* synthetic */ JackJackEvent(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private JackJackEvent(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static JackJackEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return operations.internal_static_com_amazon_jackjack_datamodels_JackJackEvent_descriptor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public MapField<String, String> internalGetAttributes() {
            MapField<String, String> mapField = this.attributes_;
            return mapField == null ? MapField.emptyMapField(AttributesDefaultEntryHolder.defaultEntry) : mapField;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(JackJackEvent jackJackEvent) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(jackJackEvent);
        }

        public static JackJackEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (JackJackEvent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static JackJackEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (JackJackEvent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JackJackEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static JackJackEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static JackJackEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (JackJackEvent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static JackJackEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (JackJackEvent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static JackJackEvent parseFrom(InputStream inputStream) throws IOException {
            return (JackJackEvent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static JackJackEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (JackJackEvent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static JackJackEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static JackJackEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static JackJackEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static JackJackEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<JackJackEvent> parser() {
            return PARSER;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public boolean containsAttributes(String str) {
            str.getClass();
            return internalGetAttributes().getMap().containsKey(str);
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof JackJackEvent)) {
                return super.equals(obj);
            }
            JackJackEvent jackJackEvent = (JackJackEvent) obj;
            return getEventType().equals(jackJackEvent.getEventType()) && getTimestampMs() == jackJackEvent.getTimestampMs() && getEventId().equals(jackJackEvent.getEventId()) && internalGetAttributes().equals(jackJackEvent.internalGetAttributes()) && this.category_ == jackJackEvent.category_ && this.unknownFields.equals(jackJackEvent.unknownFields);
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        @Deprecated
        public Map<String, String> getAttributes() {
            return getAttributesMap();
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public int getAttributesCount() {
            return internalGetAttributes().getMap().size();
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public Map<String, String> getAttributesMap() {
            return internalGetAttributes().getMap();
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public String getAttributesOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> map = internalGetAttributes().getMap();
            return map.containsKey(str) ? map.get(str) : str2;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public String getAttributesOrThrow(String str) {
            str.getClass();
            Map<String, String> map = internalGetAttributes().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public EventCategory getCategory() {
            EventCategory eventCategoryValueOf = EventCategory.valueOf(this.category_);
            return eventCategoryValueOf == null ? EventCategory.UNRECOGNIZED : eventCategoryValueOf;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public int getCategoryValue() {
            return this.category_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public JackJackEvent getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public String getEventId() {
            Object obj = this.eventId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.eventId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public ByteString getEventIdBytes() {
            Object obj = this.eventId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.eventId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public String getEventType() {
            Object obj = this.eventType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.eventType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public ByteString getEventTypeBytes() {
            Object obj = this.eventType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.eventType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<JackJackEvent> getParserForType() {
            return PARSER;
        }

        /* JADX WARN: Type inference failed for: r3v4, types: [V, java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v1, types: [K, java.lang.String] */
        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !getEventTypeBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.eventType_) : 0;
            long j2 = this.timestampMs_;
            if (j2 != 0) {
                iComputeStringSize += CodedOutputStream.computeInt64Size(2, j2);
            }
            if (!getEventIdBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.eventId_);
            }
            for (Map.Entry<String, String> entry : internalGetAttributes().getMap().entrySet()) {
                MapEntry.Builder<String, String> builderNewBuilderForType = AttributesDefaultEntryHolder.defaultEntry.newBuilderForType();
                builderNewBuilderForType.key = entry.getKey();
                builderNewBuilderForType.hasKey = true;
                builderNewBuilderForType.value = entry.getValue();
                builderNewBuilderForType.hasValue = true;
                iComputeStringSize += CodedOutputStream.computeMessageSize(4, builderNewBuilderForType.build());
            }
            if (this.category_ != EventCategory.DELIVERY.getNumber()) {
                iComputeStringSize += CodedOutputStream.computeEnumSize(5, this.category_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.amazon.jackjack.datamodels.operations.JackJackEventOrBuilder
        public long getTimestampMs() {
            return this.timestampMs_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getEventId().hashCode() + ((((Internal.hashLong(getTimestampMs()) + ((((getEventType().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53);
            if (!internalGetAttributes().getMap().isEmpty()) {
                iHashCode = internalGetAttributes().hashCode() + ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 4, 53);
            }
            int iHashCode2 = this.unknownFields.fields.hashCode() + ((ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 5, 53) + this.category_) * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = operations.internal_static_com_amazon_jackjack_datamodels_JackJackEvent_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(JackJackEvent.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public MapField internalGetMapField(int i2) {
            if (i2 == 4) {
                return internalGetAttributes();
            }
            throw new RuntimeException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid map field number: "));
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, 0);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new JackJackEvent();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (!getEventTypeBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.eventType_);
            }
            long j2 = this.timestampMs_;
            if (j2 != 0) {
                codedOutputStream.writeUInt64(2, j2);
            }
            if (!getEventIdBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.eventId_);
            }
            GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetAttributes(), AttributesDefaultEntryHolder.defaultEntry, 4);
            if (this.category_ != EventCategory.DELIVERY.getNumber()) {
                codedOutputStream.writeInt32(5, this.category_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface JackJackEventOrBuilder extends MessageOrBuilder {
        boolean containsAttributes(String str);

        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Deprecated
        Map<String, String> getAttributes();

        int getAttributesCount();

        Map<String, String> getAttributesMap();

        String getAttributesOrDefault(String str, String str2);

        String getAttributesOrThrow(String str);

        EventCategory getCategory();

        int getCategoryValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        String getEventId();

        ByteString getEventIdBytes();

        String getEventType();

        ByteString getEventTypeBytes();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        long getTimestampMs();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_amazon_jackjack_datamodels_JackJackEvent_descriptor = descriptor2;
        internal_static_com_amazon_jackjack_datamodels_JackJackEvent_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"EventType", "TimestampMs", "EventId", "Attributes", "Category"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_amazon_jackjack_datamodels_JackJackEvent_AttributesEntry_descriptor = descriptor3;
        internal_static_com_amazon_jackjack_datamodels_JackJackEvent_AttributesEntry_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Key", "Value"});
    }

    private operations() {
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
