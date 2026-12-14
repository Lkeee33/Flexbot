package com.amazon.jackjack.datamodels.stop;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes25.dex */
public final class Snapshot extends GeneratedMessageV3 implements SnapshotOrBuilder {
    public static final int BITMAP_ENCODING_FIELD_NUMBER = 10;
    public static final int BITMAP_FIELD_NUMBER = 1;
    public static final int BITMAP_HEIGHT_FIELD_NUMBER = 9;
    public static final int BITMAP_WIDTH_FIELD_NUMBER = 8;
    public static final int BOTTOM_RIGHT_LAT_FIELD_NUMBER = 4;
    public static final int BOTTOM_RIGHT_LON_FIELD_NUMBER = 5;
    public static final int IS_VAN_UP_FIELD_NUMBER = 12;
    public static final int RENDER_BEARING_FIELD_NUMBER = 11;
    public static final int TOP_LEFT_LAT_FIELD_NUMBER = 2;
    public static final int TOP_LEFT_LON_FIELD_NUMBER = 3;
    public static final int VAN_LAT_FIELD_NUMBER = 6;
    public static final int VAN_LON_FIELD_NUMBER = 7;
    private static final long serialVersionUID = 0;
    private int bitmapEncoding_;
    private int bitmapHeight_;
    private int bitmapWidth_;
    private ByteString bitmap_;
    private double bottomRightLat_;
    private double bottomRightLon_;
    private boolean isVanUp_;
    private byte memoizedIsInitialized;
    private double renderBearing_;
    private double topLeftLat_;
    private double topLeftLon_;
    private double vanLat_;
    private double vanLon_;
    private static final Snapshot DEFAULT_INSTANCE = new Snapshot();
    private static final Parser<Snapshot> PARSER = new AbstractParser<Snapshot>() { // from class: com.amazon.jackjack.datamodels.stop.Snapshot.1
        @Override // com.google.protobuf.Parser
        public Snapshot parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new Snapshot(codedInputStream, extensionRegistryLite, 0);
        }
    };

    public enum BitmapEncoding implements ProtocolMessageEnum {
        BITMAP_ENCODING_WEBP(0),
        BITMAP_ENCODING_MASK_DEFLATE(1),
        UNRECOGNIZED(-1);

        public static final int BITMAP_ENCODING_MASK_DEFLATE_VALUE = 1;
        public static final int BITMAP_ENCODING_WEBP_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<BitmapEncoding> internalValueMap = new Internal.EnumLiteMap<BitmapEncoding>() { // from class: com.amazon.jackjack.datamodels.stop.Snapshot.BitmapEncoding.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BitmapEncoding findValueByNumber(int i2) {
                return BitmapEncoding.forNumber(i2);
            }
        };
        private static final BitmapEncoding[] VALUES = values();

        BitmapEncoding(int i2) {
            this.value = i2;
        }

        public static BitmapEncoding forNumber(int i2) {
            if (i2 == 0) {
                return BITMAP_ENCODING_WEBP;
            }
            if (i2 != 1) {
                return null;
            }
            return BITMAP_ENCODING_MASK_DEFLATE;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Snapshot.getDescriptor().getEnumTypes().get(0);
        }

        public static Internal.EnumLiteMap<BitmapEncoding> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static BitmapEncoding valueOf(int i2) {
            return forNumber(i2);
        }

        public static BitmapEncoding valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SnapshotOuterClassDslBuilder, SnapshotOrBuilder {
        private int bitmapEncoding_;
        private int bitmapHeight_;
        private int bitmapWidth_;
        private ByteString bitmap_;
        private double bottomRightLat_;
        private double bottomRightLon_;
        private boolean isVanUp_;
        private double renderBearing_;
        private double topLeftLat_;
        private double topLeftLon_;
        private double vanLat_;
        private double vanLon_;

        private Builder() {
            this.bitmap_ = ByteString.EMPTY;
            this.bitmapEncoding_ = 0;
            maybeForceBuilderInitialization();
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.bitmap_ = ByteString.EMPTY;
            this.bitmapEncoding_ = 0;
            maybeForceBuilderInitialization();
        }

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
            this(builderParent);
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return SnapshotOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_Snapshot_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Snapshot build() {
            Snapshot snapshotBuildPartial = buildPartial();
            if (snapshotBuildPartial.isInitialized()) {
                return snapshotBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) snapshotBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Snapshot buildPartial() {
            Snapshot snapshot = new Snapshot(this);
            snapshot.bitmap_ = this.bitmap_;
            snapshot.topLeftLat_ = this.topLeftLat_;
            snapshot.topLeftLon_ = this.topLeftLon_;
            snapshot.bottomRightLat_ = this.bottomRightLat_;
            snapshot.bottomRightLon_ = this.bottomRightLon_;
            snapshot.vanLat_ = this.vanLat_;
            snapshot.vanLon_ = this.vanLon_;
            snapshot.bitmapWidth_ = this.bitmapWidth_;
            snapshot.bitmapHeight_ = this.bitmapHeight_;
            snapshot.bitmapEncoding_ = this.bitmapEncoding_;
            snapshot.renderBearing_ = this.renderBearing_;
            snapshot.isVanUp_ = this.isVanUp_;
            onBuilt();
            return snapshot;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clear */
        public Builder mo10828clear() {
            super.mo10828clear();
            this.bitmap_ = ByteString.EMPTY;
            this.topLeftLat_ = 0.0d;
            this.topLeftLon_ = 0.0d;
            this.bottomRightLat_ = 0.0d;
            this.bottomRightLon_ = 0.0d;
            this.vanLat_ = 0.0d;
            this.vanLon_ = 0.0d;
            this.bitmapWidth_ = 0;
            this.bitmapHeight_ = 0;
            this.bitmapEncoding_ = 0;
            this.renderBearing_ = 0.0d;
            this.isVanUp_ = false;
            return this;
        }

        public Builder clearBitmap() {
            this.bitmap_ = Snapshot.getDefaultInstance().getBitmap();
            onChanged();
            return this;
        }

        public Builder clearBitmapEncoding() {
            this.bitmapEncoding_ = 0;
            onChanged();
            return this;
        }

        public Builder clearBitmapHeight() {
            this.bitmapHeight_ = 0;
            onChanged();
            return this;
        }

        public Builder clearBitmapWidth() {
            this.bitmapWidth_ = 0;
            onChanged();
            return this;
        }

        public Builder clearBottomRightLat() {
            this.bottomRightLat_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearBottomRightLon() {
            this.bottomRightLon_ = 0.0d;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        public Builder clearIsVanUp() {
            this.isVanUp_ = false;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder) super.mo10829clearOneof(oneofDescriptor);
        }

        public Builder clearRenderBearing() {
            this.renderBearing_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearTopLeftLat() {
            this.topLeftLat_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearTopLeftLon() {
            this.topLeftLon_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVanLat() {
            this.vanLat_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVanLon() {
            this.vanLon_ = 0.0d;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo10830clone() {
            return (Builder) super.mo10830clone();
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public ByteString getBitmap() {
            return this.bitmap_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public BitmapEncoding getBitmapEncoding() {
            BitmapEncoding bitmapEncodingValueOf = BitmapEncoding.valueOf(this.bitmapEncoding_);
            return bitmapEncodingValueOf == null ? BitmapEncoding.UNRECOGNIZED : bitmapEncodingValueOf;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public int getBitmapEncodingValue() {
            return this.bitmapEncoding_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public int getBitmapHeight() {
            return this.bitmapHeight_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public int getBitmapWidth() {
            return this.bitmapWidth_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getBottomRightLat() {
            return this.bottomRightLat_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getBottomRightLon() {
            return this.bottomRightLon_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Snapshot getDefaultInstanceForType() {
            return Snapshot.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return SnapshotOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_Snapshot_descriptor;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public boolean getIsVanUp() {
            return this.isVanUp_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getRenderBearing() {
            return this.renderBearing_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getTopLeftLat() {
            return this.topLeftLat_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getTopLeftLon() {
            return this.topLeftLon_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getVanLat() {
            return this.vanLat_;
        }

        @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
        public double getVanLon() {
            return this.vanLon_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = SnapshotOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_Snapshot_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Snapshot.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(Snapshot snapshot) {
            if (snapshot == Snapshot.getDefaultInstance()) {
                return this;
            }
            if (snapshot.getBitmap() != ByteString.EMPTY) {
                setBitmap(snapshot.getBitmap());
            }
            if (snapshot.getTopLeftLat() != 0.0d) {
                setTopLeftLat(snapshot.getTopLeftLat());
            }
            if (snapshot.getTopLeftLon() != 0.0d) {
                setTopLeftLon(snapshot.getTopLeftLon());
            }
            if (snapshot.getBottomRightLat() != 0.0d) {
                setBottomRightLat(snapshot.getBottomRightLat());
            }
            if (snapshot.getBottomRightLon() != 0.0d) {
                setBottomRightLon(snapshot.getBottomRightLon());
            }
            if (snapshot.getVanLat() != 0.0d) {
                setVanLat(snapshot.getVanLat());
            }
            if (snapshot.getVanLon() != 0.0d) {
                setVanLon(snapshot.getVanLon());
            }
            if (snapshot.getBitmapWidth() != 0) {
                setBitmapWidth(snapshot.getBitmapWidth());
            }
            if (snapshot.getBitmapHeight() != 0) {
                setBitmapHeight(snapshot.getBitmapHeight());
            }
            if (snapshot.bitmapEncoding_ != 0) {
                setBitmapEncodingValue(snapshot.getBitmapEncodingValue());
            }
            if (snapshot.getRenderBearing() != 0.0d) {
                setRenderBearing(snapshot.getRenderBearing());
            }
            if (snapshot.getIsVanUp()) {
                setIsVanUp(snapshot.getIsVanUp());
            }
            mo10831mergeUnknownFields(((GeneratedMessageV3) snapshot).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
            Snapshot snapshot = null;
            try {
                try {
                    Snapshot snapshot2 = (Snapshot) Snapshot.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (snapshot2 != null) {
                        mergeFrom(snapshot2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e2) {
                    Snapshot snapshot3 = (Snapshot) e2.unfinishedMessage;
                    try {
                        throw e2.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        snapshot = snapshot3;
                        if (snapshot != null) {
                            mergeFrom(snapshot);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (snapshot != null) {
                    mergeFrom(snapshot);
                }
                throw th;
            }
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof Snapshot) {
                return mergeFrom((Snapshot) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
        }

        public Builder setBitmap(ByteString byteString) {
            byteString.getClass();
            this.bitmap_ = byteString;
            onChanged();
            return this;
        }

        public Builder setBitmapEncoding(BitmapEncoding bitmapEncoding) {
            bitmapEncoding.getClass();
            this.bitmapEncoding_ = bitmapEncoding.getNumber();
            onChanged();
            return this;
        }

        public Builder setBitmapEncodingValue(int i2) {
            this.bitmapEncoding_ = i2;
            onChanged();
            return this;
        }

        public Builder setBitmapHeight(int i2) {
            this.bitmapHeight_ = i2;
            onChanged();
            return this;
        }

        public Builder setBitmapWidth(int i2) {
            this.bitmapWidth_ = i2;
            onChanged();
            return this;
        }

        public Builder setBottomRightLat(double d2) {
            this.bottomRightLat_ = d2;
            onChanged();
            return this;
        }

        public Builder setBottomRightLon(double d2) {
            this.bottomRightLon_ = d2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        public Builder setIsVanUp(boolean z2) {
            this.isVanUp_ = z2;
            onChanged();
            return this;
        }

        public Builder setRenderBearing(double d2) {
            this.renderBearing_ = d2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
        }

        public Builder setTopLeftLat(double d2) {
            this.topLeftLat_ = d2;
            onChanged();
            return this;
        }

        public Builder setTopLeftLon(double d2) {
            this.topLeftLon_ = d2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        public Builder setVanLat(double d2) {
            this.vanLat_ = d2;
            onChanged();
            return this;
        }

        public Builder setVanLon(double d2) {
            this.vanLon_ = d2;
            onChanged();
            return this;
        }
    }

    private Snapshot() {
        this.memoizedIsInitialized = (byte) -1;
        this.bitmap_ = ByteString.EMPTY;
        this.bitmapEncoding_ = 0;
    }

    public /* synthetic */ Snapshot(Builder builder) {
        this((GeneratedMessageV3.Builder<?>) builder);
    }

    private Snapshot(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
        boolean z2 = false;
        while (!z2) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    switch (tag) {
                        case 0:
                            break;
                        case 10:
                            this.bitmap_ = codedInputStream.readBytes();
                            continue;
                        case 17:
                            this.topLeftLat_ = codedInputStream.readDouble();
                            continue;
                        case 25:
                            this.topLeftLon_ = codedInputStream.readDouble();
                            continue;
                        case 33:
                            this.bottomRightLat_ = codedInputStream.readDouble();
                            continue;
                        case 41:
                            this.bottomRightLon_ = codedInputStream.readDouble();
                            continue;
                        case 49:
                            this.vanLat_ = codedInputStream.readDouble();
                            continue;
                        case 57:
                            this.vanLon_ = codedInputStream.readDouble();
                            continue;
                        case 64:
                            this.bitmapWidth_ = codedInputStream.readInt32();
                            continue;
                        case 72:
                            this.bitmapHeight_ = codedInputStream.readInt32();
                            continue;
                        case 80:
                            this.bitmapEncoding_ = codedInputStream.readEnum();
                            continue;
                        case 89:
                            this.renderBearing_ = codedInputStream.readDouble();
                            continue;
                        case 96:
                            this.isVanUp_ = codedInputStream.readBool();
                            continue;
                        default:
                            if (!parseUnknownField(codedInputStream, builderNewBuilder, extensionRegistryLite, tag)) {
                                break;
                            }
                            break;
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

    public /* synthetic */ Snapshot(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
        this(codedInputStream, extensionRegistryLite);
    }

    private Snapshot(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Snapshot getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return SnapshotOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_Snapshot_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(Snapshot snapshot) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(snapshot);
    }

    public static Snapshot parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Snapshot) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Snapshot parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Snapshot) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Snapshot parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    public static Snapshot parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static Snapshot parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Snapshot) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static Snapshot parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Snapshot) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public static Snapshot parseFrom(InputStream inputStream) throws IOException {
        return (Snapshot) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static Snapshot parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Snapshot) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static Snapshot parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Snapshot parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static Snapshot parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    public static Snapshot parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static Parser<Snapshot> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Snapshot)) {
            return super.equals(obj);
        }
        Snapshot snapshot = (Snapshot) obj;
        return getBitmap().equals(snapshot.getBitmap()) && Double.doubleToLongBits(getTopLeftLat()) == Double.doubleToLongBits(snapshot.getTopLeftLat()) && Double.doubleToLongBits(getTopLeftLon()) == Double.doubleToLongBits(snapshot.getTopLeftLon()) && Double.doubleToLongBits(getBottomRightLat()) == Double.doubleToLongBits(snapshot.getBottomRightLat()) && Double.doubleToLongBits(getBottomRightLon()) == Double.doubleToLongBits(snapshot.getBottomRightLon()) && Double.doubleToLongBits(getVanLat()) == Double.doubleToLongBits(snapshot.getVanLat()) && Double.doubleToLongBits(getVanLon()) == Double.doubleToLongBits(snapshot.getVanLon()) && getBitmapWidth() == snapshot.getBitmapWidth() && getBitmapHeight() == snapshot.getBitmapHeight() && this.bitmapEncoding_ == snapshot.bitmapEncoding_ && Double.doubleToLongBits(getRenderBearing()) == Double.doubleToLongBits(snapshot.getRenderBearing()) && getIsVanUp() == snapshot.getIsVanUp() && this.unknownFields.equals(snapshot.unknownFields);
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public ByteString getBitmap() {
        return this.bitmap_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public BitmapEncoding getBitmapEncoding() {
        BitmapEncoding bitmapEncodingValueOf = BitmapEncoding.valueOf(this.bitmapEncoding_);
        return bitmapEncodingValueOf == null ? BitmapEncoding.UNRECOGNIZED : bitmapEncodingValueOf;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public int getBitmapEncodingValue() {
        return this.bitmapEncoding_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public int getBitmapHeight() {
        return this.bitmapHeight_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public int getBitmapWidth() {
        return this.bitmapWidth_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getBottomRightLat() {
        return this.bottomRightLat_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getBottomRightLon() {
        return this.bottomRightLon_;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public Snapshot getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public boolean getIsVanUp() {
        return this.isVanUp_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
    public Parser<Snapshot> getParserForType() {
        return PARSER;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getRenderBearing() {
        return this.renderBearing_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeBytesSize = !this.bitmap_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.bitmap_) : 0;
        double d2 = this.topLeftLat_;
        if (d2 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(2, d2);
        }
        double d3 = this.topLeftLon_;
        if (d3 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(3, d3);
        }
        double d4 = this.bottomRightLat_;
        if (d4 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(4, d4);
        }
        double d5 = this.bottomRightLon_;
        if (d5 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(5, d5);
        }
        double d6 = this.vanLat_;
        if (d6 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(6, d6);
        }
        double d7 = this.vanLon_;
        if (d7 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(7, d7);
        }
        int i3 = this.bitmapWidth_;
        if (i3 != 0) {
            iComputeBytesSize += CodedOutputStream.computeInt32Size(8, i3);
        }
        int i4 = this.bitmapHeight_;
        if (i4 != 0) {
            iComputeBytesSize += CodedOutputStream.computeInt32Size(9, i4);
        }
        if (this.bitmapEncoding_ != BitmapEncoding.BITMAP_ENCODING_WEBP.getNumber()) {
            iComputeBytesSize += CodedOutputStream.computeEnumSize(10, this.bitmapEncoding_);
        }
        double d8 = this.renderBearing_;
        if (d8 != 0.0d) {
            iComputeBytesSize += CodedOutputStream.computeDoubleSize(11, d8);
        }
        boolean z2 = this.isVanUp_;
        if (z2) {
            iComputeBytesSize += CodedOutputStream.computeBoolSize(12, z2);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeBytesSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getTopLeftLat() {
        return this.topLeftLat_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getTopLeftLon() {
        return this.topLeftLon_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getVanLat() {
        return this.vanLat_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.SnapshotOrBuilder
    public double getVanLon() {
        return this.vanLon_;
    }

    @Override // com.google.protobuf.AbstractMessage
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unknownFields.fields.hashCode() + ((Internal.hashBoolean(getIsVanUp()) + ((((Internal.hashLong(Double.doubleToLongBits(getRenderBearing())) + CascadingMenuPopup$$ExternalSyntheticOutline0.m((((getBitmapHeight() + ((((getBitmapWidth() + ((((Internal.hashLong(Double.doubleToLongBits(getVanLon())) + ((((Internal.hashLong(Double.doubleToLongBits(getVanLat())) + ((((Internal.hashLong(Double.doubleToLongBits(getBottomRightLon())) + ((((Internal.hashLong(Double.doubleToLongBits(getBottomRightLat())) + ((((Internal.hashLong(Double.doubleToLongBits(getTopLeftLon())) + ((((Internal.hashLong(Double.doubleToLongBits(getTopLeftLat())) + ((((getBitmap().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53, this.bitmapEncoding_, 37, 11, 53)) * 37) + 12) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = SnapshotOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_Snapshot_fieldAccessorTable;
        fieldAccessorTable.ensureFieldAccessorsInitialized(Snapshot.class, Builder.class);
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
        return new Snapshot();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        int i2 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.bitmap_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.bitmap_);
        }
        double d2 = this.topLeftLat_;
        if (d2 != 0.0d) {
            codedOutputStream.writeDouble(2, d2);
        }
        double d3 = this.topLeftLon_;
        if (d3 != 0.0d) {
            codedOutputStream.writeDouble(3, d3);
        }
        double d4 = this.bottomRightLat_;
        if (d4 != 0.0d) {
            codedOutputStream.writeDouble(4, d4);
        }
        double d5 = this.bottomRightLon_;
        if (d5 != 0.0d) {
            codedOutputStream.writeDouble(5, d5);
        }
        double d6 = this.vanLat_;
        if (d6 != 0.0d) {
            codedOutputStream.writeDouble(6, d6);
        }
        double d7 = this.vanLon_;
        if (d7 != 0.0d) {
            codedOutputStream.writeDouble(7, d7);
        }
        int i2 = this.bitmapWidth_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(8, i2);
        }
        int i3 = this.bitmapHeight_;
        if (i3 != 0) {
            codedOutputStream.writeInt32(9, i3);
        }
        if (this.bitmapEncoding_ != BitmapEncoding.BITMAP_ENCODING_WEBP.getNumber()) {
            codedOutputStream.writeInt32(10, this.bitmapEncoding_);
        }
        double d8 = this.renderBearing_;
        if (d8 != 0.0d) {
            codedOutputStream.writeDouble(11, d8);
        }
        boolean z2 = this.isVanUp_;
        if (z2) {
            codedOutputStream.writeBool(12, z2);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }
}
