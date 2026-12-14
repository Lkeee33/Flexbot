package com.amazon.bunny.datamodels.poi;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.Duration;
import com.google.protobuf.DurationOrBuilder;
import com.google.protobuf.DurationProto;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.Timestamp;
import com.google.protobuf.TimestampOrBuilder;
import com.google.protobuf.TimestampProto;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes23.dex */
public final class BreakOuterClass {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u000fpoi/break.proto\u0012\u001fcom.amazon.bunny.datamodels.poi\u001a\u001egoogle/protobuf/duration.proto\u001a\u001fgoogle/protobuf/timestamp.proto\"Á\u0001\n\u0005Break\u0012.\n\nstart_time\u0018\u0001 \u0001(\u000b2\u001a.google.protobuf.Timestamp\u00128\n\u0004type\u0018\u0002 \u0001(\u000e2*.com.amazon.bunny.datamodels.poi.BreakType\u0012\u0011\n\tmandatory\u0018\u0003 \u0001(\b\u0012;\n\u0018mandatoryMinimumDuration\u0018\u0004 \u0001(\u000b2\u0019.google.protobuf.Duration\"¶\u0002\n\u0014BreakReminderDetails\u0012G\n\u0013reminder_break_type\u0018\u0001 \u0001(\u000e2*.com.amazon.bunny.datamodels.poi.BreakType\u0012j\n\u001areminder_enforcement_level\u0018\u0002 \u0001(\u000e2F.com.amazon.bunny.datamodels.poi.BreakReminderDetails.EnforcementLevel\u00124\n\u0011reminder_duration\u0018\u0003 \u0001(\u000b2\u0019.google.protobuf.Duration\"3\n\u0010EnforcementLevel\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\b\n\u0004SOFT\u0010\u0001\u0012\b\n\u0004HARD\u0010\u0002*A\n\tBreakType\u0012\u0016\n\u0012UNKNOWN_BREAK_TYPE\u0010\u0000\u0012\b\n\u0004MEAL\u0010\u0001\u0012\b\n\u0004REST\u0010\u0002\u0012\b\n\u0004HEAT\u0010\u0003*\u0095\u0001\n\"BreaksEnforcedOptionalReminderType\u0012\u001f\n\u001bUNKNOWN_BREAK_REMINDER_TYPE\u0010\u0000\u0012\b\n\u0004SOFT\u0010\u0001\u0012\u0013\n\u000fHARD_MEAL_BREAK\u0010\u0002\u0012\u001b\n\u0017HARD_MEAL_OR_REST_BREAK\u0010\u0003\u0012\b\n\u0004NONE\u0010\u0004\u0012\b\n\u0004FULL\u0010\u0005b\u0006proto3"}, new Descriptors.FileDescriptor[]{DurationProto.getDescriptor(), TimestampProto.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_amazon_bunny_datamodels_poi_Break_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_amazon_bunny_datamodels_poi_Break_fieldAccessorTable;

