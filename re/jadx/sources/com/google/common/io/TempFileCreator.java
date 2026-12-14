package com.google.common.io;

import a.Q$$ExternalSyntheticOutline0;
import androidx.media3.common.SimpleBasePlayer$$ExternalSyntheticLambda24;
import androidx.media3.common.SimpleBasePlayer$$ExternalSyntheticLambda25;
import com.facebook.react.runtime.ReactInstance$$ExternalSyntheticLambda1;
import com.google.common.base.StandardSystemProperty;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.file.FileSystems;
import java.nio.file.Paths;
import java.nio.file.attribute.AclEntry;
import java.nio.file.attribute.AclEntryFlag;
import java.nio.file.attribute.AclEntryPermission;
import java.nio.file.attribute.AclEntryType;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public abstract class TempFileCreator {
    static final TempFileCreator INSTANCE = pickSecureCreator();

    public static final class JavaIoCreator extends TempFileCreator {
        private static final int TEMP_DIR_ATTEMPTS = 10000;

        private JavaIoCreator() {
            super(0);
        }

        public /* synthetic */ JavaIoCreator(int i2) {
            this();
        }

        @Override // com.google.common.io.TempFileCreator
        public final File createTempDir() {
            File file = new File(StandardSystemProperty.JAVA_IO_TMPDIR.value());
            String str = System.currentTimeMillis() + "-";
            for (int i2 = 0; i2 < 10000; i2++) {
                File file2 = new File(file, str + i2);
                if (file2.mkdir()) {
                    return file2;
                }
            }
            throw new IllegalStateException(Q$$ExternalSyntheticOutline0.m("Failed to create directory within 10000 attempts (tried ", str, "0 to ", str, "9999)"));
        }
    }

    public static final class JavaNioCreator extends TempFileCreator {
        private static final PermissionSupplier directoryPermissions;
        private static final PermissionSupplier filePermissions;

        public interface PermissionSupplier {
            /* JADX INFO: renamed from: get */
            FileAttribute<?> mo10112get() throws IOException;
        }

        static {
            Set<String> setSupportedFileAttributeViews = FileSystems.getDefault().supportedFileAttributeViews();
            if (setSupportedFileAttributeViews.contains("posix")) {
                filePermissions = new ReactInstance$$ExternalSyntheticLambda1();
                directoryPermissions = new TempFileCreator$JavaNioCreator$$ExternalSyntheticLambda1();
            } else if (setSupportedFileAttributeViews.contains("acl")) {
                PermissionSupplier permissionSupplierUserPermissions = userPermissions();
                directoryPermissions = permissionSupplierUserPermissions;
                filePermissions = permissionSupplierUserPermissions;
            } else {
                TempFileCreator$JavaNioCreator$$ExternalSyntheticLambda2 tempFileCreator$JavaNioCreator$$ExternalSyntheticLambda2 = new TempFileCreator$JavaNioCreator$$ExternalSyntheticLambda2();
                directoryPermissions = tempFileCreator$JavaNioCreator$$ExternalSyntheticLambda2;
                filePermissions = tempFileCreator$JavaNioCreator$$ExternalSyntheticLambda2;
            }
        }

        private JavaNioCreator() {
            super(0);
        }

        public /* synthetic */ JavaNioCreator(int i2) {
            this();
        }

        private static String getUsername() {
            String strValue = StandardSystemProperty.USER_NAME.value();
            Objects.requireNonNull(strValue);
            try {
                Class<?> cls = Class.forName("java.lang.ProcessHandle");
                Class<?> cls2 = Class.forName("java.lang.ProcessHandle$Info");
                Class<?> cls3 = Class.forName("java.util.Optional");
                Method method = cls.getMethod("current", null);
                Method method2 = cls.getMethod("info", null);
                Object objInvoke = cls3.getMethod("orElse", Object.class).invoke(cls2.getMethod("user", null).invoke(method2.invoke(method.invoke(null, null), null), null), strValue);
                Objects.requireNonNull(objInvoke);
                return (String) objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException unused) {
                return strValue;
            } catch (InvocationTargetException e2) {
                Throwables.throwIfUnchecked(e2.getCause());
                return strValue;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$static$0() throws IOException {
            return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$static$1() throws IOException {
            return PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rwx------"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$static$2() throws IOException {
            throw new IOException("unrecognized FileSystem type " + FileSystems.getDefault());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$userPermissions$3(FileAttribute fileAttribute) throws IOException {
            return fileAttribute;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ FileAttribute lambda$userPermissions$4(IOException iOException) throws IOException {
            throw new IOException("Could not find user", iOException);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static PermissionSupplier userPermissions() {
            try {
                final ImmutableList immutableListOf = ImmutableList.of(AclEntry.newBuilder().setType(AclEntryType.ALLOW).setPrincipal(FileSystems.getDefault().getUserPrincipalLookupService().lookupPrincipalByName(getUsername())).setPermissions(EnumSet.allOf(AclEntryPermission.class)).setFlags(AclEntryFlag.DIRECTORY_INHERIT, AclEntryFlag.FILE_INHERIT).build());
                return new SimpleBasePlayer$$ExternalSyntheticLambda24(new FileAttribute<ImmutableList<AclEntry>>() { // from class: com.google.common.io.TempFileCreator.JavaNioCreator.1
                    @Override // java.nio.file.attribute.FileAttribute
                    public final String name() {
                        return "acl:acl";
                    }

                    @Override // java.nio.file.attribute.FileAttribute
                    public final ImmutableList<AclEntry> value() {
                        return immutableListOf;
                    }
                });
            } catch (IOException e2) {
                return new SimpleBasePlayer$$ExternalSyntheticLambda25(e2);
            }
        }

        @Override // com.google.common.io.TempFileCreator
        public final File createTempDir() {
            try {
                return java.nio.file.Files.createTempDirectory(Paths.get(StandardSystemProperty.JAVA_IO_TMPDIR.value(), new String[0]), null, directoryPermissions.mo10112get()).toFile();
            } catch (IOException e2) {
                throw new IllegalStateException("Failed to create directory", e2);
            }
        }
    }

    public static final class ThrowingCreator extends TempFileCreator {
        private static final String MESSAGE = "Guava cannot securely create temporary files or directories under SDK versions before Jelly Bean. You can create one yourself, either in the insecure default directory or in a more secure directory, such as context.getCacheDir(). For more information, see the Javadoc for Files.createTempDir().";

        private ThrowingCreator() {
            super(0);
        }

        public /* synthetic */ ThrowingCreator(int i2) {
            this();
        }

        @Override // com.google.common.io.TempFileCreator
        public final File createTempDir() {
            throw new IllegalStateException(MESSAGE);
        }
    }

    private TempFileCreator() {
    }

    public /* synthetic */ TempFileCreator(int i2) {
        this();
    }

    private static TempFileCreator pickSecureCreator() {
        int i2 = 0;
        try {
            try {
                return new JavaNioCreator(i2);
            } catch (ClassNotFoundException unused) {
                return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new ThrowingCreator(i2) : new JavaIoCreator(i2);
            }
        } catch (ClassNotFoundException unused2) {
            return new ThrowingCreator(i2);
        } catch (IllegalAccessException unused3) {
            return new ThrowingCreator(i2);
        } catch (NoSuchFieldException unused4) {
            return new ThrowingCreator(i2);
        }
    }

    public static void testMakingUserPermissionsFromScratch() throws IOException {
        JavaNioCreator.userPermissions().mo10112get();
    }

    public abstract File createTempDir();
}
