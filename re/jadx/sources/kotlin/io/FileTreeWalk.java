package kotlin.io;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: FileTreeWalk.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class FileTreeWalk implements Sequence<File> {
    public final FileWalkDirection direction;
    public final Function2<File, IOException, Unit> onFail;
    public final File start;

    /* JADX INFO: compiled from: FileTreeWalk.kt */
    public static abstract class DirectoryState extends WalkState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DirectoryState(File rootDir) {
            super(rootDir);
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        }
    }

    /* JADX INFO: compiled from: FileTreeWalk.kt */
    public final class FileTreeWalkIterator extends AbstractIterator<File> {
        public final ArrayDeque<WalkState> state;

        /* JADX INFO: compiled from: FileTreeWalk.kt */
        public final class BottomUpDirectoryState extends DirectoryState {
            public boolean failed;
            public int fileIndex;
            public File[] fileList;
            public boolean rootVisited;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BottomUpDirectoryState(FileTreeWalkIterator fileTreeWalkIterator, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.this$0 = fileTreeWalkIterator;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x003f  */
            /* JADX WARN: Code duplicated, block: B:21:0x0047  */
            /* JADX WARN: Code duplicated, block: B:25:0x0059  */
            /* JADX WARN: Code duplicated, block: B:27:0x005c  */
            /* JADX WARN: Code duplicated, block: B:29:0x0062  */
            @Override // kotlin.io.FileTreeWalk.WalkState
            public final File step() {
                File[] fileArr;
                Function1 function1Access$getOnLeave$p;
                int i2;
                FileTreeWalk fileTreeWalk = FileTreeWalk.this;
                boolean z2 = this.failed;
                File file = this.root;
                if (z2 || this.fileList != null) {
                    fileArr = this.fileList;
                    if (fileArr != null) {
                        i2 = this.fileIndex;
                        Intrinsics.checkNotNull(fileArr);
                        if (i2 < fileArr.length) {
                            File[] fileArr2 = this.fileList;
                            Intrinsics.checkNotNull(fileArr2);
                            int i3 = this.fileIndex;
                            this.fileIndex = i3 + 1;
                            return fileArr2[i3];
                        }
                    }
                    if (!this.rootVisited) {
                        this.rootVisited = true;
                        return file;
                    }
                    function1Access$getOnLeave$p = FileTreeWalk.access$getOnLeave$p(fileTreeWalk);
                    if (function1Access$getOnLeave$p != null) {
                        function1Access$getOnLeave$p.invoke(file);
                    }
                } else {
                    Function1 function1Access$getOnEnter$p = FileTreeWalk.access$getOnEnter$p(fileTreeWalk);
                    if (function1Access$getOnEnter$p == null || ((Boolean) function1Access$getOnEnter$p.invoke(file)).booleanValue()) {
                        File[] fileArrListFiles = file.listFiles();
                        this.fileList = fileArrListFiles;
                        if (fileArrListFiles == null) {
                            Function2 function2 = fileTreeWalk.onFail;
                            if (function2 != null) {
                                function2.invoke(file, new AccessDeniedException(file));
                            }
                            this.failed = true;
                        }
                        fileArr = this.fileList;
                        if (fileArr != null) {
                            i2 = this.fileIndex;
                            Intrinsics.checkNotNull(fileArr);
                            if (i2 < fileArr.length) {
                                File[] fileArr3 = this.fileList;
                                Intrinsics.checkNotNull(fileArr3);
                                int i4 = this.fileIndex;
                                this.fileIndex = i4 + 1;
                                return fileArr3[i4];
                            }
                        }
                        if (!this.rootVisited) {
                            this.rootVisited = true;
                            return file;
                        }
                        function1Access$getOnLeave$p = FileTreeWalk.access$getOnLeave$p(fileTreeWalk);
                        if (function1Access$getOnLeave$p != null) {
                            function1Access$getOnLeave$p.invoke(file);
                        }
                    }
                }
                return null;
            }
        }

        /* JADX INFO: compiled from: FileTreeWalk.kt */
        public final class SingleFileState extends WalkState {
            public boolean visited;

            @Override // kotlin.io.FileTreeWalk.WalkState
            public final File step() {
                if (this.visited) {
                    return null;
                }
                this.visited = true;
                return this.root;
            }
        }

        /* JADX INFO: compiled from: FileTreeWalk.kt */
        public final class TopDownDirectoryState extends DirectoryState {
            public int fileIndex;
            public File[] fileList;
            public boolean rootVisited;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TopDownDirectoryState(FileTreeWalkIterator fileTreeWalkIterator, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.this$0 = fileTreeWalkIterator;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0039  */
            /* JADX WARN: Code duplicated, block: B:22:0x003d  */
            /* JADX WARN: Code duplicated, block: B:29:0x0057  */
            /* JADX WARN: Code duplicated, block: B:33:0x0063  */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
            
                if (r1.length == 0) goto L31;
             */
            @Override // kotlin.io.FileTreeWalk.WalkState
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.io.File step() {
                /*
                    r5 = this;
                    kotlin.io.FileTreeWalk$FileTreeWalkIterator r0 = r5.this$0
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    boolean r1 = r5.rootVisited
                    r2 = 0
                    java.io.File r3 = r5.root
                    if (r1 != 0) goto L22
                    kotlin.jvm.functions.Function1 r0 = kotlin.io.FileTreeWalk.access$getOnEnter$p(r0)
                    if (r0 == 0) goto L1e
                    java.lang.Object r0 = r0.invoke(r3)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L1e
                    goto L66
                L1e:
                    r0 = 1
                    r5.rootVisited = r0
                    return r3
                L22:
                    java.io.File[] r1 = r5.fileList
                    if (r1 == 0) goto L39
                    int r4 = r5.fileIndex
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    int r1 = r1.length
                    if (r4 >= r1) goto L2f
                    goto L39
                L2f:
                    kotlin.jvm.functions.Function1 r5 = kotlin.io.FileTreeWalk.access$getOnLeave$p(r0)
                    if (r5 == 0) goto L66
                    r5.invoke(r3)
                    return r2
                L39:
                    java.io.File[] r1 = r5.fileList
                    if (r1 != 0) goto L67
                    java.io.File[] r1 = r3.listFiles()
                    r5.fileList = r1
                    if (r1 != 0) goto L53
                    kotlin.jvm.functions.Function2 r1 = kotlin.io.FileTreeWalk.access$getOnFail$p(r0)
                    if (r1 == 0) goto L53
                    kotlin.io.AccessDeniedException r4 = new kotlin.io.AccessDeniedException
                    r4.<init>(r3)
                    r1.invoke(r3, r4)
                L53:
                    java.io.File[] r1 = r5.fileList
                    if (r1 == 0) goto L5d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    int r1 = r1.length
                    if (r1 != 0) goto L67
                L5d:
                    kotlin.jvm.functions.Function1 r5 = kotlin.io.FileTreeWalk.access$getOnLeave$p(r0)
                    if (r5 == 0) goto L66
                    r5.invoke(r3)
                L66:
                    return r2
                L67:
                    java.io.File[] r0 = r5.fileList
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    int r1 = r5.fileIndex
                    int r2 = r1 + 1
                    r5.fileIndex = r2
                    r5 = r0[r1]
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FileTreeWalk.FileTreeWalkIterator.TopDownDirectoryState.step():java.io.File");
            }
        }

        /* JADX INFO: compiled from: FileTreeWalk.kt */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public FileTreeWalkIterator() {
            ArrayDeque<WalkState> arrayDeque = new ArrayDeque<>();
            this.state = arrayDeque;
            if (FileTreeWalk.this.start.isDirectory()) {
                arrayDeque.push(directoryState(FileTreeWalk.this.start));
            } else {
                if (!FileTreeWalk.this.start.isFile()) {
                    super.state = 2;
                    return;
                }
                File rootFile = FileTreeWalk.this.start;
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                arrayDeque.push(new SingleFileState(rootFile));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.AbstractIterator
        public final void computeNext() {
            T t2;
            while (true) {
                ArrayDeque<WalkState> arrayDeque = this.state;
                WalkState walkStatePeek = arrayDeque.peek();
                if (walkStatePeek == null) {
                    t2 = 0;
                    break;
                }
                File fileStep = walkStatePeek.step();
                if (fileStep == null) {
                    arrayDeque.pop();
                } else {
                    if (Intrinsics.areEqual(fileStep, walkStatePeek.root) || !fileStep.isDirectory() || arrayDeque.size() >= FileTreeWalk.access$getMaxDepth$p(FileTreeWalk.this)) {
                        t2 = fileStep;
                        break;
                    }
                    arrayDeque.push(directoryState(fileStep));
                }
            }
            if (t2 == 0) {
                super.state = 2;
            } else {
                this.nextValue = t2;
                super.state = 1;
            }
        }

        public final DirectoryState directoryState(File file) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[FileTreeWalk.this.direction.ordinal()];
            if (i2 == 1) {
                return new TopDownDirectoryState(this, file);
            }
            if (i2 == 2) {
                return new BottomUpDirectoryState(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: FileTreeWalk.kt */
    public static abstract class WalkState {
        public final File root;

        public WalkState(File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.root = root;
        }

        public abstract File step();
    }

    public FileTreeWalk(File file, FileWalkDirection fileWalkDirection, FilesKt__UtilsKt$$ExternalSyntheticLambda0 filesKt__UtilsKt$$ExternalSyntheticLambda0) {
        this.start = file;
        this.direction = fileWalkDirection;
        this.onFail = filesKt__UtilsKt$$ExternalSyntheticLambda0;
    }

    public static final /* synthetic */ int access$getMaxDepth$p(FileTreeWalk fileTreeWalk) {
        fileTreeWalk.getClass();
        return Integer.MAX_VALUE;
    }

    public static final /* synthetic */ Function1 access$getOnEnter$p(FileTreeWalk fileTreeWalk) {
        fileTreeWalk.getClass();
        return null;
    }

    public static final /* synthetic */ Function1 access$getOnLeave$p(FileTreeWalk fileTreeWalk) {
        fileTreeWalk.getClass();
        return null;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator<File> iterator() {
        return new FileTreeWalkIterator();
    }
}
