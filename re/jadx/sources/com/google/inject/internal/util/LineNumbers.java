package com.google.inject.internal.util;

import a.Z$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.facebook.imageutils.JfifUtil;
import com.google.common.base.Ascii;
import com.google.common.collect.Maps;
import com.google.inject.internal.asm.C$ClassVisitor;
import com.google.inject.internal.asm.C$Label;
import com.google.inject.internal.asm.C$MethodVisitor;
import com.google.inject.internal.util.LineNumbers;
import com.google.inject.internal.util.LineNumbers.LineNumberReader.LineNumberMethodVisitor;
import com.google.mlkit.common.MlKitException;
import e.V1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import net.sf.scuba.smartcards.ISO7816;
import org.bouncycastle.asn1.eac.EACTags;
import qrcode.color.Colors;

/* JADX INFO: loaded from: classes15.dex */
public final class LineNumbers {
    private static final int ASM_API_LEVEL = 589824;
    public String source;
    public final Class<?> type;
    public final HashMap lines = Maps.newHashMap();
    public int firstLine = Integer.MAX_VALUE;

    public class LineNumberReader extends C$ClassVisitor {
        public int line = -1;
        public String name;
        public String pendingMethod;

        public class LineNumberAnnotationVisitor extends V1 {
            @Override // e.V1
            public final V1 visitAnnotation() {
                return this;
            }

            @Override // e.V1
            public final V1 visitArray() {
                return this;
            }
        }

        public class LineNumberMethodVisitor extends C$MethodVisitor {
            public LineNumberMethodVisitor() {
            }

            public final void visitLineNumber(int i2, C$Label c$Label) {
                LineNumberReader lineNumberReader = LineNumberReader.this;
                LineNumbers lineNumbers = LineNumbers.this;
                if (i2 < lineNumbers.firstLine) {
                    lineNumbers.firstLine = i2;
                }
                lineNumberReader.line = i2;
                if (lineNumberReader.pendingMethod != null) {
                    lineNumbers.lines.put(lineNumberReader.pendingMethod, Integer.valueOf(i2));
                    lineNumberReader.pendingMethod = null;
                }
            }
        }

