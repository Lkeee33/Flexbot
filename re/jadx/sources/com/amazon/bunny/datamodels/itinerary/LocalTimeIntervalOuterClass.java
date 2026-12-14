package com.amazon.bunny.datamodels.itinerary;

import com.google.protobuf.AbstractMessage;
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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public final class LocalTimeIntervalOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n#itinerary/local_time_interval.proto\u0012%com.amazon.bunny.datamodels.itinerary\"A\n\u0011LocalTimeInterval\u0012\u0016\n\u000efrom_unix_time\u0018\u0001 \u0001(\u0003\u0012\u0014\n\fto_unix_time\u0018\u0002 \u0001(\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_fieldAccessorTable;

    public static final class LocalTimeInterval extends GeneratedMessageV3 implements LocalTimeIntervalOrBuilder {
        public static final int FROM_UNIX_TIME_FIELD_NUMBER = 1;
        public static final int TO_UNIX_TIME_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private long fromUnixTime_;
        private byte memoizedIsInitialized;
        private long toUnixTime_;
        private static final LocalTimeInterval DEFAULT_INSTANCE = new LocalTimeInterval();
        private static final Parser<LocalTimeInterval> PARSER = new AbstractParser<LocalTimeInterval>() { // from class: com.amazon.bunny.datamodels.itinerary.LocalTimeIntervalOuterClass.LocalTimeInterval.1
            @Override // com.google.protobuf.Parser
            public LocalTimeInterval parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new LocalTimeInterval(codedInputStream, extensionRegistryLite, 0);
            }
        };

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements LocalTimeIntervalOuterClassDslBuilder, LocalTimeIntervalOrBuilder {
            private long fromUnixTime_;
            private long toUnixTime_;

            private Builder() {
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return LocalTimeIntervalOuterClass.internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public LocalTimeInterval build() {
                LocalTimeInterval localTimeIntervalBuildPartial = buildPartial();
                if (localTimeIntervalBuildPartial.isInitialized()) {
                    return localTimeIntervalBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) localTimeIntervalBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public LocalTimeInterval buildPartial() {
                LocalTimeInterval localTimeInterval = new LocalTimeInterval(this);
                localTimeInterval.fromUnixTime_ = this.fromUnixTime_;
                localTimeInterval.toUnixTime_ = this.toUnixTime_;
                onBuilt();
                return localTimeInterval;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.fromUnixTime_ = 0L;
                this.toUnixTime_ = 0L;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            public Builder clearFromUnixTime() {
                this.fromUnixTime_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            public Builder clearToUnixTime() {
                this.toUnixTime_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public LocalTimeInterval getDefaultInstanceForType() {
                return LocalTimeInterval.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return LocalTimeIntervalOuterClass.internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.itinerary.LocalTimeIntervalOuterClass.LocalTimeIntervalOrBuilder
            public long getFromUnixTime() {
                return this.fromUnixTime_;
            }

            @Override // com.amazon.bunny.datamodels.itinerary.LocalTimeIntervalOuterClass.LocalTimeIntervalOrBuilder
            public long getToUnixTime() {
                return this.toUnixTime_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = LocalTimeIntervalOuterClass.internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(LocalTimeInterval.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(LocalTimeInterval localTimeInterval) {
                if (localTimeInterval == LocalTimeInterval.getDefaultInstance()) {
                    return this;
                }
                if (localTimeInterval.getFromUnixTime() != 0) {
                    setFromUnixTime(localTimeInterval.getFromUnixTime());
                }
                if (localTimeInterval.getToUnixTime() != 0) {
                    setToUnixTime(localTimeInterval.getToUnixTime());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) localTimeInterval).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                LocalTimeInterval localTimeInterval = null;
                try {
                    try {
                        LocalTimeInterval localTimeInterval2 = (LocalTimeInterval) LocalTimeInterval.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (localTimeInterval2 != null) {
                            mergeFrom(localTimeInterval2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        LocalTimeInterval localTimeInterval3 = (LocalTimeInterval) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            localTimeInterval = localTimeInterval3;
                            if (localTimeInterval != null) {
                                mergeFrom(localTimeInterval);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (localTimeInterval != null) {
                        mergeFrom(localTimeInterval);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof LocalTimeInterval) {
                    return mergeFrom((LocalTimeInterval) message);
                }
                super.mergeFrom(message);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            public Builder setFromUnixTime(long j2) {
                this.fromUnixTime_ = j2;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            public Builder setToUnixTime(long j2) {
                this.toUnixTime_ = j2;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private LocalTimeInterval() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public /* synthetic */ LocalTimeInterval(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private LocalTimeInterval(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 8) {
                                this.fromUnixTime_ = codedInputStream.readInt64();
                            } else if (tag == 16) {
                                this.toUnixTime_ = codedInputStream.readInt64();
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

        public /* synthetic */ LocalTimeInterval(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private LocalTimeInterval(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static LocalTimeInterval getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return LocalTimeIntervalOuterClass.internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(LocalTimeInterval localTimeInterval) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(localTimeInterval);
        }

        public static LocalTimeInterval parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LocalTimeInterval) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static LocalTimeInterval parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocalTimeInterval) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LocalTimeInterval parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static LocalTimeInterval parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static LocalTimeInterval parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LocalTimeInterval) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static LocalTimeInterval parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocalTimeInterval) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static LocalTimeInterval parseFrom(InputStream inputStream) throws IOException {
            return (LocalTimeInterval) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static LocalTimeInterval parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LocalTimeInterval) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static LocalTimeInterval parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static LocalTimeInterval parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static LocalTimeInterval parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static LocalTimeInterval parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<LocalTimeInterval> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LocalTimeInterval)) {
                return super.equals(obj);
            }
            LocalTimeInterval localTimeInterval = (LocalTimeInterval) obj;
            return getFromUnixTime() == localTimeInterval.getFromUnixTime() && getToUnixTime() == localTimeInterval.getToUnixTime() && this.unknownFields.equals(localTimeInterval.unknownFields);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public LocalTimeInterval getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.amazon.bunny.datamodels.itinerary.LocalTimeIntervalOuterClass.LocalTimeIntervalOrBuilder
        public long getFromUnixTime() {
            return this.fromUnixTime_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<LocalTimeInterval> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            long j2 = this.fromUnixTime_;
            int iComputeInt64Size = j2 != 0 ? CodedOutputStream.computeInt64Size(1, j2) : 0;
            long j3 = this.toUnixTime_;
            if (j3 != 0) {
                iComputeInt64Size += CodedOutputStream.computeInt64Size(2, j3);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeInt64Size;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.amazon.bunny.datamodels.itinerary.LocalTimeIntervalOuterClass.LocalTimeIntervalOrBuilder
        public long getToUnixTime() {
            return this.toUnixTime_;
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
            int iHashCode = this.unknownFields.fields.hashCode() + ((Internal.hashLong(getToUnixTime()) + ((((Internal.hashLong(getFromUnixTime()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = LocalTimeIntervalOuterClass.internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(LocalTimeInterval.class, Builder.class);
            return fieldAccessorTable;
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
            return new LocalTimeInterval();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            long j2 = this.fromUnixTime_;
            if (j2 != 0) {
                codedOutputStream.writeUInt64(1, j2);
            }
            long j3 = this.toUnixTime_;
            if (j3 != 0) {
                codedOutputStream.writeUInt64(2, j3);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface LocalTimeIntervalOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        long getFromUnixTime();

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        long getToUnixTime();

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
        internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_descriptor = descriptor2;
        internal_static_com_amazon_bunny_datamodels_itinerary_LocalTimeInterval_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"FromUnixTime", "ToUnixTime"});
    }

    private LocalTimeIntervalOuterClass() {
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
