package com.amazon.bunny.datamodels.safety;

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
public final class SafetyAlertOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0019safety/safety_alert.proto\u0012\"com.amazon.bunny.datamodels.safety\"5\n\u000bSafetyAlert\u0012\u0012\n\nalert_type\u0018\u0001 \u0001(\t\u0012\u0012\n\nrisk_level\u0018\u0002 \u0001(\tb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_fieldAccessorTable;

    public static final class SafetyAlert extends GeneratedMessageV3 implements SafetyAlertOrBuilder {
        public static final int ALERT_TYPE_FIELD_NUMBER = 1;
        private static final SafetyAlert DEFAULT_INSTANCE = new SafetyAlert();
        private static final Parser<SafetyAlert> PARSER = new AbstractParser<SafetyAlert>() { // from class: com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlert.1
            @Override // com.google.protobuf.Parser
            public SafetyAlert parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new SafetyAlert(codedInputStream, extensionRegistryLite, 0);
            }
        };
        public static final int RISK_LEVEL_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private volatile Object alertType_;
        private byte memoizedIsInitialized;
        private volatile Object riskLevel_;

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SafetyAlertOuterClassDslBuilder, SafetyAlertOrBuilder {
            private Object alertType_;
            private Object riskLevel_;

            private Builder() {
                this.alertType_ = "";
                this.riskLevel_ = "";
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.alertType_ = "";
                this.riskLevel_ = "";
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return SafetyAlertOuterClass.internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SafetyAlert build() {
                SafetyAlert safetyAlertBuildPartial = buildPartial();
                if (safetyAlertBuildPartial.isInitialized()) {
                    return safetyAlertBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) safetyAlertBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SafetyAlert buildPartial() {
                SafetyAlert safetyAlert = new SafetyAlert(this);
                safetyAlert.alertType_ = this.alertType_;
                safetyAlert.riskLevel_ = this.riskLevel_;
                onBuilt();
                return safetyAlert;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.alertType_ = "";
                this.riskLevel_ = "";
                return this;
            }

            public Builder clearAlertType() {
                this.alertType_ = SafetyAlert.getDefaultInstance().getAlertType();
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

            public Builder clearRiskLevel() {
                this.riskLevel_ = SafetyAlert.getDefaultInstance().getRiskLevel();
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
            public String getAlertType() {
                Object obj = this.alertType_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.alertType_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
            public ByteString getAlertTypeBytes() {
                Object obj = this.alertType_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.alertType_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public SafetyAlert getDefaultInstanceForType() {
                return SafetyAlert.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return SafetyAlertOuterClass.internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
            public String getRiskLevel() {
                Object obj = this.riskLevel_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String stringUtf8 = ((ByteString) obj).toStringUtf8();
                this.riskLevel_ = stringUtf8;
                return stringUtf8;
            }

            @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
            public ByteString getRiskLevelBytes() {
                Object obj = this.riskLevel_;
                if (!(obj instanceof String)) {
                    return (ByteString) obj;
                }
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.riskLevel_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = SafetyAlertOuterClass.internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(SafetyAlert.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(SafetyAlert safetyAlert) {
                if (safetyAlert == SafetyAlert.getDefaultInstance()) {
                    return this;
                }
                if (!safetyAlert.getAlertType().isEmpty()) {
                    this.alertType_ = safetyAlert.alertType_;
                    onChanged();
                }
                if (!safetyAlert.getRiskLevel().isEmpty()) {
                    this.riskLevel_ = safetyAlert.riskLevel_;
                    onChanged();
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) safetyAlert).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                SafetyAlert safetyAlert = null;
                try {
                    try {
                        SafetyAlert safetyAlert2 = (SafetyAlert) SafetyAlert.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (safetyAlert2 != null) {
                            mergeFrom(safetyAlert2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        SafetyAlert safetyAlert3 = (SafetyAlert) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            safetyAlert = safetyAlert3;
                            if (safetyAlert != null) {
                                mergeFrom(safetyAlert);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (safetyAlert != null) {
                        mergeFrom(safetyAlert);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof SafetyAlert) {
                    return mergeFrom((SafetyAlert) message);
                }
                super.mergeFrom(message);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder setAlertType(String str) {
                str.getClass();
                this.alertType_ = str;
                onChanged();
                return this;
            }

            public Builder setAlertTypeBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.alertType_ = byteString;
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

            public Builder setRiskLevel(String str) {
                str.getClass();
                this.riskLevel_ = str;
                onChanged();
                return this;
            }

            public Builder setRiskLevelBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.riskLevel_ = byteString;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private SafetyAlert() {
            this.memoizedIsInitialized = (byte) -1;
            this.alertType_ = "";
            this.riskLevel_ = "";
        }

        public /* synthetic */ SafetyAlert(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private SafetyAlert(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            this();
            extensionRegistryLite.getClass();
            UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
            boolean z2 = false;
            while (!z2) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.alertType_ = codedInputStream.readStringRequireUtf8();
                            } else if (tag == 18) {
                                this.riskLevel_ = codedInputStream.readStringRequireUtf8();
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

        public /* synthetic */ SafetyAlert(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private SafetyAlert(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SafetyAlert getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SafetyAlertOuterClass.internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SafetyAlert safetyAlert) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(safetyAlert);
        }

        public static SafetyAlert parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SafetyAlert) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SafetyAlert parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SafetyAlert) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SafetyAlert parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SafetyAlert parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SafetyAlert parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SafetyAlert) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SafetyAlert parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SafetyAlert) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static SafetyAlert parseFrom(InputStream inputStream) throws IOException {
            return (SafetyAlert) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SafetyAlert parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SafetyAlert) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SafetyAlert parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SafetyAlert parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SafetyAlert parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SafetyAlert parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<SafetyAlert> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SafetyAlert)) {
                return super.equals(obj);
            }
            SafetyAlert safetyAlert = (SafetyAlert) obj;
            return getAlertType().equals(safetyAlert.getAlertType()) && getRiskLevel().equals(safetyAlert.getRiskLevel()) && this.unknownFields.equals(safetyAlert.unknownFields);
        }

        @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
        public String getAlertType() {
            Object obj = this.alertType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.alertType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
        public ByteString getAlertTypeBytes() {
            Object obj = this.alertType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.alertType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public SafetyAlert getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SafetyAlert> getParserForType() {
            return PARSER;
        }

        @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
        public String getRiskLevel() {
            Object obj = this.riskLevel_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.riskLevel_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.bunny.datamodels.safety.SafetyAlertOuterClass.SafetyAlertOrBuilder
        public ByteString getRiskLevelBytes() {
            Object obj = this.riskLevel_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.riskLevel_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeStringSize = !getAlertTypeBytes().isEmpty() ? GeneratedMessageV3.computeStringSize(1, this.alertType_) : 0;
            if (!getRiskLevelBytes().isEmpty()) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.riskLevel_);
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeStringSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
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
            int iHashCode = this.unknownFields.fields.hashCode() + ((getRiskLevel().hashCode() + ((((getAlertType().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = SafetyAlertOuterClass.internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(SafetyAlert.class, Builder.class);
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
            return new SafetyAlert();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (!getAlertTypeBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.alertType_);
            }
            if (!getRiskLevelBytes().isEmpty()) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.riskLevel_);
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface SafetyAlertOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        String getAlertType();

        ByteString getAlertTypeBytes();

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

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getRiskLevel();

        ByteString getRiskLevelBytes();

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
        internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_descriptor = descriptor2;
        internal_static_com_amazon_bunny_datamodels_safety_SafetyAlert_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"AlertType", "RiskLevel"});
    }

    private SafetyAlertOuterClass() {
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
