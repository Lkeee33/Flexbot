package com.google.inject.internal;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes15.dex */
public final class InternalFlags {
    private static final Logger logger = Logger.getLogger(InternalFlags.class.getName());
    private static final IncludeStackTraceOption INCLUDE_STACK_TRACES = (IncludeStackTraceOption) getSystemOption("guice_include_stack_traces", IncludeStackTraceOption.ONLY_FOR_DECLARING_SOURCE);
    private static final CustomClassLoadingOption CUSTOM_CLASS_LOADING = (CustomClassLoadingOption) getSystemOption("guice_custom_class_loading", CustomClassLoadingOption.BRIDGE, CustomClassLoadingOption.OFF);
    private static final NullableProvidesOption NULLABLE_PROVIDES = (NullableProvidesOption) getSystemOption("guice_check_nullable_provides_params", NullableProvidesOption.ERROR);
    private static final BytecodeGenOption BYTECODE_GEN_OPTION = (BytecodeGenOption) getSystemOption("guice_bytecode_gen_option", BytecodeGenOption.ENABLED);
    private static final ColorizeOption COLORIZE_OPTION = (ColorizeOption) getSystemOption("guice_colorize_error_messages", ColorizeOption.OFF);

    public enum BytecodeGenOption {
        DISABLED,
        ENABLED
    }

    public enum ColorizeOption {
        AUTO { // from class: com.google.inject.internal.InternalFlags.ColorizeOption.1
            @Override // com.google.inject.internal.InternalFlags.ColorizeOption
            public boolean enabled() {
                return (System.console() == null || System.getenv("TERM") == null) ? false : true;
            }
        },
        ON { // from class: com.google.inject.internal.InternalFlags.ColorizeOption.2
            @Override // com.google.inject.internal.InternalFlags.ColorizeOption
            public boolean enabled() {
                return true;
            }
        },
        OFF { // from class: com.google.inject.internal.InternalFlags.ColorizeOption.3
            @Override // com.google.inject.internal.InternalFlags.ColorizeOption
            public boolean enabled() {
                return false;
            }
        };

        public abstract boolean enabled();
    }

    public enum CustomClassLoadingOption {
        OFF,
        ANONYMOUS,
        BRIDGE,
        CHILD
    }

    public enum IncludeStackTraceOption {
        OFF,
        ONLY_FOR_DECLARING_SOURCE
    }

    public enum NullableProvidesOption {
        IGNORE,
        WARN,
        ERROR
    }

    private InternalFlags() {
    }

    public static boolean enableColorizeErrorMessages() {
        return COLORIZE_OPTION.enabled();
    }

    public static CustomClassLoadingOption getCustomClassLoadingOption() {
        return CUSTOM_CLASS_LOADING;
    }

    public static IncludeStackTraceOption getIncludeStackTraceOption() {
        return INCLUDE_STACK_TRACES;
    }

    public static NullableProvidesOption getNullableProvidesOption() {
        return NULLABLE_PROVIDES;
    }

    private static <T extends Enum<T>> T getSystemOption(String str, T t2) {
        return (T) getSystemOption(str, t2, t2);
    }

    private static <T extends Enum<T>> T getSystemOption(final String str, T t2, T t3) {
        Class declaringClass = t2.getDeclaringClass();
        String str2 = null;
        try {
            try {
                String str3 = (String) AccessController.doPrivileged(new PrivilegedAction<String>() { // from class: com.google.inject.internal.InternalFlags.1
                    @Override // java.security.PrivilegedAction
                    public final String run() {
                        return System.getProperty(str);
                    }
                });
                if (str3 != null) {
                    try {
                        if (str3.length() > 0) {
                            return (T) Enum.valueOf(declaringClass, str3);
                        }
                    } catch (IllegalArgumentException unused) {
                        str2 = str3;
                        logger.warning(str2 + " is not a valid flag value for " + str + ".  Values must be one of " + Arrays.asList((Enum[]) declaringClass.getEnumConstants()));
                        return t2;
                    }
                }
                return t2;
            } catch (IllegalArgumentException unused2) {
            }
        } catch (SecurityException unused3) {
            return t3;
        }
    }

    public static boolean isBytecodeGenEnabled() {
        return BYTECODE_GEN_OPTION == BytecodeGenOption.ENABLED;
    }
}
