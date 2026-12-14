package com.amazon.jackjack.datamodels.bunny;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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
public final class BunnyVehicleInfo extends GeneratedMessageV3 implements BunnyVehicleInfoOrBuilder {
    public static final int DRIVER_PROXIMITY_STATE_FIELD_NUMBER = 4;
    public static final int RABBIT_NAVIGATION_STATE_FIELD_NUMBER = 6;
    public static final int STOP_ID_FIELD_NUMBER = 7;
    public static final int TIMESTAMP_FIELD_NUMBER = 1;
    public static final int VAN_TYPE_FIELD_NUMBER = 2;
    public static final int VEHICLE_GEAR_STATE_FIELD_NUMBER = 5;
    public static final int VEHICLE_NAVIGATION_STATE_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int driverProximityState_;
    private byte memoizedIsInitialized;
    private int rabbitNavigationState_;
    private volatile Object stopId_;
    private double timestamp_;
    private volatile Object vanType_;
    private int vehicleGearState_;
    private int vehicleNavigationState_;
    private static final BunnyVehicleInfo DEFAULT_INSTANCE = new BunnyVehicleInfo();
    private static final Parser<BunnyVehicleInfo> PARSER = new AbstractParser<BunnyVehicleInfo>() { // from class: com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfo.1
        @Override // com.google.protobuf.Parser
        public BunnyVehicleInfo parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new BunnyVehicleInfo(codedInputStream, extensionRegistryLite, 0);
        }
    };

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BunnyVehicleInfoOuterClassDslBuilder, BunnyVehicleInfoOrBuilder {
        private int driverProximityState_;
        private int rabbitNavigationState_;
        private Object stopId_;
        private double timestamp_;
        private Object vanType_;
        private int vehicleGearState_;
        private int vehicleNavigationState_;

        private Builder() {
            this.vanType_ = "";
            this.vehicleNavigationState_ = 0;
            this.driverProximityState_ = 0;
            this.vehicleGearState_ = 0;
            this.rabbitNavigationState_ = 0;
            this.stopId_ = "";
            maybeForceBuilderInitialization();
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.vanType_ = "";
            this.vehicleNavigationState_ = 0;
            this.driverProximityState_ = 0;
            this.vehicleGearState_ = 0;
            this.rabbitNavigationState_ = 0;
            this.stopId_ = "";
            maybeForceBuilderInitialization();
        }

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
            this(builderParent);
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return BunnyVehicleInfoOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleInfo_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public BunnyVehicleInfo build() {
            BunnyVehicleInfo bunnyVehicleInfoBuildPartial = buildPartial();
            if (bunnyVehicleInfoBuildPartial.isInitialized()) {
                return bunnyVehicleInfoBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyVehicleInfoBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public BunnyVehicleInfo buildPartial() {
            BunnyVehicleInfo bunnyVehicleInfo = new BunnyVehicleInfo(this);
            bunnyVehicleInfo.timestamp_ = this.timestamp_;
            bunnyVehicleInfo.vanType_ = this.vanType_;
            bunnyVehicleInfo.vehicleNavigationState_ = this.vehicleNavigationState_;
            bunnyVehicleInfo.driverProximityState_ = this.driverProximityState_;
            bunnyVehicleInfo.vehicleGearState_ = this.vehicleGearState_;
            bunnyVehicleInfo.rabbitNavigationState_ = this.rabbitNavigationState_;
            bunnyVehicleInfo.stopId_ = this.stopId_;
            onBuilt();
            return bunnyVehicleInfo;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clear */
        public Builder mo10828clear() {
            super.mo10828clear();
            this.timestamp_ = 0.0d;
            this.vanType_ = "";
            this.vehicleNavigationState_ = 0;
            this.driverProximityState_ = 0;
            this.vehicleGearState_ = 0;
            this.rabbitNavigationState_ = 0;
            this.stopId_ = "";
            return this;
        }

        public Builder clearDriverProximityState() {
            this.driverProximityState_ = 0;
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

        public Builder clearRabbitNavigationState() {
            this.rabbitNavigationState_ = 0;
            onChanged();
            return this;
        }

        public Builder clearStopId() {
            this.stopId_ = BunnyVehicleInfo.getDefaultInstance().getStopId();
            onChanged();
            return this;
        }

        public Builder clearTimestamp() {
            this.timestamp_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVanType() {
            this.vanType_ = BunnyVehicleInfo.getDefaultInstance().getVanType();
            onChanged();
            return this;
        }

        public Builder clearVehicleGearState() {
            this.vehicleGearState_ = 0;
            onChanged();
            return this;
        }

        public Builder clearVehicleNavigationState() {
            this.vehicleNavigationState_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo10830clone() {
            return (Builder) super.mo10830clone();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyVehicleInfo getDefaultInstanceForType() {
            return BunnyVehicleInfo.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return BunnyVehicleInfoOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleInfo_descriptor;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public DriverProximityState getDriverProximityState() {
            DriverProximityState driverProximityStateValueOf = DriverProximityState.valueOf(this.driverProximityState_);
            return driverProximityStateValueOf == null ? DriverProximityState.UNRECOGNIZED : driverProximityStateValueOf;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public int getDriverProximityStateValue() {
            return this.driverProximityState_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public RabbitNavigationState getRabbitNavigationState() {
            RabbitNavigationState rabbitNavigationStateValueOf = RabbitNavigationState.valueOf(this.rabbitNavigationState_);
            return rabbitNavigationStateValueOf == null ? RabbitNavigationState.UNRECOGNIZED : rabbitNavigationStateValueOf;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public int getRabbitNavigationStateValue() {
            return this.rabbitNavigationState_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public String getStopId() {
            Object obj = this.stopId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.stopId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public ByteString getStopIdBytes() {
            Object obj = this.stopId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.stopId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public double getTimestamp() {
            return this.timestamp_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public String getVanType() {
            Object obj = this.vanType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.vanType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public ByteString getVanTypeBytes() {
            Object obj = this.vanType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.vanType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public VehicleGearState getVehicleGearState() {
            VehicleGearState vehicleGearStateValueOf = VehicleGearState.valueOf(this.vehicleGearState_);
            return vehicleGearStateValueOf == null ? VehicleGearState.UNRECOGNIZED : vehicleGearStateValueOf;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public int getVehicleGearStateValue() {
            return this.vehicleGearState_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public VehicleNavigationState getVehicleNavigationState() {
            VehicleNavigationState vehicleNavigationStateValueOf = VehicleNavigationState.valueOf(this.vehicleNavigationState_);
            return vehicleNavigationStateValueOf == null ? VehicleNavigationState.UNRECOGNIZED : vehicleNavigationStateValueOf;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
        public int getVehicleNavigationStateValue() {
            return this.vehicleNavigationState_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BunnyVehicleInfoOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleInfo_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyVehicleInfo.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(BunnyVehicleInfo bunnyVehicleInfo) {
            if (bunnyVehicleInfo == BunnyVehicleInfo.getDefaultInstance()) {
                return this;
            }
            if (bunnyVehicleInfo.getTimestamp() != 0.0d) {
                setTimestamp(bunnyVehicleInfo.getTimestamp());
            }
            if (!bunnyVehicleInfo.getVanType().isEmpty()) {
                this.vanType_ = bunnyVehicleInfo.vanType_;
                onChanged();
            }
            if (bunnyVehicleInfo.vehicleNavigationState_ != 0) {
                setVehicleNavigationStateValue(bunnyVehicleInfo.getVehicleNavigationStateValue());
            }
            if (bunnyVehicleInfo.driverProximityState_ != 0) {
                setDriverProximityStateValue(bunnyVehicleInfo.getDriverProximityStateValue());
            }
            if (bunnyVehicleInfo.vehicleGearState_ != 0) {
                setVehicleGearStateValue(bunnyVehicleInfo.getVehicleGearStateValue());
            }
            if (bunnyVehicleInfo.rabbitNavigationState_ != 0) {
                setRabbitNavigationStateValue(bunnyVehicleInfo.getRabbitNavigationStateValue());
            }
            if (!bunnyVehicleInfo.getStopId().isEmpty()) {
                this.stopId_ = bunnyVehicleInfo.stopId_;
                onChanged();
            }
            mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyVehicleInfo).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
            BunnyVehicleInfo bunnyVehicleInfo = null;
            try {
                try {
                    BunnyVehicleInfo bunnyVehicleInfo2 = (BunnyVehicleInfo) BunnyVehicleInfo.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (bunnyVehicleInfo2 != null) {
                        mergeFrom(bunnyVehicleInfo2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e2) {
                    BunnyVehicleInfo bunnyVehicleInfo3 = (BunnyVehicleInfo) e2.unfinishedMessage;
                    try {
                        throw e2.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        bunnyVehicleInfo = bunnyVehicleInfo3;
                        if (bunnyVehicleInfo != null) {
                            mergeFrom(bunnyVehicleInfo);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (bunnyVehicleInfo != null) {
                    mergeFrom(bunnyVehicleInfo);
                }
                throw th;
            }
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof BunnyVehicleInfo) {
                return mergeFrom((BunnyVehicleInfo) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
        }

        public Builder setDriverProximityState(DriverProximityState driverProximityState) {
            driverProximityState.getClass();
            this.driverProximityState_ = driverProximityState.getNumber();
            onChanged();
            return this;
        }

        public Builder setDriverProximityStateValue(int i2) {
            this.driverProximityState_ = i2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        public Builder setRabbitNavigationState(RabbitNavigationState rabbitNavigationState) {
            rabbitNavigationState.getClass();
            this.rabbitNavigationState_ = rabbitNavigationState.getNumber();
            onChanged();
            return this;
        }

        public Builder setRabbitNavigationStateValue(int i2) {
            this.rabbitNavigationState_ = i2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
        }

        public Builder setStopId(String str) {
            str.getClass();
            this.stopId_ = str;
            onChanged();
            return this;
        }

        public Builder setStopIdBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.stopId_ = byteString;
            onChanged();
            return this;
        }

        public Builder setTimestamp(double d2) {
            this.timestamp_ = d2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        public Builder setVanType(String str) {
            str.getClass();
            this.vanType_ = str;
            onChanged();
            return this;
        }

        public Builder setVanTypeBytes(ByteString byteString) {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.vanType_ = byteString;
            onChanged();
            return this;
        }

        public Builder setVehicleGearState(VehicleGearState vehicleGearState) {
            vehicleGearState.getClass();
            this.vehicleGearState_ = vehicleGearState.getNumber();
            onChanged();
            return this;
        }

        public Builder setVehicleGearStateValue(int i2) {
            this.vehicleGearState_ = i2;
            onChanged();
            return this;
        }

        public Builder setVehicleNavigationState(VehicleNavigationState vehicleNavigationState) {
            vehicleNavigationState.getClass();
            this.vehicleNavigationState_ = vehicleNavigationState.getNumber();
            onChanged();
            return this;
        }

        public Builder setVehicleNavigationStateValue(int i2) {
            this.vehicleNavigationState_ = i2;
            onChanged();
            return this;
        }
    }

    public enum DriverProximityState implements ProtocolMessageEnum {
        DRIVER_PROXIMITY_STATE_UNKNOWN(0),
        DRIVER_PROXIMITY_STATE_REMOTE(1),
        DRIVER_PROXIMITY_STATE_NEAR(2),
        DRIVER_PROXIMITY_STATE_IMMEDIATE(3),
        DRIVER_PROXIMITY_STATE_OCCUPIED(4),
        UNRECOGNIZED(-1);

        public static final int DRIVER_PROXIMITY_STATE_IMMEDIATE_VALUE = 3;
        public static final int DRIVER_PROXIMITY_STATE_NEAR_VALUE = 2;
        public static final int DRIVER_PROXIMITY_STATE_OCCUPIED_VALUE = 4;
        public static final int DRIVER_PROXIMITY_STATE_REMOTE_VALUE = 1;
        public static final int DRIVER_PROXIMITY_STATE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<DriverProximityState> internalValueMap = new Internal.EnumLiteMap<DriverProximityState>() { // from class: com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfo.DriverProximityState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DriverProximityState findValueByNumber(int i2) {
                return DriverProximityState.forNumber(i2);
            }
        };
        private static final DriverProximityState[] VALUES = values();

        DriverProximityState(int i2) {
            this.value = i2;
        }

        public static DriverProximityState forNumber(int i2) {
            if (i2 == 0) {
                return DRIVER_PROXIMITY_STATE_UNKNOWN;
            }
            if (i2 == 1) {
                return DRIVER_PROXIMITY_STATE_REMOTE;
            }
            if (i2 == 2) {
                return DRIVER_PROXIMITY_STATE_NEAR;
            }
            if (i2 == 3) {
                return DRIVER_PROXIMITY_STATE_IMMEDIATE;
            }
            if (i2 != 4) {
                return null;
            }
            return DRIVER_PROXIMITY_STATE_OCCUPIED;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BunnyVehicleInfo.getDescriptor().getEnumTypes().get(1);
        }

        public static Internal.EnumLiteMap<DriverProximityState> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static DriverProximityState valueOf(int i2) {
            return forNumber(i2);
        }

        public static DriverProximityState valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    public enum RabbitNavigationState implements ProtocolMessageEnum {
        RABBIT_NAVIGATION_STATE_UNKNOWN(0),
        RABBIT_NAVIGATION_STATE_ACTIVATE_STOP(1),
        RABBIT_NAVIGATION_STATE_REATTEMPT_STOP(2),
        RABBIT_NAVIGATION_STATE_START_NAVIGATION(3),
        RABBIT_NAVIGATION_STATE_ARRIVE_AT_STOP(4),
        RABBIT_NAVIGATION_STATE_UPDATE_STOP(5),
        RABBIT_NAVIGATION_STATE_IM_ALREADY_HERE(6),
        UNRECOGNIZED(-1);

        public static final int RABBIT_NAVIGATION_STATE_ACTIVATE_STOP_VALUE = 1;
        public static final int RABBIT_NAVIGATION_STATE_ARRIVE_AT_STOP_VALUE = 4;
        public static final int RABBIT_NAVIGATION_STATE_IM_ALREADY_HERE_VALUE = 6;
        public static final int RABBIT_NAVIGATION_STATE_REATTEMPT_STOP_VALUE = 2;
        public static final int RABBIT_NAVIGATION_STATE_START_NAVIGATION_VALUE = 3;
        public static final int RABBIT_NAVIGATION_STATE_UNKNOWN_VALUE = 0;
        public static final int RABBIT_NAVIGATION_STATE_UPDATE_STOP_VALUE = 5;
        private final int value;
        private static final Internal.EnumLiteMap<RabbitNavigationState> internalValueMap = new Internal.EnumLiteMap<RabbitNavigationState>() { // from class: com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfo.RabbitNavigationState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RabbitNavigationState findValueByNumber(int i2) {
                return RabbitNavigationState.forNumber(i2);
            }
        };
        private static final RabbitNavigationState[] VALUES = values();

        RabbitNavigationState(int i2) {
            this.value = i2;
        }

        public static RabbitNavigationState forNumber(int i2) {
            switch (i2) {
                case 0:
                    return RABBIT_NAVIGATION_STATE_UNKNOWN;
                case 1:
                    return RABBIT_NAVIGATION_STATE_ACTIVATE_STOP;
                case 2:
                    return RABBIT_NAVIGATION_STATE_REATTEMPT_STOP;
                case 3:
                    return RABBIT_NAVIGATION_STATE_START_NAVIGATION;
                case 4:
                    return RABBIT_NAVIGATION_STATE_ARRIVE_AT_STOP;
                case 5:
                    return RABBIT_NAVIGATION_STATE_UPDATE_STOP;
                case 6:
                    return RABBIT_NAVIGATION_STATE_IM_ALREADY_HERE;
                default:
                    return null;
            }
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BunnyVehicleInfo.getDescriptor().getEnumTypes().get(3);
        }

        public static Internal.EnumLiteMap<RabbitNavigationState> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static RabbitNavigationState valueOf(int i2) {
            return forNumber(i2);
        }

        public static RabbitNavigationState valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    public enum VehicleGearState implements ProtocolMessageEnum {
        VEHICLE_GEAR_STATE_UNKNOWN(0),
        VEHICLE_GEAR_STATE_PARK(1),
        VEHICLE_GEAR_STATE_REVERSE(2),
        VEHICLE_GEAR_STATE_NEUTRAL(3),
        VEHICLE_GEAR_STATE_DRIVE(4),
        VEHICLE_GEAR_STATE_INVALID(5),
        UNRECOGNIZED(-1);

        public static final int VEHICLE_GEAR_STATE_DRIVE_VALUE = 4;
        public static final int VEHICLE_GEAR_STATE_INVALID_VALUE = 5;
        public static final int VEHICLE_GEAR_STATE_NEUTRAL_VALUE = 3;
        public static final int VEHICLE_GEAR_STATE_PARK_VALUE = 1;
        public static final int VEHICLE_GEAR_STATE_REVERSE_VALUE = 2;
        public static final int VEHICLE_GEAR_STATE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<VehicleGearState> internalValueMap = new Internal.EnumLiteMap<VehicleGearState>() { // from class: com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfo.VehicleGearState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VehicleGearState findValueByNumber(int i2) {
                return VehicleGearState.forNumber(i2);
            }
        };
        private static final VehicleGearState[] VALUES = values();

        VehicleGearState(int i2) {
            this.value = i2;
        }

        public static VehicleGearState forNumber(int i2) {
            if (i2 == 0) {
                return VEHICLE_GEAR_STATE_UNKNOWN;
            }
            if (i2 == 1) {
                return VEHICLE_GEAR_STATE_PARK;
            }
            if (i2 == 2) {
                return VEHICLE_GEAR_STATE_REVERSE;
            }
            if (i2 == 3) {
                return VEHICLE_GEAR_STATE_NEUTRAL;
            }
            if (i2 == 4) {
                return VEHICLE_GEAR_STATE_DRIVE;
            }
            if (i2 != 5) {
                return null;
            }
            return VEHICLE_GEAR_STATE_INVALID;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BunnyVehicleInfo.getDescriptor().getEnumTypes().get(2);
        }

        public static Internal.EnumLiteMap<VehicleGearState> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static VehicleGearState valueOf(int i2) {
            return forNumber(i2);
        }

        public static VehicleGearState valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    public enum VehicleNavigationState implements ProtocolMessageEnum {
        VEHICLE_NAVIGATION_STATE_UNKNOWN(0),
        VEHICLE_NAVIGATION_STATE_NAVIGATING(1),
        VEHICLE_NAVIGATION_STATE_ARRIVING(2),
        VEHICLE_NAVIGATION_STATE_PARKED_AT_STOP(3),
        VEHICLE_NAVIGATION_STATE_OTHER(4),
        VEHICLE_NAVIGATION_STATE_SELECTED(5),
        VEHICLE_NAVIGATION_STATE_BREAK(6),
        VEHICLE_NAVIGATION_STATE_INITIALIZING(7),
        VEHICLE_NAVIGATION_STATE_READY(8),
        UNRECOGNIZED(-1);

        public static final int VEHICLE_NAVIGATION_STATE_ARRIVING_VALUE = 2;
        public static final int VEHICLE_NAVIGATION_STATE_BREAK_VALUE = 6;
        public static final int VEHICLE_NAVIGATION_STATE_INITIALIZING_VALUE = 7;
        public static final int VEHICLE_NAVIGATION_STATE_NAVIGATING_VALUE = 1;
        public static final int VEHICLE_NAVIGATION_STATE_OTHER_VALUE = 4;
        public static final int VEHICLE_NAVIGATION_STATE_PARKED_AT_STOP_VALUE = 3;
        public static final int VEHICLE_NAVIGATION_STATE_READY_VALUE = 8;
        public static final int VEHICLE_NAVIGATION_STATE_SELECTED_VALUE = 5;
        public static final int VEHICLE_NAVIGATION_STATE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<VehicleNavigationState> internalValueMap = new Internal.EnumLiteMap<VehicleNavigationState>() { // from class: com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfo.VehicleNavigationState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VehicleNavigationState findValueByNumber(int i2) {
                return VehicleNavigationState.forNumber(i2);
            }
        };
        private static final VehicleNavigationState[] VALUES = values();

        VehicleNavigationState(int i2) {
            this.value = i2;
        }

        public static VehicleNavigationState forNumber(int i2) {
            switch (i2) {
                case 0:
                    return VEHICLE_NAVIGATION_STATE_UNKNOWN;
                case 1:
                    return VEHICLE_NAVIGATION_STATE_NAVIGATING;
                case 2:
                    return VEHICLE_NAVIGATION_STATE_ARRIVING;
                case 3:
                    return VEHICLE_NAVIGATION_STATE_PARKED_AT_STOP;
                case 4:
                    return VEHICLE_NAVIGATION_STATE_OTHER;
                case 5:
                    return VEHICLE_NAVIGATION_STATE_SELECTED;
                case 6:
                    return VEHICLE_NAVIGATION_STATE_BREAK;
                case 7:
                    return VEHICLE_NAVIGATION_STATE_INITIALIZING;
                case 8:
                    return VEHICLE_NAVIGATION_STATE_READY;
                default:
                    return null;
            }
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BunnyVehicleInfo.getDescriptor().getEnumTypes().get(0);
        }

        public static Internal.EnumLiteMap<VehicleNavigationState> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static VehicleNavigationState valueOf(int i2) {
            return forNumber(i2);
        }

        public static VehicleNavigationState valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    private BunnyVehicleInfo() {
        this.memoizedIsInitialized = (byte) -1;
        this.vanType_ = "";
        this.vehicleNavigationState_ = 0;
        this.driverProximityState_ = 0;
        this.vehicleGearState_ = 0;
        this.rabbitNavigationState_ = 0;
        this.stopId_ = "";
    }

    public /* synthetic */ BunnyVehicleInfo(Builder builder) {
        this((GeneratedMessageV3.Builder<?>) builder);
    }

    private BunnyVehicleInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
        boolean z2 = false;
        while (!z2) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    if (tag != 0) {
                        if (tag == 9) {
                            this.timestamp_ = codedInputStream.readDouble();
                        } else if (tag == 18) {
                            this.vanType_ = codedInputStream.readStringRequireUtf8();
                        } else if (tag == 24) {
                            this.vehicleNavigationState_ = codedInputStream.readEnum();
                        } else if (tag == 32) {
                            this.driverProximityState_ = codedInputStream.readEnum();
                        } else if (tag == 40) {
                            this.vehicleGearState_ = codedInputStream.readEnum();
                        } else if (tag == 48) {
                            this.rabbitNavigationState_ = codedInputStream.readEnum();
                        } else if (tag == 58) {
                            this.stopId_ = codedInputStream.readStringRequireUtf8();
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

    public /* synthetic */ BunnyVehicleInfo(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
        this(codedInputStream, extensionRegistryLite);
    }

    private BunnyVehicleInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static BunnyVehicleInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return BunnyVehicleInfoOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleInfo_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(BunnyVehicleInfo bunnyVehicleInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyVehicleInfo);
    }

    public static BunnyVehicleInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BunnyVehicleInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BunnyVehicleInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BunnyVehicleInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BunnyVehicleInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    public static BunnyVehicleInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static BunnyVehicleInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BunnyVehicleInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BunnyVehicleInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BunnyVehicleInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public static BunnyVehicleInfo parseFrom(InputStream inputStream) throws IOException {
        return (BunnyVehicleInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BunnyVehicleInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BunnyVehicleInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BunnyVehicleInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static BunnyVehicleInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BunnyVehicleInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    public static BunnyVehicleInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static Parser<BunnyVehicleInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BunnyVehicleInfo)) {
            return super.equals(obj);
        }
        BunnyVehicleInfo bunnyVehicleInfo = (BunnyVehicleInfo) obj;
        return Double.doubleToLongBits(getTimestamp()) == Double.doubleToLongBits(bunnyVehicleInfo.getTimestamp()) && getVanType().equals(bunnyVehicleInfo.getVanType()) && this.vehicleNavigationState_ == bunnyVehicleInfo.vehicleNavigationState_ && this.driverProximityState_ == bunnyVehicleInfo.driverProximityState_ && this.vehicleGearState_ == bunnyVehicleInfo.vehicleGearState_ && this.rabbitNavigationState_ == bunnyVehicleInfo.rabbitNavigationState_ && getStopId().equals(bunnyVehicleInfo.getStopId()) && this.unknownFields.equals(bunnyVehicleInfo.unknownFields);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public BunnyVehicleInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public DriverProximityState getDriverProximityState() {
        DriverProximityState driverProximityStateValueOf = DriverProximityState.valueOf(this.driverProximityState_);
        return driverProximityStateValueOf == null ? DriverProximityState.UNRECOGNIZED : driverProximityStateValueOf;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public int getDriverProximityStateValue() {
        return this.driverProximityState_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
    public Parser<BunnyVehicleInfo> getParserForType() {
        return PARSER;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public RabbitNavigationState getRabbitNavigationState() {
        RabbitNavigationState rabbitNavigationStateValueOf = RabbitNavigationState.valueOf(this.rabbitNavigationState_);
        return rabbitNavigationStateValueOf == null ? RabbitNavigationState.UNRECOGNIZED : rabbitNavigationStateValueOf;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public int getRabbitNavigationStateValue() {
        return this.rabbitNavigationState_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        double d2 = this.timestamp_;
        int iComputeDoubleSize = d2 != 0.0d ? CodedOutputStream.computeDoubleSize(1, d2) : 0;
        if (!getVanTypeBytes().isEmpty()) {
            iComputeDoubleSize += GeneratedMessageV3.computeStringSize(2, this.vanType_);
        }
        if (this.vehicleNavigationState_ != VehicleNavigationState.VEHICLE_NAVIGATION_STATE_UNKNOWN.getNumber()) {
            iComputeDoubleSize += CodedOutputStream.computeEnumSize(3, this.vehicleNavigationState_);
        }
        if (this.driverProximityState_ != DriverProximityState.DRIVER_PROXIMITY_STATE_UNKNOWN.getNumber()) {
            iComputeDoubleSize += CodedOutputStream.computeEnumSize(4, this.driverProximityState_);
        }
        if (this.vehicleGearState_ != VehicleGearState.VEHICLE_GEAR_STATE_UNKNOWN.getNumber()) {
            iComputeDoubleSize += CodedOutputStream.computeEnumSize(5, this.vehicleGearState_);
        }
        if (this.rabbitNavigationState_ != RabbitNavigationState.RABBIT_NAVIGATION_STATE_UNKNOWN.getNumber()) {
            iComputeDoubleSize += CodedOutputStream.computeEnumSize(6, this.rabbitNavigationState_);
        }
        if (!getStopIdBytes().isEmpty()) {
            iComputeDoubleSize += GeneratedMessageV3.computeStringSize(7, this.stopId_);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeDoubleSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public String getStopId() {
        Object obj = this.stopId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.stopId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public ByteString getStopIdBytes() {
        Object obj = this.stopId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.stopId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public double getTimestamp() {
        return this.timestamp_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public String getVanType() {
        Object obj = this.vanType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.vanType_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public ByteString getVanTypeBytes() {
        Object obj = this.vanType_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.vanType_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public VehicleGearState getVehicleGearState() {
        VehicleGearState vehicleGearStateValueOf = VehicleGearState.valueOf(this.vehicleGearState_);
        return vehicleGearStateValueOf == null ? VehicleGearState.UNRECOGNIZED : vehicleGearStateValueOf;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public int getVehicleGearStateValue() {
        return this.vehicleGearState_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public VehicleNavigationState getVehicleNavigationState() {
        VehicleNavigationState vehicleNavigationStateValueOf = VehicleNavigationState.valueOf(this.vehicleNavigationState_);
        return vehicleNavigationStateValueOf == null ? VehicleNavigationState.UNRECOGNIZED : vehicleNavigationStateValueOf;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleInfoOrBuilder
    public int getVehicleNavigationStateValue() {
        return this.vehicleNavigationState_;
    }

    @Override // com.google.protobuf.AbstractMessage
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unknownFields.fields.hashCode() + ((getStopId().hashCode() + CascadingMenuPopup$$ExternalSyntheticOutline0.m(CascadingMenuPopup$$ExternalSyntheticOutline0.m(CascadingMenuPopup$$ExternalSyntheticOutline0.m(CascadingMenuPopup$$ExternalSyntheticOutline0.m((((getVanType().hashCode() + ((((Internal.hashLong(Double.doubleToLongBits(getTimestamp())) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53, this.vehicleNavigationState_, 37, 4, 53), this.driverProximityState_, 37, 5, 53), this.vehicleGearState_, 37, 6, 53), this.rabbitNavigationState_, 37, 7, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BunnyVehicleInfoOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleInfo_fieldAccessorTable;
        fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyVehicleInfo.class, Builder.class);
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
        return new BunnyVehicleInfo();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        int i2 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        double d2 = this.timestamp_;
        if (d2 != 0.0d) {
            codedOutputStream.writeDouble(1, d2);
        }
        if (!getVanTypeBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.vanType_);
        }
        if (this.vehicleNavigationState_ != VehicleNavigationState.VEHICLE_NAVIGATION_STATE_UNKNOWN.getNumber()) {
            codedOutputStream.writeInt32(3, this.vehicleNavigationState_);
        }
        if (this.driverProximityState_ != DriverProximityState.DRIVER_PROXIMITY_STATE_UNKNOWN.getNumber()) {
            codedOutputStream.writeInt32(4, this.driverProximityState_);
        }
        if (this.vehicleGearState_ != VehicleGearState.VEHICLE_GEAR_STATE_UNKNOWN.getNumber()) {
            codedOutputStream.writeInt32(5, this.vehicleGearState_);
        }
        if (this.rabbitNavigationState_ != RabbitNavigationState.RABBIT_NAVIGATION_STATE_UNKNOWN.getNumber()) {
            codedOutputStream.writeInt32(6, this.rabbitNavigationState_);
        }
        if (!getStopIdBytes().isEmpty()) {
            GeneratedMessageV3.writeString(codedOutputStream, 7, this.stopId_);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }
}
