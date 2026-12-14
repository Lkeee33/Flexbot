package com.google.protobuf;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda3;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.amplifyframework.core.model.ModelIdentifier;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes15.dex */
public final class Descriptors {
    private static final Logger logger = Logger.getLogger(Descriptors.class.getName());

    /* JADX INFO: renamed from: com.google.protobuf.Descriptors$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType;
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type;

        static {
            int[] iArr = new int[FieldDescriptor.JavaType.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType = iArr;
            try {
                iArr[FieldDescriptor.JavaType.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[FieldDescriptor.JavaType.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[FieldDescriptor.Type.values().length];
            $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type = iArr2;
            try {
                iArr2[FieldDescriptor.Type.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.UINT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.INT64.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SINT64.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.UINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.FIXED64.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.FLOAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.DOUBLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.BOOL.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[FieldDescriptor.Type.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public static final class Descriptor extends GenericDescriptor {
        public final EnumDescriptor[] enumTypes;
        public final FieldDescriptor[] extensions;
        public final FieldDescriptor[] fields;
        public final FileDescriptor file;
        public final String fullName;
        public final Descriptor[] nestedTypes;
        public final OneofDescriptor[] oneofs;
        public DescriptorProtos.DescriptorProto proto;

        /* JADX WARN: Illegal instructions before constructor call */
        public Descriptor(DescriptorProtos.DescriptorProto descriptorProto, FileDescriptor fileDescriptor, Descriptor descriptor) throws DescriptorValidationException {
            int i2 = 0;
            super(i2);
            this.proto = descriptorProto;
            this.fullName = Descriptors.computeFullName(fileDescriptor, descriptor, descriptorProto.getName());
            this.file = fileDescriptor;
            this.oneofs = new OneofDescriptor[descriptorProto.oneofDecl_.size()];
            for (int i3 = 0; i3 < descriptorProto.oneofDecl_.size(); i3++) {
                this.oneofs[i3] = new OneofDescriptor(descriptorProto.oneofDecl_.get(i3), fileDescriptor, this, i3);
            }
            this.nestedTypes = new Descriptor[descriptorProto.nestedType_.size()];
            for (int i4 = 0; i4 < descriptorProto.nestedType_.size(); i4++) {
                this.nestedTypes[i4] = new Descriptor(descriptorProto.nestedType_.get(i4), fileDescriptor, this);
            }
            this.enumTypes = new EnumDescriptor[descriptorProto.enumType_.size()];
            for (int i5 = 0; i5 < descriptorProto.enumType_.size(); i5++) {
                this.enumTypes[i5] = new EnumDescriptor(descriptorProto.enumType_.get(i5), fileDescriptor, this);
            }
            this.fields = new FieldDescriptor[descriptorProto.field_.size()];
            for (int i6 = 0; i6 < descriptorProto.field_.size(); i6++) {
                this.fields[i6] = new FieldDescriptor(descriptorProto.field_.get(i6), fileDescriptor, this, i6, false);
            }
            this.extensions = new FieldDescriptor[descriptorProto.extension_.size()];
            for (int i7 = 0; i7 < descriptorProto.extension_.size(); i7++) {
                this.extensions[i7] = new FieldDescriptor(descriptorProto.extension_.get(i7), fileDescriptor, this, i7, true);
            }
            for (int i8 = 0; i8 < descriptorProto.oneofDecl_.size(); i8++) {
                OneofDescriptor oneofDescriptor = this.oneofs[i8];
                oneofDescriptor.fields = new FieldDescriptor[oneofDescriptor.fieldCount];
                this.oneofs[i8].fieldCount = 0;
            }
            for (int i9 = 0; i9 < descriptorProto.field_.size(); i9++) {
                OneofDescriptor oneofDescriptor2 = this.fields[i9].containingOneof;
                if (oneofDescriptor2 != null) {
                    oneofDescriptor2.fields[OneofDescriptor.access$2008(oneofDescriptor2)] = this.fields[i9];
                }
            }
            OneofDescriptor[] oneofDescriptorArr = this.oneofs;
            int length = oneofDescriptorArr.length;
            int i10 = 0;
            while (i2 < length) {
                if (oneofDescriptorArr[i2].isSynthetic()) {
                    i10++;
                } else if (i10 > 0) {
                    throw new DescriptorValidationException(this, "Synthetic oneofs must come last.");
                }
                i2++;
            }
            int length2 = this.oneofs.length;
            fileDescriptor.pool.addSymbol(this);
        }