    public static final class Break extends GeneratedMessageV3 implements BreakOrBuilder {
        public static final int MANDATORYMINIMUMDURATION_FIELD_NUMBER = 4;
        public static final int MANDATORY_FIELD_NUMBER = 3;
        public static final int START_TIME_FIELD_NUMBER = 1;
        public static final int TYPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private Duration mandatoryMinimumDuration_;
        private boolean mandatory_;
        private byte memoizedIsInitialized;
        private Timestamp startTime_;
        private int type_;
        private static final Break DEFAULT_INSTANCE = new Break();
        private static final Parser<Break> PARSER = new AbstractParser<Break>() { // from class: com.amazon.bunny.datamodels.poi.BreakOuterClass.Break.1
            @Override // com.google.protobuf.Parser
            public Break parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Break(codedInputStream, extensionRegistryLite, 0);
            }
        };

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BreakOuterClassDslBuilder, BreakOrBuilder {
            private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> mandatoryMinimumDurationBuilder_;
            private Duration mandatoryMinimumDuration_;
            private boolean mandatory_;
            private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> startTimeBuilder_;
            private Timestamp startTime_;
            private int type_;

            private Builder() {
                this.type_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.type_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_Break_descriptor;
            }

            private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> getMandatoryMinimumDurationFieldBuilder() {
                if (this.mandatoryMinimumDurationBuilder_ == null) {
                    this.mandatoryMinimumDurationBuilder_ = new SingleFieldBuilderV3<>(getMandatoryMinimumDuration(), getParentForChildren(), isClean());
                    this.mandatoryMinimumDuration_ = null;
                }
                return this.mandatoryMinimumDurationBuilder_;
            }

            private SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> getStartTimeFieldBuilder() {
                if (this.startTimeBuilder_ == null) {
                    this.startTimeBuilder_ = new SingleFieldBuilderV3<>(getStartTime(), getParentForChildren(), isClean());
                    this.startTime_ = null;
                }
                return this.startTimeBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Break build() {
                Break breakBuildPartial = buildPartial();
                if (breakBuildPartial.isInitialized()) {
                    return breakBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) breakBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Break buildPartial() {
                Break r0 = new Break(this);
                SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.startTimeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    r0.startTime_ = this.startTime_;
                } else {
                    r0.startTime_ = (Timestamp) singleFieldBuilderV3.build();
                }
                r0.type_ = this.type_;
                r0.mandatory_ = this.mandatory_;
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV4 = this.mandatoryMinimumDurationBuilder_;
                if (singleFieldBuilderV4 == null) {
                    r0.mandatoryMinimumDuration_ = this.mandatoryMinimumDuration_;
                } else {
                    r0.mandatoryMinimumDuration_ = (Duration) singleFieldBuilderV4.build();
                }
                onBuilt();
                return r0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                if (this.startTimeBuilder_ == null) {
                    this.startTime_ = null;
                } else {
                    this.startTime_ = null;
                    this.startTimeBuilder_ = null;
                }
                this.type_ = 0;
                this.mandatory_ = false;
                if (this.mandatoryMinimumDurationBuilder_ == null) {
                    this.mandatoryMinimumDuration_ = null;
                    return this;
                }
                this.mandatoryMinimumDuration_ = null;
                this.mandatoryMinimumDurationBuilder_ = null;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            public Builder clearMandatory() {
                this.mandatory_ = false;
                onChanged();
                return this;
            }

            public Builder clearMandatoryMinimumDuration() {
                if (this.mandatoryMinimumDurationBuilder_ == null) {
                    this.mandatoryMinimumDuration_ = null;
                    onChanged();
                    return this;
                }
                this.mandatoryMinimumDuration_ = null;
                this.mandatoryMinimumDurationBuilder_ = null;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo10829clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo10829clearOneof(oneofDescriptor);
            }

            public Builder clearStartTime() {
                if (this.startTimeBuilder_ == null) {
                    this.startTime_ = null;
                    onChanged();
                    return this;
                }
                this.startTime_ = null;
                this.startTimeBuilder_ = null;
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Break getDefaultInstanceForType() {
                return Break.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_Break_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public boolean getMandatory() {
                return this.mandatory_;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public Duration getMandatoryMinimumDuration() {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.mandatoryMinimumDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (Duration) singleFieldBuilderV3.getMessage$1();
                }
                Duration duration = this.mandatoryMinimumDuration_;
                return duration == null ? Duration.getDefaultInstance() : duration;
            }

            public Duration.Builder getMandatoryMinimumDurationBuilder() {
                onChanged();
                return (Duration.Builder) getMandatoryMinimumDurationFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public DurationOrBuilder getMandatoryMinimumDurationOrBuilder() {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.mandatoryMinimumDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DurationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Duration duration = this.mandatoryMinimumDuration_;
                return duration == null ? Duration.getDefaultInstance() : duration;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public Timestamp getStartTime() {
                SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.startTimeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (Timestamp) singleFieldBuilderV3.getMessage$1();
                }
                Timestamp timestamp = this.startTime_;
                return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
            }

            public Timestamp.Builder getStartTimeBuilder() {
                onChanged();
                return (Timestamp.Builder) getStartTimeFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public TimestampOrBuilder getStartTimeOrBuilder() {
                SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.startTimeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (TimestampOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Timestamp timestamp = this.startTime_;
                return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public BreakType getType() {
                BreakType breakTypeValueOf = BreakType.valueOf(this.type_);
                return breakTypeValueOf == null ? BreakType.UNRECOGNIZED : breakTypeValueOf;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public boolean hasMandatoryMinimumDuration() {
                return (this.mandatoryMinimumDurationBuilder_ == null && this.mandatoryMinimumDuration_ == null) ? false : true;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
            public boolean hasStartTime() {
                return (this.startTimeBuilder_ == null && this.startTime_ == null) ? false : true;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_Break_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(Break.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(Break r2) {
                if (r2 == Break.getDefaultInstance()) {
                    return this;
                }
                if (r2.hasStartTime()) {
                    mergeStartTime(r2.getStartTime());
                }
                if (r2.type_ != 0) {
                    setTypeValue(r2.getTypeValue());
                }
                if (r2.getMandatory()) {
                    setMandatory(r2.getMandatory());
                }
                if (r2.hasMandatoryMinimumDuration()) {
                    mergeMandatoryMinimumDuration(r2.getMandatoryMinimumDuration());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) r2).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                Break r0 = null;
                try {
                    try {
                        Break r3 = (Break) Break.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (r3 != null) {
                            mergeFrom(r3);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        Break r4 = (Break) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            r0 = r4;
                            if (r0 != null) {
                                mergeFrom(r0);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (r0 != null) {
                        mergeFrom(r0);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Break) {
                    return mergeFrom((Break) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeMandatoryMinimumDuration(Duration duration) {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.mandatoryMinimumDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.mergeFrom(duration);
                    return this;
                }
                Duration duration2 = this.mandatoryMinimumDuration_;
                if (duration2 != null) {
                    Duration.Builder builderNewBuilder = Duration.newBuilder(duration2);
                    builderNewBuilder.mergeFrom(duration);
                    this.mandatoryMinimumDuration_ = builderNewBuilder.buildPartial();
                } else {
                    this.mandatoryMinimumDuration_ = duration;
                }
                onChanged();
                return this;
            }

            public Builder mergeStartTime(Timestamp timestamp) {
                SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.startTimeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.mergeFrom(timestamp);
                    return this;
                }
                Timestamp timestamp2 = this.startTime_;
                if (timestamp2 != null) {
                    Timestamp.Builder builderNewBuilder = Timestamp.newBuilder(timestamp2);
                    builderNewBuilder.mergeFrom(timestamp);
                    this.startTime_ = builderNewBuilder.buildPartial();
                } else {
                    this.startTime_ = timestamp;
                }
                onChanged();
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

            public Builder setMandatory(boolean z2) {
                this.mandatory_ = z2;
                onChanged();
                return this;
            }

            public Builder setMandatoryMinimumDuration(Duration.Builder builder) {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.mandatoryMinimumDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(builder.build());
                    return this;
                }
                this.mandatoryMinimumDuration_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setMandatoryMinimumDuration(Duration duration) {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.mandatoryMinimumDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(duration);
                    return this;
                }
                duration.getClass();
                this.mandatoryMinimumDuration_ = duration;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
                return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
            }

            public Builder setStartTime(Timestamp.Builder builder) {
                SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.startTimeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(builder.build());
                    return this;
                }
                this.startTime_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setStartTime(Timestamp timestamp) {
                SingleFieldBuilderV3<Timestamp, Timestamp.Builder, TimestampOrBuilder> singleFieldBuilderV3 = this.startTimeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(timestamp);
                    return this;
                }
                timestamp.getClass();
                this.startTime_ = timestamp;
                onChanged();
                return this;
            }

            public Builder setType(BreakType breakType) {
                breakType.getClass();
                this.type_ = breakType.getNumber();
                onChanged();
                return this;
            }

            public Builder setTypeValue(int i2) {
                this.type_ = i2;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }
        }

        private Break() {
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
        }

        public /* synthetic */ Break(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private Break(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                                Timestamp timestamp = this.startTime_;
                                Timestamp.Builder builder = timestamp != null ? timestamp.toBuilder() : null;
                                Timestamp timestamp2 = (Timestamp) codedInputStream.readMessage(Timestamp.parser(), extensionRegistryLite);
                                this.startTime_ = timestamp2;
                                if (builder != null) {
                                    builder.mergeFrom(timestamp2);
                                    this.startTime_ = builder.buildPartial();
                                }
                            } else if (tag == 16) {
                                this.type_ = codedInputStream.readEnum();
                            } else if (tag == 24) {
                                this.mandatory_ = codedInputStream.readBool();
                            } else if (tag == 34) {
                                Duration duration = this.mandatoryMinimumDuration_;
                                Duration.Builder builder2 = duration != null ? duration.toBuilder() : null;
                                Duration duration2 = (Duration) codedInputStream.readMessage(Duration.parser(), extensionRegistryLite);
                                this.mandatoryMinimumDuration_ = duration2;
                                if (builder2 != null) {
                                    builder2.mergeFrom(duration2);
                                    this.mandatoryMinimumDuration_ = builder2.buildPartial();
                                }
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

        public /* synthetic */ Break(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private Break(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Break getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_Break_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Break r1) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(r1);
        }

        public static Break parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Break) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Break parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Break) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Break parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Break parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Break parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Break) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Break parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Break) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static Break parseFrom(InputStream inputStream) throws IOException {
            return (Break) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Break parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Break) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Break parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Break parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Break parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Break parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<Break> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Break)) {
                return super.equals(obj);
            }
            Break r5 = (Break) obj;
            if (hasStartTime() != r5.hasStartTime()) {
                return false;
            }
            if ((!hasStartTime() || getStartTime().equals(r5.getStartTime())) && this.type_ == r5.type_ && getMandatory() == r5.getMandatory() && hasMandatoryMinimumDuration() == r5.hasMandatoryMinimumDuration()) {
                return (!hasMandatoryMinimumDuration() || getMandatoryMinimumDuration().equals(r5.getMandatoryMinimumDuration())) && this.unknownFields.equals(r5.unknownFields);
            }
            return false;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Break getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public boolean getMandatory() {
            return this.mandatory_;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public Duration getMandatoryMinimumDuration() {
            Duration duration = this.mandatoryMinimumDuration_;
            return duration == null ? Duration.getDefaultInstance() : duration;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public DurationOrBuilder getMandatoryMinimumDurationOrBuilder() {
            return getMandatoryMinimumDuration();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Break> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeMessageSize = this.startTime_ != null ? CodedOutputStream.computeMessageSize(1, getStartTime()) : 0;
            if (this.type_ != BreakType.UNKNOWN_BREAK_TYPE.getNumber()) {
                iComputeMessageSize += CodedOutputStream.computeEnumSize(2, this.type_);
            }
            boolean z2 = this.mandatory_;
            if (z2) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(3, z2);
            }
            if (this.mandatoryMinimumDuration_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(4, getMandatoryMinimumDuration());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeMessageSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public Timestamp getStartTime() {
            Timestamp timestamp = this.startTime_;
            return timestamp == null ? Timestamp.getDefaultInstance() : timestamp;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public TimestampOrBuilder getStartTimeOrBuilder() {
            return getStartTime();
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public BreakType getType() {
            BreakType breakTypeValueOf = BreakType.valueOf(this.type_);
            return breakTypeValueOf == null ? BreakType.UNRECOGNIZED : breakTypeValueOf;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public boolean hasMandatoryMinimumDuration() {
            return this.mandatoryMinimumDuration_ != null;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakOrBuilder
        public boolean hasStartTime() {
            return this.startTime_ != null;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasStartTime()) {
                iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getStartTime().hashCode();
            }
            int iHashBoolean = Internal.hashBoolean(getMandatory()) + CascadingMenuPopup$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 2, 53), this.type_, 37, 3, 53);
            if (hasMandatoryMinimumDuration()) {
                iHashBoolean = getMandatoryMinimumDuration().hashCode() + ExifInterface$$ExternalSyntheticOutline0.m(iHashBoolean, 37, 4, 53);
            }
            int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashBoolean * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_Break_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(Break.class, Builder.class);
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
            return new Break();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.startTime_ != null) {
                codedOutputStream.writeMessage(1, getStartTime());
            }
            if (this.type_ != BreakType.UNKNOWN_BREAK_TYPE.getNumber()) {
                codedOutputStream.writeInt32(2, this.type_);
            }
            boolean z2 = this.mandatory_;
            if (z2) {
                codedOutputStream.writeBool(3, z2);
            }
            if (this.mandatoryMinimumDuration_ != null) {
                codedOutputStream.writeMessage(4, getMandatoryMinimumDuration());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface BreakOrBuilder extends MessageOrBuilder {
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

        /* synthetic */ String getInitializationErrorString();

        boolean getMandatory();

        Duration getMandatoryMinimumDuration();

        DurationOrBuilder getMandatoryMinimumDurationOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        Timestamp getStartTime();

        TimestampOrBuilder getStartTimeOrBuilder();

        BreakType getType();

        int getTypeValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasMandatoryMinimumDuration();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasStartTime();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static final class BreakReminderDetails extends GeneratedMessageV3 implements BreakReminderDetailsOrBuilder {
        private static final BreakReminderDetails DEFAULT_INSTANCE = new BreakReminderDetails();
        private static final Parser<BreakReminderDetails> PARSER = new AbstractParser<BreakReminderDetails>() { // from class: com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetails.1
            @Override // com.google.protobuf.Parser
            public BreakReminderDetails parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new BreakReminderDetails(codedInputStream, extensionRegistryLite, 0);
            }
        };
        public static final int REMINDER_BREAK_TYPE_FIELD_NUMBER = 1;
        public static final int REMINDER_DURATION_FIELD_NUMBER = 3;
        public static final int REMINDER_ENFORCEMENT_LEVEL_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int reminderBreakType_;
        private Duration reminderDuration_;
        private int reminderEnforcementLevel_;

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BreakOuterClassDslBuilder, BreakReminderDetailsOrBuilder {
            private int reminderBreakType_;
            private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> reminderDurationBuilder_;
            private Duration reminderDuration_;
            private int reminderEnforcementLevel_;

            private Builder() {
                this.reminderBreakType_ = 0;
                this.reminderEnforcementLevel_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(int i2) {
                this();
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.reminderBreakType_ = 0;
                this.reminderEnforcementLevel_ = 0;
                maybeForceBuilderInitialization();
            }

            public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_descriptor;
            }

            private SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> getReminderDurationFieldBuilder() {
                if (this.reminderDurationBuilder_ == null) {
                    this.reminderDurationBuilder_ = new SingleFieldBuilderV3<>(getReminderDuration(), getParentForChildren(), isClean());
                    this.reminderDuration_ = null;
                }
                return this.reminderDurationBuilder_;
            }

            private void maybeForceBuilderInitialization() {
                boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public BreakReminderDetails build() {
                BreakReminderDetails breakReminderDetailsBuildPartial = buildPartial();
                if (breakReminderDetailsBuildPartial.isInitialized()) {
                    return breakReminderDetailsBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) breakReminderDetailsBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public BreakReminderDetails buildPartial() {
                BreakReminderDetails breakReminderDetails = new BreakReminderDetails(this);
                breakReminderDetails.reminderBreakType_ = this.reminderBreakType_;
                breakReminderDetails.reminderEnforcementLevel_ = this.reminderEnforcementLevel_;
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.reminderDurationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    breakReminderDetails.reminderDuration_ = this.reminderDuration_;
                } else {
                    breakReminderDetails.reminderDuration_ = (Duration) singleFieldBuilderV3.build();
                }
                onBuilt();
                return breakReminderDetails;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo10828clear() {
                super.mo10828clear();
                this.reminderBreakType_ = 0;
                this.reminderEnforcementLevel_ = 0;
                if (this.reminderDurationBuilder_ == null) {
                    this.reminderDuration_ = null;
                    return this;
                }
                this.reminderDuration_ = null;
                this.reminderDurationBuilder_ = null;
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

            public Builder clearReminderBreakType() {
                this.reminderBreakType_ = 0;
                onChanged();
                return this;
            }

            public Builder clearReminderDuration() {
                if (this.reminderDurationBuilder_ == null) {
                    this.reminderDuration_ = null;
                    onChanged();
                    return this;
                }
                this.reminderDuration_ = null;
                this.reminderDurationBuilder_ = null;
                return this;
            }

            public Builder clearReminderEnforcementLevel() {
                this.reminderEnforcementLevel_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo10830clone() {
                return (Builder) super.mo10830clone();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public BreakReminderDetails getDefaultInstanceForType() {
                return BreakReminderDetails.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_descriptor;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public BreakType getReminderBreakType() {
                BreakType breakTypeValueOf = BreakType.valueOf(this.reminderBreakType_);
                return breakTypeValueOf == null ? BreakType.UNRECOGNIZED : breakTypeValueOf;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public int getReminderBreakTypeValue() {
                return this.reminderBreakType_;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public Duration getReminderDuration() {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.reminderDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (Duration) singleFieldBuilderV3.getMessage$1();
                }
                Duration duration = this.reminderDuration_;
                return duration == null ? Duration.getDefaultInstance() : duration;
            }

            public Duration.Builder getReminderDurationBuilder() {
                onChanged();
                return (Duration.Builder) getReminderDurationFieldBuilder().getBuilder();
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public DurationOrBuilder getReminderDurationOrBuilder() {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.reminderDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DurationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Duration duration = this.reminderDuration_;
                return duration == null ? Duration.getDefaultInstance() : duration;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public EnforcementLevel getReminderEnforcementLevel() {
                EnforcementLevel enforcementLevelValueOf = EnforcementLevel.valueOf(this.reminderEnforcementLevel_);
                return enforcementLevelValueOf == null ? EnforcementLevel.UNRECOGNIZED : enforcementLevelValueOf;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public int getReminderEnforcementLevelValue() {
                return this.reminderEnforcementLevel_;
            }

            @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
            public boolean hasReminderDuration() {
                return (this.reminderDurationBuilder_ == null && this.reminderDuration_ == null) ? false : true;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_fieldAccessorTable;
                fieldAccessorTable.ensureFieldAccessorsInitialized(BreakReminderDetails.class, Builder.class);
                return fieldAccessorTable;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFrom(BreakReminderDetails breakReminderDetails) {
                if (breakReminderDetails == BreakReminderDetails.getDefaultInstance()) {
                    return this;
                }
                if (breakReminderDetails.reminderBreakType_ != 0) {
                    setReminderBreakTypeValue(breakReminderDetails.getReminderBreakTypeValue());
                }
                if (breakReminderDetails.reminderEnforcementLevel_ != 0) {
                    setReminderEnforcementLevelValue(breakReminderDetails.getReminderEnforcementLevelValue());
                }
                if (breakReminderDetails.hasReminderDuration()) {
                    mergeReminderDuration(breakReminderDetails.getReminderDuration());
                }
                mo10831mergeUnknownFields(((GeneratedMessageV3) breakReminderDetails).unknownFields);
                onChanged();
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0021  */
            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
                BreakReminderDetails breakReminderDetails = null;
                try {
                    try {
                        BreakReminderDetails breakReminderDetails2 = (BreakReminderDetails) BreakReminderDetails.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (breakReminderDetails2 != null) {
                            mergeFrom(breakReminderDetails2);
                        }
                        return this;
                    } catch (InvalidProtocolBufferException e2) {
                        BreakReminderDetails breakReminderDetails3 = (BreakReminderDetails) e2.unfinishedMessage;
                        try {
                            throw e2.unwrapIOException();
                        } catch (Throwable th) {
                            th = th;
                            breakReminderDetails = breakReminderDetails3;
                            if (breakReminderDetails != null) {
                                mergeFrom(breakReminderDetails);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (breakReminderDetails != null) {
                        mergeFrom(breakReminderDetails);
                    }
                    throw th;
                }
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof BreakReminderDetails) {
                    return mergeFrom((BreakReminderDetails) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeReminderDuration(Duration duration) {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.reminderDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.mergeFrom(duration);
                    return this;
                }
                Duration duration2 = this.reminderDuration_;
                if (duration2 != null) {
                    Duration.Builder builderNewBuilder = Duration.newBuilder(duration2);
                    builderNewBuilder.mergeFrom(duration);
                    this.reminderDuration_ = builderNewBuilder.buildPartial();
                } else {
                    this.reminderDuration_ = duration;
                }
                onChanged();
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

            public Builder setReminderBreakType(BreakType breakType) {
                breakType.getClass();
                this.reminderBreakType_ = breakType.getNumber();
                onChanged();
                return this;
            }

            public Builder setReminderBreakTypeValue(int i2) {
                this.reminderBreakType_ = i2;
                onChanged();
                return this;
            }

            public Builder setReminderDuration(Duration.Builder builder) {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.reminderDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(builder.build());
                    return this;
                }
                this.reminderDuration_ = builder.build();
                onChanged();
                return this;
            }

            public Builder setReminderDuration(Duration duration) {
                SingleFieldBuilderV3<Duration, Duration.Builder, DurationOrBuilder> singleFieldBuilderV3 = this.reminderDurationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.setMessage(duration);
                    return this;
                }
                duration.getClass();
                this.reminderDuration_ = duration;
                onChanged();
                return this;
            }

            public Builder setReminderEnforcementLevel(EnforcementLevel enforcementLevel) {
                enforcementLevel.getClass();
                this.reminderEnforcementLevel_ = enforcementLevel.getNumber();
                onChanged();
                return this;
            }

            public Builder setReminderEnforcementLevelValue(int i2) {
                this.reminderEnforcementLevel_ = i2;
                onChanged();
                return this;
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

        public enum EnforcementLevel implements ProtocolMessageEnum {
            UNKNOWN(0),
            SOFT(1),
            HARD(2),
            UNRECOGNIZED(-1);

            public static final int HARD_VALUE = 2;
            public static final int SOFT_VALUE = 1;
            public static final int UNKNOWN_VALUE = 0;
            private final int value;
            private static final Internal.EnumLiteMap<EnforcementLevel> internalValueMap = new Internal.EnumLiteMap<EnforcementLevel>() { // from class: com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetails.EnforcementLevel.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public EnforcementLevel findValueByNumber(int i2) {
                    return EnforcementLevel.forNumber(i2);
                }
            };
            private static final EnforcementLevel[] VALUES = values();

            EnforcementLevel(int i2) {
                this.value = i2;
            }

            public static EnforcementLevel forNumber(int i2) {
                if (i2 == 0) {
                    return UNKNOWN;
                }
                if (i2 == 1) {
                    return SOFT;
                }
                if (i2 != 2) {
                    return null;
                }
                return HARD;
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return BreakReminderDetails.getDescriptor().getEnumTypes().get(0);
            }

            public static Internal.EnumLiteMap<EnforcementLevel> internalGetValueMap() {
                return internalValueMap;
            }

            @Deprecated
            public static EnforcementLevel valueOf(int i2) {
                return forNumber(i2);
            }

            public static EnforcementLevel valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

        private BreakReminderDetails() {
            this.memoizedIsInitialized = (byte) -1;
            this.reminderBreakType_ = 0;
            this.reminderEnforcementLevel_ = 0;
        }

        public /* synthetic */ BreakReminderDetails(Builder builder) {
            this((GeneratedMessageV3.Builder<?>) builder);
        }

        private BreakReminderDetails(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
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
                                this.reminderBreakType_ = codedInputStream.readEnum();
                            } else if (tag == 16) {
                                this.reminderEnforcementLevel_ = codedInputStream.readEnum();
                            } else if (tag == 26) {
                                Duration duration = this.reminderDuration_;
                                Duration.Builder builder = duration != null ? duration.toBuilder() : null;
                                Duration duration2 = (Duration) codedInputStream.readMessage(Duration.parser(), extensionRegistryLite);
                                this.reminderDuration_ = duration2;
                                if (builder != null) {
                                    builder.mergeFrom(duration2);
                                    this.reminderDuration_ = builder.buildPartial();
                                }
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

        public /* synthetic */ BreakReminderDetails(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
            this(codedInputStream, extensionRegistryLite);
        }

        private BreakReminderDetails(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static BreakReminderDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(BreakReminderDetails breakReminderDetails) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(breakReminderDetails);
        }

        public static BreakReminderDetails parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (BreakReminderDetails) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static BreakReminderDetails parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (BreakReminderDetails) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BreakReminderDetails parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static BreakReminderDetails parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static BreakReminderDetails parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (BreakReminderDetails) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static BreakReminderDetails parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (BreakReminderDetails) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        public static BreakReminderDetails parseFrom(InputStream inputStream) throws IOException {
            return (BreakReminderDetails) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static BreakReminderDetails parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (BreakReminderDetails) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static BreakReminderDetails parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static BreakReminderDetails parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static BreakReminderDetails parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static BreakReminderDetails parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Parser<BreakReminderDetails> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof BreakReminderDetails)) {
                return super.equals(obj);
            }
            BreakReminderDetails breakReminderDetails = (BreakReminderDetails) obj;
            if (this.reminderBreakType_ == breakReminderDetails.reminderBreakType_ && this.reminderEnforcementLevel_ == breakReminderDetails.reminderEnforcementLevel_ && hasReminderDuration() == breakReminderDetails.hasReminderDuration()) {
                return (!hasReminderDuration() || getReminderDuration().equals(breakReminderDetails.getReminderDuration())) && this.unknownFields.equals(breakReminderDetails.unknownFields);
            }
            return false;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public BreakReminderDetails getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<BreakReminderDetails> getParserForType() {
            return PARSER;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public BreakType getReminderBreakType() {
            BreakType breakTypeValueOf = BreakType.valueOf(this.reminderBreakType_);
            return breakTypeValueOf == null ? BreakType.UNRECOGNIZED : breakTypeValueOf;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public int getReminderBreakTypeValue() {
            return this.reminderBreakType_;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public Duration getReminderDuration() {
            Duration duration = this.reminderDuration_;
            return duration == null ? Duration.getDefaultInstance() : duration;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public DurationOrBuilder getReminderDurationOrBuilder() {
            return getReminderDuration();
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public EnforcementLevel getReminderEnforcementLevel() {
            EnforcementLevel enforcementLevelValueOf = EnforcementLevel.valueOf(this.reminderEnforcementLevel_);
            return enforcementLevelValueOf == null ? EnforcementLevel.UNRECOGNIZED : enforcementLevelValueOf;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public int getReminderEnforcementLevelValue() {
            return this.reminderEnforcementLevel_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iComputeEnumSize = this.reminderBreakType_ != BreakType.UNKNOWN_BREAK_TYPE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.reminderBreakType_) : 0;
            if (this.reminderEnforcementLevel_ != EnforcementLevel.UNKNOWN.getNumber()) {
                iComputeEnumSize += CodedOutputStream.computeEnumSize(2, this.reminderEnforcementLevel_);
            }
            if (this.reminderDuration_ != null) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(3, getReminderDuration());
            }
            int serializedSize = this.unknownFields.getSerializedSize() + iComputeEnumSize;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakReminderDetailsOrBuilder
        public boolean hasReminderDuration() {
            return this.reminderDuration_ != null;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iM = CascadingMenuPopup$$ExternalSyntheticOutline0.m((((getDescriptor().hashCode() + 779) * 37) + 1) * 53, this.reminderBreakType_, 37, 2, 53) + this.reminderEnforcementLevel_;
            if (hasReminderDuration()) {
                iM = ExifInterface$$ExternalSyntheticOutline0.m(iM, 37, 3, 53) + getReminderDuration().hashCode();
            }
            int iHashCode = this.unknownFields.fields.hashCode() + (iM * 29);
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = BreakOuterClass.internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(BreakReminderDetails.class, Builder.class);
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
            return new BreakReminderDetails();
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            int i2 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.reminderBreakType_ != BreakType.UNKNOWN_BREAK_TYPE.getNumber()) {
                codedOutputStream.writeInt32(1, this.reminderBreakType_);
            }
            if (this.reminderEnforcementLevel_ != EnforcementLevel.UNKNOWN.getNumber()) {
                codedOutputStream.writeInt32(2, this.reminderEnforcementLevel_);
            }
            if (this.reminderDuration_ != null) {
                codedOutputStream.writeMessage(3, getReminderDuration());
            }
            this.unknownFields.writeTo(codedOutputStream);
        }
    }

    public interface BreakReminderDetailsOrBuilder extends MessageOrBuilder {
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

        /* synthetic */ String getInitializationErrorString();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        BreakType getReminderBreakType();

        int getReminderBreakTypeValue();

        Duration getReminderDuration();

        DurationOrBuilder getReminderDurationOrBuilder();

        BreakReminderDetails.EnforcementLevel getReminderEnforcementLevel();

        int getReminderEnforcementLevelValue();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasReminderDuration();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public enum BreakType implements ProtocolMessageEnum {
        UNKNOWN_BREAK_TYPE(0),
        MEAL(1),
        REST(2),
        HEAT(3),
        UNRECOGNIZED(-1);

        public static final int HEAT_VALUE = 3;
        public static final int MEAL_VALUE = 1;
        public static final int REST_VALUE = 2;
        public static final int UNKNOWN_BREAK_TYPE_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<BreakType> internalValueMap = new Internal.EnumLiteMap<BreakType>() { // from class: com.amazon.bunny.datamodels.poi.BreakOuterClass.BreakType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BreakType findValueByNumber(int i2) {
                return BreakType.forNumber(i2);
            }
        };
        private static final BreakType[] VALUES = values();

        BreakType(int i2) {
            this.value = i2;
        }

        public static BreakType forNumber(int i2) {
            if (i2 == 0) {
                return UNKNOWN_BREAK_TYPE;
            }
            if (i2 == 1) {
                return MEAL;
            }
            if (i2 == 2) {
                return REST;
            }
            if (i2 != 3) {
                return null;
            }
            return HEAT;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BreakOuterClass.getDescriptor().getEnumTypes().get(0);
        }

        public static Internal.EnumLiteMap<BreakType> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static BreakType valueOf(int i2) {
            return forNumber(i2);
        }

        public static BreakType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    public enum BreaksEnforcedOptionalReminderType implements ProtocolMessageEnum {
        UNKNOWN_BREAK_REMINDER_TYPE(0),
        SOFT(1),
        HARD_MEAL_BREAK(2),
        HARD_MEAL_OR_REST_BREAK(3),
        NONE(4),
        FULL(5),
        UNRECOGNIZED(-1);

        public static final int FULL_VALUE = 5;
        public static final int HARD_MEAL_BREAK_VALUE = 2;
        public static final int HARD_MEAL_OR_REST_BREAK_VALUE = 3;
        public static final int NONE_VALUE = 4;
        public static final int SOFT_VALUE = 1;
        public static final int UNKNOWN_BREAK_REMINDER_TYPE_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<BreaksEnforcedOptionalReminderType> internalValueMap = new Internal.EnumLiteMap<BreaksEnforcedOptionalReminderType>() { // from class: com.amazon.bunny.datamodels.poi.BreakOuterClass.BreaksEnforcedOptionalReminderType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BreaksEnforcedOptionalReminderType findValueByNumber(int i2) {
                return BreaksEnforcedOptionalReminderType.forNumber(i2);
            }
        };
        private static final BreaksEnforcedOptionalReminderType[] VALUES = values();

        BreaksEnforcedOptionalReminderType(int i2) {
            this.value = i2;
        }

        public static BreaksEnforcedOptionalReminderType forNumber(int i2) {
            if (i2 == 0) {
                return UNKNOWN_BREAK_REMINDER_TYPE;
            }
            if (i2 == 1) {
                return SOFT;
            }
            if (i2 == 2) {
                return HARD_MEAL_BREAK;
            }
            if (i2 == 3) {
                return HARD_MEAL_OR_REST_BREAK;
            }
            if (i2 == 4) {
                return NONE;
            }
            if (i2 != 5) {
                return null;
            }
            return FULL;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return BreakOuterClass.getDescriptor().getEnumTypes().get(1);
        }

        public static Internal.EnumLiteMap<BreaksEnforcedOptionalReminderType> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static BreaksEnforcedOptionalReminderType valueOf(int i2) {
            return forNumber(i2);
        }

        public static BreaksEnforcedOptionalReminderType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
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

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_amazon_bunny_datamodels_poi_Break_descriptor = descriptor2;
        internal_static_com_amazon_bunny_datamodels_poi_Break_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"StartTime", "Type", "Mandatory", "MandatoryMinimumDuration"});
        Descriptors.Descriptor descriptor3 = getDescriptor().getMessageTypes().get(1);
        internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_descriptor = descriptor3;
        internal_static_com_amazon_bunny_datamodels_poi_BreakReminderDetails_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"ReminderBreakType", "ReminderEnforcementLevel", "ReminderDuration"});
        DurationProto.getDescriptor();
        TimestampProto.getDescriptor();
    }

    private BreakOuterClass() {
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
