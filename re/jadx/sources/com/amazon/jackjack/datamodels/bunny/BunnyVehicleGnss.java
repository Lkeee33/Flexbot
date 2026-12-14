package com.amazon.jackjack.datamodels.bunny;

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
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes25.dex */
public final class BunnyVehicleGnss extends GeneratedMessageV3 implements BunnyVehicleGnssOrBuilder {
    public static final int ALTITUDE_FIELD_NUMBER = 4;
    public static final int ALT_STD_FIELD_NUMBER = 15;
    public static final int EAST_STD_FIELD_NUMBER = 14;
    public static final int EPOCH_TIME_FIELD_NUMBER = 1;
    public static final int ESTIMATOR_MODE_FIELD_NUMBER = 5;
    public static final int IS_STILL_FIELD_NUMBER = 6;
    public static final int LATITUDE_FIELD_NUMBER = 2;
    public static final int LONGITUDE_FIELD_NUMBER = 3;
    public static final int NORTH_STD_FIELD_NUMBER = 13;
    public static final int PITCH_FIELD_NUMBER = 11;
    public static final int PITCH_STD_FIELD_NUMBER = 20;
    public static final int ROLL_FIELD_NUMBER = 10;
    public static final int ROLL_STD_FIELD_NUMBER = 19;
    public static final int VX_FIELD_NUMBER = 7;
    public static final int VX_STD_FIELD_NUMBER = 16;
    public static final int VY_FIELD_NUMBER = 8;
    public static final int VY_STD_FIELD_NUMBER = 17;
    public static final int VZ_FIELD_NUMBER = 9;
    public static final int VZ_STD_FIELD_NUMBER = 18;
    public static final int YAW_FIELD_NUMBER = 12;
    public static final int YAW_STD_FIELD_NUMBER = 21;
    private static final long serialVersionUID = 0;
    private double altStd_;
    private double altitude_;
    private double eastStd_;
    private long epochTime_;
    private int estimatorMode_;
    private boolean isStill_;
    private double latitude_;
    private double longitude_;
    private byte memoizedIsInitialized;
    private double northStd_;
    private double pitchStd_;
    private double pitch_;
    private double rollStd_;
    private double roll_;
    private double vxStd_;
    private double vx_;
    private double vyStd_;
    private double vy_;
    private double vzStd_;
    private double vz_;
    private double yawStd_;
    private double yaw_;
    private static final BunnyVehicleGnss DEFAULT_INSTANCE = new BunnyVehicleGnss();
    private static final Parser<BunnyVehicleGnss> PARSER = new AbstractParser<BunnyVehicleGnss>() { // from class: com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnss.1
        @Override // com.google.protobuf.Parser
        public BunnyVehicleGnss parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new BunnyVehicleGnss(codedInputStream, extensionRegistryLite, 0);
        }
    };

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BunnyVehicleGnssOuterClassDslBuilder, BunnyVehicleGnssOrBuilder {
        private double altStd_;
        private double altitude_;
        private double eastStd_;
        private long epochTime_;
        private int estimatorMode_;
        private boolean isStill_;
        private double latitude_;
        private double longitude_;
        private double northStd_;
        private double pitchStd_;
        private double pitch_;
        private double rollStd_;
        private double roll_;
        private double vxStd_;
        private double vx_;
        private double vyStd_;
        private double vy_;
        private double vzStd_;
        private double vz_;
        private double yawStd_;
        private double yaw_;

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
            return BunnyVehicleGnssOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleGnss_descriptor;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public BunnyVehicleGnss build() {
            BunnyVehicleGnss bunnyVehicleGnssBuildPartial = buildPartial();
            if (bunnyVehicleGnssBuildPartial.isInitialized()) {
                return bunnyVehicleGnssBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) bunnyVehicleGnssBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public BunnyVehicleGnss buildPartial() {
            BunnyVehicleGnss bunnyVehicleGnss = new BunnyVehicleGnss(this);
            bunnyVehicleGnss.epochTime_ = this.epochTime_;
            bunnyVehicleGnss.latitude_ = this.latitude_;
            bunnyVehicleGnss.longitude_ = this.longitude_;
            bunnyVehicleGnss.altitude_ = this.altitude_;
            bunnyVehicleGnss.estimatorMode_ = this.estimatorMode_;
            bunnyVehicleGnss.isStill_ = this.isStill_;
            bunnyVehicleGnss.vx_ = this.vx_;
            bunnyVehicleGnss.vy_ = this.vy_;
            bunnyVehicleGnss.vz_ = this.vz_;
            bunnyVehicleGnss.roll_ = this.roll_;
            bunnyVehicleGnss.pitch_ = this.pitch_;
            bunnyVehicleGnss.yaw_ = this.yaw_;
            bunnyVehicleGnss.northStd_ = this.northStd_;
            bunnyVehicleGnss.eastStd_ = this.eastStd_;
            bunnyVehicleGnss.altStd_ = this.altStd_;
            bunnyVehicleGnss.vxStd_ = this.vxStd_;
            bunnyVehicleGnss.vyStd_ = this.vyStd_;
            bunnyVehicleGnss.vzStd_ = this.vzStd_;
            bunnyVehicleGnss.rollStd_ = this.rollStd_;
            bunnyVehicleGnss.pitchStd_ = this.pitchStd_;
            bunnyVehicleGnss.yawStd_ = this.yawStd_;
            onBuilt();
            return bunnyVehicleGnss;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clear */
        public Builder mo10828clear() {
            super.mo10828clear();
            this.epochTime_ = 0L;
            this.latitude_ = 0.0d;
            this.longitude_ = 0.0d;
            this.altitude_ = 0.0d;
            this.estimatorMode_ = 0;
            this.isStill_ = false;
            this.vx_ = 0.0d;
            this.vy_ = 0.0d;
            this.vz_ = 0.0d;
            this.roll_ = 0.0d;
            this.pitch_ = 0.0d;
            this.yaw_ = 0.0d;
            this.northStd_ = 0.0d;
            this.eastStd_ = 0.0d;
            this.altStd_ = 0.0d;
            this.vxStd_ = 0.0d;
            this.vyStd_ = 0.0d;
            this.vzStd_ = 0.0d;
            this.rollStd_ = 0.0d;
            this.pitchStd_ = 0.0d;
            this.yawStd_ = 0.0d;
            return this;
        }

        public Builder clearAltStd() {
            this.altStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearAltitude() {
            this.altitude_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearEastStd() {
            this.eastStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearEpochTime() {
            this.epochTime_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearEstimatorMode() {
            this.estimatorMode_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        public Builder clearIsStill() {
            this.isStill_ = false;
            onChanged();
            return this;
        }

        public Builder clearLatitude() {
            this.latitude_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearLongitude() {
            this.longitude_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearNorthStd() {
            this.northStd_ = 0.0d;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder) super.mo10829clearOneof(oneofDescriptor);
        }

        public Builder clearPitch() {
            this.pitch_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearPitchStd() {
            this.pitchStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearRoll() {
            this.roll_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearRollStd() {
            this.rollStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVx() {
            this.vx_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVxStd() {
            this.vxStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVy() {
            this.vy_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVyStd() {
            this.vyStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVz() {
            this.vz_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearVzStd() {
            this.vzStd_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearYaw() {
            this.yaw_ = 0.0d;
            onChanged();
            return this;
        }

        public Builder clearYawStd() {
            this.yawStd_ = 0.0d;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo10830clone() {
            return (Builder) super.mo10830clone();
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getAltStd() {
            return this.altStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getAltitude() {
            return this.altitude_;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BunnyVehicleGnss getDefaultInstanceForType() {
            return BunnyVehicleGnss.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return BunnyVehicleGnssOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleGnss_descriptor;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getEastStd() {
            return this.eastStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public long getEpochTime() {
            return this.epochTime_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public int getEstimatorMode() {
            return this.estimatorMode_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public boolean getIsStill() {
            return this.isStill_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getLatitude() {
            return this.latitude_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getLongitude() {
            return this.longitude_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getNorthStd() {
            return this.northStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getPitch() {
            return this.pitch_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getPitchStd() {
            return this.pitchStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getRoll() {
            return this.roll_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getRollStd() {
            return this.rollStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getVx() {
            return this.vx_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getVxStd() {
            return this.vxStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getVy() {
            return this.vy_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getVyStd() {
            return this.vyStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getVz() {
            return this.vz_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getVzStd() {
            return this.vzStd_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getYaw() {
            return this.yaw_;
        }

        @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
        public double getYawStd() {
            return this.yawStd_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BunnyVehicleGnssOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleGnss_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyVehicleGnss.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(BunnyVehicleGnss bunnyVehicleGnss) {
            if (bunnyVehicleGnss == BunnyVehicleGnss.getDefaultInstance()) {
                return this;
            }
            if (bunnyVehicleGnss.getEpochTime() != 0) {
                setEpochTime(bunnyVehicleGnss.getEpochTime());
            }
            if (bunnyVehicleGnss.getLatitude() != 0.0d) {
                setLatitude(bunnyVehicleGnss.getLatitude());
            }
            if (bunnyVehicleGnss.getLongitude() != 0.0d) {
                setLongitude(bunnyVehicleGnss.getLongitude());
            }
            if (bunnyVehicleGnss.getAltitude() != 0.0d) {
                setAltitude(bunnyVehicleGnss.getAltitude());
            }
            if (bunnyVehicleGnss.getEstimatorMode() != 0) {
                setEstimatorMode(bunnyVehicleGnss.getEstimatorMode());
            }
            if (bunnyVehicleGnss.getIsStill()) {
                setIsStill(bunnyVehicleGnss.getIsStill());
            }
            if (bunnyVehicleGnss.getVx() != 0.0d) {
                setVx(bunnyVehicleGnss.getVx());
            }
            if (bunnyVehicleGnss.getVy() != 0.0d) {
                setVy(bunnyVehicleGnss.getVy());
            }
            if (bunnyVehicleGnss.getVz() != 0.0d) {
                setVz(bunnyVehicleGnss.getVz());
            }
            if (bunnyVehicleGnss.getRoll() != 0.0d) {
                setRoll(bunnyVehicleGnss.getRoll());
            }
            if (bunnyVehicleGnss.getPitch() != 0.0d) {
                setPitch(bunnyVehicleGnss.getPitch());
            }
            if (bunnyVehicleGnss.getYaw() != 0.0d) {
                setYaw(bunnyVehicleGnss.getYaw());
            }
            if (bunnyVehicleGnss.getNorthStd() != 0.0d) {
                setNorthStd(bunnyVehicleGnss.getNorthStd());
            }
            if (bunnyVehicleGnss.getEastStd() != 0.0d) {
                setEastStd(bunnyVehicleGnss.getEastStd());
            }
            if (bunnyVehicleGnss.getAltStd() != 0.0d) {
                setAltStd(bunnyVehicleGnss.getAltStd());
            }
            if (bunnyVehicleGnss.getVxStd() != 0.0d) {
                setVxStd(bunnyVehicleGnss.getVxStd());
            }
            if (bunnyVehicleGnss.getVyStd() != 0.0d) {
                setVyStd(bunnyVehicleGnss.getVyStd());
            }
            if (bunnyVehicleGnss.getVzStd() != 0.0d) {
                setVzStd(bunnyVehicleGnss.getVzStd());
            }
            if (bunnyVehicleGnss.getRollStd() != 0.0d) {
                setRollStd(bunnyVehicleGnss.getRollStd());
            }
            if (bunnyVehicleGnss.getPitchStd() != 0.0d) {
                setPitchStd(bunnyVehicleGnss.getPitchStd());
            }
            if (bunnyVehicleGnss.getYawStd() != 0.0d) {
                setYawStd(bunnyVehicleGnss.getYawStd());
            }
            mo10831mergeUnknownFields(((GeneratedMessageV3) bunnyVehicleGnss).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
            BunnyVehicleGnss bunnyVehicleGnss = null;
            try {
                try {
                    BunnyVehicleGnss bunnyVehicleGnss2 = (BunnyVehicleGnss) BunnyVehicleGnss.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (bunnyVehicleGnss2 != null) {
                        mergeFrom(bunnyVehicleGnss2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e2) {
                    BunnyVehicleGnss bunnyVehicleGnss3 = (BunnyVehicleGnss) e2.unfinishedMessage;
                    try {
                        throw e2.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        bunnyVehicleGnss = bunnyVehicleGnss3;
                        if (bunnyVehicleGnss != null) {
                            mergeFrom(bunnyVehicleGnss);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (bunnyVehicleGnss != null) {
                    mergeFrom(bunnyVehicleGnss);
                }
                throw th;
            }
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof BunnyVehicleGnss) {
                return mergeFrom((BunnyVehicleGnss) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
        }

        public Builder setAltStd(double d2) {
            this.altStd_ = d2;
            onChanged();
            return this;
        }

        public Builder setAltitude(double d2) {
            this.altitude_ = d2;
            onChanged();
            return this;
        }

        public Builder setEastStd(double d2) {
            this.eastStd_ = d2;
            onChanged();
            return this;
        }

        public Builder setEpochTime(long j2) {
            this.epochTime_ = j2;
            onChanged();
            return this;
        }

        public Builder setEstimatorMode(int i2) {
            this.estimatorMode_ = i2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        public Builder setIsStill(boolean z2) {
            this.isStill_ = z2;
            onChanged();
            return this;
        }

        public Builder setLatitude(double d2) {
            this.latitude_ = d2;
            onChanged();
            return this;
        }

        public Builder setLongitude(double d2) {
            this.longitude_ = d2;
            onChanged();
            return this;
        }

        public Builder setNorthStd(double d2) {
            this.northStd_ = d2;
            onChanged();
            return this;
        }

        public Builder setPitch(double d2) {
            this.pitch_ = d2;
            onChanged();
            return this;
        }

        public Builder setPitchStd(double d2) {
            this.pitchStd_ = d2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
        }

        public Builder setRoll(double d2) {
            this.roll_ = d2;
            onChanged();
            return this;
        }

        public Builder setRollStd(double d2) {
            this.rollStd_ = d2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        public Builder setVx(double d2) {
            this.vx_ = d2;
            onChanged();
            return this;
        }

        public Builder setVxStd(double d2) {
            this.vxStd_ = d2;
            onChanged();
            return this;
        }

        public Builder setVy(double d2) {
            this.vy_ = d2;
            onChanged();
            return this;
        }

        public Builder setVyStd(double d2) {
            this.vyStd_ = d2;
            onChanged();
            return this;
        }

        public Builder setVz(double d2) {
            this.vz_ = d2;
            onChanged();
            return this;
        }

        public Builder setVzStd(double d2) {
            this.vzStd_ = d2;
            onChanged();
            return this;
        }

        public Builder setYaw(double d2) {
            this.yaw_ = d2;
            onChanged();
            return this;
        }

        public Builder setYawStd(double d2) {
            this.yawStd_ = d2;
            onChanged();
            return this;
        }
    }

    private BunnyVehicleGnss() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public /* synthetic */ BunnyVehicleGnss(Builder builder) {
        this((GeneratedMessageV3.Builder<?>) builder);
    }

    private BunnyVehicleGnss(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                        case 8:
                            this.epochTime_ = codedInputStream.readInt64();
                            continue;
                        case 17:
                            this.latitude_ = codedInputStream.readDouble();
                            continue;
                        case 25:
                            this.longitude_ = codedInputStream.readDouble();
                            continue;
                        case 33:
                            this.altitude_ = codedInputStream.readDouble();
                            continue;
                        case 40:
                            this.estimatorMode_ = codedInputStream.readInt32();
                            continue;
                        case 48:
                            this.isStill_ = codedInputStream.readBool();
                            continue;
                        case 57:
                            this.vx_ = codedInputStream.readDouble();
                            continue;
                        case 65:
                            this.vy_ = codedInputStream.readDouble();
                            continue;
                        case 73:
                            this.vz_ = codedInputStream.readDouble();
                            continue;
                        case 81:
                            this.roll_ = codedInputStream.readDouble();
                            continue;
                        case 89:
                            this.pitch_ = codedInputStream.readDouble();
                            continue;
                        case 97:
                            this.yaw_ = codedInputStream.readDouble();
                            continue;
                        case 105:
                            this.northStd_ = codedInputStream.readDouble();
                            continue;
                        case 113:
                            this.eastStd_ = codedInputStream.readDouble();
                            continue;
                        case 121:
                            this.altStd_ = codedInputStream.readDouble();
                            continue;
                        case 129:
                            this.vxStd_ = codedInputStream.readDouble();
                            continue;
                        case 137:
                            this.vyStd_ = codedInputStream.readDouble();
                            continue;
                        case 145:
                            this.vzStd_ = codedInputStream.readDouble();
                            continue;
                        case 153:
                            this.rollStd_ = codedInputStream.readDouble();
                            continue;
                        case 161:
                            this.pitchStd_ = codedInputStream.readDouble();
                            continue;
                        case 169:
                            this.yawStd_ = codedInputStream.readDouble();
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

    public /* synthetic */ BunnyVehicleGnss(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
        this(codedInputStream, extensionRegistryLite);
    }

    private BunnyVehicleGnss(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static BunnyVehicleGnss getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return BunnyVehicleGnssOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleGnss_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(BunnyVehicleGnss bunnyVehicleGnss) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(bunnyVehicleGnss);
    }

    public static BunnyVehicleGnss parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BunnyVehicleGnss) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BunnyVehicleGnss parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BunnyVehicleGnss) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BunnyVehicleGnss parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    public static BunnyVehicleGnss parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static BunnyVehicleGnss parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BunnyVehicleGnss) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BunnyVehicleGnss parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BunnyVehicleGnss) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public static BunnyVehicleGnss parseFrom(InputStream inputStream) throws IOException {
        return (BunnyVehicleGnss) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BunnyVehicleGnss parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BunnyVehicleGnss) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BunnyVehicleGnss parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static BunnyVehicleGnss parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BunnyVehicleGnss parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    public static BunnyVehicleGnss parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static Parser<BunnyVehicleGnss> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BunnyVehicleGnss)) {
            return super.equals(obj);
        }
        BunnyVehicleGnss bunnyVehicleGnss = (BunnyVehicleGnss) obj;
        return getEpochTime() == bunnyVehicleGnss.getEpochTime() && Double.doubleToLongBits(getLatitude()) == Double.doubleToLongBits(bunnyVehicleGnss.getLatitude()) && Double.doubleToLongBits(getLongitude()) == Double.doubleToLongBits(bunnyVehicleGnss.getLongitude()) && Double.doubleToLongBits(getAltitude()) == Double.doubleToLongBits(bunnyVehicleGnss.getAltitude()) && getEstimatorMode() == bunnyVehicleGnss.getEstimatorMode() && getIsStill() == bunnyVehicleGnss.getIsStill() && Double.doubleToLongBits(getVx()) == Double.doubleToLongBits(bunnyVehicleGnss.getVx()) && Double.doubleToLongBits(getVy()) == Double.doubleToLongBits(bunnyVehicleGnss.getVy()) && Double.doubleToLongBits(getVz()) == Double.doubleToLongBits(bunnyVehicleGnss.getVz()) && Double.doubleToLongBits(getRoll()) == Double.doubleToLongBits(bunnyVehicleGnss.getRoll()) && Double.doubleToLongBits(getPitch()) == Double.doubleToLongBits(bunnyVehicleGnss.getPitch()) && Double.doubleToLongBits(getYaw()) == Double.doubleToLongBits(bunnyVehicleGnss.getYaw()) && Double.doubleToLongBits(getNorthStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getNorthStd()) && Double.doubleToLongBits(getEastStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getEastStd()) && Double.doubleToLongBits(getAltStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getAltStd()) && Double.doubleToLongBits(getVxStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getVxStd()) && Double.doubleToLongBits(getVyStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getVyStd()) && Double.doubleToLongBits(getVzStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getVzStd()) && Double.doubleToLongBits(getRollStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getRollStd()) && Double.doubleToLongBits(getPitchStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getPitchStd()) && Double.doubleToLongBits(getYawStd()) == Double.doubleToLongBits(bunnyVehicleGnss.getYawStd()) && this.unknownFields.equals(bunnyVehicleGnss.unknownFields);
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getAltStd() {
        return this.altStd_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getAltitude() {
        return this.altitude_;
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public BunnyVehicleGnss getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getEastStd() {
        return this.eastStd_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public long getEpochTime() {
        return this.epochTime_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public int getEstimatorMode() {
        return this.estimatorMode_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public boolean getIsStill() {
        return this.isStill_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getLatitude() {
        return this.latitude_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getLongitude() {
        return this.longitude_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getNorthStd() {
        return this.northStd_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
    public Parser<BunnyVehicleGnss> getParserForType() {
        return PARSER;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getPitch() {
        return this.pitch_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getPitchStd() {
        return this.pitchStd_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getRoll() {
        return this.roll_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getRollStd() {
        return this.rollStd_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        long j2 = this.epochTime_;
        int iComputeInt64Size = j2 != 0 ? CodedOutputStream.computeInt64Size(1, j2) : 0;
        double d2 = this.latitude_;
        if (d2 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(2, d2);
        }
        double d3 = this.longitude_;
        if (d3 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(3, d3);
        }
        double d4 = this.altitude_;
        if (d4 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(4, d4);
        }
        int i3 = this.estimatorMode_;
        if (i3 != 0) {
            iComputeInt64Size += CodedOutputStream.computeInt32Size(5, i3);
        }
        boolean z2 = this.isStill_;
        if (z2) {
            iComputeInt64Size += CodedOutputStream.computeBoolSize(6, z2);
        }
        double d5 = this.vx_;
        if (d5 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(7, d5);
        }
        double d6 = this.vy_;
        if (d6 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(8, d6);
        }
        double d7 = this.vz_;
        if (d7 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(9, d7);
        }
        double d8 = this.roll_;
        if (d8 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(10, d8);
        }
        double d9 = this.pitch_;
        if (d9 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(11, d9);
        }
        double d10 = this.yaw_;
        if (d10 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(12, d10);
        }
        double d11 = this.northStd_;
        if (d11 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(13, d11);
        }
        double d12 = this.eastStd_;
        if (d12 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(14, d12);
        }
        double d13 = this.altStd_;
        if (d13 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(15, d13);
        }
        double d14 = this.vxStd_;
        if (d14 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(16, d14);
        }
        double d15 = this.vyStd_;
        if (d15 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(17, d15);
        }
        double d16 = this.vzStd_;
        if (d16 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(18, d16);
        }
        double d17 = this.rollStd_;
        if (d17 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(19, d17);
        }
        double d18 = this.pitchStd_;
        if (d18 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(20, d18);
        }
        double d19 = this.yawStd_;
        if (d19 != 0.0d) {
            iComputeInt64Size += CodedOutputStream.computeDoubleSize(21, d19);
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeInt64Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getVx() {
        return this.vx_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getVxStd() {
        return this.vxStd_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getVy() {
        return this.vy_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getVyStd() {
        return this.vyStd_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getVz() {
        return this.vz_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getVzStd() {
        return this.vzStd_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getYaw() {
        return this.yaw_;
    }

    @Override // com.amazon.jackjack.datamodels.bunny.BunnyVehicleGnssOrBuilder
    public double getYawStd() {
        return this.yawStd_;
    }

    @Override // com.google.protobuf.AbstractMessage
    public int hashCode() {
        int i2 = this.memoizedHashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.unknownFields.fields.hashCode() + ((Internal.hashLong(Double.doubleToLongBits(getYawStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getPitchStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getRollStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getVzStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getVyStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getVxStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getAltStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getEastStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getNorthStd())) + ((((Internal.hashLong(Double.doubleToLongBits(getYaw())) + ((((Internal.hashLong(Double.doubleToLongBits(getPitch())) + ((((Internal.hashLong(Double.doubleToLongBits(getRoll())) + ((((Internal.hashLong(Double.doubleToLongBits(getVz())) + ((((Internal.hashLong(Double.doubleToLongBits(getVy())) + ((((Internal.hashLong(Double.doubleToLongBits(getVx())) + ((((Internal.hashBoolean(getIsStill()) + ((((getEstimatorMode() + ((((Internal.hashLong(Double.doubleToLongBits(getAltitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLongitude())) + ((((Internal.hashLong(Double.doubleToLongBits(getLatitude())) + ((((Internal.hashLong(getEpochTime()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 37) + 10) * 53)) * 37) + 11) * 53)) * 37) + 12) * 53)) * 37) + 13) * 53)) * 37) + 14) * 53)) * 37) + 15) * 53)) * 37) + 16) * 53)) * 37) + 17) * 53)) * 37) + 18) * 53)) * 37) + 19) * 53)) * 37) + 20) * 53)) * 37) + 21) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BunnyVehicleGnssOuterClass.internal_static_com_amazon_jackjack_datamodels_bunny_BunnyVehicleGnss_fieldAccessorTable;
        fieldAccessorTable.ensureFieldAccessorsInitialized(BunnyVehicleGnss.class, Builder.class);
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
        return new BunnyVehicleGnss();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        int i2 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        long j2 = this.epochTime_;
        if (j2 != 0) {
            codedOutputStream.writeUInt64(1, j2);
        }
        double d2 = this.latitude_;
        if (d2 != 0.0d) {
            codedOutputStream.writeDouble(2, d2);
        }
        double d3 = this.longitude_;
        if (d3 != 0.0d) {
            codedOutputStream.writeDouble(3, d3);
        }
        double d4 = this.altitude_;
        if (d4 != 0.0d) {
            codedOutputStream.writeDouble(4, d4);
        }
        int i2 = this.estimatorMode_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(5, i2);
        }
        boolean z2 = this.isStill_;
        if (z2) {
            codedOutputStream.writeBool(6, z2);
        }
        double d5 = this.vx_;
        if (d5 != 0.0d) {
            codedOutputStream.writeDouble(7, d5);
        }
        double d6 = this.vy_;
        if (d6 != 0.0d) {
            codedOutputStream.writeDouble(8, d6);
        }
        double d7 = this.vz_;
        if (d7 != 0.0d) {
            codedOutputStream.writeDouble(9, d7);
        }
        double d8 = this.roll_;
        if (d8 != 0.0d) {
            codedOutputStream.writeDouble(10, d8);
        }
        double d9 = this.pitch_;
        if (d9 != 0.0d) {
            codedOutputStream.writeDouble(11, d9);
        }
        double d10 = this.yaw_;
        if (d10 != 0.0d) {
            codedOutputStream.writeDouble(12, d10);
        }
        double d11 = this.northStd_;
        if (d11 != 0.0d) {
            codedOutputStream.writeDouble(13, d11);
        }
        double d12 = this.eastStd_;
        if (d12 != 0.0d) {
            codedOutputStream.writeDouble(14, d12);
        }
        double d13 = this.altStd_;
        if (d13 != 0.0d) {
            codedOutputStream.writeDouble(15, d13);
        }
        double d14 = this.vxStd_;
        if (d14 != 0.0d) {
            codedOutputStream.writeDouble(16, d14);
        }
        double d15 = this.vyStd_;
        if (d15 != 0.0d) {
            codedOutputStream.writeDouble(17, d15);
        }
        double d16 = this.vzStd_;
        if (d16 != 0.0d) {
            codedOutputStream.writeDouble(18, d16);
        }
        double d17 = this.rollStd_;
        if (d17 != 0.0d) {
            codedOutputStream.writeDouble(19, d17);
        }
        double d18 = this.pitchStd_;
        if (d18 != 0.0d) {
            codedOutputStream.writeDouble(20, d18);
        }
        double d19 = this.yawStd_;
        if (d19 != 0.0d) {
            codedOutputStream.writeDouble(21, d19);
        }
        this.unknownFields.writeTo(codedOutputStream);
    }
}
