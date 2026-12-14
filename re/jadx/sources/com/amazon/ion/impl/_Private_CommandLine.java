package com.amazon.ion.impl;

import a.F$$ExternalSyntheticOutline3;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.ion.IonType;
import com.amazon.ion.IonWriter;
import com.amazon.ion.system.IonTextWriterBuilder;
import com.amazon.ion.util.JarInfo;
import com.amazon.rabbit.poi.util.PoiStringUtilsKt;
import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public final class _Private_CommandLine {
    static final int argid_HELP = 3;
    static final int argid_INVALID = -1;
    static final int argid_VERSION = 2;
    static String errorMessage = null;
    static JarInfo info = null;
    static boolean printHelp = false;
    static boolean printVersion = false;

    private static void doPrintHelp() {
        System.out.println("ion-java -- Copyright (c) 2007-" + info.getBuildTime().getYear() + " Amazon.com");
        System.out.println("usage: java -jar <jar> <options>");
        System.out.println("options:");
        System.out.println("version\t\tprints current version entry");
        System.out.println("help\t\tprints this helpful message");
        if (errorMessage != null) {
            System.out.println();
            System.out.println(errorMessage);
        }
    }

    private static void doPrintVersion() throws IOException {
        IonTextWriterBuilder ionTextWriterBuilderPretty = IonTextWriterBuilder.pretty();
        ionTextWriterBuilderPretty.setCharset(IonTextWriterBuilder.ASCII);
        IonWriter ionWriterBuild = ionTextWriterBuilderPretty.build((Appendable) System.out);
        ionWriterBuild.stepIn(IonType.STRUCT);
        ionWriterBuild.setFieldName("version");
        ionWriterBuild.writeString(info.getProjectVersion());
        ionWriterBuild.setFieldName("build_time");
        ionWriterBuild.writeTimestamp(info.getBuildTime());
        ionWriterBuild.stepOut();
        ionWriterBuild.finish();
        System.out.println();
    }

    private static int getArgumentId(String str) {
        if (str.startsWith("-") && str.length() == 2) {
            char cCharAt = str.charAt(1);
            if (cCharAt == '?' || cCharAt == 'h') {
                return 3;
            }
            return cCharAt != 'v' ? -1 : 2;
        }
        if (str.startsWith(PoiStringUtilsKt.EMPTY_FIELD_VALUE) && str.length() > 2) {
            if (str.equals("--help")) {
                return 3;
            }
            if (str.equals("--version")) {
                return 2;
            }
        }
        return -1;
    }

    private static void invalid_arg(int i2, String str) {
        StringBuilder sb = new StringBuilder();
        F$$ExternalSyntheticOutline3.m(i2, errorMessage, "\narg[", "] \"", sb);
        errorMessage = G$$ExternalSyntheticOutline0.m(sb, str, "\" is unrecognized or invalid.");
        printHelp = true;
    }

    public static void main(String[] strArr) throws IOException {
        process_command_line(strArr);
        info = new JarInfo();
        if (printVersion) {
            doPrintVersion();
        }
        if (printHelp) {
            doPrintHelp();
        }
    }

    private static void process_command_line(String[] strArr) {
        if (strArr.length == 0) {
            printHelp = true;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (str != null && str.length() >= 1) {
                int argumentId = getArgumentId(str);
                if (argumentId == 2) {
                    printVersion = true;
                } else if (argumentId != 3) {
                    invalid_arg(i2, str);
                } else {
                    printHelp = true;
                }
            }
        }
    }
}