        public LineNumberReader() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.inject.internal.asm.$ClassReader] */
    public LineNumbers(Class<?> cls) throws IOException {
        final InputStream resourceAsStream;
        this.type = cls;
        if (cls.isArray()) {
            return;
        }
        try {
            resourceAsStream = cls.getResourceAsStream("/" + cls.getName().replace('.', '/') + ".class");
        } catch (IllegalStateException unused) {
            resourceAsStream = null;
        }
        if (resourceAsStream != null) {
            try {
                new Object(resourceAsStream) { // from class: com.google.inject.internal.asm.$ClassReader
                    static final int EXPAND_ASM_INSNS = 256;
                    public static final int EXPAND_FRAMES = 8;
                    private static final int INPUT_STREAM_DATA_CHUNK_SIZE = 4096;
                    private static final int MAX_BUFFER_SIZE = 1048576;
                    public static final int SKIP_CODE = 1;
                    public static final int SKIP_DEBUG = 2;
                    public static final int SKIP_FRAMES = 4;
                    public final int[] bootstrapMethodOffsets;
                    public final byte[] classFileBuffer;
                    public final C$ConstantDynamic[] constantDynamicValues;
                    public final String[] constantUtf8Values;
                    public final int[] cpInfoOffsets;
                    public final int header;
                    public final int maxStringLength;

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    {
                        byte[] stream = readStream(resourceAsStream, false);
                        int length = stream.length;
                        this.classFileBuffer = stream;
                        if (readShort(6) > 62) {
                            throw new IllegalArgumentException("Unsupported class file major version " + ((int) readShort(6)));
                        }
                        int unsignedShort = readUnsignedShort(8);
                        this.cpInfoOffsets = new int[unsignedShort];
                        this.constantUtf8Values = new String[unsignedShort];
                        int i2 = 10;
                        int i3 = 0;
                        boolean z2 = false;
                        boolean z3 = false;
                        int i4 = 1;
                        while (true) {
                            int unsignedShort2 = 4;
                            if (i4 >= unsignedShort) {
                                this.maxStringLength = i3;
                                this.header = i2;
                                int[] iArr = null;
                                this.constantDynamicValues = z2 ? new C$ConstantDynamic[unsignedShort] : null;
                                if (z3) {
                                    char[] cArr = new char[i3];
                                    int firstAttributeOffset = getFirstAttributeOffset();
                                    for (int unsignedShort3 = readUnsignedShort(firstAttributeOffset - 2); unsignedShort3 > 0; unsignedShort3--) {
                                        String utf8 = readUTF8(firstAttributeOffset, cArr);
                                        int i5 = readInt(firstAttributeOffset + 2);
                                        int i6 = firstAttributeOffset + 6;
                                        if ("BootstrapMethods".equals(utf8)) {
                                            int unsignedShort4 = readUnsignedShort(i6);
                                            int[] iArr2 = new int[unsignedShort4];
                                            int unsignedShort5 = firstAttributeOffset + 8;
                                            for (int i7 = 0; i7 < unsignedShort4; i7++) {
                                                iArr2[i7] = unsignedShort5;
                                                unsignedShort5 += (readUnsignedShort(unsignedShort5 + 2) * 2) + 4;
                                            }
                                            iArr = iArr2;
                                        } else {
                                            firstAttributeOffset = i6 + i5;
                                        }
                                    }
                                    throw new IllegalArgumentException();
                                }
                                this.bootstrapMethodOffsets = iArr;
                                return;
                            }
                            int i8 = i4 + 1;
                            int i9 = i2 + 1;
                            this.cpInfoOffsets[i4] = i9;
                            switch (stream[i2]) {
                                case 1:
                                    unsignedShort2 = readUnsignedShort(i9) + 3;
                                    if (unsignedShort2 > i3) {
                                        i3 = unsignedShort2;
                                    }
                                    i4 = i8;
                                    i2 += unsignedShort2;
                                    break;
                                case 2:
                                case 13:
                                case 14:
                                default:
                                    throw new IllegalArgumentException();
                                case 3:
                                case 4:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                    i4 = i8;
                                    unsignedShort2 = 5;
                                    i2 += unsignedShort2;
                                    break;
                                case 5:
                                case 6:
                                    i4 += 2;
                                    unsignedShort2 = 9;
                                    i2 += unsignedShort2;
                                    break;
                                case 7:
                                case 8:
                                case 16:
                                case 19:
                                case 20:
                                    i4 = i8;
                                    unsignedShort2 = 3;
                                    i2 += unsignedShort2;
                                    break;
                                case 15:
                                    i4 = i8;
                                    i2 += unsignedShort2;
                                    break;
                                case 17:
                                    z2 = true;
                                    z3 = true;
                                    i4 = i8;
                                    unsignedShort2 = 5;
                                    i2 += unsignedShort2;
                                    break;
                                case 18:
                                    z3 = true;
                                    i4 = i8;
                                    unsignedShort2 = 5;
                                    i2 += unsignedShort2;
                                    break;
                            }
                        }
                    }

                    private static int calculateBufferSize(InputStream inputStream) throws IOException {
                        int iAvailable = inputStream.available();
                        if (iAvailable < 256) {
                            return 4096;
                        }
                        return Math.min(iAvailable, 1048576);
                    }

                    public static C$Label createLabel(int i2, C$Label[] c$LabelArr) {
                        if (c$LabelArr[i2] == null) {
                            c$LabelArr[i2] = new C$Label();
                        }
                        C$Label c$Label = c$LabelArr[i2];
                        c$Label.flags = (short) (c$Label.flags & (-2));
                        return c$Label;
                    }

                    private static byte[] readStream(InputStream inputStream, boolean z2) throws IOException {
                        if (inputStream == null) {
                            throw new IOException("Class not found");
                        }
                        int iCalculateBufferSize = calculateBufferSize(inputStream);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[iCalculateBufferSize];
                                int i2 = 0;
                                while (true) {
                                    int i3 = inputStream.read(bArr, 0, iCalculateBufferSize);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i3);
                                    i2++;
                                }
                                byteArrayOutputStream.flush();
                                if (i2 == 1) {
                                    byteArrayOutputStream.close();
                                    if (z2) {
                                        inputStream.close();
                                    }
                                    return bArr;
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                if (z2) {
                                    inputStream.close();
                                }
                                return byteArray;
                            } catch (Throwable th) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable unused2) {
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            if (z2) {
                                inputStream.close();
                            }
                            throw th2;
                        }
                    }

                    public final void accept(LineNumbers.LineNumberReader lineNumberReader) {
                        int i2 = 0;
                        C$Attribute[] c$AttributeArr = new C$Attribute[0];
                        C$Context c$Context = new C$Context();
                        c$Context.attributePrototypes = c$AttributeArr;
                        c$Context.parsingOptions = 4;
                        char[] cArr = new char[this.maxStringLength];
                        c$Context.charBuffer = cArr;
                        int i3 = this.header;
                        readUnsignedShort(i3);
                        String stringish = readStringish(i3 + 2, cArr);
                        readStringish(i3 + 4, cArr);
                        int unsignedShort = readUnsignedShort(i3 + 6);
                        String[] strArr = new String[unsignedShort];
                        int i4 = i3 + 8;
                        for (int i5 = 0; i5 < unsignedShort; i5++) {
                            strArr[i5] = readStringish(i4, cArr);
                            i4 += 2;
                        }
                        int firstAttributeOffset = getFirstAttributeOffset();
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        int i13 = i4;
                        int i14 = firstAttributeOffset;
                        int unsignedShort2 = readUnsignedShort(firstAttributeOffset - 2);
                        C$Attribute c$Attribute = null;
                        String str = null;
                        String utf = null;
                        String stringish2 = null;
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            int i17 = i8;
                            int i18 = i7;
                            int i19 = i6;
                            int i20 = i16;
                            int i21 = i15;
                            int i22 = i2;
                            if (unsignedShort2 > 0) {
                                C$Context c$Context2 = c$Context;
                                String utf8 = readUTF8(i14, cArr);
                                int i23 = i14;
                                int i24 = readInt(i23 + 2);
                                String utf9 = str;
                                int i25 = i23 + 6;
                                if ("SourceFile".equals(utf8)) {
                                    utf9 = readUTF8(i25, cArr);
                                } else if ("InnerClasses".equals(utf8)) {
                                    i9 = i25;
                                } else {
                                    if ("EnclosingMethod".equals(utf8)) {
                                        i15 = i25;
                                        i8 = i17;
                                        i7 = i18;
                                        i6 = i19;
                                        i16 = i20;
                                        i2 = i22;
                                    } else if ("NestHost".equals(utf8)) {
                                        stringish2 = readStringish(i25, cArr);
                                    } else if ("NestMembers".equals(utf8)) {
                                        i12 = i25;
                                    } else if ("PermittedSubclasses".equals(utf8)) {
                                        i11 = i25;
                                    } else if ("Signature".equals(utf8)) {
                                        readUTF8(i25, cArr);
                                    } else if ("RuntimeVisibleAnnotations".equals(utf8)) {
                                        i16 = i25;
                                        i8 = i17;
                                        i7 = i18;
                                        i6 = i19;
                                        i15 = i21;
                                        i2 = i22;
                                    } else if ("RuntimeVisibleTypeAnnotations".equals(utf8)) {
                                        i7 = i25;
                                        i8 = i17;
                                        i6 = i19;
                                        i16 = i20;
                                        i15 = i21;
                                        i2 = i22;
                                    } else if (!"Deprecated".equals(utf8) && !"Synthetic".equals(utf8)) {
                                        if ("SourceDebugExtension".equals(utf8)) {
                                            if (i24 > this.classFileBuffer.length - i25) {
                                                throw new IllegalArgumentException();
                                            }
                                            utf = readUtf(i25, new char[i24], i24);
                                        } else if ("RuntimeInvisibleAnnotations".equals(utf8)) {
                                            i6 = i25;
                                            i8 = i17;
                                            i7 = i18;
                                            i16 = i20;
                                            i15 = i21;
                                            i2 = i22;
                                        } else if ("RuntimeInvisibleTypeAnnotations".equals(utf8)) {
                                            i8 = i25;
                                            i7 = i18;
                                            i6 = i19;
                                            i16 = i20;
                                            i15 = i21;
                                            i2 = i22;
                                        } else if ("Record".equals(utf8)) {
                                            i10 = i25;
                                        } else if ("Module".equals(utf8)) {
                                            i2 = i25;
                                            i8 = i17;
                                            i7 = i18;
                                            i6 = i19;
                                            i16 = i20;
                                            i15 = i21;
                                        } else if ("ModuleMainClass".equals(utf8)) {
                                            readStringish(i25, cArr);
                                        } else if (!"ModulePackages".equals(utf8) && !"BootstrapMethods".equals(utf8)) {
                                            C$Attribute attribute = readAttribute(c$AttributeArr, utf8, i25, i24);
                                            attribute.nextAttribute = c$Attribute;
                                            c$Attribute = attribute;
                                        }
                                    }
                                    i14 = i24 + i25;
                                    unsignedShort2--;
                                    c$Context = c$Context2;
                                    str = utf9;
                                }
                                i8 = i17;
                                i7 = i18;
                                i6 = i19;
                                i16 = i20;
                                i15 = i21;
                                i2 = i22;
                                i14 = i24 + i25;
                                unsignedShort2--;
                                c$Context = c$Context2;
                                str = utf9;
                            } else {
                                C$Context c$Context3 = c$Context;
                                String str2 = str;
                                int[] iArr = this.cpInfoOffsets;
                                readInt(iArr[1] - 7);
                                lineNumberReader.name = stringish;
                                if (str2 != null || utf != null) {
                                    LineNumbers.this.source = str2;
                                }
                                if (i22 != 0) {
                                    char[] cArr2 = c$Context3.charBuffer;
                                    readStringish(i22, cArr2);
                                    readUnsignedShort(i22 + 2);
                                    readUTF8(i22 + 4, cArr2);
                                    if (lineNumberReader.api < 393216) {
                                        throw new UnsupportedOperationException("Module requires ASM6");
                                    }
                                }
                                if (stringish2 != null && lineNumberReader.api < 458752) {
                                    throw new UnsupportedOperationException("NestHost requires ASM7");
                                }
                                if (i21 != 0) {
                                    readStringish(i21, cArr);
                                    int unsignedShort3 = readUnsignedShort(i21 + 2);
                                    if (unsignedShort3 != 0) {
                                        readUTF8(iArr[unsignedShort3], cArr);
                                    }
                                    if (unsignedShort3 != 0) {
                                        readUTF8(iArr[unsignedShort3] + 2, cArr);
                                    }
                                }
                                if (i20 != 0) {
                                    int unsignedShort4 = readUnsignedShort(i20);
                                    int elementValues = i20 + 2;
                                    while (true) {
                                        int i26 = unsignedShort4 - 1;
                                        if (unsignedShort4 <= 0) {
                                            break;
                                        }
                                        readUTF8(elementValues, cArr);
                                        elementValues = readElementValues(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), elementValues + 2, true, cArr);
                                        unsignedShort4 = i26;
                                    }
                                }
                                if (i19 != 0) {
                                    int unsignedShort5 = readUnsignedShort(i19);
                                    int elementValues2 = i19 + 2;
                                    while (true) {
                                        int i27 = unsignedShort5 - 1;
                                        if (unsignedShort5 <= 0) {
                                            break;
                                        }
                                        readUTF8(elementValues2, cArr);
                                        elementValues2 = readElementValues(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), elementValues2 + 2, true, cArr);
                                        unsignedShort5 = i27;
                                    }
                                }
                                if (i18 != 0) {
                                    int unsignedShort6 = readUnsignedShort(i18);
                                    int elementValues3 = i18 + 2;
                                    while (true) {
                                        int i28 = unsignedShort6 - 1;
                                        if (unsignedShort6 <= 0) {
                                            break;
                                        }
                                        int typeAnnotationTarget = readTypeAnnotationTarget(c$Context3, elementValues3);
                                        readUTF8(typeAnnotationTarget, cArr);
                                        lineNumberReader.visitTypeAnnotation();
                                        elementValues3 = readElementValues(null, typeAnnotationTarget + 2, true, cArr);
                                        unsignedShort6 = i28;
                                    }
                                }
                                if (i17 != 0) {
                                    int unsignedShort7 = readUnsignedShort(i17);
                                    int elementValues4 = i17 + 2;
                                    while (true) {
                                        int i29 = unsignedShort7 - 1;
                                        if (unsignedShort7 <= 0) {
                                            break;
                                        }
                                        int typeAnnotationTarget2 = readTypeAnnotationTarget(c$Context3, elementValues4);
                                        readUTF8(typeAnnotationTarget2, cArr);
                                        lineNumberReader.visitTypeAnnotation();
                                        elementValues4 = readElementValues(null, typeAnnotationTarget2 + 2, true, cArr);
                                        unsignedShort7 = i29;
                                    }
                                }
                                C$Attribute c$Attribute2 = null;
                                while (c$Attribute != null) {
                                    C$Attribute c$Attribute3 = c$Attribute.nextAttribute;
                                    c$Attribute.nextAttribute = null;
                                    c$Attribute = c$Attribute3;
                                }
                                if (i12 != 0) {
                                    int i30 = i12;
                                    int unsignedShort8 = readUnsignedShort(i30);
                                    int i31 = i30 + 2;
                                    while (true) {
                                        int i32 = unsignedShort8 - 1;
                                        if (unsignedShort8 <= 0) {
                                            break;
                                        }
                                        readStringish(i31, cArr);
                                        if (lineNumberReader.api < 458752) {
                                            throw new UnsupportedOperationException("NestMember requires ASM7");
                                        }
                                        i31 += 2;
                                        unsignedShort8 = i32;
                                    }
                                }
                                if (i11 != 0) {
                                    int i33 = i11;
                                    int unsignedShort9 = readUnsignedShort(i33);
                                    int i34 = i33 + 2;
                                    while (true) {
                                        int i35 = unsignedShort9 - 1;
                                        if (unsignedShort9 <= 0) {
                                            break;
                                        }
                                        readStringish(i34, cArr);
                                        if (lineNumberReader.api < 589824) {
                                            throw new UnsupportedOperationException("PermittedSubclasses requires ASM9");
                                        }
                                        i34 += 2;
                                        unsignedShort9 = i35;
                                    }
                                }
                                int i36 = i9;
                                if (i36 != 0) {
                                    int unsignedShort10 = readUnsignedShort(i36);
                                    int i37 = i36 + 2;
                                    while (true) {
                                        int i38 = unsignedShort10 - 1;
                                        if (unsignedShort10 <= 0) {
                                            break;
                                        }
                                        readStringish(i37, cArr);
                                        readStringish(i37 + 2, cArr);
                                        readUTF8(i37 + 4, cArr);
                                        readUnsignedShort(i37 + 6);
                                        i37 += 8;
                                        unsignedShort10 = i38;
                                    }
                                }
                                int i39 = i10;
                                if (i39 != 0) {
                                    int unsignedShort11 = readUnsignedShort(i39);
                                    int i40 = i39 + 2;
                                    while (true) {
                                        int i41 = unsignedShort11 - 1;
                                        if (unsignedShort11 <= 0) {
                                            break;
                                        }
                                        char[] cArr3 = c$Context3.charBuffer;
                                        readUTF8(i40, cArr3);
                                        readUTF8(i40 + 2, cArr3);
                                        int unsignedShort12 = readUnsignedShort(i40 + 4);
                                        i40 += 6;
                                        int i42 = unsignedShort12;
                                        C$Attribute c$Attribute4 = c$Attribute2;
                                        while (true) {
                                            int i43 = i42 - 1;
                                            if (i42 <= 0) {
                                                break;
                                            }
                                            String utf10 = readUTF8(i40, cArr3);
                                            int i44 = readInt(i40 + 2);
                                            int i45 = i40 + 6;
                                            if ("Signature".equals(utf10)) {
                                                readUTF8(i45, cArr3);
                                            } else {
                                                if (!"RuntimeVisibleAnnotations".equals(utf10) && !"RuntimeVisibleTypeAnnotations".equals(utf10) && !"RuntimeInvisibleAnnotations".equals(utf10) && !"RuntimeInvisibleTypeAnnotations".equals(utf10)) {
                                                    C$Attribute attribute2 = readAttribute(c$Context3.attributePrototypes, utf10, i45, i44);
                                                    attribute2.nextAttribute = c$Attribute4;
                                                    c$Attribute4 = attribute2;
                                                }
                                                i40 = i45 + i44;
                                                i42 = i43;
                                                cArr3 = cArr3;
                                            }
                                            i40 = i45 + i44;
                                            i42 = i43;
                                            cArr3 = cArr3;
                                        }
                                        if (lineNumberReader.api < 524288) {
                                            throw new UnsupportedOperationException("Record requires ASM8");
                                        }
                                        unsignedShort11 = i41;
                                        c$Attribute2 = null;
                                    }
                                }
                                int unsignedShort13 = readUnsignedShort(i13);
                                int i46 = i13 + 2;
                                while (true) {
                                    int i47 = unsignedShort13 - 1;
                                    if (unsignedShort13 <= 0) {
                                        break;
                                    }
                                    char[] cArr4 = c$Context3.charBuffer;
                                    readUnsignedShort(i46);
                                    readUTF8(i46 + 2, cArr4);
                                    readUTF8(i46 + 4, cArr4);
                                    int unsignedShort14 = readUnsignedShort(i46 + 6);
                                    i46 += 8;
                                    int i48 = unsignedShort14;
                                    C$Attribute c$Attribute5 = null;
                                    while (true) {
                                        int i49 = i48 - 1;
                                        if (i48 > 0) {
                                            String utf11 = readUTF8(i46, cArr4);
                                            int i50 = i46;
                                            int i51 = readInt(i50 + 2);
                                            int i52 = i47;
                                            int i53 = i50 + 6;
                                            if ("ConstantValue".equals(utf11)) {
                                                int unsignedShort15 = readUnsignedShort(i53);
                                                if (unsignedShort15 != 0) {
                                                    readConst(unsignedShort15, cArr4);
                                                }
                                            } else if ("Signature".equals(utf11)) {
                                                readUTF8(i53, cArr4);
                                            } else if (!"Deprecated".equals(utf11) && !"Synthetic".equals(utf11) && !"RuntimeVisibleAnnotations".equals(utf11) && !"RuntimeVisibleTypeAnnotations".equals(utf11) && !"RuntimeInvisibleAnnotations".equals(utf11) && !"RuntimeInvisibleTypeAnnotations".equals(utf11)) {
                                                C$Attribute attribute3 = readAttribute(c$Context3.attributePrototypes, utf11, i53, i51);
                                                attribute3.nextAttribute = c$Attribute5;
                                                c$Attribute5 = attribute3;
                                            }
                                            i46 = i51 + i53;
                                            i47 = i52;
                                            i48 = i49;
                                        }
                                    }
                                    unsignedShort13 = i47;
                                }
                                int unsignedShort16 = readUnsignedShort(i46);
                                int method = i46 + 2;
                                while (true) {
                                    int i54 = unsignedShort16 - 1;
                                    if (unsignedShort16 <= 0) {
                                        return;
                                    }
                                    method = readMethod(lineNumberReader, c$Context3, method);
                                    unsignedShort16 = i54;
                                }
                            }
                        }
                    }

                    public final int getFirstAttributeOffset() {
                        int i2 = this.header;
                        int unsignedShort = (readUnsignedShort(i2 + 6) * 2) + i2 + 8;
                        int unsignedShort2 = readUnsignedShort(unsignedShort);
                        int i3 = unsignedShort + 2;
                        while (true) {
                            int i4 = unsignedShort2 - 1;
                            if (unsignedShort2 <= 0) {
                                break;
                            }
                            int unsignedShort3 = readUnsignedShort(i3 + 6);
                            i3 += 8;
                            while (true) {
                                int i5 = unsignedShort3 - 1;
                                if (unsignedShort3 > 0) {
                                    i3 += readInt(i3 + 2) + 6;
                                    unsignedShort3 = i5;
                                }
                            }
                            unsignedShort2 = i4;
                        }
                        int unsignedShort4 = readUnsignedShort(i3);
                        int i6 = i3 + 2;
                        while (true) {
                            int i7 = unsignedShort4 - 1;
                            if (unsignedShort4 <= 0) {
                                return i6 + 2;
                            }
                            int unsignedShort5 = readUnsignedShort(i6 + 6);
                            i6 += 8;
                            while (true) {
                                int i8 = unsignedShort5 - 1;
                                if (unsignedShort5 > 0) {
                                    i6 += readInt(i6 + 2) + 6;
                                    unsignedShort5 = i8;
                                }
                            }
                            unsignedShort4 = i7;
                        }
                    }

                    public final int getTypeAnnotationBytecodeOffset(int[] iArr, int i2) {
                        if (iArr == null || i2 >= iArr.length || readByte(iArr[i2]) < 67) {
                            return -1;
                        }
                        return readUnsignedShort(iArr[i2] + 1);
                    }

                    public final C$Attribute readAttribute(C$Attribute[] c$AttributeArr, String str, int i2, int i3) {
                        int length = c$AttributeArr.length;
                        int i4 = 0;
                        while (true) {
                            byte[] bArr = this.classFileBuffer;
                            if (i4 >= length) {
                                C$Attribute c$Attribute = new C$Attribute(str);
                                System.arraycopy(bArr, i2, new byte[i3], 0, i3);
                                return c$Attribute;
                            }
                            C$Attribute c$Attribute2 = c$AttributeArr[i4];
                            if (c$Attribute2.type.equals(str)) {
                                C$Attribute c$Attribute3 = new C$Attribute(c$Attribute2.type);
                                System.arraycopy(bArr, i2, new byte[i3], 0, i3);
                                return c$Attribute3;
                            }
                            i4++;
                        }
                    }

                    public final int readByte(int i2) {
                        return this.classFileBuffer[i2] & 255;
                    }

                    public final Object readConst(int i2, char[] cArr) {
                        int[] iArr = this.cpInfoOffsets;
                        int i3 = iArr[i2];
                        byte[] bArr = this.classFileBuffer;
                        byte b2 = bArr[i3 - 1];
                        switch (b2) {
                            case 3:
                                return Integer.valueOf(readInt(i3));
                            case 4:
                                return Float.valueOf(Float.intBitsToFloat(readInt(i3)));
                            case 5:
                                return Long.valueOf(readLong(i3));
                            case 6:
                                return Double.valueOf(Double.longBitsToDouble(readLong(i3)));
                            case 7:
                                return C$Type.getObjectType(readUTF8(i3, cArr));
                            case 8:
                                return readUTF8(i3, cArr);
                            default:
                                switch (b2) {
                                    case 15:
                                        int i4 = readByte(i3);
                                        int i5 = iArr[readUnsignedShort(i3 + 1)];
                                        int i6 = iArr[readUnsignedShort(i5 + 2)];
                                        return new C$Handle(readStringish(i5, cArr), i4, readUTF8(i6, cArr), readUTF8(i6 + 2, cArr), bArr[i5 + (-1)] == 11);
                                    case 16:
                                        return C$Type.getMethodType(readUTF8(i3, cArr));
                                    case 17:
                                        Object[] objArr = this.constantDynamicValues;
                                        Object obj = objArr[i2];
                                        if (obj != null) {
                                            return obj;
                                        }
                                        int i7 = iArr[readUnsignedShort(i3 + 2)];
                                        final String utf8 = readUTF8(i7, cArr);
                                        final String utf9 = readUTF8(i7 + 2, cArr);
                                        int i8 = this.bootstrapMethodOffsets[readUnsignedShort(i3)];
                                        final C$Handle c$Handle = (C$Handle) readConst(readUnsignedShort(i8), cArr);
                                        int unsignedShort = readUnsignedShort(i8 + 2);
                                        final Object[] objArr2 = new Object[unsignedShort];
                                        int i9 = i8 + 4;
                                        for (int i10 = 0; i10 < unsignedShort; i10++) {
                                            objArr2[i10] = readConst(readUnsignedShort(i9), cArr);
                                            i9 += 2;
                                        }
                                        Object obj2 = new Object(utf8, utf9, c$Handle, objArr2) { // from class: com.google.inject.internal.asm.$ConstantDynamic
                                            public final C$Handle bootstrapMethod;
                                            public final Object[] bootstrapMethodArguments;
                                            public final String descriptor;
                                            public final String name;

                                            {
                                                this.name = utf8;
                                                this.descriptor = utf9;
                                                this.bootstrapMethod = c$Handle;
                                                this.bootstrapMethodArguments = objArr2;
                                            }

                                            public final boolean equals(Object obj3) {
                                                if (obj3 == this) {
                                                    return true;
                                                }
                                                if (!(obj3 instanceof C$ConstantDynamic)) {
                                                    return false;
                                                }
                                                C$ConstantDynamic c$ConstantDynamic = (C$ConstantDynamic) obj3;
                                                return this.name.equals(c$ConstantDynamic.name) && this.descriptor.equals(c$ConstantDynamic.descriptor) && this.bootstrapMethod.equals(c$ConstantDynamic.bootstrapMethod) && Arrays.equals(this.bootstrapMethodArguments, c$ConstantDynamic.bootstrapMethodArguments);
                                            }

                                            public final int hashCode() {
                                                return Integer.rotateLeft(Arrays.hashCode(this.bootstrapMethodArguments), 24) ^ ((this.name.hashCode() ^ Integer.rotateLeft(this.descriptor.hashCode(), 8)) ^ Integer.rotateLeft(this.bootstrapMethod.hashCode(), 16));
                                            }

                                            public final String toString() {
                                                return this.name + " : " + this.descriptor + ' ' + this.bootstrapMethod + ' ' + Arrays.toString(this.bootstrapMethodArguments);
                                            }
                                        };
                                        objArr[i2] = obj2;
                                        return obj2;
                                    default:
                                        throw new IllegalArgumentException();
                                }
                        }
                    }

                    public final int readElementValue(V1 v1, int i2, String str, char[] cArr) {
                        byte[] bArr = this.classFileBuffer;
                        int i3 = 0;
                        if (v1 == null) {
                            int i4 = bArr[i2] & 255;
                            if (i4 == 64) {
                                return readElementValues(null, i2 + 3, true, cArr);
                            }
                            if (i4 != 91) {
                                return i4 != 101 ? i2 + 3 : i2 + 5;
                            }
                            return readElementValues(null, i2 + 1, false, cArr);
                        }
                        int i5 = i2 + 1;
                        int i6 = bArr[i2] & 255;
                        if (i6 == 64) {
                            readUTF8(i5, cArr);
                            return readElementValues(v1.visitAnnotation(), i2 + 3, true, cArr);
                        }
                        if (i6 != 70) {
                            int[] iArr = this.cpInfoOffsets;
                            if (i6 == 83) {
                                readInt(iArr[readUnsignedShort(i5)]);
                                v1.getClass();
                                return i2 + 3;
                            }
                            if (i6 == 99) {
                                C$Type.getType(readUTF8(i5, cArr));
                                v1.getClass();
                                return i2 + 3;
                            }
                            if (i6 == 101) {
                                readUTF8(i5, cArr);
                                readUTF8(i2 + 3, cArr);
                                v1.getClass();
                                return i2 + 5;
                            }
                            if (i6 == 115) {
                                readUTF8(i5, cArr);
                                v1.getClass();
                                return i2 + 3;
                            }
                            if (i6 != 73 && i6 != 74) {
                                if (i6 == 90) {
                                    readInt(iArr[readUnsignedShort(i5)]);
                                    v1.getClass();
                                    return i2 + 3;
                                }
                                if (i6 == 91) {
                                    int unsignedShort = readUnsignedShort(i5);
                                    int i7 = i2 + 3;
                                    if (unsignedShort == 0) {
                                        return readElementValues(v1.visitArray(), i5, false, cArr);
                                    }
                                    int i8 = bArr[i7] & 255;
                                    if (i8 == 70) {
                                        float[] fArr = new float[unsignedShort];
                                        while (i3 < unsignedShort) {
                                            fArr[i3] = Float.intBitsToFloat(readInt(iArr[readUnsignedShort(i7 + 1)]));
                                            i7 += 3;
                                            i3++;
                                        }
                                        v1.getClass();
                                        return i7;
                                    }
                                    if (i8 == 83) {
                                        short[] sArr = new short[unsignedShort];
                                        while (i3 < unsignedShort) {
                                            sArr[i3] = (short) readInt(iArr[readUnsignedShort(i7 + 1)]);
                                            i7 += 3;
                                            i3++;
                                        }
                                        v1.getClass();
                                        return i7;
                                    }
                                    if (i8 == 90) {
                                        boolean[] zArr = new boolean[unsignedShort];
                                        for (int i9 = 0; i9 < unsignedShort; i9++) {
                                            zArr[i9] = readInt(iArr[readUnsignedShort(i7 + 1)]) != 0;
                                            i7 += 3;
                                        }
                                        v1.getClass();
                                        return i7;
                                    }
                                    if (i8 == 73) {
                                        int[] iArr2 = new int[unsignedShort];
                                        while (i3 < unsignedShort) {
                                            iArr2[i3] = readInt(iArr[readUnsignedShort(i7 + 1)]);
                                            i7 += 3;
                                            i3++;
                                        }
                                        v1.getClass();
                                        return i7;
                                    }
                                    if (i8 == 74) {
                                        long[] jArr = new long[unsignedShort];
                                        while (i3 < unsignedShort) {
                                            jArr[i3] = readLong(iArr[readUnsignedShort(i7 + 1)]);
                                            i7 += 3;
                                            i3++;
                                        }
                                        v1.getClass();
                                        return i7;
                                    }
                                    switch (i8) {
                                        case 66:
                                            byte[] bArr2 = new byte[unsignedShort];
                                            while (i3 < unsignedShort) {
                                                bArr2[i3] = (byte) readInt(iArr[readUnsignedShort(i7 + 1)]);
                                                i7 += 3;
                                                i3++;
                                            }
                                            v1.getClass();
                                            return i7;
                                        case 67:
                                            char[] cArr2 = new char[unsignedShort];
                                            while (i3 < unsignedShort) {
                                                cArr2[i3] = (char) readInt(iArr[readUnsignedShort(i7 + 1)]);
                                                i7 += 3;
                                                i3++;
                                            }
                                            v1.getClass();
                                            return i7;
                                        case 68:
                                            double[] dArr = new double[unsignedShort];
                                            while (i3 < unsignedShort) {
                                                dArr[i3] = Double.longBitsToDouble(readLong(iArr[readUnsignedShort(i7 + 1)]));
                                                i7 += 3;
                                                i3++;
                                            }
                                            v1.getClass();
                                            return i7;
                                        default:
                                            return readElementValues(v1.visitArray(), i5, false, cArr);
                                    }
                                }
                                switch (i6) {
                                    case 66:
                                        readInt(iArr[readUnsignedShort(i5)]);
                                        v1.getClass();
                                        return i2 + 3;
                                    case 67:
                                        readInt(iArr[readUnsignedShort(i5)]);
                                        v1.getClass();
                                        return i2 + 3;
                                    case 68:
                                        break;
                                    default:
                                        throw new IllegalArgumentException();
                                }
                            }
                        }
                        readConst(readUnsignedShort(i5), cArr);
                        v1.getClass();
                        return i2 + 3;
                    }

                    public final int readElementValues(V1 v1, int i2, boolean z2, char[] cArr) {
                        int unsignedShort = readUnsignedShort(i2);
                        int elementValue = i2 + 2;
                        if (!z2) {
                            while (true) {
                                int i3 = unsignedShort - 1;
                                if (unsignedShort <= 0) {
                                    break;
                                }
                                elementValue = readElementValue(v1, elementValue, null, cArr);
                                unsignedShort = i3;
                            }
                        } else {
                            while (true) {
                                int i4 = unsignedShort - 1;
                                if (unsignedShort <= 0) {
                                    break;
                                }
                                elementValue = readElementValue(v1, elementValue + 2, readUTF8(elementValue, cArr), cArr);
                                unsignedShort = i4;
                            }
                        }
                        if (v1 != null) {
                            v1.visitEnd();
                        }
                        return elementValue;
                    }

                    public final int readInt(int i2) {
                        byte[] bArr = this.classFileBuffer;
                        return (bArr[i2 + 3] & 255) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
                    }

                    public final long readLong(int i2) {
                        return (((long) readInt(i2 + 4)) & 4294967295L) | (((long) readInt(i2)) << 32);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:100:0x021f A[LOOP:7: B:99:0x021d->B:100:0x021f, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:103:0x022a  */
                    /* JADX WARN: Code duplicated, block: B:105:0x0245  */
                    /* JADX WARN: Code duplicated, block: B:108:0x0257  */
                    /* JADX WARN: Code duplicated, block: B:112:0x0265  */
                    /* JADX WARN: Code duplicated, block: B:113:0x0270  */
                    /* JADX WARN: Code duplicated, block: B:114:0x0274  */
                    /* JADX WARN: Code duplicated, block: B:115:0x027f  */
                    /* JADX WARN: Code duplicated, block: B:116:0x0283 A[FALL_THROUGH] */
                    /* JADX WARN: Code duplicated, block: B:117:0x0287  */
                    /* JADX WARN: Code duplicated, block: B:119:0x0290  */
                    /* JADX WARN: Code duplicated, block: B:121:0x0294  */
                    /* JADX WARN: Code duplicated, block: B:122:0x0297  */
                    /* JADX WARN: Code duplicated, block: B:125:0x02a0  */
                    /* JADX WARN: Code duplicated, block: B:126:0x02a4  */
                    /* JADX WARN: Code duplicated, block: B:129:0x02be A[LOOP:9: B:127:0x02ba->B:129:0x02be, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:131:0x02cf  */
                    /* JADX WARN: Code duplicated, block: B:134:0x02f2 A[LOOP:10: B:132:0x02ee->B:134:0x02f2, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:135:0x02ff  */
                    /* JADX WARN: Code duplicated, block: B:136:0x030c  */
                    /* JADX WARN: Code duplicated, block: B:137:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:142:0x0321 A[LOOP:11: B:140:0x031d->B:142:0x0321, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:146:0x0367  */
                    /* JADX WARN: Code duplicated, block: B:148:0x0383  */
                    /* JADX WARN: Code duplicated, block: B:151:0x038d  */
                    /* JADX WARN: Code duplicated, block: B:153:0x0395 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:154:0x0397  */
                    /* JADX WARN: Code duplicated, block: B:156:0x03ac  */
                    /* JADX WARN: Code duplicated, block: B:159:0x03bc A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:160:0x03be  */
                    /* JADX WARN: Code duplicated, block: B:165:0x03db  */
                    /* JADX WARN: Code duplicated, block: B:167:0x03e3  */
                    /* JADX WARN: Code duplicated, block: B:168:0x03e6  */
                    /* JADX WARN: Code duplicated, block: B:170:0x03ee  */
                    /* JADX WARN: Code duplicated, block: B:173:0x03f8  */
                    /* JADX WARN: Code duplicated, block: B:175:0x040a A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:176:0x040c  */
                    /* JADX WARN: Code duplicated, block: B:178:0x0421  */
                    /* JADX WARN: Code duplicated, block: B:181:0x042b  */
                    /* JADX WARN: Code duplicated, block: B:182:0x0433  */
                    /* JADX WARN: Code duplicated, block: B:184:0x0439  */
                    /* JADX WARN: Code duplicated, block: B:185:0x0440  */
                    /* JADX WARN: Code duplicated, block: B:188:0x0454  */
                    /* JADX WARN: Code duplicated, block: B:189:0x0466  */
                    /* JADX WARN: Code duplicated, block: B:193:0x0486  */
                    /* JADX WARN: Code duplicated, block: B:195:0x0492  */
                    /* JADX WARN: Code duplicated, block: B:197:0x04a0  */
                    /* JADX WARN: Code duplicated, block: B:199:0x04a6  */
                    /* JADX WARN: Code duplicated, block: B:200:0x04b1  */
                    /* JADX WARN: Code duplicated, block: B:202:0x04b9  */
                    /* JADX WARN: Code duplicated, block: B:204:0x04c1  */
                    /* JADX WARN: Code duplicated, block: B:206:0x04cd  */
                    /* JADX WARN: Code duplicated, block: B:208:0x04d7  */
                    /* JADX WARN: Code duplicated, block: B:210:0x04dd  */
                    /* JADX WARN: Code duplicated, block: B:212:0x04ee  */
                    /* JADX WARN: Code duplicated, block: B:216:0x0513  */
                    /* JADX WARN: Code duplicated, block: B:219:0x0527  */
                    /* JADX WARN: Code duplicated, block: B:227:0x0548  */
                    /* JADX WARN: Code duplicated, block: B:232:0x056c  */
                    /* JADX WARN: Code duplicated, block: B:242:0x0597  */
                    /* JADX WARN: Code duplicated, block: B:245:0x059d  */
                    /* JADX WARN: Code duplicated, block: B:251:0x05ba  */
                    /* JADX WARN: Code duplicated, block: B:256:0x05c9  */
                    /* JADX WARN: Code duplicated, block: B:258:0x05d5  */
                    /* JADX WARN: Code duplicated, block: B:260:0x05e1  */
                    /* JADX WARN: Code duplicated, block: B:261:0x05f4  */
                    /* JADX WARN: Code duplicated, block: B:263:0x05f8  */
                    /* JADX WARN: Code duplicated, block: B:264:0x0619  */
                    /* JADX WARN: Code duplicated, block: B:266:0x062e  */
                    /* JADX WARN: Code duplicated, block: B:268:0x0638  */
                    /* JADX WARN: Code duplicated, block: B:271:0x0647  */
                    /* JADX WARN: Code duplicated, block: B:275:0x0657 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:277:0x065a A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:278:0x065c  */
                    /* JADX WARN: Code duplicated, block: B:280:0x0663 A[LOOP:24: B:279:0x0661->B:280:0x0663, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:283:0x0682  */
                    /* JADX WARN: Code duplicated, block: B:285:0x068f A[LOOP:25: B:284:0x068d->B:285:0x068f, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:288:0x06a7 A[LOOP:26: B:287:0x06a5->B:288:0x06a7, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:294:0x06ea  */
                    /* JADX WARN: Code duplicated, block: B:295:0x06ec  */
                    /* JADX WARN: Code duplicated, block: B:300:0x06fa  */
                    /* JADX WARN: Code duplicated, block: B:303:0x0718  */
                    /* JADX WARN: Code duplicated, block: B:305:0x071c  */
                    /* JADX WARN: Code duplicated, block: B:306:0x071f  */
                    /* JADX WARN: Code duplicated, block: B:309:0x072e  */
                    /* JADX WARN: Code duplicated, block: B:316:0x0749  */
                    /* JADX WARN: Code duplicated, block: B:317:0x0755  */
                    /* JADX WARN: Code duplicated, block: B:320:0x076c  */
                    /* JADX WARN: Code duplicated, block: B:322:0x0777  */
                    /* JADX WARN: Code duplicated, block: B:323:0x0784  */
                    /* JADX WARN: Code duplicated, block: B:324:0x078a  */
                    /* JADX WARN: Code duplicated, block: B:325:0x0796  */
                    /* JADX WARN: Code duplicated, block: B:327:0x07df A[LOOP:21: B:326:0x07dd->B:327:0x07df, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:329:0x0801  */
                    /* JADX WARN: Code duplicated, block: B:331:0x082d  */
                    /* JADX WARN: Code duplicated, block: B:333:0x0835  */
                    /* JADX WARN: Code duplicated, block: B:340:0x0860  */
                    /* JADX WARN: Code duplicated, block: B:342:0x0864  */
                    /* JADX WARN: Code duplicated, block: B:344:0x086d  */
                    /* JADX WARN: Code duplicated, block: B:346:0x0878  */
                    /* JADX WARN: Code duplicated, block: B:350:0x0886  */
                    /* JADX WARN: Code duplicated, block: B:352:0x0891  */
                    /* JADX WARN: Code duplicated, block: B:353:0x0894  */
                    /* JADX WARN: Code duplicated, block: B:355:0x08be A[LOOP:22: B:354:0x08bc->B:355:0x08be, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:357:0x08dd  */
                    /* JADX WARN: Code duplicated, block: B:359:0x090e A[LOOP:23: B:358:0x090c->B:359:0x090e, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:360:0x091c  */
                    /* JADX WARN: Code duplicated, block: B:362:0x0936  */
                    /* JADX WARN: Code duplicated, block: B:363:0x094d  */
                    /* JADX WARN: Code duplicated, block: B:364:0x095f  */
                    /* JADX WARN: Code duplicated, block: B:365:0x0975  */
                    /* JADX WARN: Code duplicated, block: B:366:0x0991  */
                    /* JADX WARN: Code duplicated, block: B:369:0x09b5  */
                    /* JADX WARN: Code duplicated, block: B:370:0x09cc  */
                    /* JADX WARN: Code duplicated, block: B:371:0x09e0  */
                    /* JADX WARN: Code duplicated, block: B:373:0x09f4  */
                    /* JADX WARN: Code duplicated, block: B:377:0x09fb  */
                    /* JADX WARN: Code duplicated, block: B:381:0x0a23  */
                    /* JADX WARN: Code duplicated, block: B:385:0x0a2a  */
                    /* JADX WARN: Code duplicated, block: B:386:0x0a48  */
                    /* JADX WARN: Code duplicated, block: B:391:0x0a81  */
                    /* JADX WARN: Code duplicated, block: B:393:0x0a85  */
                    /* JADX WARN: Code duplicated, block: B:395:0x0a93 A[LOOP:27: B:394:0x0a91->B:395:0x0a93, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:396:0x0aae  */
                    /* JADX WARN: Code duplicated, block: B:400:0x0abb  */
                    /* JADX WARN: Code duplicated, block: B:402:0x0ad9  */
                    /* JADX WARN: Code duplicated, block: B:405:0x0add  */
                    /* JADX WARN: Code duplicated, block: B:414:0x0afd  */
                    /* JADX WARN: Code duplicated, block: B:416:0x0b01  */
                    /* JADX WARN: Code duplicated, block: B:421:0x0b11  */
                    /* JADX WARN: Code duplicated, block: B:425:0x0b45  */
                    /* JADX WARN: Code duplicated, block: B:427:0x0b49  */
                    /* JADX WARN: Code duplicated, block: B:432:0x0b59  */
                    /* JADX WARN: Code duplicated, block: B:436:0x0b87 A[LOOP:32: B:435:0x0b85->B:436:0x0b87, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:437:0x0b8d  */
                    /* JADX WARN: Code duplicated, block: B:444:0x017d A[EDGE_INSN: B:444:0x017d->B:70:0x017d BREAK  A[LOOP:2: B:67:0x0167->B:69:0x016b], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:445:0x01a4 A[EDGE_INSN: B:445:0x01a4->B:77:0x01a4 BREAK  A[LOOP:3: B:74:0x0190->B:76:0x0194], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:446:0x01c0 A[EDGE_INSN: B:446:0x01c0->B:82:0x01c0 BREAK  A[LOOP:4: B:79:0x01ac->B:81:0x01b0], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:447:0x01e4 A[EDGE_INSN: B:447:0x01e4->B:87:0x01e4 BREAK  A[LOOP:5: B:84:0x01c8->B:86:0x01cc], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:448:0x020c A[EDGE_INSN: B:448:0x020c->B:92:0x020c BREAK  A[LOOP:6: B:89:0x01ee->B:91:0x01f2], SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:450:0x0317 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:451:0x025f A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:452:0x029a A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:460:0x02cd A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:461:0x02cd A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:462:0x034a A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:463:0x0505 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:468:0x03d3 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:470:0x03ce A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:471:0x047c A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:477:0x06cf A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:478:0x06f4 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:479:0x0a72 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:486:0x06d5 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:487:0x05c0 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:495:0x0a13 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:506:0x0af9 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:507:0x0af2 A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:60:0x014a  */
                    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
                    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
                    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
                    /* JADX WARN: Code duplicated, block: B:69:0x016b A[LOOP:2: B:67:0x0167->B:69:0x016b, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
                    /* JADX WARN: Code duplicated, block: B:73:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:76:0x0194 A[LOOP:3: B:74:0x0190->B:76:0x0194, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:78:0x01a6  */
                    /* JADX WARN: Code duplicated, block: B:81:0x01b0 A[LOOP:4: B:79:0x01ac->B:81:0x01b0, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:83:0x01c2  */
                    /* JADX WARN: Code duplicated, block: B:86:0x01cc A[LOOP:5: B:84:0x01c8->B:86:0x01cc, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:88:0x01e6  */
                    /* JADX WARN: Code duplicated, block: B:91:0x01f2 A[LOOP:6: B:89:0x01ee->B:91:0x01f2, LOOP_END] */
                    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
                    /* JADX WARN: Code duplicated, block: B:97:0x0218  */
                    /* JADX WARN: Instruction removed from duplicated block: B:425:0x0b45, please report this as an issue */
                    public final int readMethod(LineNumbers.LineNumberReader lineNumberReader, C$Context c$Context, int i2) {
                        int i3;
                        int i4;
                        LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor;
                        boolean z2;
                        int i5;
                        int i6;
                        C$Attribute c$Attribute;
                        int i7;
                        char[] cArr;
                        int unsignedShort;
                        int unsignedShort2;
                        int i8;
                        int i9;
                        byte[] bArr;
                        int i10;
                        C$Label[] c$LabelArr;
                        int i11;
                        boolean z3;
                        int i12;
                        int unsignedShort3;
                        int i13;
                        int i14;
                        boolean z4;
                        int i15;
                        int unsignedShort4;
                        int i16;
                        int[] typeAnnotations;
                        int[] typeAnnotations2;
                        C$Attribute c$Attribute2;
                        int i17;
                        int i18;
                        int i19;
                        int i20;
                        int i21;
                        int[] iArr;
                        int[] iArr2;
                        char[] cArr2;
                        int i22;
                        C$Label[] c$LabelArr2;
                        C$Label[] c$LabelArr3;
                        int typeAnnotationBytecodeOffset;
                        int typeAnnotationBytecodeOffset2;
                        int i23;
                        boolean z5;
                        int i24;
                        int i25;
                        int i26;
                        C$ClassReader c$ClassReader;
                        LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor2;
                        C$Label[] c$LabelArr4;
                        char[] cArr3;
                        int i27;
                        LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor3;
                        int i28;
                        int i29;
                        int length;
                        int i30;
                        int i31;
                        int i32;
                        LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor4;
                        int i33;
                        int[] iArr3;
                        int unsignedShort5;
                        int i34;
                        int i35;
                        int unsignedShort6;
                        int i36;
                        int unsignedShort7;
                        int i37;
                        int i38;
                        C$Label c$Label;
                        int i39;
                        int i40;
                        int typeAnnotationBytecodeOffset3;
                        int i41;
                        int i42;
                        int i43;
                        int i44;
                        boolean z6;
                        int i45;
                        char[] cArr4;
                        int i46;
                        int i47;
                        int i48;
                        int i49;
                        C$Label[] c$LabelArr5;
                        int i50;
                        int i51;
                        int[] iArr4;
                        C$Label[] c$LabelArr6;
                        int i52;
                        int i53;
                        String stringish;
                        String utf8;
                        String utf9;
                        boolean z7;
                        int i54;
                        int i55;
                        int unsignedShort8;
                        Object[] objArr;
                        int i56;
                        int i57;
                        int i58;
                        int i59;
                        int i60;
                        int i61;
                        int i62;
                        char[] cArr5;
                        int i63;
                        C$Label[] c$LabelArr7;
                        int i64;
                        int i65;
                        int i66;
                        int i67;
                        int i68;
                        int verificationTypeInfo;
                        C$ClassReader c$ClassReader2;
                        int unsignedShort9;
                        int verificationTypeInfo2;
                        int i69;
                        int unsignedShort10;
                        int i70;
                        int i71;
                        int i72;
                        int i73;
                        short s2;
                        int i74;
                        C$Label[] c$LabelArr8;
                        int unsignedShort11;
                        String utf10;
                        int i75;
                        int i76;
                        int i77;
                        int[] iArr5;
                        int[] iArr6;
                        C$Label[] c$LabelArr9;
                        int unsignedShort12;
                        int i78;
                        int i79;
                        int unsignedShort13;
                        int unsignedShort14;
                        C$Label c$Label2;
                        C$Label c$Label3;
                        int i80;
                        int[] iArr7;
                        int i81;
                        int unsignedShort15;
                        int i82;
                        int i83;
                        int unsignedShort16;
                        C$Label c$Label4;
                        int i84;
                        int unsignedShort17;
                        C$Label c$Label5;
                        int i85;
                        int i86;
                        int i87;
                        int i88;
                        int i89;
                        int i90;
                        int i91;
                        int unsignedShort18;
                        int elementValues;
                        int i92;
                        int unsignedShort19;
                        int elementValues2;
                        int i93;
                        int unsignedShort20;
                        int elementValues3;
                        int i94;
                        int unsignedShort21;
                        int elementValues4;
                        int i95;
                        int i96;
                        int i97;
                        int i98;
                        C$ClassReader c$ClassReader3 = this;
                        char[] cArr6 = c$Context.charBuffer;
                        c$Context.currentMethodAccessFlags = c$ClassReader3.readUnsignedShort(i2);
                        c$Context.currentMethodName = c$ClassReader3.readUTF8(i2 + 2, cArr6);
                        c$Context.currentMethodDescriptor = c$ClassReader3.readUTF8(i2 + 4, cArr6);
                        int unsignedShort22 = c$ClassReader3.readUnsignedShort(i2 + 6);
                        int i99 = i2 + 8;
                        byte b2 = 8;
                        int unsignedShort23 = 0;
                        int i100 = 0;
                        int i101 = 0;
                        C$Attribute c$Attribute3 = null;
                        int i102 = 0;
                        int i103 = 0;
                        int i104 = 0;
                        int i105 = 0;
                        int i106 = 0;
                        int i107 = 0;
                        int i108 = 0;
                        while (true) {
                            int i109 = unsignedShort22 - 1;
                            i3 = unsignedShort23;
                            if (unsignedShort22 <= 0) {
                                break;
                            }
                            String utf11 = c$ClassReader3.readUTF8(i99, cArr6);
                            int i110 = i99;
                            int i111 = c$ClassReader3.readInt(i110 + 2);
                            int i112 = i101;
                            int i113 = i110 + 6;
                            int i114 = i106;
                            if ("Code".equals(utf11)) {
                                i108 = i113;
                            } else if ("Exceptions".equals(utf11)) {
                                int unsignedShort24 = c$ClassReader3.readUnsignedShort(i113);
                                String[] strArr = new String[unsignedShort24];
                                int i115 = i110 + 8;
                                for (int i116 = 0; i116 < unsignedShort24; i116++) {
                                    strArr[i116] = c$ClassReader3.readStringish(i115, cArr6);
                                    i115 += 2;
                                }
                            } else {
                                if ("Signature".equals(utf11)) {
                                    unsignedShort23 = c$ClassReader3.readUnsignedShort(i113);
                                    i106 = i114;
                                } else if ("Deprecated".equals(utf11)) {
                                    c$Context.currentMethodAccessFlags |= 131072;
                                } else if ("RuntimeVisibleAnnotations".equals(utf11)) {
                                    i103 = i113;
                                } else if ("RuntimeVisibleTypeAnnotations".equals(utf11)) {
                                    i105 = i113;
                                } else if ("AnnotationDefault".equals(utf11)) {
                                    i102 = i113;
                                } else if ("Synthetic".equals(utf11)) {
                                    c$Context.currentMethodAccessFlags |= 4096;
                                } else if ("RuntimeInvisibleAnnotations".equals(utf11)) {
                                    i104 = i113;
                                } else if ("RuntimeInvisibleTypeAnnotations".equals(utf11)) {
                                    i106 = i113;
                                    unsignedShort23 = i3;
                                } else if ("RuntimeVisibleParameterAnnotations".equals(utf11)) {
                                    i112 = i113;
                                } else if ("RuntimeInvisibleParameterAnnotations".equals(utf11)) {
                                    i107 = i113;
                                } else if ("MethodParameters".equals(utf11)) {
                                    i100 = i113;
                                } else {
                                    C$Attribute attribute = c$ClassReader3.readAttribute(c$Context.attributePrototypes, utf11, i113, i111);
                                    attribute.nextAttribute = c$Attribute3;
                                    c$Attribute3 = attribute;
                                }
                                i99 = i111 + i113;
                                unsignedShort22 = i109;
                                i101 = i112;
                            }
                            unsignedShort23 = i3;
                            i106 = i114;
                            i99 = i111 + i113;
                            unsignedShort22 = i109;
                            i101 = i112;
                        }
                        int i117 = i101;
                        int i118 = i99;
                        int i119 = i106;
                        int i120 = c$Context.currentMethodAccessFlags;
                        String str = c$Context.currentMethodName;
                        String str2 = c$Context.currentMethodDescriptor;
                        int[] iArr8 = c$ClassReader3.cpInfoOffsets;
                        if (i3 != 0) {
                            i4 = i120;
                            String[] strArr2 = c$ClassReader3.constantUtf8Values;
                            if (strArr2[i3] == null) {
                                int i121 = iArr8[i3];
                                strArr2[i3] = c$ClassReader3.readUtf(i121 + 2, cArr6, c$ClassReader3.readUnsignedShort(i121));
                            }
                            if ((i4 & 2) != 0) {
                                lineNumberMethodVisitor = null;
                            } else {
                                lineNumberReader.pendingMethod = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, str2);
                                lineNumberReader.line = -1;
                                lineNumberMethodVisitor = lineNumberReader.new LineNumberMethodVisitor();
                            }
                            if (lineNumberMethodVisitor != null) {
                                z2 = true;
                                i5 = 4;
                                if (i100 != 0) {
                                    i96 = c$ClassReader3.readByte(i100);
                                    i97 = i100 + 1;
                                    while (true) {
                                        i98 = i96 - 1;
                                        if (i96 > 0) {
                                            break;
                                        }
                                        lineNumberMethodVisitor.visitParameter(c$ClassReader3.readUnsignedShort(i97 + 2), c$ClassReader3.readUTF8(i97, cArr6));
                                        i97 += 4;
                                        i96 = i98;
                                    }
                                }
                                if (i102 != 0) {
                                    c$ClassReader3.readElementValue(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), i102, null, cArr6);
                                }
                                if (i103 != 0) {
                                    unsignedShort21 = c$ClassReader3.readUnsignedShort(i103);
                                    elementValues4 = i103 + 2;
                                    while (true) {
                                        i95 = unsignedShort21 - 1;
                                        if (unsignedShort21 > 0) {
                                            break;
                                        }
                                        c$ClassReader3.readUTF8(elementValues4, cArr6);
                                        elementValues4 = c$ClassReader3.readElementValues(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), elementValues4 + 2, true, cArr6);
                                        unsignedShort21 = i95;
                                    }
                                }
                                if (i104 != 0) {
                                    unsignedShort20 = c$ClassReader3.readUnsignedShort(i104);
                                    elementValues3 = i104 + 2;
                                    while (true) {
                                        i94 = unsignedShort20 - 1;
                                        if (unsignedShort20 > 0) {
                                            break;
                                        }
                                        c$ClassReader3.readUTF8(elementValues3, cArr6);
                                        elementValues3 = c$ClassReader3.readElementValues(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), elementValues3 + 2, true, cArr6);
                                        unsignedShort20 = i94;
                                    }
                                }
                                if (i105 != 0) {
                                    unsignedShort19 = c$ClassReader3.readUnsignedShort(i105);
                                    elementValues2 = i105 + 2;
                                    while (true) {
                                        i93 = unsignedShort19 - 1;
                                        if (unsignedShort19 > 0) {
                                            break;
                                        }
                                        int typeAnnotationTarget = c$ClassReader3.readTypeAnnotationTarget(c$Context, elementValues2);
                                        lineNumberMethodVisitor.visitTypeAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$ClassReader3.readUTF8(typeAnnotationTarget, cArr6), true);
                                        elementValues2 = c$ClassReader3.readElementValues(null, typeAnnotationTarget + 2, true, cArr6);
                                        unsignedShort19 = i93;
                                    }
                                }
                                if (i119 != 0) {
                                    unsignedShort18 = c$ClassReader3.readUnsignedShort(i119);
                                    elementValues = i119 + 2;
                                    while (true) {
                                        i92 = unsignedShort18 - 1;
                                        if (unsignedShort18 > 0) {
                                            break;
                                        }
                                        int typeAnnotationTarget2 = c$ClassReader3.readTypeAnnotationTarget(c$Context, elementValues);
                                        lineNumberMethodVisitor.visitTypeAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$ClassReader3.readUTF8(typeAnnotationTarget2, cArr6), false);
                                        elementValues = c$ClassReader3.readElementValues(null, typeAnnotationTarget2 + 2, true, cArr6);
                                        unsignedShort18 = i92;
                                    }
                                }
                                if (i117 != 0) {
                                    c$ClassReader3.readParameterAnnotations(lineNumberMethodVisitor, c$Context, i117, true);
                                }
                                i6 = i107;
                                if (i6 != 0) {
                                    c$ClassReader3.readParameterAnnotations(lineNumberMethodVisitor, c$Context, i6, false);
                                }
                                c$Attribute = c$Attribute3;
                                while (c$Attribute != null) {
                                    C$Attribute c$Attribute4 = c$Attribute.nextAttribute;
                                    c$Attribute.nextAttribute = null;
                                    c$Attribute = c$Attribute4;
                                }
                                i7 = i108;
                                if (i7 != 0) {
                                    cArr = c$Context.charBuffer;
                                    unsignedShort = c$ClassReader3.readUnsignedShort(i7);
                                    unsignedShort2 = c$ClassReader3.readUnsignedShort(i7 + 2);
                                    i8 = c$ClassReader3.readInt(i7 + 4);
                                    i9 = i7 + 8;
                                    bArr = c$ClassReader3.classFileBuffer;
                                    if (i8 <= bArr.length - i9) {
                                        throw new IllegalArgumentException();
                                    }
                                    i10 = i9 + i8;
                                    c$LabelArr = new C$Label[i8 + 1];
                                    c$Context.currentMethodLabels = c$LabelArr;
                                    i11 = i9;
                                    while (true) {
                                        z3 = z2;
                                        i12 = i5;
                                        if (i11 < i10) {
                                            i85 = i11 - i9;
                                            switch (bArr[i11] & 255) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 26:
                                                case 27:
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case 32:
                                                case 33:
                                                case 34:
                                                case 35:
                                                case 36:
                                                case 37:
                                                case 38:
                                                case 39:
                                                case 40:
                                                case 41:
                                                case 42:
                                                case 43:
                                                case 44:
                                                case 45:
                                                case 46:
                                                case 47:
                                                case 48:
                                                case 49:
                                                case 50:
                                                case 51:
                                                case 52:
                                                case 53:
                                                case 59:
                                                case 60:
                                                case 61:
                                                case 62:
                                                case 63:
                                                case 64:
                                                case 65:
                                                case 66:
                                                case 67:
                                                case 68:
                                                case 69:
                                                case 70:
                                                case 71:
                                                case 72:
                                                case 73:
                                                case 74:
                                                case 75:
                                                case 76:
                                                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                                case 78:
                                                case 79:
                                                case 80:
                                                case 81:
                                                case 82:
                                                case 83:
                                                case 84:
                                                case 85:
                                                case 86:
                                                case 87:
                                                case 88:
                                                case 89:
                                                case 90:
                                                case 91:
                                                case 92:
                                                case 93:
                                                case 94:
                                                case 95:
                                                case 96:
                                                case 97:
                                                case 98:
                                                case 99:
                                                case 100:
                                                case 101:
                                                case 102:
                                                case 103:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case 109:
                                                case 110:
                                                case 111:
                                                case 112:
                                                case 113:
                                                case 114:
                                                case 115:
                                                case 116:
                                                case 117:
                                                case 118:
                                                case 119:
                                                case 120:
                                                case 121:
                                                case 122:
                                                case 123:
                                                case 124:
                                                case 125:
                                                case 126:
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                case 131:
                                                case 133:
                                                case 134:
                                                case 135:
                                                case 136:
                                                case 137:
                                                case 138:
                                                case 139:
                                                case 140:
                                                case 141:
                                                case 142:
                                                case 143:
                                                case 144:
                                                case 145:
                                                case 146:
                                                case 147:
                                                case 148:
                                                case 149:
                                                case 150:
                                                case 151:
                                                case 152:
                                                case 172:
                                                case 173:
                                                case 174:
                                                case 175:
                                                case 176:
                                                case 177:
                                                case 190:
                                                case 191:
                                                case 194:
                                                case 195:
                                                    i11++;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 16:
                                                case 18:
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 54:
                                                case 55:
                                                case 56:
                                                case 57:
                                                case 58:
                                                case 169:
                                                case 188:
                                                    i11 += 2;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 17:
                                                case 19:
                                                case 20:
                                                case 132:
                                                case 178:
                                                case 179:
                                                case 180:
                                                case 181:
                                                case 182:
                                                case 183:
                                                case 184:
                                                case 187:
                                                case 189:
                                                case 192:
                                                case 193:
                                                    i11 += 3;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 153:
                                                case 154:
                                                case 155:
                                                case 156:
                                                case 157:
                                                case 158:
                                                case 159:
                                                case 160:
                                                case 161:
                                                case 162:
                                                case 163:
                                                case 164:
                                                case 165:
                                                case 166:
                                                case 167:
                                                case 168:
                                                case 198:
                                                case 199:
                                                    createLabel(c$ClassReader3.readShort(i11 + 1) + i85, c$LabelArr);
                                                    i11 += 3;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 170:
                                                    int i122 = (4 - (i85 & 3)) + i11;
                                                    createLabel(c$ClassReader3.readInt(i122) + i85, c$LabelArr);
                                                    i86 = (c$ClassReader3.readInt(i122 + 8) - c$ClassReader3.readInt(i122 + 4)) + 1;
                                                    i87 = i122 + 12;
                                                    while (true) {
                                                        i88 = i86 - 1;
                                                        if (i86 > 0) {
                                                            i11 = i87;
                                                            z2 = z3;
                                                            i5 = i12;
                                                        } else {
                                                            createLabel(c$ClassReader3.readInt(i87) + i85, c$LabelArr);
                                                            i87 += 4;
                                                            i86 = i88;
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case 171:
                                                    int i123 = (4 - (i85 & 3)) + i11;
                                                    createLabel(c$ClassReader3.readInt(i123) + i85, c$LabelArr);
                                                    i89 = c$ClassReader3.readInt(i123 + 4);
                                                    i87 = i123 + 8;
                                                    while (true) {
                                                        i90 = i89 - 1;
                                                        if (i89 > 0) {
                                                            i11 = i87;
                                                            z2 = z3;
                                                            i5 = i12;
                                                        } else {
                                                            createLabel(c$ClassReader3.readInt(i87 + 4) + i85, c$LabelArr);
                                                            i87 += 8;
                                                            i89 = i90;
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case 185:
                                                case 186:
                                                    i11 += 5;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 196:
                                                    i91 = 255 & bArr[i11 + 1];
                                                    if (i91 != 132) {
                                                        if (i91 != 169) {
                                                            switch (i91) {
                                                                default:
                                                                    switch (i91) {
                                                                        case 54:
                                                                        case 55:
                                                                        case 56:
                                                                        case 57:
                                                                        case 58:
                                                                            break;
                                                                        default:
                                                                            throw new IllegalArgumentException();
                                                                    }
                                                                case 21:
                                                                case 22:
                                                                case 23:
                                                                case 24:
                                                                case 25:
                                                                    i11 += 4;
                                                                    break;
                                                            }
                                                        }
                                                        i11 += 4;
                                                    } else {
                                                        i11 += 6;
                                                    }
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 197:
                                                    i11 += 4;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 200:
                                                case 201:
                                                case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
                                                    createLabel(c$ClassReader3.readInt(i11 + 1) + i85, c$LabelArr);
                                                    i11 += 5;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                case 202:
                                                case 203:
                                                case 204:
                                                case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                                case 206:
                                                case 207:
                                                case 208:
                                                case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                                                case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                                                case 211:
                                                case 212:
                                                case 213:
                                                case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
                                                case 215:
                                                case 216:
                                                case JfifUtil.MARKER_EOI /* 217 */:
                                                case JfifUtil.MARKER_SOS /* 218 */:
                                                case 219:
                                                    createLabel(c$ClassReader3.readUnsignedShort(i11 + 1) + i85, c$LabelArr);
                                                    i11 += 3;
                                                    z2 = z3;
                                                    i5 = i12;
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException();
                                            }
                                        } else {
                                            unsignedShort3 = c$ClassReader3.readUnsignedShort(i11);
                                            i13 = i11 + 2;
                                            while (true) {
                                                i14 = unsignedShort3 - 1;
                                                if (unsignedShort3 > 0) {
                                                    createLabel(c$ClassReader3.readUnsignedShort(i13), c$LabelArr);
                                                    createLabel(c$ClassReader3.readUnsignedShort(i13 + 2), c$LabelArr);
                                                    createLabel(c$ClassReader3.readUnsignedShort(i13 + 4), c$LabelArr);
                                                    c$ClassReader3.readUTF8(iArr8[c$ClassReader3.readUnsignedShort(i13 + 6)], cArr);
                                                    i13 += 8;
                                                    unsignedShort3 = i14;
                                                } else {
                                                    z4 = z3;
                                                    i15 = i13 + 2;
                                                    unsignedShort4 = c$ClassReader3.readUnsignedShort(i13);
                                                    i16 = 0;
                                                    typeAnnotations = null;
                                                    typeAnnotations2 = null;
                                                    c$Attribute2 = null;
                                                    i17 = 0;
                                                    i18 = 0;
                                                    i19 = 0;
                                                    while (true) {
                                                        i20 = unsignedShort4 - 1;
                                                        if (unsignedShort4 > 0) {
                                                            i16 = i16;
                                                            utf10 = c$ClassReader3.readUTF8(i15, cArr);
                                                            i75 = i15;
                                                            i76 = c$ClassReader3.readInt(i75 + 2);
                                                            char[] cArr7 = cArr;
                                                            i77 = i75 + 6;
                                                            int i124 = i10;
                                                            if ("LocalVariableTable".equals(utf10)) {
                                                                unsignedShort15 = c$ClassReader3.readUnsignedShort(i77);
                                                                i82 = i75 + 8;
                                                                while (true) {
                                                                    i83 = unsignedShort15 - 1;
                                                                    if (unsignedShort15 > 0) {
                                                                        unsignedShort16 = c$ClassReader3.readUnsignedShort(i82);
                                                                        c$Label4 = c$LabelArr[unsignedShort16];
                                                                        if (c$Label4 == null) {
                                                                            if (c$Label4 == null) {
                                                                                c$LabelArr[unsignedShort16] = new C$Label();
                                                                            }
                                                                            i84 = unsignedShort16;
                                                                            C$Label c$Label6 = c$LabelArr[i84];
                                                                            c$Label6.flags = (short) (c$Label6.flags | 1);
                                                                        } else {
                                                                            i84 = unsignedShort16;
                                                                        }
                                                                        unsignedShort17 = c$ClassReader3.readUnsignedShort(i82 + 2) + i84;
                                                                        c$Label5 = c$LabelArr[unsignedShort17];
                                                                        if (c$Label5 != null) {
                                                                            if (c$Label5 == null) {
                                                                                c$LabelArr[unsignedShort17] = new C$Label();
                                                                            }
                                                                            C$Label c$Label7 = c$LabelArr[unsignedShort17];
                                                                            c$Label7.flags = (short) (c$Label7.flags | 1);
                                                                        }
                                                                        i82 += 10;
                                                                        unsignedShort15 = i83;
                                                                    } else {
                                                                        i18 = i77;
                                                                    }
                                                                }
                                                            } else {
                                                                if ("LocalVariableTypeTable".equals(utf10)) {
                                                                    i19 = i77;
                                                                } else {
                                                                    if ("LineNumberTable".equals(utf10)) {
                                                                        unsignedShort12 = c$ClassReader3.readUnsignedShort(i77);
                                                                        i78 = i75 + 8;
                                                                        while (true) {
                                                                            i79 = unsignedShort12 - 1;
                                                                            if (unsignedShort12 > 0) {
                                                                                unsignedShort13 = c$ClassReader3.readUnsignedShort(i78);
                                                                                unsignedShort14 = c$ClassReader3.readUnsignedShort(i78 + 2);
                                                                                int i125 = i78 + 4;
                                                                                c$Label2 = c$LabelArr[unsignedShort13];
                                                                                if (c$Label2 != null) {
                                                                                    if (c$Label2 == null) {
                                                                                        c$LabelArr[unsignedShort13] = new C$Label();
                                                                                    }
                                                                                    C$Label c$Label8 = c$LabelArr[unsignedShort13];
                                                                                    c$Label8.flags = (short) (c$Label8.flags | 1);
                                                                                }
                                                                                c$Label3 = c$LabelArr[unsignedShort13];
                                                                                if (c$Label3.lineNumber == 0) {
                                                                                    c$Label3.lineNumber = (short) unsignedShort14;
                                                                                    c$LabelArr = c$LabelArr;
                                                                                } else {
                                                                                    if (c$Label3.otherLineNumbers == null) {
                                                                                        i80 = i12;
                                                                                        c$Label3.otherLineNumbers = new int[i80];
                                                                                    } else {
                                                                                        i80 = i12;
                                                                                    }
                                                                                    iArr7 = c$Label3.otherLineNumbers;
                                                                                    i81 = iArr7[0] + 1;
                                                                                    iArr7[0] = i81;
                                                                                    if (i81 >= iArr7.length) {
                                                                                        int[] iArr9 = new int[iArr7.length + 4];
                                                                                        System.arraycopy(iArr7, 0, iArr9, 0, iArr7.length);
                                                                                        c$Label3.otherLineNumbers = iArr9;
                                                                                    }
                                                                                    c$Label3.otherLineNumbers[i81] = unsignedShort14;
                                                                                }
                                                                                unsignedShort12 = i79;
                                                                                i78 = i125;
                                                                                typeAnnotations2 = typeAnnotations2;
                                                                                typeAnnotations = typeAnnotations;
                                                                                c$LabelArr = c$LabelArr;
                                                                                i12 = 4;
                                                                            } else {
                                                                                iArr5 = typeAnnotations;
                                                                                iArr6 = typeAnnotations2;
                                                                                c$LabelArr9 = c$LabelArr;
                                                                                i12 = 4;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        iArr5 = typeAnnotations;
                                                                        iArr6 = typeAnnotations2;
                                                                        c$LabelArr9 = c$LabelArr;
                                                                        if ("RuntimeVisibleTypeAnnotations".equals(utf10)) {
                                                                            typeAnnotations = c$ClassReader3.readTypeAnnotations(lineNumberMethodVisitor, c$Context, i77, z3);
                                                                            typeAnnotations2 = iArr6;
                                                                        } else if ("RuntimeInvisibleTypeAnnotations".equals(utf10)) {
                                                                            typeAnnotations2 = c$ClassReader3.readTypeAnnotations(lineNumberMethodVisitor, c$Context, i77, false);
                                                                            typeAnnotations = iArr5;
                                                                        } else if ("StackMapTable".equals(utf10)) {
                                                                            i12 = 4;
                                                                            if ((c$Context.parsingOptions & 4) == 0) {
                                                                                i17 = i75 + 8;
                                                                                i16 = i77 + i76;
                                                                            }
                                                                            typeAnnotations2 = iArr6;
                                                                            typeAnnotations = iArr5;
                                                                        } else {
                                                                            i12 = 4;
                                                                            if ("StackMap".equals(utf10)) {
                                                                                C$Attribute attribute2 = c$ClassReader3.readAttribute(c$Context.attributePrototypes, utf10, i77, i76);
                                                                                attribute2.nextAttribute = c$Attribute2;
                                                                                c$Attribute2 = attribute2;
                                                                            } else if ((c$Context.parsingOptions & 4) == 0) {
                                                                                i17 = i75 + 8;
                                                                                i16 = i77 + i76;
                                                                                typeAnnotations2 = iArr6;
                                                                                typeAnnotations = iArr5;
                                                                                z4 = false;
                                                                            }
                                                                        }
                                                                        i12 = 4;
                                                                    }
                                                                    i16 = i16;
                                                                    typeAnnotations2 = iArr6;
                                                                    typeAnnotations = iArr5;
                                                                }
                                                                i15 = i76 + i77;
                                                                unsignedShort4 = i20;
                                                                i10 = i124;
                                                                cArr = cArr7;
                                                                c$LabelArr = c$LabelArr9;
                                                                z3 = true;
                                                            }
                                                            c$LabelArr9 = c$LabelArr;
                                                            i16 = i16;
                                                            i15 = i76 + i77;
                                                            unsignedShort4 = i20;
                                                            i10 = i124;
                                                            cArr = cArr7;
                                                            c$LabelArr = c$LabelArr9;
                                                            z3 = true;
                                                        } else {
                                                            i21 = i16;
                                                            iArr = typeAnnotations;
                                                            iArr2 = typeAnnotations2;
                                                            cArr2 = cArr;
                                                            i22 = i10;
                                                            c$LabelArr2 = c$LabelArr;
                                                            if (i17 != 0) {
                                                                c$Context.currentFrameOffset = -1;
                                                                c$Context.currentFrameLocalCount = 0;
                                                                c$Context.currentFrameLocalTypes = new Object[unsignedShort2];
                                                                c$Context.currentFrameStackTypes = new Object[unsignedShort];
                                                                i74 = i17;
                                                                while (i74 < i21 - 2) {
                                                                    if (bArr[i74] == b2 || (unsignedShort11 = c$ClassReader3.readUnsignedShort(i74 + 1)) < 0 || unsignedShort11 >= i8 || (bArr[i9 + unsignedShort11] & 255) != 187) {
                                                                        c$LabelArr8 = c$LabelArr2;
                                                                    } else {
                                                                        c$LabelArr8 = c$LabelArr2;
                                                                        createLabel(unsignedShort11, c$LabelArr8);
                                                                    }
                                                                    i74++;
                                                                    c$LabelArr2 = c$LabelArr8;
                                                                    b2 = 8;
                                                                }
                                                            }
                                                            c$LabelArr3 = c$LabelArr2;
                                                            typeAnnotationBytecodeOffset = c$ClassReader3.getTypeAnnotationBytecodeOffset(iArr, 0);
                                                            typeAnnotationBytecodeOffset2 = c$ClassReader3.getTypeAnnotationBytecodeOffset(iArr2, 0);
                                                            i23 = i9;
                                                            z5 = false;
                                                            i24 = 0;
                                                            i25 = 0;
                                                            while (true) {
                                                                i26 = i22;
                                                                if (i23 < i26) {
                                                                    i38 = i23 - i9;
                                                                    c$Label = c$LabelArr3[i38];
                                                                    if (c$Label == null && (s2 = c$Label.lineNumber) != 0) {
                                                                        lineNumberMethodVisitor.visitLineNumber(s2 & 65535, c$Label);
                                                                        if (c$Label.otherLineNumbers != null) {
                                                                            int i126 = 1;
                                                                            while (true) {
                                                                                int[] iArr10 = c$Label.otherLineNumbers;
                                                                                if (i126 <= iArr10[0]) {
                                                                                    lineNumberMethodVisitor.visitLineNumber(iArr10[i126], c$Label);
                                                                                    i126++;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    i39 = i17;
                                                                    while (i39 != 0) {
                                                                        i62 = c$Context.currentFrameOffset;
                                                                        if (i62 != i38 || i62 == -1) {
                                                                            if (i62 != -1) {
                                                                                z5 = false;
                                                                            }
                                                                            i21 = i21;
                                                                            if (i39 < i21) {
                                                                                int i127 = i26;
                                                                                cArr5 = c$Context.charBuffer;
                                                                                i63 = i38;
                                                                                c$LabelArr7 = c$Context.currentMethodLabels;
                                                                                if (z4) {
                                                                                    i64 = i39 + 1;
                                                                                    i65 = bArr[i39] & 255;
                                                                                } else {
                                                                                    c$Context.currentFrameOffset = -1;
                                                                                    i64 = i39;
                                                                                    i65 = 255;
                                                                                }
                                                                                if (i65 < 64) {
                                                                                    i66 = i23;
                                                                                    verificationTypeInfo = i64;
                                                                                    i68 = i63;
                                                                                } else if (i65 < 128) {
                                                                                    i66 = i23;
                                                                                    i68 = i63;
                                                                                    verificationTypeInfo = readVerificationTypeInfo(i64, c$Context.currentFrameStackTypes, 0, cArr5, c$LabelArr7);
                                                                                    i65 -= 64;
                                                                                } else {
                                                                                    i66 = i23;
                                                                                    i67 = i64;
                                                                                    i68 = i63;
                                                                                    if (i65 >= 247) {
                                                                                        throw new IllegalArgumentException();
                                                                                    }
                                                                                    int unsignedShort25 = readUnsignedShort(i67);
                                                                                    verificationTypeInfo = i67 + 2;
                                                                                    if (i65 == 247) {
                                                                                        verificationTypeInfo = readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameStackTypes, 0, cArr5, c$LabelArr7);
                                                                                    } else if (i65 >= 248 || i65 >= 251) {
                                                                                        if (i65 != 251) {
                                                                                            if (i65 < 255) {
                                                                                                i71 = i65 - 251;
                                                                                                i72 = i71;
                                                                                                i73 = 0;
                                                                                                while (i72 > 0) {
                                                                                                    verificationTypeInfo = readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameLocalTypes, i73, cArr5, c$LabelArr7);
                                                                                                    i72--;
                                                                                                    i73++;
                                                                                                    i71 = i71;
                                                                                                }
                                                                                                int i128 = i71;
                                                                                                c$ClassReader2 = this;
                                                                                                c$Context.currentFrameLocalCount += i128;
                                                                                            } else {
                                                                                                c$ClassReader2 = this;
                                                                                                unsignedShort9 = c$ClassReader2.readUnsignedShort(verificationTypeInfo);
                                                                                                verificationTypeInfo2 = i67 + 4;
                                                                                                c$Context.currentFrameLocalCount = unsignedShort9;
                                                                                                i69 = 0;
                                                                                                while (i69 < unsignedShort9) {
                                                                                                    verificationTypeInfo2 = c$ClassReader2.readVerificationTypeInfo(verificationTypeInfo2, c$Context.currentFrameLocalTypes, i69, cArr5, c$LabelArr7);
                                                                                                    i69++;
                                                                                                    unsignedShort9 = unsignedShort9;
                                                                                                }
                                                                                                int i129 = verificationTypeInfo2;
                                                                                                verificationTypeInfo = i129 + 2;
                                                                                                i70 = 0;
                                                                                                for (unsignedShort10 = c$ClassReader2.readUnsignedShort(i129); i70 < unsignedShort10; unsignedShort10 = unsignedShort10) {
                                                                                                    verificationTypeInfo = c$ClassReader2.readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameStackTypes, i70, cArr5, c$LabelArr7);
                                                                                                    i70++;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        i65 = unsignedShort25;
                                                                                    } else {
                                                                                        c$Context.currentFrameLocalCount -= 251 - i65;
                                                                                    }
                                                                                    i65 = unsignedShort25;
                                                                                }
                                                                                int i130 = i65 + 1 + c$Context.currentFrameOffset;
                                                                                c$Context.currentFrameOffset = i130;
                                                                                createLabel(i130, c$LabelArr7);
                                                                                i39 = verificationTypeInfo;
                                                                                i38 = i68;
                                                                                i23 = i66;
                                                                                i26 = i127;
                                                                                typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset;
                                                                                i12 = i12;
                                                                                i8 = i8;
                                                                            } else {
                                                                                i23 = i23;
                                                                                i8 = i8;
                                                                                i39 = 0;
                                                                            }
                                                                        } else {
                                                                            i40 = i23;
                                                                            i22 = i26;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset;
                                                                            i41 = i8;
                                                                            i42 = i12;
                                                                            i43 = i21;
                                                                            i44 = i38;
                                                                            if (z5) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = z5;
                                                                            }
                                                                            i45 = bArr[i40] & 255;
                                                                            switch (i45) {
                                                                                case 0:
                                                                                case 1:
                                                                                case 2:
                                                                                case 3:
                                                                                case 4:
                                                                                case 5:
                                                                                case 6:
                                                                                case 7:
                                                                                case 8:
                                                                                case 9:
                                                                                case 10:
                                                                                case 11:
                                                                                case 12:
                                                                                case 13:
                                                                                case 14:
                                                                                case 15:
                                                                                case 46:
                                                                                case 47:
                                                                                case 48:
                                                                                case 49:
                                                                                case 50:
                                                                                case 51:
                                                                                case 52:
                                                                                case 53:
                                                                                case 79:
                                                                                case 80:
                                                                                case 81:
                                                                                case 82:
                                                                                case 83:
                                                                                case 84:
                                                                                case 85:
                                                                                case 86:
                                                                                case 87:
                                                                                case 88:
                                                                                case 89:
                                                                                case 90:
                                                                                case 91:
                                                                                case 92:
                                                                                case 93:
                                                                                case 94:
                                                                                case 95:
                                                                                case 96:
                                                                                case 97:
                                                                                case 98:
                                                                                case 99:
                                                                                case 100:
                                                                                case 101:
                                                                                case 102:
                                                                                case 103:
                                                                                case 104:
                                                                                case 105:
                                                                                case 106:
                                                                                case 107:
                                                                                case 108:
                                                                                case 109:
                                                                                case 110:
                                                                                case 111:
                                                                                case 112:
                                                                                case 113:
                                                                                case 114:
                                                                                case 115:
                                                                                case 116:
                                                                                case 117:
                                                                                case 118:
                                                                                case 119:
                                                                                case 120:
                                                                                case 121:
                                                                                case 122:
                                                                                case 123:
                                                                                case 124:
                                                                                case 125:
                                                                                case 126:
                                                                                case 127:
                                                                                case 128:
                                                                                case 129:
                                                                                case 130:
                                                                                case 131:
                                                                                case 133:
                                                                                case 134:
                                                                                case 135:
                                                                                case 136:
                                                                                case 137:
                                                                                case 138:
                                                                                case 139:
                                                                                case 140:
                                                                                case 141:
                                                                                case 142:
                                                                                case 143:
                                                                                case 144:
                                                                                case 145:
                                                                                case 146:
                                                                                case 147:
                                                                                case 148:
                                                                                case 149:
                                                                                case 150:
                                                                                case 151:
                                                                                case 152:
                                                                                case 172:
                                                                                case 173:
                                                                                case 174:
                                                                                case 175:
                                                                                case 176:
                                                                                case 177:
                                                                                case 190:
                                                                                case 191:
                                                                                case 194:
                                                                                case 195:
                                                                                    i39 = i39;
                                                                                    z6 = z6;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    i46 = i40 + 1;
                                                                                    i47 = i46;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null && i24 < iArr.length && typeAnnotationBytecodeOffset3 <= i44) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget3 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget3, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget3 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null && i61 < iArr2.length && typeAnnotationBytecodeOffset2 <= i44) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget4 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget4, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget4 + 2, true, cArr4);
                                                                                        }
                                                                                        int i131 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131);
                                                                                        i61 = i131;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 16:
                                                                                case 188:
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    cArr4 = cArr2;
                                                                                    byte b3 = bArr[i40 + 1];
                                                                                    i46 = i40 + 2;
                                                                                    i47 = i46;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget5 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget5, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget5 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget6 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget6, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget6 + 2, true, cArr4);
                                                                                        }
                                                                                        int i132 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i132);
                                                                                        i61 = i132;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 17:
                                                                                    i39 = i39;
                                                                                    z6 = z6;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    readShort(i40 + 1);
                                                                                    i46 = i40 + 3;
                                                                                    i47 = i46;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget7 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget7, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget7 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget8 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget8, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget8 + 2, true, cArr4);
                                                                                        }
                                                                                        int i133 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i133);
                                                                                        i61 = i133;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 18:
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    cArr4 = cArr2;
                                                                                    lineNumberMethodVisitor.visitLdcInsn(readConst(bArr[i40 + 1] & 255, cArr4));
                                                                                    i46 = i40 + 2;
                                                                                    i47 = i46;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget9 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget9, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget9 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget10 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget10, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget10 + 2, true, cArr4);
                                                                                        }
                                                                                        int i134 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i134);
                                                                                        i61 = i134;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 19:
                                                                                case 20:
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    cArr4 = cArr2;
                                                                                    lineNumberMethodVisitor.visitLdcInsn(readConst(readUnsignedShort(i40 + 1), cArr4));
                                                                                    i48 = i40 + 3;
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget11 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget11 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget12 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget12, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget12 + 2, true, cArr4);
                                                                                        }
                                                                                        int i135 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i135);
                                                                                        i61 = i135;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 21:
                                                                                case 22:
                                                                                case 23:
                                                                                case 24:
                                                                                case 25:
                                                                                case 54:
                                                                                case 55:
                                                                                case 56:
                                                                                case 57:
                                                                                case 58:
                                                                                case 169:
                                                                                    i39 = i39;
                                                                                    z6 = z6;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    byte b4 = bArr[i40 + 1];
                                                                                    i48 = i40 + 2;
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget13 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget13, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget13 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget14 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget14, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget14 + 2, true, cArr4);
                                                                                        }
                                                                                        int i136 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i136);
                                                                                        i61 = i136;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 26:
                                                                                case 27:
                                                                                case 28:
                                                                                case 29:
                                                                                case 30:
                                                                                case 31:
                                                                                case 32:
                                                                                case 33:
                                                                                case 34:
                                                                                case 35:
                                                                                case 36:
                                                                                case 37:
                                                                                case 38:
                                                                                case 39:
                                                                                case 40:
                                                                                case 41:
                                                                                case 42:
                                                                                case 43:
                                                                                case 44:
                                                                                case 45:
                                                                                case 59:
                                                                                case 60:
                                                                                case 61:
                                                                                case 62:
                                                                                case 63:
                                                                                case 64:
                                                                                case 65:
                                                                                case 66:
                                                                                case 67:
                                                                                case 68:
                                                                                case 69:
                                                                                case 70:
                                                                                case 71:
                                                                                case 72:
                                                                                case 73:
                                                                                case 74:
                                                                                case 75:
                                                                                case 76:
                                                                                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                                                                case 78:
                                                                                    i39 = i39;
                                                                                    z6 = z6;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    i48 = i40 + 1;
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget15 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget15, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget15 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget16 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget16, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget16 + 2, true, cArr4);
                                                                                        }
                                                                                        int i137 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i137);
                                                                                        i61 = i137;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 132:
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    cArr4 = cArr2;
                                                                                    byte b5 = bArr[i40 + 1];
                                                                                    byte b6 = bArr[i40 + 2];
                                                                                    i48 = i40 + 3;
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget17 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget17, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget17 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget18 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget18, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget18 + 2, true, cArr4);
                                                                                        }
                                                                                        int i138 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i138);
                                                                                        i61 = i138;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 153:
                                                                                case 154:
                                                                                case 155:
                                                                                case 156:
                                                                                case 157:
                                                                                case 158:
                                                                                case 159:
                                                                                case 160:
                                                                                case 161:
                                                                                case 162:
                                                                                case 163:
                                                                                case 164:
                                                                                case 165:
                                                                                case 166:
                                                                                case 167:
                                                                                case 168:
                                                                                case 198:
                                                                                case 199:
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    cArr4 = cArr2;
                                                                                    C$Label c$Label9 = c$LabelArr3[readShort(i40 + 1) + i44];
                                                                                    i48 = i40 + 3;
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget19 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget19, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget19 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget110, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget110 + 2, true, cArr4);
                                                                                        }
                                                                                        int i139 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i139);
                                                                                        i61 = i139;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 170:
                                                                                    i39 = i39;
                                                                                    z6 = z6;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    int i140 = (4 - (i44 & 3)) + i40;
                                                                                    C$Label c$Label10 = c$LabelArr3[readInt(i140) + i44];
                                                                                    int i141 = readInt(i140 + 4);
                                                                                    int i142 = readInt(i140 + 8);
                                                                                    i48 = i140 + 12;
                                                                                    i49 = (i142 - i141) + 1;
                                                                                    c$LabelArr5 = new C$Label[i49];
                                                                                    for (i50 = 0; i50 < i49; i50++) {
                                                                                        c$LabelArr5[i50] = c$LabelArr3[readInt(i48) + i44];
                                                                                        i48 += 4;
                                                                                    }
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget111 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget112, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget112 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1310 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1310);
                                                                                        i61 = i1310;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 171:
                                                                                    i39 = i39;
                                                                                    z6 = z6;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    int i143 = (4 - (i44 & 3)) + i40;
                                                                                    C$Label c$Label11 = c$LabelArr3[readInt(i143) + i44];
                                                                                    i51 = readInt(i143 + 4);
                                                                                    i48 = i143 + 8;
                                                                                    iArr4 = new int[i51];
                                                                                    c$LabelArr6 = new C$Label[i51];
                                                                                    for (i52 = 0; i52 < i51; i52++) {
                                                                                        iArr4[i52] = readInt(i48);
                                                                                        c$LabelArr6[i52] = c$LabelArr3[readInt(i48 + 4) + i44];
                                                                                        i48 += 8;
                                                                                    }
                                                                                    i47 = i48;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z6;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget113, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget113 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget114, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget114 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1311 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311);
                                                                                        i61 = i1311;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 178:
                                                                                case 179:
                                                                                case 180:
                                                                                case 181:
                                                                                case 182:
                                                                                case 183:
                                                                                case 184:
                                                                                case 185:
                                                                                    i39 = i39;
                                                                                    boolean z8 = z6;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    i53 = iArr8[readUnsignedShort(i40 + 1)];
                                                                                    int i144 = iArr8[readUnsignedShort(i53 + 2)];
                                                                                    stringish = readStringish(i53, cArr4);
                                                                                    utf8 = readUTF8(i144, cArr4);
                                                                                    utf9 = readUTF8(i144 + 2, cArr4);
                                                                                    if (i45 < 182) {
                                                                                        LineNumbers.LineNumberReader lineNumberReader2 = LineNumbers.LineNumberReader.this;
                                                                                        LineNumbers lineNumbers = LineNumbers.this;
                                                                                        if (i45 != 181 && lineNumberReader2.name.equals(stringish) && !lineNumbers.lines.containsKey(utf8)) {
                                                                                            if (lineNumberReader2.line != -1) {
                                                                                                lineNumbers.lines.put(utf8, Integer.valueOf(lineNumberReader2.line));
                                                                                            }
                                                                                        }
                                                                                        i54 = i45;
                                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    } else {
                                                                                        if (bArr[i53 - 1] == 11) {
                                                                                            z7 = true;
                                                                                        } else {
                                                                                            z7 = false;
                                                                                        }
                                                                                        LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor5 = lineNumberMethodVisitor;
                                                                                        lineNumberMethodVisitor5.visitMethodInsn(stringish, i45, utf8, utf9, z7);
                                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor5;
                                                                                        i54 = i45;
                                                                                    }
                                                                                    if (i54 == 185) {
                                                                                        i55 = i40 + 5;
                                                                                    } else {
                                                                                        i55 = i40 + 3;
                                                                                    }
                                                                                    i47 = i55;
                                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                                    z6 = z8;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget115, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget115 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget116, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget116 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1312 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1312);
                                                                                        i61 = i1312;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 186:
                                                                                    cArr4 = cArr2;
                                                                                    int i145 = iArr8[readUnsignedShort(i40 + 1)];
                                                                                    int i146 = iArr8[readUnsignedShort(i145 + 2)];
                                                                                    String utf12 = readUTF8(i146, cArr4);
                                                                                    String utf13 = readUTF8(i146 + 2, cArr4);
                                                                                    i39 = i39;
                                                                                    int i147 = this.bootstrapMethodOffsets[readUnsignedShort(i145)];
                                                                                    C$Handle c$Handle = (C$Handle) readConst(readUnsignedShort(i147), cArr4);
                                                                                    unsignedShort8 = readUnsignedShort(i147 + 2);
                                                                                    boolean z9 = z6;
                                                                                    objArr = new Object[unsignedShort8];
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    i56 = i147 + 4;
                                                                                    i57 = 0;
                                                                                    while (i57 < unsignedShort8) {
                                                                                        objArr[i57] = readConst(readUnsignedShort(i56), cArr4);
                                                                                        i56 += 2;
                                                                                        i57++;
                                                                                        unsignedShort8 = unsignedShort8;
                                                                                    }
                                                                                    lineNumberMethodVisitor.visitInvokeDynamicInsn(utf12, utf13, c$Handle, objArr);
                                                                                    i47 = i40 + 5;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    z6 = z9;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget117, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget117 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget118, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget118 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1313 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1313);
                                                                                        i61 = i1313;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 187:
                                                                                case 189:
                                                                                case 192:
                                                                                case 193:
                                                                                    cArr4 = cArr2;
                                                                                    readStringish(i40 + 1, cArr4);
                                                                                    i58 = i40 + 3;
                                                                                    i47 = i58;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget119, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget119 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget1110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1110, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget1110 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1314 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1314);
                                                                                        i61 = i1314;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 196:
                                                                                    cArr4 = cArr2;
                                                                                    if ((bArr[i40 + 1] & 255) == 132) {
                                                                                        readUnsignedShort(i40 + 2);
                                                                                        readShort(i40 + 4);
                                                                                        i58 = i40 + 6;
                                                                                    } else {
                                                                                        readUnsignedShort(i40 + 2);
                                                                                        i58 = i40 + 4;
                                                                                    }
                                                                                    i47 = i58;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget1111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget1111 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget1112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1112, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget1112 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1315 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1315);
                                                                                        i61 = i1315;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 197:
                                                                                    cArr4 = cArr2;
                                                                                    readStringish(i40 + 1, cArr4);
                                                                                    byte b7 = bArr[i40 + 3];
                                                                                    i58 = i40 + 4;
                                                                                    i47 = i58;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget1113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1113, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget1113 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget1114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1114, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget1114 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1316 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1316);
                                                                                        i61 = i1316;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 200:
                                                                                case 201:
                                                                                    C$Label c$Label12 = c$LabelArr3[readInt(i40 + 1) + i44];
                                                                                    i59 = i40 + 5;
                                                                                    i47 = i59;
                                                                                    cArr4 = cArr2;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget1115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1115, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget1115 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget1116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1116, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget1116 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1317 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1317);
                                                                                        i61 = i1317;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case 202:
                                                                                case 203:
                                                                                case 204:
                                                                                case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                                                                case 206:
                                                                                case 207:
                                                                                case 208:
                                                                                case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                                                                                case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                                                                                case 211:
                                                                                case 212:
                                                                                case 213:
                                                                                case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
                                                                                case 215:
                                                                                case 216:
                                                                                case JfifUtil.MARKER_EOI /* 217 */:
                                                                                case JfifUtil.MARKER_SOS /* 218 */:
                                                                                case 219:
                                                                                    if (i45 < 218) {
                                                                                        i60 = i45 - 49;
                                                                                    } else {
                                                                                        i60 = i45 - 20;
                                                                                    }
                                                                                    C$Label c$Label13 = c$LabelArr3[readUnsignedShort(i40 + 1) + i44];
                                                                                    if (i60 != 167 && i60 != 168) {
                                                                                        createLabel(i44 + 3, c$LabelArr3);
                                                                                        z6 = true;
                                                                                    }
                                                                                    i59 = i40 + 3;
                                                                                    i47 = i59;
                                                                                    cArr4 = cArr2;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget1117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1117, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget1117 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget1118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1118, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget1118 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1318 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1318);
                                                                                        i61 = i1318;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
                                                                                    C$Label c$Label14 = c$LabelArr3[readInt(i40 + 1) + i44];
                                                                                    i39 = i39;
                                                                                    i47 = i40 + 5;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    cArr4 = cArr2;
                                                                                    z6 = true;
                                                                                    while (iArr != null) {
                                                                                        if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                            int typeAnnotationTarget1119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1119, cArr4), true);
                                                                                            readElementValues(null, typeAnnotationTarget1119 + 2, true, cArr4);
                                                                                        }
                                                                                        i24++;
                                                                                        typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                                    }
                                                                                    i61 = i25;
                                                                                    typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                                    while (iArr2 != null) {
                                                                                        if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                            int typeAnnotationTarget11110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                            lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11110, cArr4), false);
                                                                                            readElementValues(null, typeAnnotationTarget11110 + 2, true, cArr4);
                                                                                        }
                                                                                        int i1319 = i61 + 1;
                                                                                        typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1319);
                                                                                        i61 = i1319;
                                                                                        z6 = z6;
                                                                                    }
                                                                                    cArr2 = cArr4;
                                                                                    typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                                    z5 = z6;
                                                                                    i25 = i61;
                                                                                    i8 = i41;
                                                                                    i17 = i39;
                                                                                    c$LabelArr3 = c$LabelArr3;
                                                                                    lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                                    c$ClassReader3 = this;
                                                                                    i23 = i47;
                                                                                    i21 = i43;
                                                                                    i12 = i42;
                                                                                    break;
                                                                                default:
                                                                                    throw new AssertionError();
                                                                            }
                                                                        }
                                                                    }
                                                                    i40 = i23;
                                                                    i22 = i26;
                                                                    typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset;
                                                                    i41 = i8;
                                                                    i42 = i12;
                                                                    i43 = i21;
                                                                    i44 = i38;
                                                                    if (z5) {
                                                                        z6 = false;
                                                                    } else {
                                                                        z6 = z5;
                                                                    }
                                                                    i45 = bArr[i40] & 255;
                                                                    switch (i45) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                        case 3:
                                                                        case 4:
                                                                        case 5:
                                                                        case 6:
                                                                        case 7:
                                                                        case 8:
                                                                        case 9:
                                                                        case 10:
                                                                        case 11:
                                                                        case 12:
                                                                        case 13:
                                                                        case 14:
                                                                        case 15:
                                                                        case 46:
                                                                        case 47:
                                                                        case 48:
                                                                        case 49:
                                                                        case 50:
                                                                        case 51:
                                                                        case 52:
                                                                        case 53:
                                                                        case 79:
                                                                        case 80:
                                                                        case 81:
                                                                        case 82:
                                                                        case 83:
                                                                        case 84:
                                                                        case 85:
                                                                        case 86:
                                                                        case 87:
                                                                        case 88:
                                                                        case 89:
                                                                        case 90:
                                                                        case 91:
                                                                        case 92:
                                                                        case 93:
                                                                        case 94:
                                                                        case 95:
                                                                        case 96:
                                                                        case 97:
                                                                        case 98:
                                                                        case 99:
                                                                        case 100:
                                                                        case 101:
                                                                        case 102:
                                                                        case 103:
                                                                        case 104:
                                                                        case 105:
                                                                        case 106:
                                                                        case 107:
                                                                        case 108:
                                                                        case 109:
                                                                        case 110:
                                                                        case 111:
                                                                        case 112:
                                                                        case 113:
                                                                        case 114:
                                                                        case 115:
                                                                        case 116:
                                                                        case 117:
                                                                        case 118:
                                                                        case 119:
                                                                        case 120:
                                                                        case 121:
                                                                        case 122:
                                                                        case 123:
                                                                        case 124:
                                                                        case 125:
                                                                        case 126:
                                                                        case 127:
                                                                        case 128:
                                                                        case 129:
                                                                        case 130:
                                                                        case 131:
                                                                        case 133:
                                                                        case 134:
                                                                        case 135:
                                                                        case 136:
                                                                        case 137:
                                                                        case 138:
                                                                        case 139:
                                                                        case 140:
                                                                        case 141:
                                                                        case 142:
                                                                        case 143:
                                                                        case 144:
                                                                        case 145:
                                                                        case 146:
                                                                        case 147:
                                                                        case 148:
                                                                        case 149:
                                                                        case 150:
                                                                        case 151:
                                                                        case 152:
                                                                        case 172:
                                                                        case 173:
                                                                        case 174:
                                                                        case 175:
                                                                        case 176:
                                                                        case 177:
                                                                        case 190:
                                                                        case 191:
                                                                        case 194:
                                                                        case 195:
                                                                            i39 = i39;
                                                                            z6 = z6;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            i46 = i40 + 1;
                                                                            i47 = i46;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11111 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11112, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11112 + 2, true, cArr4);
                                                                                }
                                                                                int i13110 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13110);
                                                                                i61 = i13110;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 16:
                                                                        case 188:
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            cArr4 = cArr2;
                                                                            byte b8 = bArr[i40 + 1];
                                                                            i46 = i40 + 2;
                                                                            i47 = i46;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11113, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11113 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11114, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11114 + 2, true, cArr4);
                                                                                }
                                                                                int i13111 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111);
                                                                                i61 = i13111;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 17:
                                                                            i39 = i39;
                                                                            z6 = z6;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            readShort(i40 + 1);
                                                                            i46 = i40 + 3;
                                                                            i47 = i46;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11115, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11115 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11116, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11116 + 2, true, cArr4);
                                                                                }
                                                                                int i13112 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13112);
                                                                                i61 = i13112;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 18:
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            cArr4 = cArr2;
                                                                            lineNumberMethodVisitor.visitLdcInsn(readConst(bArr[i40 + 1] & 255, cArr4));
                                                                            i46 = i40 + 2;
                                                                            i47 = i46;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11117, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11117 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11118, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11118 + 2, true, cArr4);
                                                                                }
                                                                                int i13113 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13113);
                                                                                i61 = i13113;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 19:
                                                                        case 20:
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            cArr4 = cArr2;
                                                                            lineNumberMethodVisitor.visitLdcInsn(readConst(readUnsignedShort(i40 + 1), cArr4));
                                                                            i48 = i40 + 3;
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11119, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11119 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111110, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget111110 + 2, true, cArr4);
                                                                                }
                                                                                int i13114 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13114);
                                                                                i61 = i13114;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 21:
                                                                        case 22:
                                                                        case 23:
                                                                        case 24:
                                                                        case 25:
                                                                        case 54:
                                                                        case 55:
                                                                        case 56:
                                                                        case 57:
                                                                        case 58:
                                                                        case 169:
                                                                            i39 = i39;
                                                                            z6 = z6;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            byte b9 = bArr[i40 + 1];
                                                                            i48 = i40 + 2;
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget111111 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111112, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget111112 + 2, true, cArr4);
                                                                                }
                                                                                int i13115 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13115);
                                                                                i61 = i13115;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 26:
                                                                        case 27:
                                                                        case 28:
                                                                        case 29:
                                                                        case 30:
                                                                        case 31:
                                                                        case 32:
                                                                        case 33:
                                                                        case 34:
                                                                        case 35:
                                                                        case 36:
                                                                        case 37:
                                                                        case 38:
                                                                        case 39:
                                                                        case 40:
                                                                        case 41:
                                                                        case 42:
                                                                        case 43:
                                                                        case 44:
                                                                        case 45:
                                                                        case 59:
                                                                        case 60:
                                                                        case 61:
                                                                        case 62:
                                                                        case 63:
                                                                        case 64:
                                                                        case 65:
                                                                        case 66:
                                                                        case 67:
                                                                        case 68:
                                                                        case 69:
                                                                        case 70:
                                                                        case 71:
                                                                        case 72:
                                                                        case 73:
                                                                        case 74:
                                                                        case 75:
                                                                        case 76:
                                                                        case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                                                        case 78:
                                                                            i39 = i39;
                                                                            z6 = z6;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            i48 = i40 + 1;
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111113, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget111113 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111114, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget111114 + 2, true, cArr4);
                                                                                }
                                                                                int i13116 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13116);
                                                                                i61 = i13116;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 132:
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            cArr4 = cArr2;
                                                                            byte b10 = bArr[i40 + 1];
                                                                            byte b11 = bArr[i40 + 2];
                                                                            i48 = i40 + 3;
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111115, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget111115 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111116, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget111116 + 2, true, cArr4);
                                                                                }
                                                                                int i13117 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13117);
                                                                                i61 = i13117;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 153:
                                                                        case 154:
                                                                        case 155:
                                                                        case 156:
                                                                        case 157:
                                                                        case 158:
                                                                        case 159:
                                                                        case 160:
                                                                        case 161:
                                                                        case 162:
                                                                        case 163:
                                                                        case 164:
                                                                        case 165:
                                                                        case 166:
                                                                        case 167:
                                                                        case 168:
                                                                        case 198:
                                                                        case 199:
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            cArr4 = cArr2;
                                                                            C$Label c$Label15 = c$LabelArr3[readShort(i40 + 1) + i44];
                                                                            i48 = i40 + 3;
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget111117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111117, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget111117 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget111118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111118, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget111118 + 2, true, cArr4);
                                                                                }
                                                                                int i13118 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13118);
                                                                                i61 = i13118;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 170:
                                                                            i39 = i39;
                                                                            z6 = z6;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            int i148 = (4 - (i44 & 3)) + i40;
                                                                            C$Label c$Label16 = c$LabelArr3[readInt(i148) + i44];
                                                                            int i149 = readInt(i148 + 4);
                                                                            int i1410 = readInt(i148 + 8);
                                                                            i48 = i148 + 12;
                                                                            i49 = (i1410 - i149) + 1;
                                                                            c$LabelArr5 = new C$Label[i49];
                                                                            while (i50 < i49) {
                                                                                c$LabelArr5[i50] = c$LabelArr3[readInt(i48) + i44];
                                                                                i48 += 4;
                                                                            }
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget111119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111119, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget111119 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget1111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111110, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget1111110 + 2, true, cArr4);
                                                                                }
                                                                                int i13119 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13119);
                                                                                i61 = i13119;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 171:
                                                                            i39 = i39;
                                                                            z6 = z6;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            int i1411 = (4 - (i44 & 3)) + i40;
                                                                            C$Label c$Label17 = c$LabelArr3[readInt(i1411) + i44];
                                                                            i51 = readInt(i1411 + 4);
                                                                            i48 = i1411 + 8;
                                                                            iArr4 = new int[i51];
                                                                            c$LabelArr6 = new C$Label[i51];
                                                                            while (i52 < i51) {
                                                                                iArr4[i52] = readInt(i48);
                                                                                c$LabelArr6[i52] = c$LabelArr3[readInt(i48 + 4) + i44];
                                                                                i48 += 8;
                                                                            }
                                                                            i47 = i48;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z6;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget1111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget1111111 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget1111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111112, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget1111112 + 2, true, cArr4);
                                                                                }
                                                                                int i131110 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131110);
                                                                                i61 = i131110;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 178:
                                                                        case 179:
                                                                        case 180:
                                                                        case 181:
                                                                        case 182:
                                                                        case 183:
                                                                        case 184:
                                                                        case 185:
                                                                            i39 = i39;
                                                                            boolean z10 = z6;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            i53 = iArr8[readUnsignedShort(i40 + 1)];
                                                                            int i1412 = iArr8[readUnsignedShort(i53 + 2)];
                                                                            stringish = readStringish(i53, cArr4);
                                                                            utf8 = readUTF8(i1412, cArr4);
                                                                            utf9 = readUTF8(i1412 + 2, cArr4);
                                                                            if (i45 < 182) {
                                                                                LineNumbers.LineNumberReader lineNumberReader3 = LineNumbers.LineNumberReader.this;
                                                                                LineNumbers lineNumbers2 = LineNumbers.this;
                                                                                if (i45 != 181) {
                                                                                }
                                                                                i54 = i45;
                                                                                lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            } else {
                                                                                if (bArr[i53 - 1] == 11) {
                                                                                    z7 = true;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor6 = lineNumberMethodVisitor;
                                                                                lineNumberMethodVisitor6.visitMethodInsn(stringish, i45, utf8, utf9, z7);
                                                                                lineNumberMethodVisitor = lineNumberMethodVisitor6;
                                                                                i54 = i45;
                                                                            }
                                                                            if (i54 == 185) {
                                                                                i55 = i40 + 5;
                                                                            } else {
                                                                                i55 = i40 + 3;
                                                                            }
                                                                            i47 = i55;
                                                                            typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                            z6 = z10;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget1111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111113, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget1111113 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget1111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111114, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget1111114 + 2, true, cArr4);
                                                                                }
                                                                                int i131111 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131111);
                                                                                i61 = i131111;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 186:
                                                                            cArr4 = cArr2;
                                                                            int i1413 = iArr8[readUnsignedShort(i40 + 1)];
                                                                            int i1414 = iArr8[readUnsignedShort(i1413 + 2)];
                                                                            String utf14 = readUTF8(i1414, cArr4);
                                                                            String utf15 = readUTF8(i1414 + 2, cArr4);
                                                                            i39 = i39;
                                                                            int i1415 = this.bootstrapMethodOffsets[readUnsignedShort(i1413)];
                                                                            C$Handle c$Handle2 = (C$Handle) readConst(readUnsignedShort(i1415), cArr4);
                                                                            unsignedShort8 = readUnsignedShort(i1415 + 2);
                                                                            boolean z11 = z6;
                                                                            objArr = new Object[unsignedShort8];
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            i56 = i1415 + 4;
                                                                            i57 = 0;
                                                                            while (i57 < unsignedShort8) {
                                                                                objArr[i57] = readConst(readUnsignedShort(i56), cArr4);
                                                                                i56 += 2;
                                                                                i57++;
                                                                                unsignedShort8 = unsignedShort8;
                                                                            }
                                                                            lineNumberMethodVisitor.visitInvokeDynamicInsn(utf14, utf15, c$Handle2, objArr);
                                                                            i47 = i40 + 5;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            z6 = z11;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget1111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111115, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget1111115 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget1111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111116, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget1111116 + 2, true, cArr4);
                                                                                }
                                                                                int i131112 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131112);
                                                                                i61 = i131112;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 187:
                                                                        case 189:
                                                                        case 192:
                                                                        case 193:
                                                                            cArr4 = cArr2;
                                                                            readStringish(i40 + 1, cArr4);
                                                                            i58 = i40 + 3;
                                                                            i47 = i58;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget1111117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111117, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget1111117 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget1111118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111118, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget1111118 + 2, true, cArr4);
                                                                                }
                                                                                int i131113 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131113);
                                                                                i61 = i131113;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 196:
                                                                            cArr4 = cArr2;
                                                                            if ((bArr[i40 + 1] & 255) == 132) {
                                                                                readUnsignedShort(i40 + 2);
                                                                                readShort(i40 + 4);
                                                                                i58 = i40 + 6;
                                                                            } else {
                                                                                readUnsignedShort(i40 + 2);
                                                                                i58 = i40 + 4;
                                                                            }
                                                                            i47 = i58;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget1111119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111119, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget1111119 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111110, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11111110 + 2, true, cArr4);
                                                                                }
                                                                                int i131114 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131114);
                                                                                i61 = i131114;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 197:
                                                                            cArr4 = cArr2;
                                                                            readStringish(i40 + 1, cArr4);
                                                                            byte b12 = bArr[i40 + 3];
                                                                            i58 = i40 + 4;
                                                                            i47 = i58;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11111111 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111112, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11111112 + 2, true, cArr4);
                                                                                }
                                                                                int i131115 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131115);
                                                                                i61 = i131115;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 200:
                                                                        case 201:
                                                                            C$Label c$Label18 = c$LabelArr3[readInt(i40 + 1) + i44];
                                                                            i59 = i40 + 5;
                                                                            i47 = i59;
                                                                            cArr4 = cArr2;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111113, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11111113 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111114, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11111114 + 2, true, cArr4);
                                                                                }
                                                                                int i131116 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131116);
                                                                                i61 = i131116;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case 202:
                                                                        case 203:
                                                                        case 204:
                                                                        case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                                                        case 206:
                                                                        case 207:
                                                                        case 208:
                                                                        case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                                                                        case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                                                                        case 211:
                                                                        case 212:
                                                                        case 213:
                                                                        case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
                                                                        case 215:
                                                                        case 216:
                                                                        case JfifUtil.MARKER_EOI /* 217 */:
                                                                        case JfifUtil.MARKER_SOS /* 218 */:
                                                                        case 219:
                                                                            if (i45 < 218) {
                                                                                i60 = i45 - 49;
                                                                            } else {
                                                                                i60 = i45 - 20;
                                                                            }
                                                                            C$Label c$Label19 = c$LabelArr3[readUnsignedShort(i40 + 1) + i44];
                                                                            if (i60 != 167) {
                                                                                createLabel(i44 + 3, c$LabelArr3);
                                                                                z6 = true;
                                                                            }
                                                                            i59 = i40 + 3;
                                                                            i47 = i59;
                                                                            cArr4 = cArr2;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111115, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11111115 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111116, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11111116 + 2, true, cArr4);
                                                                                }
                                                                                int i131117 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131117);
                                                                                i61 = i131117;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
                                                                            C$Label c$Label110 = c$LabelArr3[readInt(i40 + 1) + i44];
                                                                            i39 = i39;
                                                                            i47 = i40 + 5;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            cArr4 = cArr2;
                                                                            z6 = true;
                                                                            while (iArr != null) {
                                                                                if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                    int typeAnnotationTarget11111117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111117, cArr4), true);
                                                                                    readElementValues(null, typeAnnotationTarget11111117 + 2, true, cArr4);
                                                                                }
                                                                                i24++;
                                                                                typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                            }
                                                                            i61 = i25;
                                                                            typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                            while (iArr2 != null) {
                                                                                if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                    int typeAnnotationTarget11111118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                    lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111118, cArr4), false);
                                                                                    readElementValues(null, typeAnnotationTarget11111118 + 2, true, cArr4);
                                                                                }
                                                                                int i131118 = i61 + 1;
                                                                                typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131118);
                                                                                i61 = i131118;
                                                                                z6 = z6;
                                                                            }
                                                                            cArr2 = cArr4;
                                                                            typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                            z5 = z6;
                                                                            i25 = i61;
                                                                            i8 = i41;
                                                                            i17 = i39;
                                                                            c$LabelArr3 = c$LabelArr3;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                            c$ClassReader3 = this;
                                                                            i23 = i47;
                                                                            i21 = i43;
                                                                            i12 = i42;
                                                                            break;
                                                                        default:
                                                                            throw new AssertionError();
                                                                    }
                                                                } else {
                                                                    c$ClassReader = c$ClassReader3;
                                                                    lineNumberMethodVisitor2 = lineNumberMethodVisitor;
                                                                    c$LabelArr4 = c$LabelArr3;
                                                                    cArr3 = cArr2;
                                                                    C$Label c$Label20 = c$LabelArr4[i8];
                                                                    i27 = i18;
                                                                    if (i27 != 0) {
                                                                        i33 = i19;
                                                                        if (i33 != 0) {
                                                                            unsignedShort7 = c$ClassReader.readUnsignedShort(i33) * 3;
                                                                            iArr3 = new int[unsignedShort7];
                                                                            i37 = i33 + 2;
                                                                            while (unsignedShort7 > 0) {
                                                                                iArr3[unsignedShort7 - 1] = i37 + 6;
                                                                                iArr3[unsignedShort7 - 2] = c$ClassReader.readUnsignedShort(i37 + 8);
                                                                                unsignedShort7 -= 3;
                                                                                iArr3[unsignedShort7] = c$ClassReader.readUnsignedShort(i37);
                                                                                i37 += 10;
                                                                            }
                                                                        } else {
                                                                            iArr3 = null;
                                                                        }
                                                                        unsignedShort5 = c$ClassReader.readUnsignedShort(i27);
                                                                        i34 = i27 + 2;
                                                                        while (true) {
                                                                            i35 = unsignedShort5 - 1;
                                                                            if (unsignedShort5 > 0) {
                                                                                unsignedShort6 = c$ClassReader.readUnsignedShort(i34);
                                                                                int unsignedShort26 = c$ClassReader.readUnsignedShort(i34 + 2);
                                                                                c$ClassReader.readUTF8(i34 + 4, cArr3);
                                                                                c$ClassReader.readUTF8(i34 + 6, cArr3);
                                                                                int unsignedShort27 = c$ClassReader.readUnsignedShort(i34 + 8);
                                                                                i34 += 10;
                                                                                if (iArr3 != null) {
                                                                                    for (i36 = 0; i36 < iArr3.length; i36 += 3) {
                                                                                        if (iArr3[i36] != unsignedShort6 && iArr3[i36 + 1] == unsignedShort27) {
                                                                                            c$ClassReader.readUTF8(iArr3[i36 + 2], cArr3);
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                C$Label c$Label21 = c$LabelArr4[unsignedShort6];
                                                                                C$Label c$Label22 = c$LabelArr4[unsignedShort6 + unsignedShort26];
                                                                                unsignedShort5 = i35;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (iArr != null) {
                                                                        length = iArr.length;
                                                                        i30 = 0;
                                                                        while (i30 < length) {
                                                                            i31 = iArr[i30];
                                                                            i32 = c$ClassReader.readByte(i31);
                                                                            if (i32 != 64 || i32 == 65) {
                                                                                int typeAnnotationTarget20 = c$ClassReader.readTypeAnnotationTarget(c$Context, i31);
                                                                                lineNumberMethodVisitor4 = lineNumberMethodVisitor2;
                                                                                lineNumberMethodVisitor4.visitLocalVariableAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$Context.currentLocalVariableAnnotationRangeStarts, c$Context.currentLocalVariableAnnotationRangeEnds, c$Context.currentLocalVariableAnnotationRangeIndices, c$ClassReader.readUTF8(typeAnnotationTarget20, cArr3), true);
                                                                                c$ClassReader.readElementValues(null, typeAnnotationTarget20 + 2, true, cArr3);
                                                                            } else {
                                                                                lineNumberMethodVisitor4 = lineNumberMethodVisitor2;
                                                                            }
                                                                            i30++;
                                                                            lineNumberMethodVisitor2 = lineNumberMethodVisitor4;
                                                                        }
                                                                    }
                                                                    lineNumberMethodVisitor3 = lineNumberMethodVisitor2;
                                                                    if (iArr2 != null) {
                                                                        for (int i150 : iArr2) {
                                                                            i29 = c$ClassReader.readByte(i150);
                                                                            if (i29 != 64 || i29 == 65) {
                                                                                int typeAnnotationTarget21 = c$ClassReader.readTypeAnnotationTarget(c$Context, i150);
                                                                                lineNumberMethodVisitor3.visitLocalVariableAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$Context.currentLocalVariableAnnotationRangeStarts, c$Context.currentLocalVariableAnnotationRangeEnds, c$Context.currentLocalVariableAnnotationRangeIndices, c$ClassReader.readUTF8(typeAnnotationTarget21, cArr3), false);
                                                                                c$ClassReader.readElementValues(null, typeAnnotationTarget21 + 2, true, cArr3);
                                                                            }
                                                                        }
                                                                    }
                                                                    while (c$Attribute2 != null) {
                                                                        C$Attribute c$Attribute5 = c$Attribute2.nextAttribute;
                                                                        c$Attribute2.nextAttribute = null;
                                                                        c$Attribute2 = c$Attribute5;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return i118;
                        }
                        i4 = i120;
                        if ((i4 & 2) != 0) {
                            lineNumberMethodVisitor = null;
                        } else {
                            lineNumberReader.pendingMethod = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, str2);
                            lineNumberReader.line = -1;
                            lineNumberMethodVisitor = lineNumberReader.new LineNumberMethodVisitor();
                        }
                        if (lineNumberMethodVisitor != null) {
                            z2 = true;
                            i5 = 4;
                            if (i100 != 0) {
                                i96 = c$ClassReader3.readByte(i100);
                                i97 = i100 + 1;
                                while (true) {
                                    i98 = i96 - 1;
                                    if (i96 > 0) {
                                        break;
                                        break;
                                    }
                                    lineNumberMethodVisitor.visitParameter(c$ClassReader3.readUnsignedShort(i97 + 2), c$ClassReader3.readUTF8(i97, cArr6));
                                    i97 += 4;
                                    i96 = i98;
                                }
                            }
                            if (i102 != 0) {
                                c$ClassReader3.readElementValue(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), i102, null, cArr6);
                            }
                            if (i103 != 0) {
                                unsignedShort21 = c$ClassReader3.readUnsignedShort(i103);
                                elementValues4 = i103 + 2;
                                while (true) {
                                    i95 = unsignedShort21 - 1;
                                    if (unsignedShort21 > 0) {
                                        break;
                                        break;
                                    }
                                    c$ClassReader3.readUTF8(elementValues4, cArr6);
                                    elementValues4 = c$ClassReader3.readElementValues(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), elementValues4 + 2, true, cArr6);
                                    unsignedShort21 = i95;
                                }
                            }
                            if (i104 != 0) {
                                unsignedShort20 = c$ClassReader3.readUnsignedShort(i104);
                                elementValues3 = i104 + 2;
                                while (true) {
                                    i94 = unsignedShort20 - 1;
                                    if (unsignedShort20 > 0) {
                                        break;
                                        break;
                                    }
                                    c$ClassReader3.readUTF8(elementValues3, cArr6);
                                    elementValues3 = c$ClassReader3.readElementValues(new LineNumbers.LineNumberReader.LineNumberAnnotationVisitor(), elementValues3 + 2, true, cArr6);
                                    unsignedShort20 = i94;
                                }
                            }
                            if (i105 != 0) {
                                unsignedShort19 = c$ClassReader3.readUnsignedShort(i105);
                                elementValues2 = i105 + 2;
                                while (true) {
                                    i93 = unsignedShort19 - 1;
                                    if (unsignedShort19 > 0) {
                                        break;
                                        break;
                                    }
                                    int typeAnnotationTarget22 = c$ClassReader3.readTypeAnnotationTarget(c$Context, elementValues2);
                                    lineNumberMethodVisitor.visitTypeAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$ClassReader3.readUTF8(typeAnnotationTarget22, cArr6), true);
                                    elementValues2 = c$ClassReader3.readElementValues(null, typeAnnotationTarget22 + 2, true, cArr6);
                                    unsignedShort19 = i93;
                                }
                            }
                            if (i119 != 0) {
                                unsignedShort18 = c$ClassReader3.readUnsignedShort(i119);
                                elementValues = i119 + 2;
                                while (true) {
                                    i92 = unsignedShort18 - 1;
                                    if (unsignedShort18 > 0) {
                                        break;
                                        break;
                                    }
                                    int typeAnnotationTarget23 = c$ClassReader3.readTypeAnnotationTarget(c$Context, elementValues);
                                    lineNumberMethodVisitor.visitTypeAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$ClassReader3.readUTF8(typeAnnotationTarget23, cArr6), false);
                                    elementValues = c$ClassReader3.readElementValues(null, typeAnnotationTarget23 + 2, true, cArr6);
                                    unsignedShort18 = i92;
                                }
                            }
                            if (i117 != 0) {
                                c$ClassReader3.readParameterAnnotations(lineNumberMethodVisitor, c$Context, i117, true);
                            }
                            i6 = i107;
                            if (i6 != 0) {
                                c$ClassReader3.readParameterAnnotations(lineNumberMethodVisitor, c$Context, i6, false);
                            }
                            c$Attribute = c$Attribute3;
                            while (c$Attribute != null) {
                                C$Attribute c$Attribute6 = c$Attribute.nextAttribute;
                                c$Attribute.nextAttribute = null;
                                c$Attribute = c$Attribute6;
                            }
                            i7 = i108;
                            if (i7 != 0) {
                                cArr = c$Context.charBuffer;
                                unsignedShort = c$ClassReader3.readUnsignedShort(i7);
                                unsignedShort2 = c$ClassReader3.readUnsignedShort(i7 + 2);
                                i8 = c$ClassReader3.readInt(i7 + 4);
                                i9 = i7 + 8;
                                bArr = c$ClassReader3.classFileBuffer;
                                if (i8 <= bArr.length - i9) {
                                    throw new IllegalArgumentException();
                                }
                                i10 = i9 + i8;
                                c$LabelArr = new C$Label[i8 + 1];
                                c$Context.currentMethodLabels = c$LabelArr;
                                i11 = i9;
                                while (true) {
                                    z3 = z2;
                                    i12 = i5;
                                    if (i11 < i10) {
                                        i85 = i11 - i9;
                                        switch (bArr[i11] & 255) {
                                            case 0:
                                            case 1:
                                            case 2:
                                            case 3:
                                            case 4:
                                            case 5:
                                            case 6:
                                            case 7:
                                            case 8:
                                            case 9:
                                            case 10:
                                            case 11:
                                            case 12:
                                            case 13:
                                            case 14:
                                            case 15:
                                            case 26:
                                            case 27:
                                            case 28:
                                            case 29:
                                            case 30:
                                            case 31:
                                            case 32:
                                            case 33:
                                            case 34:
                                            case 35:
                                            case 36:
                                            case 37:
                                            case 38:
                                            case 39:
                                            case 40:
                                            case 41:
                                            case 42:
                                            case 43:
                                            case 44:
                                            case 45:
                                            case 46:
                                            case 47:
                                            case 48:
                                            case 49:
                                            case 50:
                                            case 51:
                                            case 52:
                                            case 53:
                                            case 59:
                                            case 60:
                                            case 61:
                                            case 62:
                                            case 63:
                                            case 64:
                                            case 65:
                                            case 66:
                                            case 67:
                                            case 68:
                                            case 69:
                                            case 70:
                                            case 71:
                                            case 72:
                                            case 73:
                                            case 74:
                                            case 75:
                                            case 76:
                                            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                            case 78:
                                            case 79:
                                            case 80:
                                            case 81:
                                            case 82:
                                            case 83:
                                            case 84:
                                            case 85:
                                            case 86:
                                            case 87:
                                            case 88:
                                            case 89:
                                            case 90:
                                            case 91:
                                            case 92:
                                            case 93:
                                            case 94:
                                            case 95:
                                            case 96:
                                            case 97:
                                            case 98:
                                            case 99:
                                            case 100:
                                            case 101:
                                            case 102:
                                            case 103:
                                            case 104:
                                            case 105:
                                            case 106:
                                            case 107:
                                            case 108:
                                            case 109:
                                            case 110:
                                            case 111:
                                            case 112:
                                            case 113:
                                            case 114:
                                            case 115:
                                            case 116:
                                            case 117:
                                            case 118:
                                            case 119:
                                            case 120:
                                            case 121:
                                            case 122:
                                            case 123:
                                            case 124:
                                            case 125:
                                            case 126:
                                            case 127:
                                            case 128:
                                            case 129:
                                            case 130:
                                            case 131:
                                            case 133:
                                            case 134:
                                            case 135:
                                            case 136:
                                            case 137:
                                            case 138:
                                            case 139:
                                            case 140:
                                            case 141:
                                            case 142:
                                            case 143:
                                            case 144:
                                            case 145:
                                            case 146:
                                            case 147:
                                            case 148:
                                            case 149:
                                            case 150:
                                            case 151:
                                            case 152:
                                            case 172:
                                            case 173:
                                            case 174:
                                            case 175:
                                            case 176:
                                            case 177:
                                            case 190:
                                            case 191:
                                            case 194:
                                            case 195:
                                                i11++;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 16:
                                            case 18:
                                            case 21:
                                            case 22:
                                            case 23:
                                            case 24:
                                            case 25:
                                            case 54:
                                            case 55:
                                            case 56:
                                            case 57:
                                            case 58:
                                            case 169:
                                            case 188:
                                                i11 += 2;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 17:
                                            case 19:
                                            case 20:
                                            case 132:
                                            case 178:
                                            case 179:
                                            case 180:
                                            case 181:
                                            case 182:
                                            case 183:
                                            case 184:
                                            case 187:
                                            case 189:
                                            case 192:
                                            case 193:
                                                i11 += 3;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 153:
                                            case 154:
                                            case 155:
                                            case 156:
                                            case 157:
                                            case 158:
                                            case 159:
                                            case 160:
                                            case 161:
                                            case 162:
                                            case 163:
                                            case 164:
                                            case 165:
                                            case 166:
                                            case 167:
                                            case 168:
                                            case 198:
                                            case 199:
                                                createLabel(c$ClassReader3.readShort(i11 + 1) + i85, c$LabelArr);
                                                i11 += 3;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 170:
                                                int i1210 = (4 - (i85 & 3)) + i11;
                                                createLabel(c$ClassReader3.readInt(i1210) + i85, c$LabelArr);
                                                i86 = (c$ClassReader3.readInt(i1210 + 8) - c$ClassReader3.readInt(i1210 + 4)) + 1;
                                                i87 = i1210 + 12;
                                                while (true) {
                                                    i88 = i86 - 1;
                                                    if (i86 > 0) {
                                                        i11 = i87;
                                                        z2 = z3;
                                                        i5 = i12;
                                                    } else {
                                                        createLabel(c$ClassReader3.readInt(i87) + i85, c$LabelArr);
                                                        i87 += 4;
                                                        i86 = i88;
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 171:
                                                int i1211 = (4 - (i85 & 3)) + i11;
                                                createLabel(c$ClassReader3.readInt(i1211) + i85, c$LabelArr);
                                                i89 = c$ClassReader3.readInt(i1211 + 4);
                                                i87 = i1211 + 8;
                                                while (true) {
                                                    i90 = i89 - 1;
                                                    if (i89 > 0) {
                                                        i11 = i87;
                                                        z2 = z3;
                                                        i5 = i12;
                                                    } else {
                                                        createLabel(c$ClassReader3.readInt(i87 + 4) + i85, c$LabelArr);
                                                        i87 += 8;
                                                        i89 = i90;
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 185:
                                            case 186:
                                                i11 += 5;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 196:
                                                i91 = 255 & bArr[i11 + 1];
                                                if (i91 != 132) {
                                                    if (i91 != 169) {
                                                        switch (i91) {
                                                            default:
                                                                switch (i91) {
                                                                    case 54:
                                                                    case 55:
                                                                    case 56:
                                                                    case 57:
                                                                    case 58:
                                                                        break;
                                                                    default:
                                                                        throw new IllegalArgumentException();
                                                                }
                                                            case 21:
                                                            case 22:
                                                            case 23:
                                                            case 24:
                                                            case 25:
                                                                i11 += 4;
                                                                break;
                                                        }
                                                    }
                                                    i11 += 4;
                                                } else {
                                                    i11 += 6;
                                                }
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 197:
                                                i11 += 4;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 200:
                                            case 201:
                                            case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
                                                createLabel(c$ClassReader3.readInt(i11 + 1) + i85, c$LabelArr);
                                                i11 += 5;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            case 202:
                                            case 203:
                                            case 204:
                                            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                            case 206:
                                            case 207:
                                            case 208:
                                            case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                                            case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                                            case 211:
                                            case 212:
                                            case 213:
                                            case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
                                            case 215:
                                            case 216:
                                            case JfifUtil.MARKER_EOI /* 217 */:
                                            case JfifUtil.MARKER_SOS /* 218 */:
                                            case 219:
                                                createLabel(c$ClassReader3.readUnsignedShort(i11 + 1) + i85, c$LabelArr);
                                                i11 += 3;
                                                z2 = z3;
                                                i5 = i12;
                                                break;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                    } else {
                                        unsignedShort3 = c$ClassReader3.readUnsignedShort(i11);
                                        i13 = i11 + 2;
                                        while (true) {
                                            i14 = unsignedShort3 - 1;
                                            if (unsignedShort3 > 0) {
                                                createLabel(c$ClassReader3.readUnsignedShort(i13), c$LabelArr);
                                                createLabel(c$ClassReader3.readUnsignedShort(i13 + 2), c$LabelArr);
                                                createLabel(c$ClassReader3.readUnsignedShort(i13 + 4), c$LabelArr);
                                                c$ClassReader3.readUTF8(iArr8[c$ClassReader3.readUnsignedShort(i13 + 6)], cArr);
                                                i13 += 8;
                                                unsignedShort3 = i14;
                                            } else {
                                                z4 = z3;
                                                i15 = i13 + 2;
                                                unsignedShort4 = c$ClassReader3.readUnsignedShort(i13);
                                                i16 = 0;
                                                typeAnnotations = null;
                                                typeAnnotations2 = null;
                                                c$Attribute2 = null;
                                                i17 = 0;
                                                i18 = 0;
                                                i19 = 0;
                                                while (true) {
                                                    i20 = unsignedShort4 - 1;
                                                    if (unsignedShort4 > 0) {
                                                        i16 = i16;
                                                        utf10 = c$ClassReader3.readUTF8(i15, cArr);
                                                        i75 = i15;
                                                        i76 = c$ClassReader3.readInt(i75 + 2);
                                                        char[] cArr8 = cArr;
                                                        i77 = i75 + 6;
                                                        int i1212 = i10;
                                                        if ("LocalVariableTable".equals(utf10)) {
                                                            unsignedShort15 = c$ClassReader3.readUnsignedShort(i77);
                                                            i82 = i75 + 8;
                                                            while (true) {
                                                                i83 = unsignedShort15 - 1;
                                                                if (unsignedShort15 > 0) {
                                                                    unsignedShort16 = c$ClassReader3.readUnsignedShort(i82);
                                                                    c$Label4 = c$LabelArr[unsignedShort16];
                                                                    if (c$Label4 == null) {
                                                                        if (c$Label4 == null) {
                                                                            c$LabelArr[unsignedShort16] = new C$Label();
                                                                        }
                                                                        i84 = unsignedShort16;
                                                                        C$Label c$Label23 = c$LabelArr[i84];
                                                                        c$Label23.flags = (short) (c$Label23.flags | 1);
                                                                    } else {
                                                                        i84 = unsignedShort16;
                                                                    }
                                                                    unsignedShort17 = c$ClassReader3.readUnsignedShort(i82 + 2) + i84;
                                                                    c$Label5 = c$LabelArr[unsignedShort17];
                                                                    if (c$Label5 != null) {
                                                                        if (c$Label5 == null) {
                                                                            c$LabelArr[unsignedShort17] = new C$Label();
                                                                        }
                                                                        C$Label c$Label24 = c$LabelArr[unsignedShort17];
                                                                        c$Label24.flags = (short) (c$Label24.flags | 1);
                                                                    }
                                                                    i82 += 10;
                                                                    unsignedShort15 = i83;
                                                                } else {
                                                                    i18 = i77;
                                                                }
                                                            }
                                                        } else {
                                                            if ("LocalVariableTypeTable".equals(utf10)) {
                                                                i19 = i77;
                                                            } else {
                                                                if ("LineNumberTable".equals(utf10)) {
                                                                    unsignedShort12 = c$ClassReader3.readUnsignedShort(i77);
                                                                    i78 = i75 + 8;
                                                                    while (true) {
                                                                        i79 = unsignedShort12 - 1;
                                                                        if (unsignedShort12 > 0) {
                                                                            unsignedShort13 = c$ClassReader3.readUnsignedShort(i78);
                                                                            unsignedShort14 = c$ClassReader3.readUnsignedShort(i78 + 2);
                                                                            int i1213 = i78 + 4;
                                                                            c$Label2 = c$LabelArr[unsignedShort13];
                                                                            if (c$Label2 != null) {
                                                                                if (c$Label2 == null) {
                                                                                    c$LabelArr[unsignedShort13] = new C$Label();
                                                                                }
                                                                                C$Label c$Label25 = c$LabelArr[unsignedShort13];
                                                                                c$Label25.flags = (short) (c$Label25.flags | 1);
                                                                            }
                                                                            c$Label3 = c$LabelArr[unsignedShort13];
                                                                            if (c$Label3.lineNumber == 0) {
                                                                                c$Label3.lineNumber = (short) unsignedShort14;
                                                                                c$LabelArr = c$LabelArr;
                                                                            } else {
                                                                                if (c$Label3.otherLineNumbers == null) {
                                                                                    i80 = i12;
                                                                                    c$Label3.otherLineNumbers = new int[i80];
                                                                                } else {
                                                                                    i80 = i12;
                                                                                }
                                                                                iArr7 = c$Label3.otherLineNumbers;
                                                                                i81 = iArr7[0] + 1;
                                                                                iArr7[0] = i81;
                                                                                if (i81 >= iArr7.length) {
                                                                                    int[] iArr11 = new int[iArr7.length + 4];
                                                                                    System.arraycopy(iArr7, 0, iArr11, 0, iArr7.length);
                                                                                    c$Label3.otherLineNumbers = iArr11;
                                                                                }
                                                                                c$Label3.otherLineNumbers[i81] = unsignedShort14;
                                                                            }
                                                                            unsignedShort12 = i79;
                                                                            i78 = i1213;
                                                                            typeAnnotations2 = typeAnnotations2;
                                                                            typeAnnotations = typeAnnotations;
                                                                            c$LabelArr = c$LabelArr;
                                                                            i12 = 4;
                                                                        } else {
                                                                            iArr5 = typeAnnotations;
                                                                            iArr6 = typeAnnotations2;
                                                                            c$LabelArr9 = c$LabelArr;
                                                                            i12 = 4;
                                                                        }
                                                                    }
                                                                } else {
                                                                    iArr5 = typeAnnotations;
                                                                    iArr6 = typeAnnotations2;
                                                                    c$LabelArr9 = c$LabelArr;
                                                                    if ("RuntimeVisibleTypeAnnotations".equals(utf10)) {
                                                                        typeAnnotations = c$ClassReader3.readTypeAnnotations(lineNumberMethodVisitor, c$Context, i77, z3);
                                                                        typeAnnotations2 = iArr6;
                                                                    } else if ("RuntimeInvisibleTypeAnnotations".equals(utf10)) {
                                                                        typeAnnotations2 = c$ClassReader3.readTypeAnnotations(lineNumberMethodVisitor, c$Context, i77, false);
                                                                        typeAnnotations = iArr5;
                                                                    } else if ("StackMapTable".equals(utf10)) {
                                                                        i12 = 4;
                                                                        if ((c$Context.parsingOptions & 4) == 0) {
                                                                            i17 = i75 + 8;
                                                                            i16 = i77 + i76;
                                                                        }
                                                                        typeAnnotations2 = iArr6;
                                                                        typeAnnotations = iArr5;
                                                                    } else {
                                                                        i12 = 4;
                                                                        if ("StackMap".equals(utf10)) {
                                                                            C$Attribute attribute3 = c$ClassReader3.readAttribute(c$Context.attributePrototypes, utf10, i77, i76);
                                                                            attribute3.nextAttribute = c$Attribute2;
                                                                            c$Attribute2 = attribute3;
                                                                        } else if ((c$Context.parsingOptions & 4) == 0) {
                                                                            i17 = i75 + 8;
                                                                            i16 = i77 + i76;
                                                                            typeAnnotations2 = iArr6;
                                                                            typeAnnotations = iArr5;
                                                                            z4 = false;
                                                                        }
                                                                    }
                                                                    i12 = 4;
                                                                }
                                                                i16 = i16;
                                                                typeAnnotations2 = iArr6;
                                                                typeAnnotations = iArr5;
                                                            }
                                                            i15 = i76 + i77;
                                                            unsignedShort4 = i20;
                                                            i10 = i1212;
                                                            cArr = cArr8;
                                                            c$LabelArr = c$LabelArr9;
                                                            z3 = true;
                                                        }
                                                        c$LabelArr9 = c$LabelArr;
                                                        i16 = i16;
                                                        i15 = i76 + i77;
                                                        unsignedShort4 = i20;
                                                        i10 = i1212;
                                                        cArr = cArr8;
                                                        c$LabelArr = c$LabelArr9;
                                                        z3 = true;
                                                    } else {
                                                        i21 = i16;
                                                        iArr = typeAnnotations;
                                                        iArr2 = typeAnnotations2;
                                                        cArr2 = cArr;
                                                        i22 = i10;
                                                        c$LabelArr2 = c$LabelArr;
                                                        if (i17 != 0) {
                                                            c$Context.currentFrameOffset = -1;
                                                            c$Context.currentFrameLocalCount = 0;
                                                            c$Context.currentFrameLocalTypes = new Object[unsignedShort2];
                                                            c$Context.currentFrameStackTypes = new Object[unsignedShort];
                                                            i74 = i17;
                                                            while (i74 < i21 - 2) {
                                                                if (bArr[i74] == b2) {
                                                                    c$LabelArr8 = c$LabelArr2;
                                                                } else {
                                                                    c$LabelArr8 = c$LabelArr2;
                                                                }
                                                                i74++;
                                                                c$LabelArr2 = c$LabelArr8;
                                                                b2 = 8;
                                                            }
                                                        }
                                                        c$LabelArr3 = c$LabelArr2;
                                                        typeAnnotationBytecodeOffset = c$ClassReader3.getTypeAnnotationBytecodeOffset(iArr, 0);
                                                        typeAnnotationBytecodeOffset2 = c$ClassReader3.getTypeAnnotationBytecodeOffset(iArr2, 0);
                                                        i23 = i9;
                                                        z5 = false;
                                                        i24 = 0;
                                                        i25 = 0;
                                                        while (true) {
                                                            i26 = i22;
                                                            if (i23 < i26) {
                                                                i38 = i23 - i9;
                                                                c$Label = c$LabelArr3[i38];
                                                                if (c$Label == null) {
                                                                }
                                                                i39 = i17;
                                                                while (i39 != 0) {
                                                                    i62 = c$Context.currentFrameOffset;
                                                                    if (i62 != i38) {
                                                                    }
                                                                    if (i62 != -1) {
                                                                        z5 = false;
                                                                    }
                                                                    i21 = i21;
                                                                    if (i39 < i21) {
                                                                        int i1214 = i26;
                                                                        cArr5 = c$Context.charBuffer;
                                                                        i63 = i38;
                                                                        c$LabelArr7 = c$Context.currentMethodLabels;
                                                                        if (z4) {
                                                                            i64 = i39 + 1;
                                                                            i65 = bArr[i39] & 255;
                                                                        } else {
                                                                            c$Context.currentFrameOffset = -1;
                                                                            i64 = i39;
                                                                            i65 = 255;
                                                                        }
                                                                        if (i65 < 64) {
                                                                            i66 = i23;
                                                                            verificationTypeInfo = i64;
                                                                            i68 = i63;
                                                                        } else if (i65 < 128) {
                                                                            i66 = i23;
                                                                            i68 = i63;
                                                                            verificationTypeInfo = readVerificationTypeInfo(i64, c$Context.currentFrameStackTypes, 0, cArr5, c$LabelArr7);
                                                                            i65 -= 64;
                                                                        } else {
                                                                            i66 = i23;
                                                                            i67 = i64;
                                                                            i68 = i63;
                                                                            if (i65 >= 247) {
                                                                                throw new IllegalArgumentException();
                                                                            }
                                                                            int unsignedShort28 = readUnsignedShort(i67);
                                                                            verificationTypeInfo = i67 + 2;
                                                                            if (i65 == 247) {
                                                                                verificationTypeInfo = readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameStackTypes, 0, cArr5, c$LabelArr7);
                                                                            } else {
                                                                                if (i65 >= 248) {
                                                                                    if (i65 != 251) {
                                                                                        if (i65 < 255) {
                                                                                            i71 = i65 - 251;
                                                                                            i72 = i71;
                                                                                            i73 = 0;
                                                                                            while (i72 > 0) {
                                                                                                verificationTypeInfo = readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameLocalTypes, i73, cArr5, c$LabelArr7);
                                                                                                i72--;
                                                                                                i73++;
                                                                                                i71 = i71;
                                                                                            }
                                                                                            int i1215 = i71;
                                                                                            c$ClassReader2 = this;
                                                                                            c$Context.currentFrameLocalCount += i1215;
                                                                                        } else {
                                                                                            c$ClassReader2 = this;
                                                                                            unsignedShort9 = c$ClassReader2.readUnsignedShort(verificationTypeInfo);
                                                                                            verificationTypeInfo2 = i67 + 4;
                                                                                            c$Context.currentFrameLocalCount = unsignedShort9;
                                                                                            i69 = 0;
                                                                                            while (i69 < unsignedShort9) {
                                                                                                verificationTypeInfo2 = c$ClassReader2.readVerificationTypeInfo(verificationTypeInfo2, c$Context.currentFrameLocalTypes, i69, cArr5, c$LabelArr7);
                                                                                                i69++;
                                                                                                unsignedShort9 = unsignedShort9;
                                                                                            }
                                                                                            int i1216 = verificationTypeInfo2;
                                                                                            verificationTypeInfo = i1216 + 2;
                                                                                            i70 = 0;
                                                                                            while (i70 < unsignedShort10) {
                                                                                                verificationTypeInfo = c$ClassReader2.readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameStackTypes, i70, cArr5, c$LabelArr7);
                                                                                                i70++;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else if (i65 != 251) {
                                                                                    if (i65 < 255) {
                                                                                        i71 = i65 - 251;
                                                                                        i72 = i71;
                                                                                        i73 = 0;
                                                                                        while (i72 > 0) {
                                                                                            verificationTypeInfo = readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameLocalTypes, i73, cArr5, c$LabelArr7);
                                                                                            i72--;
                                                                                            i73++;
                                                                                            i71 = i71;
                                                                                        }
                                                                                        int i1217 = i71;
                                                                                        c$ClassReader2 = this;
                                                                                        c$Context.currentFrameLocalCount += i1217;
                                                                                    } else {
                                                                                        c$ClassReader2 = this;
                                                                                        unsignedShort9 = c$ClassReader2.readUnsignedShort(verificationTypeInfo);
                                                                                        verificationTypeInfo2 = i67 + 4;
                                                                                        c$Context.currentFrameLocalCount = unsignedShort9;
                                                                                        i69 = 0;
                                                                                        while (i69 < unsignedShort9) {
                                                                                            verificationTypeInfo2 = c$ClassReader2.readVerificationTypeInfo(verificationTypeInfo2, c$Context.currentFrameLocalTypes, i69, cArr5, c$LabelArr7);
                                                                                            i69++;
                                                                                            unsignedShort9 = unsignedShort9;
                                                                                        }
                                                                                        int i1218 = verificationTypeInfo2;
                                                                                        verificationTypeInfo = i1218 + 2;
                                                                                        i70 = 0;
                                                                                        while (i70 < unsignedShort10) {
                                                                                            verificationTypeInfo = c$ClassReader2.readVerificationTypeInfo(verificationTypeInfo, c$Context.currentFrameStackTypes, i70, cArr5, c$LabelArr7);
                                                                                            i70++;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i65 = unsignedShort28;
                                                                            }
                                                                            i65 = unsignedShort28;
                                                                        }
                                                                        int i1320 = i65 + 1 + c$Context.currentFrameOffset;
                                                                        c$Context.currentFrameOffset = i1320;
                                                                        createLabel(i1320, c$LabelArr7);
                                                                        i39 = verificationTypeInfo;
                                                                        i38 = i68;
                                                                        i23 = i66;
                                                                        i26 = i1214;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset;
                                                                        i12 = i12;
                                                                        i8 = i8;
                                                                    } else {
                                                                        i23 = i23;
                                                                        i8 = i8;
                                                                        i39 = 0;
                                                                    }
                                                                }
                                                                i40 = i23;
                                                                i22 = i26;
                                                                typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset;
                                                                i41 = i8;
                                                                i42 = i12;
                                                                i43 = i21;
                                                                i44 = i38;
                                                                if (z5) {
                                                                    z6 = false;
                                                                } else {
                                                                    z6 = z5;
                                                                }
                                                                i45 = bArr[i40] & 255;
                                                                switch (i45) {
                                                                    case 0:
                                                                    case 1:
                                                                    case 2:
                                                                    case 3:
                                                                    case 4:
                                                                    case 5:
                                                                    case 6:
                                                                    case 7:
                                                                    case 8:
                                                                    case 9:
                                                                    case 10:
                                                                    case 11:
                                                                    case 12:
                                                                    case 13:
                                                                    case 14:
                                                                    case 15:
                                                                    case 46:
                                                                    case 47:
                                                                    case 48:
                                                                    case 49:
                                                                    case 50:
                                                                    case 51:
                                                                    case 52:
                                                                    case 53:
                                                                    case 79:
                                                                    case 80:
                                                                    case 81:
                                                                    case 82:
                                                                    case 83:
                                                                    case 84:
                                                                    case 85:
                                                                    case 86:
                                                                    case 87:
                                                                    case 88:
                                                                    case 89:
                                                                    case 90:
                                                                    case 91:
                                                                    case 92:
                                                                    case 93:
                                                                    case 94:
                                                                    case 95:
                                                                    case 96:
                                                                    case 97:
                                                                    case 98:
                                                                    case 99:
                                                                    case 100:
                                                                    case 101:
                                                                    case 102:
                                                                    case 103:
                                                                    case 104:
                                                                    case 105:
                                                                    case 106:
                                                                    case 107:
                                                                    case 108:
                                                                    case 109:
                                                                    case 110:
                                                                    case 111:
                                                                    case 112:
                                                                    case 113:
                                                                    case 114:
                                                                    case 115:
                                                                    case 116:
                                                                    case 117:
                                                                    case 118:
                                                                    case 119:
                                                                    case 120:
                                                                    case 121:
                                                                    case 122:
                                                                    case 123:
                                                                    case 124:
                                                                    case 125:
                                                                    case 126:
                                                                    case 127:
                                                                    case 128:
                                                                    case 129:
                                                                    case 130:
                                                                    case 131:
                                                                    case 133:
                                                                    case 134:
                                                                    case 135:
                                                                    case 136:
                                                                    case 137:
                                                                    case 138:
                                                                    case 139:
                                                                    case 140:
                                                                    case 141:
                                                                    case 142:
                                                                    case 143:
                                                                    case 144:
                                                                    case 145:
                                                                    case 146:
                                                                    case 147:
                                                                    case 148:
                                                                    case 149:
                                                                    case 150:
                                                                    case 151:
                                                                    case 152:
                                                                    case 172:
                                                                    case 173:
                                                                    case 174:
                                                                    case 175:
                                                                    case 176:
                                                                    case 177:
                                                                    case 190:
                                                                    case 191:
                                                                    case 194:
                                                                    case 195:
                                                                        i39 = i39;
                                                                        z6 = z6;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        i46 = i40 + 1;
                                                                        i47 = i46;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget11111119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111119, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget11111119 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111110, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111110 + 2, true, cArr4);
                                                                            }
                                                                            int i131119 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i131119);
                                                                            i61 = i131119;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 16:
                                                                    case 188:
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        cArr4 = cArr2;
                                                                        byte b13 = bArr[i40 + 1];
                                                                        i46 = i40 + 2;
                                                                        i47 = i46;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111111 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111112, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111112 + 2, true, cArr4);
                                                                            }
                                                                            int i1311110 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311110);
                                                                            i61 = i1311110;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 17:
                                                                        i39 = i39;
                                                                        z6 = z6;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        readShort(i40 + 1);
                                                                        i46 = i40 + 3;
                                                                        i47 = i46;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111113, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111113 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111114, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111114 + 2, true, cArr4);
                                                                            }
                                                                            int i1311111 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311111);
                                                                            i61 = i1311111;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 18:
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        cArr4 = cArr2;
                                                                        lineNumberMethodVisitor.visitLdcInsn(readConst(bArr[i40 + 1] & 255, cArr4));
                                                                        i46 = i40 + 2;
                                                                        i47 = i46;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111115, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111115 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111116, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111116 + 2, true, cArr4);
                                                                            }
                                                                            int i1311112 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311112);
                                                                            i61 = i1311112;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 19:
                                                                    case 20:
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        cArr4 = cArr2;
                                                                        lineNumberMethodVisitor.visitLdcInsn(readConst(readUnsignedShort(i40 + 1), cArr4));
                                                                        i48 = i40 + 3;
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111117, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111117 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111118, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111118 + 2, true, cArr4);
                                                                            }
                                                                            int i1311113 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311113);
                                                                            i61 = i1311113;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 21:
                                                                    case 22:
                                                                    case 23:
                                                                    case 24:
                                                                    case 25:
                                                                    case 54:
                                                                    case 55:
                                                                    case 56:
                                                                    case 57:
                                                                    case 58:
                                                                    case 169:
                                                                        i39 = i39;
                                                                        z6 = z6;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        byte b14 = bArr[i40 + 1];
                                                                        i48 = i40 + 2;
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111119, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111119 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget1111111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111110, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget1111111110 + 2, true, cArr4);
                                                                            }
                                                                            int i1311114 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311114);
                                                                            i61 = i1311114;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 26:
                                                                    case 27:
                                                                    case 28:
                                                                    case 29:
                                                                    case 30:
                                                                    case 31:
                                                                    case 32:
                                                                    case 33:
                                                                    case 34:
                                                                    case 35:
                                                                    case 36:
                                                                    case 37:
                                                                    case 38:
                                                                    case 39:
                                                                    case 40:
                                                                    case 41:
                                                                    case 42:
                                                                    case 43:
                                                                    case 44:
                                                                    case 45:
                                                                    case 59:
                                                                    case 60:
                                                                    case 61:
                                                                    case 62:
                                                                    case 63:
                                                                    case 64:
                                                                    case 65:
                                                                    case 66:
                                                                    case 67:
                                                                    case 68:
                                                                    case 69:
                                                                    case 70:
                                                                    case 71:
                                                                    case 72:
                                                                    case 73:
                                                                    case 74:
                                                                    case 75:
                                                                    case 76:
                                                                    case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                                                    case 78:
                                                                        i39 = i39;
                                                                        z6 = z6;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        i48 = i40 + 1;
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget1111111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111111, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget1111111111 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget1111111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111112, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget1111111112 + 2, true, cArr4);
                                                                            }
                                                                            int i1311115 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311115);
                                                                            i61 = i1311115;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 132:
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        cArr4 = cArr2;
                                                                        byte b15 = bArr[i40 + 1];
                                                                        byte b16 = bArr[i40 + 2];
                                                                        i48 = i40 + 3;
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget1111111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111113, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget1111111113 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget1111111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111114, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget1111111114 + 2, true, cArr4);
                                                                            }
                                                                            int i1311116 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311116);
                                                                            i61 = i1311116;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 153:
                                                                    case 154:
                                                                    case 155:
                                                                    case 156:
                                                                    case 157:
                                                                    case 158:
                                                                    case 159:
                                                                    case 160:
                                                                    case 161:
                                                                    case 162:
                                                                    case 163:
                                                                    case 164:
                                                                    case 165:
                                                                    case 166:
                                                                    case 167:
                                                                    case 168:
                                                                    case 198:
                                                                    case 199:
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        cArr4 = cArr2;
                                                                        C$Label c$Label111 = c$LabelArr3[readShort(i40 + 1) + i44];
                                                                        i48 = i40 + 3;
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget1111111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111115, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget1111111115 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget1111111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111116, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget1111111116 + 2, true, cArr4);
                                                                            }
                                                                            int i1311117 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311117);
                                                                            i61 = i1311117;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 170:
                                                                        i39 = i39;
                                                                        z6 = z6;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        int i1416 = (4 - (i44 & 3)) + i40;
                                                                        C$Label c$Label112 = c$LabelArr3[readInt(i1416) + i44];
                                                                        int i1417 = readInt(i1416 + 4);
                                                                        int i1418 = readInt(i1416 + 8);
                                                                        i48 = i1416 + 12;
                                                                        i49 = (i1418 - i1417) + 1;
                                                                        c$LabelArr5 = new C$Label[i49];
                                                                        while (i50 < i49) {
                                                                            c$LabelArr5[i50] = c$LabelArr3[readInt(i48) + i44];
                                                                            i48 += 4;
                                                                        }
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget1111111117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111117, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget1111111117 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget1111111118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111118, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget1111111118 + 2, true, cArr4);
                                                                            }
                                                                            int i1311118 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311118);
                                                                            i61 = i1311118;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 171:
                                                                        i39 = i39;
                                                                        z6 = z6;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        int i1419 = (4 - (i44 & 3)) + i40;
                                                                        C$Label c$Label113 = c$LabelArr3[readInt(i1419) + i44];
                                                                        i51 = readInt(i1419 + 4);
                                                                        i48 = i1419 + 8;
                                                                        iArr4 = new int[i51];
                                                                        c$LabelArr6 = new C$Label[i51];
                                                                        while (i52 < i51) {
                                                                            iArr4[i52] = readInt(i48);
                                                                            c$LabelArr6[i52] = c$LabelArr3[readInt(i48 + 4) + i44];
                                                                            i48 += 8;
                                                                        }
                                                                        i47 = i48;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z6;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget1111111119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget1111111119, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget1111111119 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget11111111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111110, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget11111111110 + 2, true, cArr4);
                                                                            }
                                                                            int i1311119 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i1311119);
                                                                            i61 = i1311119;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 178:
                                                                    case 179:
                                                                    case 180:
                                                                    case 181:
                                                                    case 182:
                                                                    case 183:
                                                                    case 184:
                                                                    case 185:
                                                                        i39 = i39;
                                                                        boolean z12 = z6;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        i53 = iArr8[readUnsignedShort(i40 + 1)];
                                                                        int i14110 = iArr8[readUnsignedShort(i53 + 2)];
                                                                        stringish = readStringish(i53, cArr4);
                                                                        utf8 = readUTF8(i14110, cArr4);
                                                                        utf9 = readUTF8(i14110 + 2, cArr4);
                                                                        if (i45 < 182) {
                                                                            LineNumbers.LineNumberReader lineNumberReader4 = LineNumbers.LineNumberReader.this;
                                                                            LineNumbers lineNumbers3 = LineNumbers.this;
                                                                            if (i45 != 181) {
                                                                            }
                                                                            i54 = i45;
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        } else {
                                                                            if (bArr[i53 - 1] == 11) {
                                                                                z7 = true;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor7 = lineNumberMethodVisitor;
                                                                            lineNumberMethodVisitor7.visitMethodInsn(stringish, i45, utf8, utf9, z7);
                                                                            lineNumberMethodVisitor = lineNumberMethodVisitor7;
                                                                            i54 = i45;
                                                                        }
                                                                        if (i54 == 185) {
                                                                            i55 = i40 + 5;
                                                                        } else {
                                                                            i55 = i40 + 3;
                                                                        }
                                                                        i47 = i55;
                                                                        typeAnnotationBytecodeOffset3 = typeAnnotationBytecodeOffset3;
                                                                        z6 = z12;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget11111111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111111, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget11111111111 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget11111111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111112, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget11111111112 + 2, true, cArr4);
                                                                            }
                                                                            int i13111110 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111110);
                                                                            i61 = i13111110;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 186:
                                                                        cArr4 = cArr2;
                                                                        int i14111 = iArr8[readUnsignedShort(i40 + 1)];
                                                                        int i14112 = iArr8[readUnsignedShort(i14111 + 2)];
                                                                        String utf16 = readUTF8(i14112, cArr4);
                                                                        String utf17 = readUTF8(i14112 + 2, cArr4);
                                                                        i39 = i39;
                                                                        int i14113 = this.bootstrapMethodOffsets[readUnsignedShort(i14111)];
                                                                        C$Handle c$Handle3 = (C$Handle) readConst(readUnsignedShort(i14113), cArr4);
                                                                        unsignedShort8 = readUnsignedShort(i14113 + 2);
                                                                        boolean z13 = z6;
                                                                        objArr = new Object[unsignedShort8];
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        i56 = i14113 + 4;
                                                                        i57 = 0;
                                                                        while (i57 < unsignedShort8) {
                                                                            objArr[i57] = readConst(readUnsignedShort(i56), cArr4);
                                                                            i56 += 2;
                                                                            i57++;
                                                                            unsignedShort8 = unsignedShort8;
                                                                        }
                                                                        lineNumberMethodVisitor.visitInvokeDynamicInsn(utf16, utf17, c$Handle3, objArr);
                                                                        i47 = i40 + 5;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        z6 = z13;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget11111111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111113, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget11111111113 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget11111111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111114, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget11111111114 + 2, true, cArr4);
                                                                            }
                                                                            int i13111111 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111111);
                                                                            i61 = i13111111;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 187:
                                                                    case 189:
                                                                    case 192:
                                                                    case 193:
                                                                        cArr4 = cArr2;
                                                                        readStringish(i40 + 1, cArr4);
                                                                        i58 = i40 + 3;
                                                                        i47 = i58;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget11111111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111115, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget11111111115 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget11111111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111116, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget11111111116 + 2, true, cArr4);
                                                                            }
                                                                            int i13111112 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111112);
                                                                            i61 = i13111112;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 196:
                                                                        cArr4 = cArr2;
                                                                        if ((bArr[i40 + 1] & 255) == 132) {
                                                                            readUnsignedShort(i40 + 2);
                                                                            readShort(i40 + 4);
                                                                            i58 = i40 + 6;
                                                                        } else {
                                                                            readUnsignedShort(i40 + 2);
                                                                            i58 = i40 + 4;
                                                                        }
                                                                        i47 = i58;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget11111111117 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111117, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget11111111117 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget11111111118 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111118, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget11111111118 + 2, true, cArr4);
                                                                            }
                                                                            int i13111113 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111113);
                                                                            i61 = i13111113;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 197:
                                                                        cArr4 = cArr2;
                                                                        readStringish(i40 + 1, cArr4);
                                                                        byte b17 = bArr[i40 + 3];
                                                                        i58 = i40 + 4;
                                                                        i47 = i58;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget11111111119 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget11111111119, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget11111111119 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111111110 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111110, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111111110 + 2, true, cArr4);
                                                                            }
                                                                            int i13111114 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111114);
                                                                            i61 = i13111114;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 200:
                                                                    case 201:
                                                                        C$Label c$Label114 = c$LabelArr3[readInt(i40 + 1) + i44];
                                                                        i59 = i40 + 5;
                                                                        i47 = i59;
                                                                        cArr4 = cArr2;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111111111 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111111, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111111111 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111111112 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111112, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111111112 + 2, true, cArr4);
                                                                            }
                                                                            int i13111115 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111115);
                                                                            i61 = i13111115;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case 202:
                                                                    case 203:
                                                                    case 204:
                                                                    case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                                                    case 206:
                                                                    case 207:
                                                                    case 208:
                                                                    case ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS /* 209 */:
                                                                    case ErrorCode.TE_GET_AVAILABLE_REGIONS /* 210 */:
                                                                    case 211:
                                                                    case 212:
                                                                    case 213:
                                                                    case ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS /* 214 */:
                                                                    case 215:
                                                                    case 216:
                                                                    case JfifUtil.MARKER_EOI /* 217 */:
                                                                    case JfifUtil.MARKER_SOS /* 218 */:
                                                                    case 219:
                                                                        if (i45 < 218) {
                                                                            i60 = i45 - 49;
                                                                        } else {
                                                                            i60 = i45 - 20;
                                                                        }
                                                                        C$Label c$Label115 = c$LabelArr3[readUnsignedShort(i40 + 1) + i44];
                                                                        if (i60 != 167) {
                                                                            createLabel(i44 + 3, c$LabelArr3);
                                                                            z6 = true;
                                                                        }
                                                                        i59 = i40 + 3;
                                                                        i47 = i59;
                                                                        cArr4 = cArr2;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111111113 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111113, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111111113 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111111114 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111114, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111111114 + 2, true, cArr4);
                                                                            }
                                                                            int i13111116 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111116);
                                                                            i61 = i13111116;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    case ErrorCode.TE_UPDATE_TRANSPORTATION_MODE /* 220 */:
                                                                        C$Label c$Label116 = c$LabelArr3[readInt(i40 + 1) + i44];
                                                                        i39 = i39;
                                                                        i47 = i40 + 5;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        cArr4 = cArr2;
                                                                        z6 = true;
                                                                        while (iArr != null) {
                                                                            if (typeAnnotationBytecodeOffset3 == i44) {
                                                                                int typeAnnotationTarget111111111115 = readTypeAnnotationTarget(c$Context, iArr[i24]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111115, cArr4), true);
                                                                                readElementValues(null, typeAnnotationTarget111111111115 + 2, true, cArr4);
                                                                            }
                                                                            i24++;
                                                                            typeAnnotationBytecodeOffset3 = getTypeAnnotationBytecodeOffset(iArr, i24);
                                                                        }
                                                                        i61 = i25;
                                                                        typeAnnotationBytecodeOffset2 = typeAnnotationBytecodeOffset2;
                                                                        while (iArr2 != null) {
                                                                            if (typeAnnotationBytecodeOffset2 == i44) {
                                                                                int typeAnnotationTarget111111111116 = readTypeAnnotationTarget(c$Context, iArr2[i61]);
                                                                                lineNumberMethodVisitor.visitInsnAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, readUTF8(typeAnnotationTarget111111111116, cArr4), false);
                                                                                readElementValues(null, typeAnnotationTarget111111111116 + 2, true, cArr4);
                                                                            }
                                                                            int i13111117 = i61 + 1;
                                                                            typeAnnotationBytecodeOffset2 = getTypeAnnotationBytecodeOffset(iArr2, i13111117);
                                                                            i61 = i13111117;
                                                                            z6 = z6;
                                                                        }
                                                                        cArr2 = cArr4;
                                                                        typeAnnotationBytecodeOffset = typeAnnotationBytecodeOffset3;
                                                                        z5 = z6;
                                                                        i25 = i61;
                                                                        i8 = i41;
                                                                        i17 = i39;
                                                                        c$LabelArr3 = c$LabelArr3;
                                                                        lineNumberMethodVisitor = lineNumberMethodVisitor;
                                                                        c$ClassReader3 = this;
                                                                        i23 = i47;
                                                                        i21 = i43;
                                                                        i12 = i42;
                                                                        break;
                                                                    default:
                                                                        throw new AssertionError();
                                                                }
                                                            } else {
                                                                c$ClassReader = c$ClassReader3;
                                                                lineNumberMethodVisitor2 = lineNumberMethodVisitor;
                                                                c$LabelArr4 = c$LabelArr3;
                                                                cArr3 = cArr2;
                                                                C$Label c$Label26 = c$LabelArr4[i8];
                                                                i27 = i18;
                                                                if (i27 != 0) {
                                                                    i33 = i19;
                                                                    if (i33 != 0) {
                                                                        unsignedShort7 = c$ClassReader.readUnsignedShort(i33) * 3;
                                                                        iArr3 = new int[unsignedShort7];
                                                                        i37 = i33 + 2;
                                                                        while (unsignedShort7 > 0) {
                                                                            iArr3[unsignedShort7 - 1] = i37 + 6;
                                                                            iArr3[unsignedShort7 - 2] = c$ClassReader.readUnsignedShort(i37 + 8);
                                                                            unsignedShort7 -= 3;
                                                                            iArr3[unsignedShort7] = c$ClassReader.readUnsignedShort(i37);
                                                                            i37 += 10;
                                                                        }
                                                                    } else {
                                                                        iArr3 = null;
                                                                    }
                                                                    unsignedShort5 = c$ClassReader.readUnsignedShort(i27);
                                                                    i34 = i27 + 2;
                                                                    while (true) {
                                                                        i35 = unsignedShort5 - 1;
                                                                        if (unsignedShort5 > 0) {
                                                                            unsignedShort6 = c$ClassReader.readUnsignedShort(i34);
                                                                            int unsignedShort29 = c$ClassReader.readUnsignedShort(i34 + 2);
                                                                            c$ClassReader.readUTF8(i34 + 4, cArr3);
                                                                            c$ClassReader.readUTF8(i34 + 6, cArr3);
                                                                            int unsignedShort210 = c$ClassReader.readUnsignedShort(i34 + 8);
                                                                            i34 += 10;
                                                                            if (iArr3 != null) {
                                                                                while (i36 < iArr3.length) {
                                                                                    if (iArr3[i36] != unsignedShort6) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            C$Label c$Label27 = c$LabelArr4[unsignedShort6];
                                                                            C$Label c$Label28 = c$LabelArr4[unsignedShort6 + unsignedShort29];
                                                                            unsignedShort5 = i35;
                                                                        }
                                                                    }
                                                                }
                                                                if (iArr != null) {
                                                                    length = iArr.length;
                                                                    i30 = 0;
                                                                    while (i30 < length) {
                                                                        i31 = iArr[i30];
                                                                        i32 = c$ClassReader.readByte(i31);
                                                                        if (i32 != 64) {
                                                                            int typeAnnotationTarget24 = c$ClassReader.readTypeAnnotationTarget(c$Context, i31);
                                                                            lineNumberMethodVisitor4 = lineNumberMethodVisitor2;
                                                                            lineNumberMethodVisitor4.visitLocalVariableAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$Context.currentLocalVariableAnnotationRangeStarts, c$Context.currentLocalVariableAnnotationRangeEnds, c$Context.currentLocalVariableAnnotationRangeIndices, c$ClassReader.readUTF8(typeAnnotationTarget24, cArr3), true);
                                                                            c$ClassReader.readElementValues(null, typeAnnotationTarget24 + 2, true, cArr3);
                                                                        } else {
                                                                            int typeAnnotationTarget25 = c$ClassReader.readTypeAnnotationTarget(c$Context, i31);
                                                                            lineNumberMethodVisitor4 = lineNumberMethodVisitor2;
                                                                            lineNumberMethodVisitor4.visitLocalVariableAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$Context.currentLocalVariableAnnotationRangeStarts, c$Context.currentLocalVariableAnnotationRangeEnds, c$Context.currentLocalVariableAnnotationRangeIndices, c$ClassReader.readUTF8(typeAnnotationTarget25, cArr3), true);
                                                                            c$ClassReader.readElementValues(null, typeAnnotationTarget25 + 2, true, cArr3);
                                                                        }
                                                                        i30++;
                                                                        lineNumberMethodVisitor2 = lineNumberMethodVisitor4;
                                                                    }
                                                                }
                                                                lineNumberMethodVisitor3 = lineNumberMethodVisitor2;
                                                                if (iArr2 != null) {
                                                                    while (i28 < r0) {
                                                                        i29 = c$ClassReader.readByte(i150);
                                                                        if (i29 != 64) {
                                                                            int typeAnnotationTarget26 = c$ClassReader.readTypeAnnotationTarget(c$Context, i150);
                                                                            lineNumberMethodVisitor3.visitLocalVariableAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$Context.currentLocalVariableAnnotationRangeStarts, c$Context.currentLocalVariableAnnotationRangeEnds, c$Context.currentLocalVariableAnnotationRangeIndices, c$ClassReader.readUTF8(typeAnnotationTarget26, cArr3), false);
                                                                            c$ClassReader.readElementValues(null, typeAnnotationTarget26 + 2, true, cArr3);
                                                                        } else {
                                                                            int typeAnnotationTarget27 = c$ClassReader.readTypeAnnotationTarget(c$Context, i150);
                                                                            lineNumberMethodVisitor3.visitLocalVariableAnnotation(c$Context.currentTypeAnnotationTarget, c$Context.currentTypeAnnotationTargetPath, c$Context.currentLocalVariableAnnotationRangeStarts, c$Context.currentLocalVariableAnnotationRangeEnds, c$Context.currentLocalVariableAnnotationRangeIndices, c$ClassReader.readUTF8(typeAnnotationTarget27, cArr3), false);
                                                                            c$ClassReader.readElementValues(null, typeAnnotationTarget27 + 2, true, cArr3);
                                                                        }
                                                                    }
                                                                }
                                                                while (c$Attribute2 != null) {
                                                                    C$Attribute c$Attribute7 = c$Attribute2.nextAttribute;
                                                                    c$Attribute2.nextAttribute = null;
                                                                    c$Attribute2 = c$Attribute7;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return i118;
                    }

                    public final void readParameterAnnotations(LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor, C$Context c$Context, int i2, boolean z2) {
                        int elementValues = i2 + 1;
                        int i3 = this.classFileBuffer[i2] & 255;
                        char[] cArr = c$Context.charBuffer;
                        for (int i4 = 0; i4 < i3; i4++) {
                            int unsignedShort = readUnsignedShort(elementValues);
                            elementValues += 2;
                            while (true) {
                                int i5 = unsignedShort - 1;
                                if (unsignedShort > 0) {
                                    readUTF8(elementValues, cArr);
                                    elementValues = readElementValues(null, elementValues + 2, true, cArr);
                                    unsignedShort = i5;
                                }
                            }
                        }
                    }

                    public final short readShort(int i2) {
                        byte[] bArr = this.classFileBuffer;
                        return (short) ((bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8));
                    }

                    public final String readStringish(int i2, char[] cArr) {
                        return readUTF8(this.cpInfoOffsets[readUnsignedShort(i2)], cArr);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
                    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
                    public final int readTypeAnnotationTarget(C$Context c$Context, int i2) {
                        int i3;
                        int i4;
                        int i5 = readInt(i2);
                        int i6 = i5 >>> 24;
                        if (i6 != 0 && i6 != 1) {
                            switch (i6) {
                                case 16:
                                case 17:
                                case 18:
                                case 23:
                                    i3 = i5 & (-256);
                                    i4 = i2 + 3;
                                    break;
                                case 19:
                                case 20:
                                case 21:
                                    i3 = i5 & (-16777216);
                                    i4 = i2 + 1;
                                    break;
                                case 22:
                                    i3 = i5 & (-65536);
                                    i4 = i2 + 2;
                                    break;
                                default:
                                    switch (i6) {
                                        case 64:
                                        case 65:
                                            i3 = i5 & (-16777216);
                                            int unsignedShort = readUnsignedShort(i2 + 1);
                                            i4 = i2 + 3;
                                            c$Context.currentLocalVariableAnnotationRangeStarts = new C$Label[unsignedShort];
                                            c$Context.currentLocalVariableAnnotationRangeEnds = new C$Label[unsignedShort];
                                            c$Context.currentLocalVariableAnnotationRangeIndices = new int[unsignedShort];
                                            for (int i7 = 0; i7 < unsignedShort; i7++) {
                                                int unsignedShort2 = readUnsignedShort(i4);
                                                int unsignedShort3 = readUnsignedShort(i4 + 2);
                                                int unsignedShort4 = readUnsignedShort(i4 + 4);
                                                i4 += 6;
                                                c$Context.currentLocalVariableAnnotationRangeStarts[i7] = createLabel(unsignedShort2, c$Context.currentMethodLabels);
                                                c$Context.currentLocalVariableAnnotationRangeEnds[i7] = createLabel(unsignedShort2 + unsignedShort3, c$Context.currentMethodLabels);
                                                c$Context.currentLocalVariableAnnotationRangeIndices[i7] = unsignedShort4;
                                            }
                                            break;
                                        case 66:
                                            i3 = i5 & (-256);
                                            i4 = i2 + 3;
                                            break;
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                            i3 = i5 & (-16777216);
                                            i4 = i2 + 3;
                                            break;
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                            i3 = i5 & Colors.BLUE;
                                            i4 = i2 + 4;
                                            break;
                                        default:
                                            throw new IllegalArgumentException();
                                    }
                                    break;
                            }
                        } else {
                            i3 = i5 & (-65536);
                            i4 = i2 + 2;
                        }
                        c$Context.currentTypeAnnotationTarget = i3;
                        int i8 = readByte(i4);
                        c$Context.currentTypeAnnotationTargetPath = i8 == 0 ? null : new C$TypePath(this.classFileBuffer, i4);
                        return (i8 * 2) + i4 + 1;
                    }

                    /* JADX WARN: Code duplicated, block: B:15:0x004d A[FALL_THROUGH] */
                    public final int[] readTypeAnnotations(LineNumbers.LineNumberReader.LineNumberMethodVisitor lineNumberMethodVisitor, C$Context c$Context, int i2, boolean z2) {
                        int i3;
                        char[] cArr = c$Context.charBuffer;
                        int unsignedShort = readUnsignedShort(i2);
                        int[] iArr = new int[unsignedShort];
                        int elementValues = i2 + 2;
                        for (int i4 = 0; i4 < unsignedShort; i4++) {
                            iArr[i4] = elementValues;
                            int i5 = readInt(elementValues);
                            int i6 = i5 >>> 24;
                            if (i6 != 23) {
                                switch (i6) {
                                    default:
                                        switch (i6) {
                                            case 64:
                                            case 65:
                                                int unsignedShort2 = readUnsignedShort(elementValues + 1);
                                                i3 = elementValues + 3;
                                                while (true) {
                                                    int i7 = unsignedShort2 - 1;
                                                    if (unsignedShort2 > 0) {
                                                        int unsignedShort3 = readUnsignedShort(i3);
                                                        int unsignedShort4 = readUnsignedShort(i3 + 2);
                                                        i3 += 6;
                                                        createLabel(unsignedShort3, c$Context.currentMethodLabels);
                                                        createLabel(unsignedShort3 + unsignedShort4, c$Context.currentMethodLabels);
                                                        unsignedShort2 = i7;
                                                    }
                                                    break;
                                                }
                                                break;
                                            case 66:
                                            case 67:
                                            case 68:
                                            case 69:
                                            case 70:
                                                break;
                                            case 71:
                                            case 72:
                                            case 73:
                                            case 74:
                                            case 75:
                                                i3 = elementValues + 4;
                                                break;
                                            default:
                                                throw new IllegalArgumentException();
                                        }
                                    case 16:
                                    case 17:
                                    case 18:
                                        i3 = elementValues + 3;
                                        break;
                                }
                            } else {
                                i3 = elementValues + 3;
                            }
                            int i8 = readByte(i3);
                            if (i6 == 66) {
                                C$TypePath c$TypePath = i8 == 0 ? null : new C$TypePath(this.classFileBuffer, i3);
                                int iM$1 = Z$$ExternalSyntheticOutline0.m$1(i8, 2, 1, i3);
                                lineNumberMethodVisitor.visitTryCatchAnnotation(i5 & (-256), c$TypePath, readUTF8(iM$1, cArr), z2);
                                elementValues = readElementValues(null, iM$1 + 2, true, cArr);
                            } else {
                                elementValues = readElementValues(null, Z$$ExternalSyntheticOutline0.m$1(i8, 2, 3, i3), true, cArr);
                            }
                        }
                        return iArr;
                    }

                    public final String readUTF8(int i2, char[] cArr) {
                        int unsignedShort = readUnsignedShort(i2);
                        if (i2 == 0 || unsignedShort == 0) {
                            return null;
                        }
                        String[] strArr = this.constantUtf8Values;
                        String str = strArr[unsignedShort];
                        if (str != null) {
                            return str;
                        }
                        int i3 = this.cpInfoOffsets[unsignedShort];
                        String utf = readUtf(i3 + 2, cArr, readUnsignedShort(i3));
                        strArr[unsignedShort] = utf;
                        return utf;
                    }

                    public final int readUnsignedShort(int i2) {
                        byte[] bArr = this.classFileBuffer;
                        return (bArr[i2 + 1] & 255) | ((bArr[i2] & 255) << 8);
                    }

                    public final String readUtf(int i2, char[] cArr, int i3) {
                        int i4;
                        int i5 = i3 + i2;
                        int i6 = 0;
                        while (i2 < i5) {
                            int i7 = i2 + 1;
                            byte[] bArr = this.classFileBuffer;
                            byte b2 = bArr[i2];
                            if ((b2 & 128) == 0) {
                                cArr[i6] = (char) (b2 & 127);
                                i6++;
                                i2 = i7;
                            } else {
                                if ((b2 & ISO7816.INS_CREATE_FILE) == 192) {
                                    i4 = i6 + 1;
                                    i2 += 2;
                                    cArr[i6] = (char) (((b2 & Ascii.US) << 6) + (bArr[i7] & 63));
                                } else {
                                    i4 = i6 + 1;
                                    int i8 = i2 + 2;
                                    i2 += 3;
                                    cArr[i6] = (char) (((b2 & 15) << 12) + ((bArr[i7] & 63) << 6) + (bArr[i8] & 63));
                                }
                                i6 = i4;
                            }
                        }
                        return new String(cArr, 0, i6);
                    }

                    public final int readVerificationTypeInfo(int i2, Object[] objArr, int i3, char[] cArr, C$Label[] c$LabelArr) {
                        int i4 = i2 + 1;
                        switch (this.classFileBuffer[i2] & 255) {
                            case 0:
                                objArr[i3] = C$Opcodes.TOP;
                                return i4;
                            case 1:
                                objArr[i3] = C$Opcodes.INTEGER;
                                return i4;
                            case 2:
                                objArr[i3] = C$Opcodes.FLOAT;
                                return i4;
                            case 3:
                                objArr[i3] = C$Opcodes.DOUBLE;
                                return i4;
                            case 4:
                                objArr[i3] = C$Opcodes.LONG;
                                return i4;
                            case 5:
                                objArr[i3] = C$Opcodes.NULL;
                                return i4;
                            case 6:
                                objArr[i3] = C$Opcodes.UNINITIALIZED_THIS;
                                return i4;
                            case 7:
                                objArr[i3] = readStringish(i4, cArr);
                                break;
                            case 8:
                                objArr[i3] = createLabel(readUnsignedShort(i4), c$LabelArr);
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        return i2 + 3;
                    }
                }.accept(new LineNumberReader());
            } catch (UnsupportedOperationException unused2) {
            } catch (Throwable th) {
                try {
                    resourceAsStream.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
            try {
                resourceAsStream.close();
            } catch (IOException unused4) {
            }
        }
    }
}
