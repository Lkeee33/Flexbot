package com.amazon.bunny.datamodels.peripherals;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public final class CertificatesOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001eperipherals/certificates.proto\u0012'com.amazon.bunny.datamodels.peripherals\"$\n\fCertificates\u0012\u0014\n\fcertificates\u0018\u0001 \u0003(\fb\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_fieldAccessorTable;

    public static final class Certificates extends GeneratedMessageV3 implements CertificatesOrBuilder {
        public static final int CERTIFICATES_FIELD_NUMBER = 1;
        private static final Certificates DEFAULT_INSTANCE = new Certificates();
        private static final Parser<Certificates> PARSER = new AbstractParser<Certificates>() { // from class: com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.Certificates.1
            @Override // com.google.protobuf.Parser
            public Certificates parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Certificates(codedInputStream, extensionRegistryLite, 0);
            }
        };
        private static final long serialVersionUID = 0;
        private List<ByteString> certificates_;
        private byte memoizedIsInitialized;

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CertificatesOuterClassDslBuilder, CertificatesOrBuilder {
            private int bitField0_;
            private List<ByteString> certificates_;

            private Builder() {
                this.certificates_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.certificates_ = Collections.EMPTY_LIST;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            private void ensureCertificatesIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.certificates_ = new ArrayList(this.certificates_);
                    this.bitField0_ |= 1;
                }
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return CertificatesOuterClass.internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_descriptor;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            public Builder addAllCertificates(Iterable<? extends ByteString> iterable) {
                ensureCertificatesIsMutable();
                AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.certificates_);
                onChanged();
                return this;
            }

            public Builder addCertificates(ByteString byteString) {
                byteString.getClass();
                ensureCertificatesIsMutable();
                this.certificates_.add(byteString);
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Certificates build() {
                Certificates certificatesBuildPartial = buildPartial();
                if (certificatesBuildPartial.isInitialized()) {
                    return certificatesBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) certificatesBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Certificates buildPartial() {
                Certificates certificates = new Certificates(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.certificates_ = Collections.unmodifiableList(this.certificates_);
                    this.bitField0_ &= -2;
                }
                certificates.certificates_ = this.certificates_;
                onBuilt();
                return certificates;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.certificates_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                return this;
            }

            public Builder clearCertificates() {
                this.certificates_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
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

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.CertificatesOrBuilder
            public ByteString getCertificates(int i2) {
                return this.certificates_.get(i2);
            }

            @Override // com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.CertificatesOrBuilder
            public int getCertificatesCount() {
                return this.certificates_.size();
            }

            @Override // com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.CertificatesOrBuilder
            public List<ByteString> getCertificatesList() {
                return (this.bitField0_ & 1) != 0 ? Collections.unmodifiableList(this.certificates_) : this.certificates_;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Certificates getDefaultInstanceForType() {
                return Certificates.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return CertificatesOuterClass.internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = CertificatesOuterClass.internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(Certificates.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(Certificates certificates) {
                if (certificates == Certificates.getDefaultInstance()) {
                    return this;
                }
                if (!certificates.certificates_.isEmpty()) {
                    if (this.certificates_.isEmpty()) {
                        this.certificates_ = certificates.certificates_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureCertificatesIsMutable();
                        this.certificates_.addAll(certificates.certificates_);
                    }
                    onChanged();
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) certificates).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Certificates certificates = null;
                try {
                    try {
                        Certificates certificates2 = (Certificates) Certificates.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (certificates2 != null) {
                            mergeFrom(certificates2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        Certificates certificates3 = (Certificates) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            certificates = certificates3;
                            if (certificates != null) {
                                mergeFrom(certificates);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (certificates != null) {
                        mergeFrom(certificates);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Certificates) {
                    return mergeFrom((Certificates) message);
                }
                super.mergeFrom(message);
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
            }

            public Builder setCertificates(int i2, ByteString byteString) {
                byteString.getClass();
                ensureCertificatesIsMutable();
                this.certificates_.set(i2, byteString);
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

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private Certificates() {
            this.memoizedIsInitialized = (byte) -1;
            this.certificates_ = Collections.EMPTY_LIST;
        }

        public /* synthetic */ Certificates(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private Certificates(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                                if (!z3) {
                                    this.certificates_ = new ArrayList();
                                    z3 = true;
                                }
                                this.certificates_.add(codedInputStream.readBytes());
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
                    if (z3) {
                        this.certificates_ = Collections.unmodifiableList(this.certificates_);
                    }
                    this.unknownFields = builderNewBuilder.build();
                    makeExtensionsImmutable();
                    throw th;
                }
            }
            if (z3) {
                this.certificates_ = Collections.unmodifiableList(this.certificates_);
            }
            this.unknownFields = builderNewBuilder.build();
            makeExtensionsImmutable();
        }

        public /* synthetic */ Certificates(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private Certificates(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Certificates getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CertificatesOuterClass.internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Certificates certificates) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(certificates);
        }

        public static Certificates parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Certificates) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Certificates parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Certificates) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Certificates parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Certificates parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Certificates parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Certificates) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Certificates parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Certificates) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Certificates parseFrom(InputStream inputStream) throws IOException {
            return (Certificates) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Certificates parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Certificates) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Certificates parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Certificates parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Certificates parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Certificates parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<Certificates> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Certificates)) {
                return super.equals(obj);
            }
            Certificates certificates = (Certificates) obj;
            return getCertificatesList().equals(certificates.getCertificatesList()) && this.unknownFields.equals(certificates.unknownFields);
        }

        @Override // com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.CertificatesOrBuilder
        public ByteString getCertificates(int i2) {
            return this.certificates_.get(i2);
        }

        @Override // com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.CertificatesOrBuilder
        public int getCertificatesCount() {
            return this.certificates_.size();
        }

        @Override // com.amazon.bunny.datamodels.peripherals.CertificatesOuterClass.CertificatesOrBuilder
        public List<ByteString> getCertificatesList() {
            return this.certificates_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Certificates getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Certificates> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeBytesSizeNoTag = 0;
            for (int i3 = 0; i3 < this.certificates_.size(); i3++) {
                iComputeBytesSizeNoTag += CodedOutputStream.computeBytesSizeNoTag(this.certificates_.get(i3));
            }
            int serializedSize = this.unknownFields.getSerializedSize() + getCertificatesList().size() + iComputeBytesSizeNoTag;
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
            int iHashCode = getDescriptor().hashCode() + 779;
            if (getCertificatesCount() > 0) {
                iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getCertificatesList().hashCode();
            }
            int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = CertificatesOuterClass.internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Certificates.class, Builder.class);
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
            return new Certificates();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            for (int i2 = 0; i2 < this.certificates_.size(); i2++) {
                codedOutputStream.writeBytes(1, this.certificates_.get(i2));
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface CertificatesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        ByteString getCertificates(int i2);

        int getCertificatesCount();

        List<ByteString> getCertificatesList();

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
        internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_descriptor = descriptor2;
        internal_static_com_amazon_bunny_datamodels_peripherals_Certificates_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Certificates"});
    }

    private CertificatesOuterClass() {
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
