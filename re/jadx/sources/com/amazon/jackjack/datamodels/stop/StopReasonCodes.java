package com.amazon.jackjack.datamodels.stop;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes25.dex */
public final class StopReasonCodes extends GeneratedMessageV3 implements StopReasonCodesOrBuilder {
    private static final StopReasonCodes DEFAULT_INSTANCE = new StopReasonCodes();
    private static final Parser<StopReasonCodes> PARSER = new AbstractParser<StopReasonCodes>() { // from class: com.amazon.jackjack.datamodels.stop.StopReasonCodes.1
        @Override // com.google.protobuf.Parser
        public StopReasonCodes parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new StopReasonCodes(codedInputStream, extensionRegistryLite, 0);
        }
    };
    public static final int PRIMARY_STOP_REASON_CODES_FIELD_NUMBER = 1;
    public static final int SUBSTOPS_REASON_CODES_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private List<ReasonCode> primaryStopReasonCodes_;
    private List<SubstopReasonCodes> substopsReasonCodes_;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ReasonCodeOuterClassDslBuilder, StopReasonCodesOrBuilder {
        private int bitField0_;
        private RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> primaryStopReasonCodesBuilder_;
        private List<ReasonCode> primaryStopReasonCodes_;
        private RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> substopsReasonCodesBuilder_;
        private List<SubstopReasonCodes> substopsReasonCodes_;

        private Builder() {
            List list = Collections.EMPTY_LIST;
            this.primaryStopReasonCodes_ = list;
            this.substopsReasonCodes_ = list;
            maybeForceBuilderInitialization();
        }

        public /* synthetic */ Builder(int i2) {
            this();
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            List list = Collections.EMPTY_LIST;
            this.primaryStopReasonCodes_ = list;
            this.substopsReasonCodes_ = list;
            maybeForceBuilderInitialization();
        }

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, int i2) {
            this(builderParent);
        }

        private void ensurePrimaryStopReasonCodesIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.primaryStopReasonCodes_ = new ArrayList(this.primaryStopReasonCodes_);
                this.bitField0_ |= 1;
            }
        }

        private void ensureSubstopsReasonCodesIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.substopsReasonCodes_ = new ArrayList(this.substopsReasonCodes_);
                this.bitField0_ |= 2;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ReasonCodeOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_StopReasonCodes_descriptor;
        }

        private RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> getPrimaryStopReasonCodesFieldBuilder() {
            if (this.primaryStopReasonCodesBuilder_ == null) {
                this.primaryStopReasonCodesBuilder_ = new RepeatedFieldBuilderV3<>(this.primaryStopReasonCodes_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.primaryStopReasonCodes_ = null;
            }
            return this.primaryStopReasonCodesBuilder_;
        }

        private RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> getSubstopsReasonCodesFieldBuilder() {
            if (this.substopsReasonCodesBuilder_ == null) {
                this.substopsReasonCodesBuilder_ = new RepeatedFieldBuilderV3<>(this.substopsReasonCodes_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.substopsReasonCodes_ = null;
            }
            return this.substopsReasonCodesBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getPrimaryStopReasonCodesFieldBuilder();
                getSubstopsReasonCodesFieldBuilder();
            }
        }

        public Builder addAllPrimaryStopReasonCodes(Iterable<? extends ReasonCode> iterable) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }
            ensurePrimaryStopReasonCodesIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.primaryStopReasonCodes_);
            onChanged();
            return this;
        }

        public Builder addAllSubstopsReasonCodes(Iterable<? extends SubstopReasonCodes> iterable) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }
            ensureSubstopsReasonCodesIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.substopsReasonCodes_);
            onChanged();
            return this;
        }

        public Builder addPrimaryStopReasonCodes(int i2, ReasonCode.Builder builder) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(i2, builder.build());
                return this;
            }
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.add(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder addPrimaryStopReasonCodes(int i2, ReasonCode reasonCode) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(i2, reasonCode);
                return this;
            }
            reasonCode.getClass();
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.add(i2, reasonCode);
            onChanged();
            return this;
        }

        public Builder addPrimaryStopReasonCodes(ReasonCode.Builder builder) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.add(builder.build());
            onChanged();
            return this;
        }

        public Builder addPrimaryStopReasonCodes(ReasonCode reasonCode) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(reasonCode);
                return this;
            }
            reasonCode.getClass();
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.add(reasonCode);
            onChanged();
            return this;
        }

        public ReasonCode.Builder addPrimaryStopReasonCodesBuilder() {
            return (ReasonCode.Builder) getPrimaryStopReasonCodesFieldBuilder().addBuilder(ReasonCode.getDefaultInstance());
        }

        public ReasonCode.Builder addPrimaryStopReasonCodesBuilder(int i2) {
            return (ReasonCode.Builder) getPrimaryStopReasonCodesFieldBuilder().addBuilder(i2, ReasonCode.getDefaultInstance());
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        public Builder addSubstopsReasonCodes(int i2, SubstopReasonCodes.Builder builder) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(i2, builder.build());
                return this;
            }
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.add(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder addSubstopsReasonCodes(int i2, SubstopReasonCodes substopReasonCodes) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(i2, substopReasonCodes);
                return this;
            }
            substopReasonCodes.getClass();
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.add(i2, substopReasonCodes);
            onChanged();
            return this;
        }

        public Builder addSubstopsReasonCodes(SubstopReasonCodes.Builder builder) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.add(builder.build());
            onChanged();
            return this;
        }

        public Builder addSubstopsReasonCodes(SubstopReasonCodes substopReasonCodes) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.addMessage(substopReasonCodes);
                return this;
            }
            substopReasonCodes.getClass();
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.add(substopReasonCodes);
            onChanged();
            return this;
        }

        public SubstopReasonCodes.Builder addSubstopsReasonCodesBuilder() {
            return (SubstopReasonCodes.Builder) getSubstopsReasonCodesFieldBuilder().addBuilder(SubstopReasonCodes.getDefaultInstance());
        }

        public SubstopReasonCodes.Builder addSubstopsReasonCodesBuilder(int i2) {
            return (SubstopReasonCodes.Builder) getSubstopsReasonCodesFieldBuilder().addBuilder(i2, SubstopReasonCodes.getDefaultInstance());
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public StopReasonCodes build() {
            StopReasonCodes stopReasonCodesBuildPartial = buildPartial();
            if (stopReasonCodesBuildPartial.isInitialized()) {
                return stopReasonCodesBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) stopReasonCodesBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public StopReasonCodes buildPartial() {
            StopReasonCodes stopReasonCodes = new StopReasonCodes(this);
            int i2 = this.bitField0_;
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if ((i2 & 1) != 0) {
                    this.primaryStopReasonCodes_ = Collections.unmodifiableList(this.primaryStopReasonCodes_);
                    this.bitField0_ &= -2;
                }
                stopReasonCodes.primaryStopReasonCodes_ = this.primaryStopReasonCodes_;
            } else {
                stopReasonCodes.primaryStopReasonCodes_ = repeatedFieldBuilderV3.build();
            }
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV4 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV4 == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.substopsReasonCodes_ = Collections.unmodifiableList(this.substopsReasonCodes_);
                    this.bitField0_ &= -3;
                }
                stopReasonCodes.substopsReasonCodes_ = this.substopsReasonCodes_;
            } else {
                stopReasonCodes.substopsReasonCodes_ = repeatedFieldBuilderV4.build();
            }
            onBuilt();
            return stopReasonCodes;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: clear */
        public Builder mo10828clear() {
            super.mo10828clear();
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                this.primaryStopReasonCodes_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
            } else {
                repeatedFieldBuilderV3.clear();
            }
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV4 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV4 != null) {
                repeatedFieldBuilderV4.clear();
                return this;
            }
            this.substopsReasonCodes_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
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

        public Builder clearPrimaryStopReasonCodes() {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.clear();
                return this;
            }
            this.primaryStopReasonCodes_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearSubstopsReasonCodes() {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.clear();
                return this;
            }
            this.substopsReasonCodes_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
        /* JADX INFO: renamed from: clone */
        public Builder mo10830clone() {
            return (Builder) super.mo10830clone();
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public StopReasonCodes getDefaultInstanceForType() {
            return StopReasonCodes.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ReasonCodeOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_StopReasonCodes_descriptor;
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public ReasonCode getPrimaryStopReasonCodes(int i2) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? this.primaryStopReasonCodes_.get(i2) : (ReasonCode) repeatedFieldBuilderV3.getMessage(i2, false);
        }

        public ReasonCode.Builder getPrimaryStopReasonCodesBuilder(int i2) {
            return (ReasonCode.Builder) getPrimaryStopReasonCodesFieldBuilder().getBuilder(i2);
        }

        public List<ReasonCode.Builder> getPrimaryStopReasonCodesBuilderList() {
            return getPrimaryStopReasonCodesFieldBuilder().getBuilderList();
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public int getPrimaryStopReasonCodesCount() {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? this.primaryStopReasonCodes_.size() : repeatedFieldBuilderV3.messages.size();
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public List<ReasonCode> getPrimaryStopReasonCodesList() {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.primaryStopReasonCodes_) : repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public ReasonCodeOrBuilder getPrimaryStopReasonCodesOrBuilder(int i2) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? this.primaryStopReasonCodes_.get(i2) : (ReasonCodeOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i2);
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public List<? extends ReasonCodeOrBuilder> getPrimaryStopReasonCodesOrBuilderList() {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.primaryStopReasonCodes_);
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public SubstopReasonCodes getSubstopsReasonCodes(int i2) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? this.substopsReasonCodes_.get(i2) : (SubstopReasonCodes) repeatedFieldBuilderV3.getMessage(i2, false);
        }

        public SubstopReasonCodes.Builder getSubstopsReasonCodesBuilder(int i2) {
            return (SubstopReasonCodes.Builder) getSubstopsReasonCodesFieldBuilder().getBuilder(i2);
        }

        public List<SubstopReasonCodes.Builder> getSubstopsReasonCodesBuilderList() {
            return getSubstopsReasonCodesFieldBuilder().getBuilderList();
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public int getSubstopsReasonCodesCount() {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? this.substopsReasonCodes_.size() : repeatedFieldBuilderV3.messages.size();
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public List<SubstopReasonCodes> getSubstopsReasonCodesList() {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? Collections.unmodifiableList(this.substopsReasonCodes_) : repeatedFieldBuilderV3.getMessageList();
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public SubstopReasonCodesOrBuilder getSubstopsReasonCodesOrBuilder(int i2) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            return repeatedFieldBuilderV3 == null ? this.substopsReasonCodes_.get(i2) : (SubstopReasonCodesOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i2);
        }

        @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
        public List<? extends SubstopReasonCodesOrBuilder> getSubstopsReasonCodesOrBuilderList() {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            return repeatedFieldBuilderV3 != null ? repeatedFieldBuilderV3.getMessageOrBuilderList() : Collections.unmodifiableList(this.substopsReasonCodes_);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = ReasonCodeOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_StopReasonCodes_fieldAccessorTable;
            fieldAccessorTable.ensureFieldAccessorsInitialized(StopReasonCodes.class, Builder.class);
            return fieldAccessorTable;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeFrom(StopReasonCodes stopReasonCodes) {
            if (stopReasonCodes == StopReasonCodes.getDefaultInstance()) {
                return this;
            }
            if (this.primaryStopReasonCodesBuilder_ == null) {
                if (!stopReasonCodes.primaryStopReasonCodes_.isEmpty()) {
                    if (this.primaryStopReasonCodes_.isEmpty()) {
                        this.primaryStopReasonCodes_ = stopReasonCodes.primaryStopReasonCodes_;
                        this.bitField0_ &= -2;
                    } else {
                        ensurePrimaryStopReasonCodesIsMutable();
                        this.primaryStopReasonCodes_.addAll(stopReasonCodes.primaryStopReasonCodes_);
                    }
                    onChanged();
                }
            } else if (!stopReasonCodes.primaryStopReasonCodes_.isEmpty()) {
                if (this.primaryStopReasonCodesBuilder_.messages.isEmpty()) {
                    this.primaryStopReasonCodesBuilder_.parent = null;
                    this.primaryStopReasonCodesBuilder_ = null;
                    this.primaryStopReasonCodes_ = stopReasonCodes.primaryStopReasonCodes_;
                    this.bitField0_ &= -2;
                    this.primaryStopReasonCodesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getPrimaryStopReasonCodesFieldBuilder() : null;
                } else {
                    this.primaryStopReasonCodesBuilder_.addAllMessages(stopReasonCodes.primaryStopReasonCodes_);
                }
            }
            if (this.substopsReasonCodesBuilder_ == null) {
                if (!stopReasonCodes.substopsReasonCodes_.isEmpty()) {
                    if (this.substopsReasonCodes_.isEmpty()) {
                        this.substopsReasonCodes_ = stopReasonCodes.substopsReasonCodes_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureSubstopsReasonCodesIsMutable();
                        this.substopsReasonCodes_.addAll(stopReasonCodes.substopsReasonCodes_);
                    }
                    onChanged();
                }
            } else if (!stopReasonCodes.substopsReasonCodes_.isEmpty()) {
                if (this.substopsReasonCodesBuilder_.messages.isEmpty()) {
                    this.substopsReasonCodesBuilder_.parent = null;
                    this.substopsReasonCodesBuilder_ = null;
                    this.substopsReasonCodes_ = stopReasonCodes.substopsReasonCodes_;
                    this.bitField0_ &= -3;
                    this.substopsReasonCodesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getSubstopsReasonCodesFieldBuilder() : null;
                } else {
                    this.substopsReasonCodesBuilder_.addAllMessages(stopReasonCodes.substopsReasonCodes_);
                }
            }
            mo10831mergeUnknownFields(((GeneratedMessageV3) stopReasonCodes).unknownFields);
            onChanged();
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws Throwable {
            StopReasonCodes stopReasonCodes = null;
            try {
                try {
                    StopReasonCodes stopReasonCodes2 = (StopReasonCodes) StopReasonCodes.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (stopReasonCodes2 != null) {
                        mergeFrom(stopReasonCodes2);
                    }
                    return this;
                } catch (InvalidProtocolBufferException e2) {
                    StopReasonCodes stopReasonCodes3 = (StopReasonCodes) e2.unfinishedMessage;
                    try {
                        throw e2.unwrapIOException();
                    } catch (Throwable th) {
                        th = th;
                        stopReasonCodes = stopReasonCodes3;
                        if (stopReasonCodes != null) {
                            mergeFrom(stopReasonCodes);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (stopReasonCodes != null) {
                    mergeFrom(stopReasonCodes);
                }
                throw th;
            }
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof StopReasonCodes) {
                return mergeFrom((StopReasonCodes) message);
            }
            super.mergeFrom(message);
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo10831mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mo10831mergeUnknownFields(unknownFieldSet);
        }

        public Builder removePrimaryStopReasonCodes(int i2) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.remove(i2);
                return this;
            }
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.remove(i2);
            onChanged();
            return this;
        }

        public Builder removeSubstopsReasonCodes(int i2) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.remove(i2);
                return this;
            }
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.remove(i2);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        public Builder setPrimaryStopReasonCodes(int i2, ReasonCode.Builder builder) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.setMessage(i2, builder.build());
                return this;
            }
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setPrimaryStopReasonCodes(int i2, ReasonCode reasonCode) {
            RepeatedFieldBuilderV3<ReasonCode, ReasonCode.Builder, ReasonCodeOrBuilder> repeatedFieldBuilderV3 = this.primaryStopReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.setMessage(i2, reasonCode);
                return this;
            }
            reasonCode.getClass();
            ensurePrimaryStopReasonCodesIsMutable();
            this.primaryStopReasonCodes_.set(i2, reasonCode);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo10832setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i2, Object obj) {
            return (Builder) super.mo10832setRepeatedField(fieldDescriptor, i2, obj);
        }

        public Builder setSubstopsReasonCodes(int i2, SubstopReasonCodes.Builder builder) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.setMessage(i2, builder.build());
                return this;
            }
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.set(i2, builder.build());
            onChanged();
            return this;
        }

        public Builder setSubstopsReasonCodes(int i2, SubstopReasonCodes substopReasonCodes) {
            RepeatedFieldBuilderV3<SubstopReasonCodes, SubstopReasonCodes.Builder, SubstopReasonCodesOrBuilder> repeatedFieldBuilderV3 = this.substopsReasonCodesBuilder_;
            if (repeatedFieldBuilderV3 != null) {
                repeatedFieldBuilderV3.setMessage(i2, substopReasonCodes);
                return this;
            }
            substopReasonCodes.getClass();
            ensureSubstopsReasonCodesIsMutable();
            this.substopsReasonCodes_.set(i2, substopReasonCodes);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }
    }

    private StopReasonCodes() {
        this.memoizedIsInitialized = (byte) -1;
        List list = Collections.EMPTY_LIST;
        this.primaryStopReasonCodes_ = list;
        this.substopsReasonCodes_ = list;
    }

    public /* synthetic */ StopReasonCodes(Builder builder) {
        this((GeneratedMessageV3.Builder<?>) builder);
    }

    private StopReasonCodes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.Builder builderNewBuilder = UnknownFieldSet.newBuilder();
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            try {
                try {
                    int tag = codedInputStream.readTag();
                    if (tag != 0) {
                        if (tag == 10) {
                            if ((i2 & 1) == 0) {
                                this.primaryStopReasonCodes_ = new ArrayList();
                                i2 |= 1;
                            }
                            this.primaryStopReasonCodes_.add((ReasonCode) codedInputStream.readMessage(ReasonCode.parser(), extensionRegistryLite));
                        } else if (tag == 18) {
                            if ((i2 & 2) == 0) {
                                this.substopsReasonCodes_ = new ArrayList();
                                i2 |= 2;
                            }
                            this.substopsReasonCodes_.add((SubstopReasonCodes) codedInputStream.readMessage(SubstopReasonCodes.parser(), extensionRegistryLite));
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
                if ((i2 & 1) != 0) {
                    this.primaryStopReasonCodes_ = Collections.unmodifiableList(this.primaryStopReasonCodes_);
                }
                if ((i2 & 2) != 0) {
                    this.substopsReasonCodes_ = Collections.unmodifiableList(this.substopsReasonCodes_);
                }
                this.unknownFields = builderNewBuilder.build();
                makeExtensionsImmutable();
                throw th;
            }
        }
        if ((i2 & 1) != 0) {
            this.primaryStopReasonCodes_ = Collections.unmodifiableList(this.primaryStopReasonCodes_);
        }
        if ((i2 & 2) != 0) {
            this.substopsReasonCodes_ = Collections.unmodifiableList(this.substopsReasonCodes_);
        }
        this.unknownFields = builderNewBuilder.build();
        makeExtensionsImmutable();
    }

    public /* synthetic */ StopReasonCodes(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, int i2) {
        this(codedInputStream, extensionRegistryLite);
    }

    private StopReasonCodes(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static StopReasonCodes getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ReasonCodeOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_StopReasonCodes_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Builder newBuilder(StopReasonCodes stopReasonCodes) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(stopReasonCodes);
    }

    public static StopReasonCodes parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (StopReasonCodes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static StopReasonCodes parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StopReasonCodes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static StopReasonCodes parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    public static StopReasonCodes parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static StopReasonCodes parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (StopReasonCodes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static StopReasonCodes parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StopReasonCodes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    public static StopReasonCodes parseFrom(InputStream inputStream) throws IOException {
        return (StopReasonCodes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static StopReasonCodes parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (StopReasonCodes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static StopReasonCodes parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static StopReasonCodes parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static StopReasonCodes parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    public static StopReasonCodes parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static Parser<StopReasonCodes> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StopReasonCodes)) {
            return super.equals(obj);
        }
        StopReasonCodes stopReasonCodes = (StopReasonCodes) obj;
        return getPrimaryStopReasonCodesList().equals(stopReasonCodes.getPrimaryStopReasonCodesList()) && getSubstopsReasonCodesList().equals(stopReasonCodes.getSubstopsReasonCodesList()) && this.unknownFields.equals(stopReasonCodes.unknownFields);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.amazon.bunny.datamodels.commands.Commands.CommandOrBuilder
    public StopReasonCodes getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
    public Parser<StopReasonCodes> getParserForType() {
        return PARSER;
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public ReasonCode getPrimaryStopReasonCodes(int i2) {
        return this.primaryStopReasonCodes_.get(i2);
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public int getPrimaryStopReasonCodesCount() {
        return this.primaryStopReasonCodes_.size();
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public List<ReasonCode> getPrimaryStopReasonCodesList() {
        return this.primaryStopReasonCodes_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public ReasonCodeOrBuilder getPrimaryStopReasonCodesOrBuilder(int i2) {
        return this.primaryStopReasonCodes_.get(i2);
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public List<? extends ReasonCodeOrBuilder> getPrimaryStopReasonCodesOrBuilderList() {
        return this.primaryStopReasonCodes_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i2 = this.memoizedSize;
        if (i2 != -1) {
            return i2;
        }
        int iComputeMessageSize = 0;
        for (int i3 = 0; i3 < this.primaryStopReasonCodes_.size(); i3++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.primaryStopReasonCodes_.get(i3));
        }
        for (int i4 = 0; i4 < this.substopsReasonCodes_.size(); i4++) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, this.substopsReasonCodes_.get(i4));
        }
        int serializedSize = this.unknownFields.getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public SubstopReasonCodes getSubstopsReasonCodes(int i2) {
        return this.substopsReasonCodes_.get(i2);
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public int getSubstopsReasonCodesCount() {
        return this.substopsReasonCodes_.size();
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public List<SubstopReasonCodes> getSubstopsReasonCodesList() {
        return this.substopsReasonCodes_;
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public SubstopReasonCodesOrBuilder getSubstopsReasonCodesOrBuilder(int i2) {
        return this.substopsReasonCodes_.get(i2);
    }

    @Override // com.amazon.jackjack.datamodels.stop.StopReasonCodesOrBuilder
    public List<? extends SubstopReasonCodesOrBuilder> getSubstopsReasonCodesOrBuilderList() {
        return this.substopsReasonCodes_;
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
        if (getPrimaryStopReasonCodesCount() > 0) {
            iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 1, 53) + getPrimaryStopReasonCodesList().hashCode();
        }
        if (getSubstopsReasonCodesCount() > 0) {
            iHashCode = ExifInterface$$ExternalSyntheticOutline0.m(iHashCode, 37, 2, 53) + getSubstopsReasonCodesList().hashCode();
        }
        int iHashCode2 = this.unknownFields.fields.hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        GeneratedMessageV3.FieldAccessorTable fieldAccessorTable = ReasonCodeOuterClass.internal_static_com_amazon_jackjack_datamodels_stop_StopReasonCodes_fieldAccessorTable;
        fieldAccessorTable.ensureFieldAccessorsInitialized(StopReasonCodes.class, Builder.class);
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
        return new StopReasonCodes();
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        int i2 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i2) : new Builder(i2).mergeFrom(this);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i2 = 0; i2 < this.primaryStopReasonCodes_.size(); i2++) {
            codedOutputStream.writeMessage(1, this.primaryStopReasonCodes_.get(i2));
        }
        for (int i3 = 0; i3 < this.substopsReasonCodes_.size(); i3++) {
            codedOutputStream.writeMessage(2, this.substopsReasonCodes_.get(i3));
        }
        this.unknownFields.writeTo(codedOutputStream);
    }
}
