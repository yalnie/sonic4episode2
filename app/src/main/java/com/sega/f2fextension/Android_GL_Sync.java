package com.sega.f2fextension;

/* JADX INFO: loaded from: classes.dex */
public class Android_GL_Sync {
    private static final long NANOS_IN_SECOND = 1000000000;
    private static boolean initialised;
    private static long nextFrame;
    private static long previousFrame;
    private static RunningAvg sleepDurations = new RunningAvg(10);
    private static RunningAvg yieldDurations = new RunningAvg(10);

    public static void sync(int r7) {
        if (r7 <= 0) {
            return;
        }
        if (!initialised) {
            initialise();
        }
        long time = getTime();
        long j = previousFrame;
        if (j != 0 && j > time) {
            long time2 = getTime();
            previousFrame = time2;
            nextFrame = time2;
            return;
        }
        try {
            long time3 = getTime();
            while (nextFrame - time3 > sleepDurations.avg()) {
                Thread.sleep(1L);
                RunningAvg runningAvg = sleepDurations;
                long time4 = getTime();
                runningAvg.add(time4 - time3);
                time3 = time4;
            }
            sleepDurations.dampenForLowResTicker();
            long time5 = getTime();
            while (nextFrame - time5 > yieldDurations.avg()) {
                Thread.yield();
                RunningAvg runningAvg2 = yieldDurations;
                long time6 = getTime();
                runningAvg2.add(time6 - time5);
                time5 = time6;
            }
        } catch (InterruptedException unused) {
        }
        previousFrame = getTime();
        nextFrame = Math.max(nextFrame + (NANOS_IN_SECOND / ((long) r7)), getTime());
        F2FAndroidJNI.glEventQueue(1.0f / r7);
    }

    private static void initialise() {
        initialised = true;
        sleepDurations.init(1000000L);
        yieldDurations.init((int) ((-(getTime() - getTime())) * 1.333d));
        nextFrame = getTime();
        if (System.getProperty("os.name").startsWith("Win")) {
            Thread thread = new Thread(new Runnable() { // from class: com.sega.f2fextension.Android_GL_Sync.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(Long.MAX_VALUE);
                    } catch (Exception unused) {
                    }
                }
            });
            thread.setName("LWJGL Timer");
            thread.setDaemon(true);
            thread.start();
        }
    }

    private static long getTime() {
        return (System.currentTimeMillis() * NANOS_IN_SECOND) / 1000;
    }

    private static class RunningAvg {
        private static final float DAMPEN_FACTOR = 0.9f;
        private static final long DAMPEN_THRESHOLD = 10000000;
        private int offset = 0;
        private final long[] slots;

        public RunningAvg(int r1) {
            this.slots = new long[r1];
        }

        public void init(long j) {
            while (true) {
                int r0 = this.offset;
                long[] jArr = this.slots;
                if (r0 >= jArr.length) {
                    return;
                }
                this.offset = r0 + 1;
                jArr[r0] = j;
            }
        }

        public void add(long j) {
            long[] jArr = this.slots;
            int r1 = this.offset;
            int r2 = r1 + 1;
            this.offset = r2;
            jArr[r1 % jArr.length] = j;
            this.offset = r2 % jArr.length;
        }

        public long avg() {
            long j = 0;
            int r2 = 0;
            while (true) {
                long[] jArr = this.slots;
                if (r2 < jArr.length) {
                    j += jArr[r2];
                    r2++;
                } else {
                    return j / ((long) jArr.length);
                }
            }
        }

        public void dampenForLowResTicker() {
            if (avg() <= DAMPEN_THRESHOLD) {
                return;
            }
            int r0 = 0;
            while (true) {
                long[] jArr = this.slots;
                if (r0 >= jArr.length) {
                    return;
                }
                jArr[r0] = (long) (jArr[r0] * DAMPEN_FACTOR);
                r0++;
            }
        }
    }
}