        public Descriptor(String str) throws DescriptorValidationException {
            String strSubstring;
            String strSubstring2;
            super(0);
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                strSubstring2 = str.substring(iLastIndexOf + 1);
                strSubstring = str.substring(0, iLastIndexOf);
            } else {
                strSubstring = "";
                strSubstring2 = str;
            }
            DescriptorProtos.DescriptorProto.Builder builderNewBuilder = DescriptorProtos.DescriptorProto.newBuilder();
            builderNewBuilder.getClass();
            strSubstring2.getClass();
            builderNewBuilder.bitField0_ |= 1;
            builderNewBuilder.name_ = strSubstring2;
            builderNewBuilder.onChanged();
            DescriptorProtos.DescriptorProto.ExtensionRange.Builder builderNewBuilder2 = DescriptorProtos.DescriptorProto.ExtensionRange.newBuilder();
            builderNewBuilder2.bitField0_ |= 1;
            builderNewBuilder2.start_ = 1;
            builderNewBuilder2.onChanged();
            builderNewBuilder2.bitField0_ |= 2;
            builderNewBuilder2.end_ = 536870912;
            builderNewBuilder2.onChanged();
            DescriptorProtos.DescriptorProto.ExtensionRange extensionRangeBuildPartial = builderNewBuilder2.buildPartial();
            if (!extensionRangeBuildPartial.isInitialized()) {
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) extensionRangeBuildPartial);
            }
            RepeatedFieldBuilderV3<DescriptorProtos.DescriptorProto.ExtensionRange, DescriptorProtos.DescriptorProto.ExtensionRange.Builder, Object> repeatedFieldBuilderV3 = builderNewBuilder.extensionRangeBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                if ((builderNewBuilder.bitField0_ & 32) == 0) {
                    builderNewBuilder.extensionRange_ = new ArrayList(builderNewBuilder.extensionRange_);
                    builderNewBuilder.bitField0_ |= 32;
                }
                builderNewBuilder.extensionRange_.add(extensionRangeBuildPartial);
                builderNewBuilder.onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(extensionRangeBuildPartial);
            }
            DescriptorProtos.DescriptorProto descriptorProtoBuildPartial = builderNewBuilder.buildPartial();
            if (!descriptorProtoBuildPartial.isInitialized()) {
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) descriptorProtoBuildPartial);
            }
            this.proto = descriptorProtoBuildPartial;
            this.fullName = str;
            this.nestedTypes = new Descriptor[0];
            this.enumTypes = new EnumDescriptor[0];
            this.fields = new FieldDescriptor[0];
            this.extensions = new FieldDescriptor[0];
            this.oneofs = new OneofDescriptor[0];
            this.file = new FileDescriptor(strSubstring, this);
        }

        public final void crossLink() throws DescriptorValidationException {
            for (Descriptor descriptor : this.nestedTypes) {
                descriptor.crossLink();
            }
            for (FieldDescriptor fieldDescriptor : this.fields) {
                FieldDescriptor.access$1000(fieldDescriptor);
            }
            for (FieldDescriptor fieldDescriptor2 : this.extensions) {
                FieldDescriptor.access$1000(fieldDescriptor2);
            }
        }

        public final FieldDescriptor findFieldByName(String str) {
            DescriptorPool descriptorPool = this.file.pool;
            String str2 = this.fullName + '.' + str;
            descriptorPool.getClass();
            GenericDescriptor genericDescriptorFindSymbol = descriptorPool.findSymbol(str2, DescriptorPool.SearchFilter.ALL_SYMBOLS);
            if (genericDescriptorFindSymbol == null || !(genericDescriptorFindSymbol instanceof FieldDescriptor)) {
                return null;
            }
            return (FieldDescriptor) genericDescriptorFindSymbol;
        }

        public final FieldDescriptor findFieldByNumber(int i2) {
            return (FieldDescriptor) this.file.pool.fieldsByNumber.get(new DescriptorPool.DescriptorIntPair(this, i2));
        }

        public final List<EnumDescriptor> getEnumTypes() {
            return Collections.unmodifiableList(Arrays.asList(this.enumTypes));
        }

        public final List<FieldDescriptor> getFields() {
            return Collections.unmodifiableList(Arrays.asList(this.fields));
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        public final List<Descriptor> getNestedTypes() {
            return Collections.unmodifiableList(Arrays.asList(this.nestedTypes));
        }

        public final boolean isExtensionNumber(int i2) {
            for (DescriptorProtos.DescriptorProto.ExtensionRange extensionRange : this.proto.extensionRange_) {
                if (extensionRange.start_ <= i2 && i2 < extensionRange.end_) {
                    return true;
                }
            }
            return false;
        }

        public final void setProto(DescriptorProtos.DescriptorProto descriptorProto) {
            this.proto = descriptorProto;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                Descriptor[] descriptorArr = this.nestedTypes;
                if (i3 >= descriptorArr.length) {
                    break;
                }
                descriptorArr[i3].setProto(descriptorProto.nestedType_.get(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                OneofDescriptor[] oneofDescriptorArr = this.oneofs;
                if (i4 >= oneofDescriptorArr.length) {
                    break;
                }
                oneofDescriptorArr[i4].proto = descriptorProto.oneofDecl_.get(i4);
                i4++;
            }
            int i5 = 0;
            while (true) {
                EnumDescriptor[] enumDescriptorArr = this.enumTypes;
                if (i5 >= enumDescriptorArr.length) {
                    break;
                }
                EnumDescriptor.access$1200(enumDescriptorArr[i5], descriptorProto.enumType_.get(i5));
                i5++;
            }
            int i6 = 0;
            while (true) {
                FieldDescriptor[] fieldDescriptorArr = this.fields;
                if (i6 >= fieldDescriptorArr.length) {
                    break;
                }
                fieldDescriptorArr[i6].proto = descriptorProto.field_.get(i6);
                i6++;
            }
            while (true) {
                FieldDescriptor[] fieldDescriptorArr2 = this.extensions;
                if (i2 >= fieldDescriptorArr2.length) {
                    return;
                }
                fieldDescriptorArr2[i2].proto = descriptorProto.extension_.get(i2);
                i2++;
            }
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }
    }

    public static final class DescriptorPool {
        public final boolean allowUnknownDependencies;
        public final HashMap descriptorsByName = new HashMap();
        public final HashMap fieldsByNumber = new HashMap();
        public final HashMap enumValuesByNumber = new HashMap();
        public final HashSet dependencies = new HashSet();

        public static final class DescriptorIntPair {
            public final GenericDescriptor descriptor;
            public final int number;

            public DescriptorIntPair(GenericDescriptor genericDescriptor, int i2) {
                this.descriptor = genericDescriptor;
                this.number = i2;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof DescriptorIntPair)) {
                    return false;
                }
                DescriptorIntPair descriptorIntPair = (DescriptorIntPair) obj;
                return this.descriptor == descriptorIntPair.descriptor && this.number == descriptorIntPair.number;
            }

            public final int hashCode() {
                return (this.descriptor.hashCode() * 65535) + this.number;
            }
        }

        public static final class PackageDescriptor extends GenericDescriptor {
            public final FileDescriptor file;
            public final String fullName;
            public final String name;

            public PackageDescriptor(String str, String str2, FileDescriptor fileDescriptor) {
                super(0);
                this.file = fileDescriptor;
                this.fullName = str2;
                this.name = str;
            }

            @Override // com.google.protobuf.Descriptors.GenericDescriptor
            public final FileDescriptor getFile() {
                return this.file;
            }

            @Override // com.google.protobuf.Descriptors.GenericDescriptor
            public final String getFullName() {
                return this.fullName;
            }

            @Override // com.google.protobuf.Descriptors.GenericDescriptor
            public final String getName() {
                return this.name;
            }

            @Override // com.google.protobuf.Descriptors.GenericDescriptor
            public final Message toProto() {
                return this.file.proto;
            }
        }

        public enum SearchFilter {
            TYPES_ONLY,
            AGGREGATES_ONLY,
            ALL_SYMBOLS
        }

        public DescriptorPool(FileDescriptor[] fileDescriptorArr, boolean z2) {
            this.allowUnknownDependencies = z2;
            for (int i2 = 0; i2 < fileDescriptorArr.length; i2++) {
                this.dependencies.add(fileDescriptorArr[i2]);
                importPublicDependencies(fileDescriptorArr[i2]);
            }
            for (FileDescriptor fileDescriptor : this.dependencies) {
                try {
                    addPackage(fileDescriptor, fileDescriptor.proto.getPackage());
                } catch (DescriptorValidationException e2) {
                    throw new AssertionError(e2);
                }
            }
        }

        public static void validateSymbolName(GenericDescriptor genericDescriptor) throws DescriptorValidationException {
            String name = genericDescriptor.getName();
            if (name.length() == 0) {
                throw new DescriptorValidationException(genericDescriptor, "Missing name.");
            }
            for (int i2 = 0; i2 < name.length(); i2++) {
                char cCharAt = name.charAt(i2);
                if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && cCharAt != '_' && ('0' > cCharAt || cCharAt > '9' || i2 <= 0))) {
                    throw new DescriptorValidationException(genericDescriptor, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, name, "\" is not a valid identifier."));
                }
            }
        }

        public final void addPackage(FileDescriptor fileDescriptor, String str) throws DescriptorValidationException {
            String strSubstring;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                strSubstring = str;
            } else {
                addPackage(fileDescriptor, str.substring(0, iLastIndexOf));
                strSubstring = str.substring(iLastIndexOf + 1);
            }
            PackageDescriptor packageDescriptor = new PackageDescriptor(strSubstring, str, fileDescriptor);
            HashMap map = this.descriptorsByName;
            GenericDescriptor genericDescriptor = (GenericDescriptor) map.put(str, packageDescriptor);
            if (genericDescriptor != null) {
                map.put(str, genericDescriptor);
                if (genericDescriptor instanceof PackageDescriptor) {
                    return;
                }
                StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, strSubstring, "\" is already defined (as something other than a package) in file \"");
                sbM.append(genericDescriptor.getFile().proto.getName());
                sbM.append("\".");
                throw new DescriptorValidationException(fileDescriptor, sbM.toString());
            }
        }

        public final void addSymbol(GenericDescriptor genericDescriptor) throws DescriptorValidationException {
            validateSymbolName(genericDescriptor);
            String fullName = genericDescriptor.getFullName();
            HashMap map = this.descriptorsByName;
            GenericDescriptor genericDescriptor2 = (GenericDescriptor) map.put(fullName, genericDescriptor);
            if (genericDescriptor2 != null) {
                map.put(fullName, genericDescriptor2);
                if (genericDescriptor.getFile() != genericDescriptor2.getFile()) {
                    StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, fullName, "\" is already defined in file \"");
                    sbM.append(genericDescriptor2.getFile().proto.getName());
                    sbM.append("\".");
                    throw new DescriptorValidationException(genericDescriptor, sbM.toString());
                }
                int iLastIndexOf = fullName.lastIndexOf(46);
                if (iLastIndexOf == -1) {
                    throw new DescriptorValidationException(genericDescriptor, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, fullName, "\" is already defined."));
                }
                throw new DescriptorValidationException(genericDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + fullName.substring(iLastIndexOf + 1) + "\" is already defined in \"" + fullName.substring(0, iLastIndexOf) + "\".");
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
        
            if ((r0 instanceof com.google.protobuf.Descriptors.ServiceDescriptor) != false) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.google.protobuf.Descriptors.GenericDescriptor findSymbol(java.lang.String r3, com.google.protobuf.Descriptors.DescriptorPool.SearchFilter r4) {
            /*
                r2 = this;
                java.util.HashMap r0 = r2.descriptorsByName
                java.lang.Object r0 = r0.get(r3)
                com.google.protobuf.Descriptors$GenericDescriptor r0 = (com.google.protobuf.Descriptors.GenericDescriptor) r0
                if (r0 == 0) goto L30
                com.google.protobuf.Descriptors$DescriptorPool$SearchFilter r1 = com.google.protobuf.Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS
                if (r4 == r1) goto L2f
                com.google.protobuf.Descriptors$DescriptorPool$SearchFilter r1 = com.google.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY
                if (r4 != r1) goto L1b
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.Descriptor
                if (r1 != 0) goto L1a
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.EnumDescriptor
                if (r1 == 0) goto L1b
            L1a:
                return r0
            L1b:
                com.google.protobuf.Descriptors$DescriptorPool$SearchFilter r1 = com.google.protobuf.Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY
                if (r4 != r1) goto L30
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.Descriptor
                if (r1 != 0) goto L2f
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.EnumDescriptor
                if (r1 != 0) goto L2f
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.DescriptorPool.PackageDescriptor
                if (r1 != 0) goto L2f
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.ServiceDescriptor
                if (r1 == 0) goto L30
            L2f:
                return r0
            L30:
                java.util.HashSet r2 = r2.dependencies
                java.util.Iterator r2 = r2.iterator()
            L36:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L76
                java.lang.Object r0 = r2.next()
                com.google.protobuf.Descriptors$FileDescriptor r0 = (com.google.protobuf.Descriptors.FileDescriptor) r0
                com.google.protobuf.Descriptors$DescriptorPool r0 = com.google.protobuf.Descriptors.FileDescriptor.access$1500(r0)
                java.util.HashMap r0 = r0.descriptorsByName
                java.lang.Object r0 = r0.get(r3)
                com.google.protobuf.Descriptors$GenericDescriptor r0 = (com.google.protobuf.Descriptors.GenericDescriptor) r0
                if (r0 == 0) goto L36
                com.google.protobuf.Descriptors$DescriptorPool$SearchFilter r1 = com.google.protobuf.Descriptors.DescriptorPool.SearchFilter.ALL_SYMBOLS
                if (r4 == r1) goto L75
                com.google.protobuf.Descriptors$DescriptorPool$SearchFilter r1 = com.google.protobuf.Descriptors.DescriptorPool.SearchFilter.TYPES_ONLY
                if (r4 != r1) goto L61
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.Descriptor
                if (r1 != 0) goto L60
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.EnumDescriptor
                if (r1 == 0) goto L61
            L60:
                return r0
            L61:
                com.google.protobuf.Descriptors$DescriptorPool$SearchFilter r1 = com.google.protobuf.Descriptors.DescriptorPool.SearchFilter.AGGREGATES_ONLY
                if (r4 != r1) goto L36
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.Descriptor
                if (r1 != 0) goto L75
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.EnumDescriptor
                if (r1 != 0) goto L75
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.DescriptorPool.PackageDescriptor
                if (r1 != 0) goto L75
                boolean r1 = r0 instanceof com.google.protobuf.Descriptors.ServiceDescriptor
                if (r1 == 0) goto L36
            L75:
                return r0
            L76:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Descriptors.DescriptorPool.findSymbol(java.lang.String, com.google.protobuf.Descriptors$DescriptorPool$SearchFilter):com.google.protobuf.Descriptors$GenericDescriptor");
        }

        public final void importPublicDependencies(FileDescriptor fileDescriptor) {
            for (FileDescriptor fileDescriptor2 : Collections.unmodifiableList(Arrays.asList(fileDescriptor.publicDependencies))) {
                if (this.dependencies.add(fileDescriptor2)) {
                    importPublicDependencies(fileDescriptor2);
                }
            }
        }

        public final GenericDescriptor lookupSymbol(String str, GenericDescriptor genericDescriptor, SearchFilter searchFilter) throws DescriptorValidationException {
            GenericDescriptor genericDescriptorFindSymbol;
            String string;
            if (str.startsWith(InstructionFileId.DOT)) {
                string = str.substring(1);
                genericDescriptorFindSymbol = findSymbol(string, searchFilter);
            } else {
                int iIndexOf = str.indexOf(46);
                String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
                StringBuilder sb = new StringBuilder(genericDescriptor.getFullName());
                while (true) {
                    int iLastIndexOf = sb.lastIndexOf(InstructionFileId.DOT);
                    if (iLastIndexOf == -1) {
                        genericDescriptorFindSymbol = findSymbol(str, searchFilter);
                        string = str;
                        break;
                    }
                    int i2 = iLastIndexOf + 1;
                    sb.setLength(i2);
                    sb.append(strSubstring);
                    GenericDescriptor genericDescriptorFindSymbol2 = findSymbol(sb.toString(), SearchFilter.AGGREGATES_ONLY);
                    if (genericDescriptorFindSymbol2 != null) {
                        if (iIndexOf != -1) {
                            sb.setLength(i2);
                            sb.append(str);
                            genericDescriptorFindSymbol = findSymbol(sb.toString(), searchFilter);
                        } else {
                            genericDescriptorFindSymbol = genericDescriptorFindSymbol2;
                        }
                        string = sb.toString();
                        break;
                    }
                    sb.setLength(iLastIndexOf);
                }
            }
            if (genericDescriptorFindSymbol != null) {
                return genericDescriptorFindSymbol;
            }
            if (!this.allowUnknownDependencies || searchFilter != SearchFilter.TYPES_ONLY) {
                throw new DescriptorValidationException(genericDescriptor, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR, str, "\" is not defined."));
            }
            Descriptors.logger.warning("The descriptor for message type \"" + str + "\" can not be found and a placeholder is created for it");
            Descriptor descriptor = new Descriptor(string);
            this.dependencies.add(descriptor.file);
            return descriptor;
        }
    }

    public static class DescriptorValidationException extends Exception {
        private static final long serialVersionUID = 5750205775490483148L;
        public final Message proto;

        public DescriptorValidationException(FileDescriptor fileDescriptor, String str) {
            super(fileDescriptor.proto.getName() + ": " + str);
            fileDescriptor.getName();
        }

        public DescriptorValidationException(GenericDescriptor genericDescriptor, String str) {
            super(genericDescriptor.getFullName() + ": " + str);
            genericDescriptor.getFullName();
            this.proto = genericDescriptor.toProto();
        }
    }

    public static final class EnumDescriptor extends GenericDescriptor implements Internal.EnumLiteMap<EnumValueDescriptor> {
        public final FileDescriptor file;
        public final String fullName;
        public DescriptorProtos.EnumDescriptorProto proto;
        public final WeakHashMap<Integer, WeakReference<EnumValueDescriptor>> unknownValues;
        public final EnumValueDescriptor[] values;

        /* JADX WARN: Illegal instructions before constructor call */
        public EnumDescriptor(DescriptorProtos.EnumDescriptorProto enumDescriptorProto, FileDescriptor fileDescriptor, Descriptor descriptor) throws DescriptorValidationException {
            int i2 = 0;
            super(i2);
            this.unknownValues = new WeakHashMap<>();
            this.proto = enumDescriptorProto;
            this.fullName = Descriptors.computeFullName(fileDescriptor, descriptor, enumDescriptorProto.getName());
            this.file = fileDescriptor;
            if (enumDescriptorProto.value_.size() == 0) {
                throw new DescriptorValidationException(this, "Enums must contain at least one value.");
            }
            this.values = new EnumValueDescriptor[enumDescriptorProto.value_.size()];
            while (i2 < enumDescriptorProto.value_.size()) {
                this.values[i2] = new EnumValueDescriptor(enumDescriptorProto.value_.get(i2), fileDescriptor, this, i2);
                i2++;
            }
            fileDescriptor.pool.addSymbol(this);
        }

        public static void access$1200(EnumDescriptor enumDescriptor, DescriptorProtos.EnumDescriptorProto enumDescriptorProto) {
            enumDescriptor.proto = enumDescriptorProto;
            int i2 = 0;
            while (true) {
                EnumValueDescriptor[] enumValueDescriptorArr = enumDescriptor.values;
                if (i2 >= enumValueDescriptorArr.length) {
                    return;
                }
                enumValueDescriptorArr[i2].proto = enumDescriptorProto.value_.get(i2);
                i2++;
            }
        }

        public final EnumValueDescriptor findValueByName(String str) {
            DescriptorPool descriptorPool = this.file.pool;
            String str2 = this.fullName + '.' + str;
            descriptorPool.getClass();
            GenericDescriptor genericDescriptorFindSymbol = descriptorPool.findSymbol(str2, DescriptorPool.SearchFilter.ALL_SYMBOLS);
            if (genericDescriptorFindSymbol == null || !(genericDescriptorFindSymbol instanceof EnumValueDescriptor)) {
                return null;
            }
            return (EnumValueDescriptor) genericDescriptorFindSymbol;
        }

        @Override // com.google.protobuf.Internal.EnumLiteMap
        public final EnumValueDescriptor findValueByNumber(int i2) {
            return (EnumValueDescriptor) this.file.pool.enumValuesByNumber.get(new DescriptorPool.DescriptorIntPair(this, i2));
        }

        public final EnumValueDescriptor findValueByNumberCreatingIfUnknown(int i2) {
            EnumValueDescriptor enumValueDescriptorFindValueByNumber = findValueByNumber(i2);
            if (enumValueDescriptorFindValueByNumber != null) {
                return enumValueDescriptorFindValueByNumber;
            }
            synchronized (this) {
                try {
                    Integer num = new Integer(i2);
                    WeakReference<EnumValueDescriptor> weakReference = this.unknownValues.get(num);
                    if (weakReference != null) {
                        enumValueDescriptorFindValueByNumber = weakReference.get();
                    }
                    if (enumValueDescriptorFindValueByNumber == null) {
                        enumValueDescriptorFindValueByNumber = new EnumValueDescriptor(this.file, this, num);
                        this.unknownValues.put(num, new WeakReference<>(enumValueDescriptorFindValueByNumber));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return enumValueDescriptorFindValueByNumber;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        public final List<EnumValueDescriptor> getValues() {
            return Collections.unmodifiableList(Arrays.asList(this.values));
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }
    }

    public static final class EnumValueDescriptor extends GenericDescriptor implements Internal.EnumLite {
        public final FileDescriptor file;
        public final String fullName;
        public final int index;
        public DescriptorProtos.EnumValueDescriptorProto proto;
        public final EnumDescriptor type;

        public EnumValueDescriptor(DescriptorProtos.EnumValueDescriptorProto enumValueDescriptorProto, FileDescriptor fileDescriptor, EnumDescriptor enumDescriptor, int i2) throws DescriptorValidationException {
            super(0);
            this.index = i2;
            this.proto = enumValueDescriptorProto;
            this.file = fileDescriptor;
            this.type = enumDescriptor;
            this.fullName = enumDescriptor.fullName + '.' + enumValueDescriptorProto.getName();
            fileDescriptor.pool.addSymbol(this);
            DescriptorPool descriptorPool = fileDescriptor.pool;
            descriptorPool.getClass();
            DescriptorPool.DescriptorIntPair descriptorIntPair = new DescriptorPool.DescriptorIntPair(enumDescriptor, this.proto.number_);
            HashMap map = descriptorPool.enumValuesByNumber;
            EnumValueDescriptor enumValueDescriptor = (EnumValueDescriptor) map.put(descriptorIntPair, this);
            if (enumValueDescriptor != null) {
                map.put(descriptorIntPair, enumValueDescriptor);
            }
        }

        public EnumValueDescriptor(FileDescriptor fileDescriptor, EnumDescriptor enumDescriptor, Integer num) {
            super(0);
            String str = "UNKNOWN_ENUM_VALUE_" + enumDescriptor.proto.getName() + "_" + num;
            DescriptorProtos.EnumValueDescriptorProto.Builder builderNewBuilder = DescriptorProtos.EnumValueDescriptorProto.newBuilder();
            builderNewBuilder.getClass();
            str.getClass();
            builderNewBuilder.bitField0_ |= 1;
            builderNewBuilder.name_ = str;
            builderNewBuilder.onChanged();
            int iIntValue = num.intValue();
            builderNewBuilder.bitField0_ |= 2;
            builderNewBuilder.number_ = iIntValue;
            builderNewBuilder.onChanged();
            DescriptorProtos.EnumValueDescriptorProto enumValueDescriptorProtoBuildPartial = builderNewBuilder.buildPartial();
            if (!enumValueDescriptorProtoBuildPartial.isInitialized()) {
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) enumValueDescriptorProtoBuildPartial);
            }
            this.index = -1;
            this.proto = enumValueDescriptorProtoBuildPartial;
            this.file = fileDescriptor;
            this.type = enumDescriptor;
            this.fullName = enumDescriptor.fullName + '.' + enumValueDescriptorProtoBuildPartial.getName();
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.proto.number_;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }

        public final String toString() {
            return this.proto.getName();
        }
    }

    public static final class FieldDescriptor extends GenericDescriptor implements Comparable<FieldDescriptor>, FieldSet.FieldDescriptorLite<FieldDescriptor> {
        private static final WireFormat.FieldType[] table = WireFormat.FieldType.values();
        public final OneofDescriptor containingOneof;
        public Descriptor containingType;
        public Object defaultValue;
        public EnumDescriptor enumType;
        public final Descriptor extensionScope;
        public final FileDescriptor file;
        public final String fullName;
        public final int index;
        public final boolean isProto3Optional;
        public Descriptor messageType;
        public DescriptorProtos.FieldDescriptorProto proto;
        public Type type;

        public enum JavaType {
            INT(0),
            LONG(0L),
            FLOAT(Float.valueOf(0.0f)),
            DOUBLE(Double.valueOf(0.0d)),
            BOOLEAN(Boolean.FALSE),
            STRING(""),
            BYTE_STRING(ByteString.EMPTY),
            ENUM(null),
            MESSAGE(null);

            private final Object defaultDefault;

            JavaType(Object obj) {
                this.defaultDefault = obj;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        public static final class Type {
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type BOOL;
            public static final Type BYTES;
            public static final Type DOUBLE;
            public static final Type ENUM;
            public static final Type FIXED32;
            public static final Type FIXED64;
            public static final Type FLOAT;
            public static final Type GROUP;
            public static final Type INT32;
            public static final Type INT64;
            public static final Type MESSAGE;
            public static final Type SFIXED32;
            public static final Type SFIXED64;
            public static final Type SINT32;
            public static final Type SINT64;
            public static final Type STRING;
            public static final Type UINT32;
            public static final Type UINT64;
            private JavaType javaType;

            static {
                Type type = new Type("DOUBLE", 0, JavaType.DOUBLE);
                DOUBLE = type;
                Type type2 = new Type("FLOAT", 1, JavaType.FLOAT);
                FLOAT = type2;
                JavaType javaType = JavaType.LONG;
                Type type3 = new Type("INT64", 2, javaType);
                INT64 = type3;
                Type type4 = new Type("UINT64", 3, javaType);
                UINT64 = type4;
                JavaType javaType2 = JavaType.INT;
                Type type5 = new Type("INT32", 4, javaType2);
                INT32 = type5;
                Type type6 = new Type("FIXED64", 5, javaType);
                FIXED64 = type6;
                Type type7 = new Type("FIXED32", 6, javaType2);
                FIXED32 = type7;
                Type type8 = new Type("BOOL", 7, JavaType.BOOLEAN);
                BOOL = type8;
                Type type9 = new Type("STRING", 8, JavaType.STRING);
                STRING = type9;
                JavaType javaType3 = JavaType.MESSAGE;
                Type type10 = new Type(OfferGroupMetricKeys.SCHEDULE_OFFER_TYPE_GROUP, 9, javaType3);
                GROUP = type10;
                Type type11 = new Type("MESSAGE", 10, javaType3);
                MESSAGE = type11;
                Type type12 = new Type("BYTES", 11, JavaType.BYTE_STRING);
                BYTES = type12;
                Type type13 = new Type("UINT32", 12, javaType2);
                UINT32 = type13;
                Type type14 = new Type("ENUM", 13, JavaType.ENUM);
                ENUM = type14;
                Type type15 = new Type("SFIXED32", 14, javaType2);
                SFIXED32 = type15;
                Type type16 = new Type("SFIXED64", 15, javaType);
                SFIXED64 = type16;
                Type type17 = new Type("SINT32", 16, javaType2);
                SINT32 = type17;
                Type type18 = new Type("SINT64", 17, javaType);
                SINT64 = type18;
                $VALUES = new Type[]{type, type2, type3, type4, type5, type6, type7, type8, type9, type10, type11, type12, type13, type14, type15, type16, type17, type18};
            }

            private Type(String str, int i2, JavaType javaType) {
                super(str, i2);
                this.javaType = javaType;
            }

            public static Type valueOf(DescriptorProtos.FieldDescriptorProto.Type type) {
                return values()[type.getNumber() - 1];
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            public JavaType getJavaType() {
                return this.javaType;
            }

            public DescriptorProtos.FieldDescriptorProto.Type toProto() {
                return DescriptorProtos.FieldDescriptorProto.Type.forNumber(ordinal() + 1);
            }
        }

        static {
            if (Type.values().length != DescriptorProtos.FieldDescriptorProto.Type.values().length) {
                throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
            }
        }

        public FieldDescriptor(DescriptorProtos.FieldDescriptorProto fieldDescriptorProto, FileDescriptor fileDescriptor, Descriptor descriptor, int i2, boolean z2) throws DescriptorValidationException {
            super(0);
            this.index = i2;
            this.proto = fieldDescriptorProto;
            this.fullName = Descriptors.computeFullName(fileDescriptor, descriptor, fieldDescriptorProto.getName());
            this.file = fileDescriptor;
            if (fieldDescriptorProto.hasJsonName()) {
                fieldDescriptorProto.getJsonName();
            } else {
                fieldNameToJsonName(fieldDescriptorProto.getName());
            }
            if (fieldDescriptorProto.hasType()) {
                DescriptorProtos.FieldDescriptorProto.Type typeValueOf = DescriptorProtos.FieldDescriptorProto.Type.valueOf(fieldDescriptorProto.type_);
                this.type = Type.valueOf(typeValueOf == null ? DescriptorProtos.FieldDescriptorProto.Type.TYPE_DOUBLE : typeValueOf);
            }
            this.isProto3Optional = fieldDescriptorProto.proto3Optional_;
            if (this.proto.number_ <= 0) {
                throw new DescriptorValidationException(this, "Field numbers must be positive integers.");
            }
            if (z2) {
                if (!fieldDescriptorProto.hasExtendee()) {
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee not set for extension field.");
                }
                this.containingType = null;
                if (descriptor != null) {
                    this.extensionScope = descriptor;
                } else {
                    this.extensionScope = null;
                }
                if (fieldDescriptorProto.hasOneofIndex()) {
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.oneof_index set for extension field.");
                }
                this.containingOneof = null;
            } else {
                if (fieldDescriptorProto.hasExtendee()) {
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee set for non-extension field.");
                }
                this.containingType = descriptor;
                if (fieldDescriptorProto.hasOneofIndex()) {
                    int i3 = fieldDescriptorProto.oneofIndex_;
                    if (i3 < 0 || i3 >= descriptor.proto.oneofDecl_.size()) {
                        throw new DescriptorValidationException(this, "FieldDescriptorProto.oneof_index is out of range for type ".concat(descriptor.proto.getName()));
                    }
                    OneofDescriptor oneofDescriptor = (OneofDescriptor) Collections.unmodifiableList(Arrays.asList(descriptor.oneofs)).get(fieldDescriptorProto.oneofIndex_);
                    this.containingOneof = oneofDescriptor;
                    OneofDescriptor.access$2008(oneofDescriptor);
                } else {
                    this.containingOneof = null;
                }
                this.extensionScope = null;
            }
            fileDescriptor.pool.addSymbol(this);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void access$1000(FieldDescriptor fieldDescriptor) throws DescriptorValidationException {
            FileDescriptor fileDescriptor = fieldDescriptor.file;
            if (fieldDescriptor.proto.hasExtendee()) {
                GenericDescriptor genericDescriptorLookupSymbol = fileDescriptor.pool.lookupSymbol(fieldDescriptor.proto.getExtendee(), fieldDescriptor, DescriptorPool.SearchFilter.TYPES_ONLY);
                if (!(genericDescriptorLookupSymbol instanceof Descriptor)) {
                    throw new DescriptorValidationException(fieldDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + fieldDescriptor.proto.getExtendee() + "\" is not a message type.");
                }
                Descriptor descriptor = (Descriptor) genericDescriptorLookupSymbol;
                fieldDescriptor.containingType = descriptor;
                if (!descriptor.isExtensionNumber(fieldDescriptor.proto.number_)) {
                    StringBuilder sb = new StringBuilder(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                    sb.append(fieldDescriptor.containingType.fullName);
                    sb.append("\" does not declare ");
                    throw new DescriptorValidationException(fieldDescriptor, ExifInterface$$ExternalSyntheticOutline0.m(" as an extension number.", fieldDescriptor.proto.number_, sb));
                }
            }
            if (fieldDescriptor.proto.hasTypeName()) {
                GenericDescriptor genericDescriptorLookupSymbol2 = fileDescriptor.pool.lookupSymbol(fieldDescriptor.proto.getTypeName(), fieldDescriptor, DescriptorPool.SearchFilter.TYPES_ONLY);
                if (!fieldDescriptor.proto.hasType()) {
                    if (genericDescriptorLookupSymbol2 instanceof Descriptor) {
                        fieldDescriptor.type = Type.MESSAGE;
                    } else {
                        if (!(genericDescriptorLookupSymbol2 instanceof EnumDescriptor)) {
                            throw new DescriptorValidationException(fieldDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + fieldDescriptor.proto.getTypeName() + "\" is not a type.");
                        }
                        fieldDescriptor.type = Type.ENUM;
                    }
                }
                if (fieldDescriptor.type.getJavaType() == JavaType.MESSAGE) {
                    if (!(genericDescriptorLookupSymbol2 instanceof Descriptor)) {
                        throw new DescriptorValidationException(fieldDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + fieldDescriptor.proto.getTypeName() + "\" is not a message type.");
                    }
                    fieldDescriptor.messageType = (Descriptor) genericDescriptorLookupSymbol2;
                    if (fieldDescriptor.proto.hasDefaultValue()) {
                        throw new DescriptorValidationException(fieldDescriptor, "Messages can't have default values.");
                    }
                } else {
                    if (fieldDescriptor.type.getJavaType() != JavaType.ENUM) {
                        throw new DescriptorValidationException(fieldDescriptor, "Field with primitive type has type_name.");
                    }
                    if (!(genericDescriptorLookupSymbol2 instanceof EnumDescriptor)) {
                        throw new DescriptorValidationException(fieldDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + fieldDescriptor.proto.getTypeName() + "\" is not an enum type.");
                    }
                    fieldDescriptor.enumType = (EnumDescriptor) genericDescriptorLookupSymbol2;
                }
            } else if (fieldDescriptor.type.getJavaType() == JavaType.MESSAGE || fieldDescriptor.type.getJavaType() == JavaType.ENUM) {
                throw new DescriptorValidationException(fieldDescriptor, "Field with message or enum type missing type_name.");
            }
            if (fieldDescriptor.proto.getOptions().packed_ && !fieldDescriptor.isPackable()) {
                throw new DescriptorValidationException(fieldDescriptor, "[packed = true] can only be specified for repeated primitive fields.");
            }
            if (fieldDescriptor.proto.hasDefaultValue()) {
                if (fieldDescriptor.isRepeated()) {
                    throw new DescriptorValidationException(fieldDescriptor, "Repeated fields cannot have default values.");
                }
                try {
                    switch (AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[fieldDescriptor.type.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            fieldDescriptor.defaultValue = Integer.valueOf(TextFormat.parseInt32(fieldDescriptor.proto.getDefaultValue()));
                            break;
                        case 4:
                        case 5:
                            fieldDescriptor.defaultValue = Integer.valueOf(TextFormat.parseUInt32(fieldDescriptor.proto.getDefaultValue()));
                            break;
                        case 6:
                        case 7:
                        case 8:
                            fieldDescriptor.defaultValue = Long.valueOf(TextFormat.parseInt64(fieldDescriptor.proto.getDefaultValue()));
                            break;
                        case 9:
                        case 10:
                            fieldDescriptor.defaultValue = Long.valueOf(TextFormat.parseUInt64(fieldDescriptor.proto.getDefaultValue()));
                            break;
                        case 11:
                            if (fieldDescriptor.proto.getDefaultValue().equals("inf")) {
                                fieldDescriptor.defaultValue = Float.valueOf(Float.POSITIVE_INFINITY);
                            } else if (fieldDescriptor.proto.getDefaultValue().equals("-inf")) {
                                fieldDescriptor.defaultValue = Float.valueOf(Float.NEGATIVE_INFINITY);
                            } else if (!fieldDescriptor.proto.getDefaultValue().equals("nan")) {
                                fieldDescriptor.defaultValue = Float.valueOf(fieldDescriptor.proto.getDefaultValue());
                            } else {
                                fieldDescriptor.defaultValue = Float.valueOf(Float.NaN);
                            }
                            break;
                        case 12:
                            if (fieldDescriptor.proto.getDefaultValue().equals("inf")) {
                                fieldDescriptor.defaultValue = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (fieldDescriptor.proto.getDefaultValue().equals("-inf")) {
                                fieldDescriptor.defaultValue = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else if (!fieldDescriptor.proto.getDefaultValue().equals("nan")) {
                                fieldDescriptor.defaultValue = Double.valueOf(fieldDescriptor.proto.getDefaultValue());
                            } else {
                                fieldDescriptor.defaultValue = Double.valueOf(Double.NaN);
                            }
                            break;
                        case 13:
                            fieldDescriptor.defaultValue = Boolean.valueOf(fieldDescriptor.proto.getDefaultValue());
                            break;
                        case 14:
                            fieldDescriptor.defaultValue = fieldDescriptor.proto.getDefaultValue();
                            break;
                        case 15:
                            try {
                                fieldDescriptor.defaultValue = TextFormat.unescapeBytes(fieldDescriptor.proto.getDefaultValue());
                            } catch (TextFormat.InvalidEscapeSequenceException e2) {
                                DescriptorValidationException descriptorValidationException = new DescriptorValidationException(fieldDescriptor, "Couldn't parse default value: " + e2.getMessage());
                                descriptorValidationException.initCause(e2);
                                throw descriptorValidationException;
                            }
                            break;
                        case 16:
                            EnumValueDescriptor enumValueDescriptorFindValueByName = fieldDescriptor.enumType.findValueByName(fieldDescriptor.proto.getDefaultValue());
                            fieldDescriptor.defaultValue = enumValueDescriptorFindValueByName;
                            if (enumValueDescriptorFindValueByName == null) {
                                throw new DescriptorValidationException(fieldDescriptor, "Unknown enum default value: \"" + fieldDescriptor.proto.getDefaultValue() + '\"');
                            }
                            break;
                            break;
                        case 17:
                        case 18:
                            throw new DescriptorValidationException(fieldDescriptor, "Message type had default value.");
                    }
                } catch (NumberFormatException e3) {
                    DescriptorValidationException descriptorValidationException2 = new DescriptorValidationException(fieldDescriptor, "Could not parse default value: \"" + fieldDescriptor.proto.getDefaultValue() + '\"');
                    descriptorValidationException2.initCause(e3);
                    throw descriptorValidationException2;
                }
            } else if (fieldDescriptor.isRepeated()) {
                fieldDescriptor.defaultValue = Collections.EMPTY_LIST;
            } else {
                int i2 = AnonymousClass1.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[fieldDescriptor.type.getJavaType().ordinal()];
                if (i2 == 1) {
                    fieldDescriptor.defaultValue = fieldDescriptor.enumType.getValues().get(0);
                } else if (i2 != 2) {
                    fieldDescriptor.defaultValue = fieldDescriptor.type.getJavaType().defaultDefault;
                } else {
                    fieldDescriptor.defaultValue = null;
                }
            }
            if (!fieldDescriptor.proto.hasExtendee()) {
                DescriptorPool descriptorPool = fileDescriptor.pool;
                descriptorPool.getClass();
                DescriptorPool.DescriptorIntPair descriptorIntPair = new DescriptorPool.DescriptorIntPair(fieldDescriptor.containingType, fieldDescriptor.proto.number_);
                HashMap map = descriptorPool.fieldsByNumber;
                FieldDescriptor fieldDescriptor2 = (FieldDescriptor) map.put(descriptorIntPair, fieldDescriptor);
                if (fieldDescriptor2 != null) {
                    map.put(descriptorIntPair, fieldDescriptor2);
                    throw new DescriptorValidationException(fieldDescriptor, "Field number " + fieldDescriptor.proto.number_ + " has already been used in \"" + fieldDescriptor.containingType.fullName + "\" by field \"" + fieldDescriptor2.proto.getName() + "\".");
                }
            }
            Descriptor descriptor2 = fieldDescriptor.containingType;
            if (descriptor2 == null || !descriptor2.proto.getOptions().messageSetWireFormat_) {
                return;
            }
            if (!fieldDescriptor.proto.hasExtendee()) {
                throw new DescriptorValidationException(fieldDescriptor, "MessageSets cannot have fields, only extensions.");
            }
            if (!fieldDescriptor.isOptional() || fieldDescriptor.type != Type.MESSAGE) {
                throw new DescriptorValidationException(fieldDescriptor, "Extensions of MessageSets must be optional messages.");
            }
        }

        private static String fieldNameToJsonName(String str) {
            int length = str.length();
            StringBuilder sb = new StringBuilder(length);
            boolean z2 = false;
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == '_') {
                    z2 = true;
                } else if (z2) {
                    if ('a' <= cCharAt && cCharAt <= 'z') {
                        cCharAt = (char) (cCharAt - ' ');
                    }
                    sb.append(cCharAt);
                    z2 = false;
                } else {
                    sb.append(cCharAt);
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Comparable
        public final int compareTo(FieldDescriptor fieldDescriptor) {
            FieldDescriptor fieldDescriptor2 = fieldDescriptor;
            if (fieldDescriptor2.containingType == this.containingType) {
                return this.proto.number_ - fieldDescriptor2.proto.number_;
            }
            throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
        }

        public final Object getDefaultValue() {
            if (this.type.getJavaType() != JavaType.MESSAGE) {
                return this.defaultValue;
            }
            throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
        }

        public final EnumDescriptor getEnumType() {
            if (this.type.getJavaType() == JavaType.ENUM) {
                return this.enumType;
            }
            throw new UnsupportedOperationException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("This field is not of enum type. (", this.fullName, CrashDetailKeys.CLOSED_PARENTHESIS));
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public final WireFormat.JavaType getLiteJavaType() {
            return getLiteType().getJavaType();
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public final WireFormat.FieldType getLiteType() {
            return table[this.type.ordinal()];
        }

        public final Descriptor getMessageType() {
            if (this.type.getJavaType() == JavaType.MESSAGE) {
                return this.messageType;
            }
            throw new UnsupportedOperationException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("This field is not of message type. (", this.fullName, CrashDetailKeys.CLOSED_PARENTHESIS));
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public final int getNumber() {
            return this.proto.number_;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public final MessageLite.Builder internalMergeFrom(MessageLite.Builder builder, MessageLite messageLite) {
            return ((Message.Builder) builder).mergeFrom((Message) messageLite);
        }

        public final boolean isMapField() {
            return this.type == Type.MESSAGE && isRepeated() && getMessageType().proto.getOptions().mapEntry_;
        }

        public final boolean isOptional() {
            DescriptorProtos.FieldDescriptorProto.Label labelValueOf = DescriptorProtos.FieldDescriptorProto.Label.valueOf(this.proto.label_);
            if (labelValueOf == null) {
                labelValueOf = DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
            }
            return labelValueOf == DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
        }

        public final boolean isPackable() {
            return isRepeated() && getLiteType().isPackable();
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public final boolean isPacked() {
            if (!isPackable()) {
                return false;
            }
            if (this.file.getSyntax() == FileDescriptor.Syntax.PROTO2) {
                return this.proto.getOptions().packed_;
            }
            return !this.proto.getOptions().hasPacked() || this.proto.getOptions().packed_;
        }

        @Override // com.google.protobuf.FieldSet.FieldDescriptorLite
        public final boolean isRepeated() {
            DescriptorProtos.FieldDescriptorProto.Label labelValueOf = DescriptorProtos.FieldDescriptorProto.Label.valueOf(this.proto.label_);
            if (labelValueOf == null) {
                labelValueOf = DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
            }
            return labelValueOf == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED;
        }

        public final boolean isRequired() {
            DescriptorProtos.FieldDescriptorProto.Label labelValueOf = DescriptorProtos.FieldDescriptorProto.Label.valueOf(this.proto.label_);
            if (labelValueOf == null) {
                labelValueOf = DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
            }
            return labelValueOf == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED;
        }

        public final boolean needsUtf8Check() {
            if (this.type != Type.STRING) {
                return false;
            }
            if (this.containingType.proto.getOptions().mapEntry_) {
                return true;
            }
            FileDescriptor fileDescriptor = this.file;
            if (fileDescriptor.getSyntax() == FileDescriptor.Syntax.PROTO3) {
                return true;
            }
            return fileDescriptor.proto.getOptions().javaStringCheckUtf8_;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }

        public final String toString() {
            return this.fullName;
        }
    }

    public static final class FileDescriptor extends GenericDescriptor {
        public final EnumDescriptor[] enumTypes;
        public final FieldDescriptor[] extensions;
        public final Descriptor[] messageTypes;
        public final DescriptorPool pool;
        public DescriptorProtos.FileDescriptorProto proto;
        public final FileDescriptor[] publicDependencies;
        public final ServiceDescriptor[] services;

        @Deprecated
        public interface InternalDescriptorAssigner {
            ExtensionRegistry assignDescriptors(FileDescriptor fileDescriptor);
        }

        public enum Syntax {
            UNKNOWN("unknown"),
            PROTO2("proto2"),
            PROTO3("proto3");

            private final String name;

            Syntax(String str) {
                this.name = str;
            }
        }

        public FileDescriptor(DescriptorProtos.FileDescriptorProto fileDescriptorProto, FileDescriptor[] fileDescriptorArr, DescriptorPool descriptorPool, boolean z2) throws DescriptorValidationException {
            super(0);
            this.pool = descriptorPool;
            this.proto = fileDescriptorProto;
            HashMap map = new HashMap();
            for (FileDescriptor fileDescriptor : fileDescriptorArr) {
                map.put(fileDescriptor.proto.getName(), fileDescriptor);
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < fileDescriptorProto.publicDependency_.size(); i2++) {
                int i3 = ((IntArrayList) fileDescriptorProto.publicDependency_).getInt(i2);
                if (i3 < 0 || i3 >= fileDescriptorProto.dependency_.size()) {
                    throw new DescriptorValidationException(this, "Invalid public dependency index.");
                }
                String str = fileDescriptorProto.dependency_.get(i3);
                FileDescriptor fileDescriptor2 = (FileDescriptor) map.get(str);
                if (fileDescriptor2 != null) {
                    arrayList.add(fileDescriptor2);
                } else if (!z2) {
                    throw new DescriptorValidationException(this, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Invalid public dependency: ", str));
                }
            }
            FileDescriptor[] fileDescriptorArr2 = new FileDescriptor[arrayList.size()];
            this.publicDependencies = fileDescriptorArr2;
            arrayList.toArray(fileDescriptorArr2);
            descriptorPool.addPackage(this, this.proto.getPackage());
            this.messageTypes = new Descriptor[fileDescriptorProto.messageType_.size()];
            for (int i4 = 0; i4 < fileDescriptorProto.messageType_.size(); i4++) {
                this.messageTypes[i4] = new Descriptor(fileDescriptorProto.messageType_.get(i4), this, null);
            }
            this.enumTypes = new EnumDescriptor[fileDescriptorProto.enumType_.size()];
            for (int i5 = 0; i5 < fileDescriptorProto.enumType_.size(); i5++) {
                this.enumTypes[i5] = new EnumDescriptor(fileDescriptorProto.enumType_.get(i5), this, null);
            }
            this.services = new ServiceDescriptor[fileDescriptorProto.service_.size()];
            for (int i6 = 0; i6 < fileDescriptorProto.service_.size(); i6++) {
                this.services[i6] = new ServiceDescriptor(fileDescriptorProto.service_.get(i6), this);
            }
            this.extensions = new FieldDescriptor[fileDescriptorProto.extension_.size()];
            for (int i7 = 0; i7 < fileDescriptorProto.extension_.size(); i7++) {
                this.extensions[i7] = new FieldDescriptor(fileDescriptorProto.extension_.get(i7), this, null, i7, true);
            }
        }

        public FileDescriptor(String str, Descriptor descriptor) throws DescriptorValidationException {
            super(0);
            DescriptorPool descriptorPool = new DescriptorPool(new FileDescriptor[0], true);
            this.pool = descriptorPool;
            DescriptorProtos.FileDescriptorProto.Builder builderNewBuilder = DescriptorProtos.FileDescriptorProto.newBuilder();
            String str2 = descriptor.fullName + ".placeholder.proto";
            builderNewBuilder.getClass();
            str2.getClass();
            builderNewBuilder.bitField0_ = 1 | builderNewBuilder.bitField0_;
            builderNewBuilder.name_ = str2;
            builderNewBuilder.onChanged();
            str.getClass();
            builderNewBuilder.bitField0_ |= 2;
            builderNewBuilder.package_ = str;
            builderNewBuilder.onChanged();
            DescriptorProtos.DescriptorProto descriptorProto = descriptor.proto;
            RepeatedFieldBuilderV3<DescriptorProtos.DescriptorProto, DescriptorProtos.DescriptorProto.Builder, Object> repeatedFieldBuilderV3 = builderNewBuilder.messageTypeBuilder_;
            if (repeatedFieldBuilderV3 == null) {
                descriptorProto.getClass();
                if ((builderNewBuilder.bitField0_ & 32) == 0) {
                    builderNewBuilder.messageType_ = new ArrayList(builderNewBuilder.messageType_);
                    builderNewBuilder.bitField0_ |= 32;
                }
                builderNewBuilder.messageType_.add(descriptorProto);
                builderNewBuilder.onChanged();
            } else {
                repeatedFieldBuilderV3.addMessage(descriptorProto);
            }
            DescriptorProtos.FileDescriptorProto fileDescriptorProtoBuildPartial = builderNewBuilder.buildPartial();
            if (!fileDescriptorProtoBuildPartial.isInitialized()) {
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) fileDescriptorProtoBuildPartial);
            }
            this.proto = fileDescriptorProtoBuildPartial;
            this.publicDependencies = new FileDescriptor[0];
            this.messageTypes = new Descriptor[]{descriptor};
            this.enumTypes = new EnumDescriptor[0];
            this.services = new ServiceDescriptor[0];
            this.extensions = new FieldDescriptor[0];
            descriptorPool.addPackage(this, str);
            descriptorPool.addSymbol(descriptor);
        }

        public static FileDescriptor buildFrom(DescriptorProtos.FileDescriptorProto fileDescriptorProto, FileDescriptor[] fileDescriptorArr) throws DescriptorValidationException {
            return buildFrom(fileDescriptorProto, fileDescriptorArr, false);
        }

        public static FileDescriptor buildFrom(DescriptorProtos.FileDescriptorProto fileDescriptorProto, FileDescriptor[] fileDescriptorArr, boolean z2) throws DescriptorValidationException {
            FileDescriptor fileDescriptor = new FileDescriptor(fileDescriptorProto, fileDescriptorArr, new DescriptorPool(fileDescriptorArr, z2), z2);
            for (Descriptor descriptor : fileDescriptor.messageTypes) {
                descriptor.crossLink();
            }
            for (ServiceDescriptor serviceDescriptor : fileDescriptor.services) {
                ServiceDescriptor.access$900(serviceDescriptor);
            }
            for (FieldDescriptor fieldDescriptor : fileDescriptor.extensions) {
                FieldDescriptor.access$1000(fieldDescriptor);
            }
            return fileDescriptor;
        }

        private static FileDescriptor[] findDescriptors(Class<?> cls, String[] strArr, String[] strArr2) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                try {
                    arrayList.add((FileDescriptor) cls.getClassLoader().loadClass(strArr[i2]).getField("descriptor").get(null));
                } catch (Exception unused) {
                    Descriptors.logger.warning("Descriptors for \"" + strArr2[i2] + "\" can not be found.");
                }
            }
            return (FileDescriptor[]) arrayList.toArray(new FileDescriptor[0]);
        }

        public static FileDescriptor internalBuildGeneratedFileFrom(String[] strArr, Class<?> cls, String[] strArr2, String[] strArr3) {
            return internalBuildGeneratedFileFrom(strArr, findDescriptors(cls, strArr2, strArr3));
        }

        public static FileDescriptor internalBuildGeneratedFileFrom(String[] strArr, FileDescriptor[] fileDescriptorArr) {
            try {
                DescriptorProtos.FileDescriptorProto from = DescriptorProtos.FileDescriptorProto.parseFrom(latin1Cat(strArr));
                try {
                    return buildFrom(from, fileDescriptorArr, true);
                } catch (DescriptorValidationException e2) {
                    throw new IllegalArgumentException("Invalid embedded descriptor for \"" + from.getName() + "\".", e2);
                }
            } catch (InvalidProtocolBufferException e3) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e3);
            }
        }

        @Deprecated
        public static void internalBuildGeneratedFileFrom(String[] strArr, Class<?> cls, String[] strArr2, String[] strArr3, InternalDescriptorAssigner internalDescriptorAssigner) {
            internalBuildGeneratedFileFrom(strArr, findDescriptors(cls, strArr2, strArr3), internalDescriptorAssigner);
        }

        @Deprecated
        public static void internalBuildGeneratedFileFrom(String[] strArr, FileDescriptor[] fileDescriptorArr, InternalDescriptorAssigner internalDescriptorAssigner) {
            byte[] bArrLatin1Cat = latin1Cat(strArr);
            try {
                DescriptorProtos.FileDescriptorProto from = DescriptorProtos.FileDescriptorProto.parseFrom(bArrLatin1Cat);
                try {
                    FileDescriptor fileDescriptorBuildFrom = buildFrom(from, fileDescriptorArr, true);
                    ExtensionRegistry extensionRegistryAssignDescriptors = internalDescriptorAssigner.assignDescriptors(fileDescriptorBuildFrom);
                    if (extensionRegistryAssignDescriptors != null) {
                        try {
                            fileDescriptorBuildFrom.setProto(DescriptorProtos.FileDescriptorProto.parseFrom(bArrLatin1Cat, extensionRegistryAssignDescriptors));
                        } catch (InvalidProtocolBufferException e2) {
                            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e2);
                        }
                    }
                } catch (DescriptorValidationException e3) {
                    throw new IllegalArgumentException("Invalid embedded descriptor for \"" + from.getName() + "\".", e3);
                }
            } catch (InvalidProtocolBufferException e4) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e4);
            }
        }

        public static void internalUpdateFileDescriptor(FileDescriptor fileDescriptor, ExtensionRegistry extensionRegistry) {
            try {
                fileDescriptor.setProto(DescriptorProtos.FileDescriptorProto.parseFrom(fileDescriptor.proto.toByteString(), extensionRegistry));
            } catch (InvalidProtocolBufferException e2) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e2);
            }
        }

        private static byte[] latin1Cat(String[] strArr) {
            if (strArr.length == 1) {
                return strArr[0].getBytes(Internal.ISO_8859_1);
            }
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
            }
            return sb.toString().getBytes(Internal.ISO_8859_1);
        }

        public final List<EnumDescriptor> getEnumTypes() {
            return Collections.unmodifiableList(Arrays.asList(this.enumTypes));
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.proto.getName();
        }

        public final List<Descriptor> getMessageTypes() {
            return Collections.unmodifiableList(Arrays.asList(this.messageTypes));
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        public final Syntax getSyntax() {
            Syntax syntax = Syntax.PROTO3;
            return syntax.name.equals(this.proto.getSyntax()) ? syntax : Syntax.PROTO2;
        }

        public final void setProto(DescriptorProtos.FileDescriptorProto fileDescriptorProto) {
            this.proto = fileDescriptorProto;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                Descriptor[] descriptorArr = this.messageTypes;
                if (i3 >= descriptorArr.length) {
                    break;
                }
                descriptorArr[i3].setProto(fileDescriptorProto.messageType_.get(i3));
                i3++;
            }
            int i4 = 0;
            while (true) {
                EnumDescriptor[] enumDescriptorArr = this.enumTypes;
                if (i4 >= enumDescriptorArr.length) {
                    break;
                }
                EnumDescriptor.access$1200(enumDescriptorArr[i4], fileDescriptorProto.enumType_.get(i4));
                i4++;
            }
            int i5 = 0;
            while (true) {
                ServiceDescriptor[] serviceDescriptorArr = this.services;
                if (i5 >= serviceDescriptorArr.length) {
                    break;
                }
                ServiceDescriptor.access$1300(serviceDescriptorArr[i5], fileDescriptorProto.service_.get(i5));
                i5++;
            }
            while (true) {
                FieldDescriptor[] fieldDescriptorArr = this.extensions;
                if (i2 >= fieldDescriptorArr.length) {
                    return;
                }
                fieldDescriptorArr[i2].proto = fileDescriptorProto.extension_.get(i2);
                i2++;
            }
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }
    }

    public static abstract class GenericDescriptor {
        private GenericDescriptor() {
        }

        public /* synthetic */ GenericDescriptor(int i2) {
            this();
        }

        public abstract FileDescriptor getFile();

        public abstract String getFullName();

        public abstract String getName();

        public abstract Message toProto();
    }

    public static final class MethodDescriptor extends GenericDescriptor {
        public final FileDescriptor file;
        public final String fullName;
        public DescriptorProtos.MethodDescriptorProto proto;

        public MethodDescriptor(DescriptorProtos.MethodDescriptorProto methodDescriptorProto, FileDescriptor fileDescriptor, ServiceDescriptor serviceDescriptor) throws DescriptorValidationException {
            super(0);
            this.proto = methodDescriptorProto;
            this.file = fileDescriptor;
            this.fullName = serviceDescriptor.fullName + '.' + methodDescriptorProto.getName();
            fileDescriptor.pool.addSymbol(this);
        }

        public static void access$3000(MethodDescriptor methodDescriptor) throws DescriptorValidationException {
            FileDescriptor fileDescriptor = methodDescriptor.file;
            DescriptorPool descriptorPool = fileDescriptor.pool;
            String inputType = methodDescriptor.proto.getInputType();
            DescriptorPool.SearchFilter searchFilter = DescriptorPool.SearchFilter.TYPES_ONLY;
            if (!(descriptorPool.lookupSymbol(inputType, methodDescriptor, searchFilter) instanceof Descriptor)) {
                throw new DescriptorValidationException(methodDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + methodDescriptor.proto.getInputType() + "\" is not a message type.");
            }
            if (fileDescriptor.pool.lookupSymbol(methodDescriptor.proto.getOutputType(), methodDescriptor, searchFilter) instanceof Descriptor) {
                return;
            }
            throw new DescriptorValidationException(methodDescriptor, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR + methodDescriptor.proto.getOutputType() + "\" is not a message type.");
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }
    }

    public static final class OneofDescriptor extends GenericDescriptor {
        public final Descriptor containingType;
        public int fieldCount;
        public FieldDescriptor[] fields;
        public final FileDescriptor file;
        public final String fullName;
        public final int index;
        public DescriptorProtos.OneofDescriptorProto proto;

        public OneofDescriptor(DescriptorProtos.OneofDescriptorProto oneofDescriptorProto, FileDescriptor fileDescriptor, Descriptor descriptor, int i2) throws DescriptorValidationException {
            super(0);
            this.proto = oneofDescriptorProto;
            this.fullName = Descriptors.computeFullName(fileDescriptor, descriptor, oneofDescriptorProto.getName());
            this.file = fileDescriptor;
            this.index = i2;
            this.containingType = descriptor;
            this.fieldCount = 0;
        }

        public static /* synthetic */ int access$2008(OneofDescriptor oneofDescriptor) {
            int i2 = oneofDescriptor.fieldCount;
            oneofDescriptor.fieldCount = i2 + 1;
            return i2;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        public final boolean isSynthetic() {
            FieldDescriptor[] fieldDescriptorArr = this.fields;
            return fieldDescriptorArr.length == 1 && fieldDescriptorArr[0].isProto3Optional;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }
    }

    public static final class ServiceDescriptor extends GenericDescriptor {
        public final FileDescriptor file;
        public final String fullName;
        public final MethodDescriptor[] methods;
        public DescriptorProtos.ServiceDescriptorProto proto;

        /* JADX WARN: Illegal instructions before constructor call */
        public ServiceDescriptor(DescriptorProtos.ServiceDescriptorProto serviceDescriptorProto, FileDescriptor fileDescriptor) throws DescriptorValidationException {
            int i2 = 0;
            super(i2);
            this.proto = serviceDescriptorProto;
            this.fullName = Descriptors.computeFullName(fileDescriptor, null, serviceDescriptorProto.getName());
            this.file = fileDescriptor;
            this.methods = new MethodDescriptor[serviceDescriptorProto.method_.size()];
            while (i2 < serviceDescriptorProto.method_.size()) {
                this.methods[i2] = new MethodDescriptor(serviceDescriptorProto.method_.get(i2), fileDescriptor, this);
                i2++;
            }
            fileDescriptor.pool.addSymbol(this);
        }

        public static void access$1300(ServiceDescriptor serviceDescriptor, DescriptorProtos.ServiceDescriptorProto serviceDescriptorProto) {
            serviceDescriptor.proto = serviceDescriptorProto;
            int i2 = 0;
            while (true) {
                MethodDescriptor[] methodDescriptorArr = serviceDescriptor.methods;
                if (i2 >= methodDescriptorArr.length) {
                    return;
                }
                methodDescriptorArr[i2].proto = serviceDescriptorProto.method_.get(i2);
                i2++;
            }
        }

        public static void access$900(ServiceDescriptor serviceDescriptor) throws DescriptorValidationException {
            for (MethodDescriptor methodDescriptor : serviceDescriptor.methods) {
                MethodDescriptor.access$3000(methodDescriptor);
            }
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final FileDescriptor getFile() {
            return this.file;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getFullName() {
            return this.fullName;
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final String getName() {
            return this.proto.getName();
        }

        @Override // com.google.protobuf.Descriptors.GenericDescriptor
        public final Message toProto() {
            return this.proto;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String computeFullName(FileDescriptor fileDescriptor, Descriptor descriptor, String str) {
        if (descriptor == null) {
            String str2 = fileDescriptor.proto.getPackage();
            return !str2.isEmpty() ? MinervaWrapper$$ExternalSyntheticLambda3.m(str2, '.', str) : str;
        }
        return descriptor.fullName + '.' + str;
    }
}
