package com.ryan.jmh_test;


import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * @author wenshuiqing
 * @description fastutil 集合测试
 * @date 2025-07-21 20:12
 */
@Warmup(iterations = 10, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 20, time = 2, timeUnit = TimeUnit.SECONDS)
@State(Scope.Thread)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Fork(value = 1, jvmArgs = {"-Xms2G", "-Xmx2G"})
public class FastutilSetTest {

    //    测试集合

    private static final LongOpenHashSet longOpenHashSet = new LongOpenHashSet();

    private static final HashSet<Long> hashSet = new HashSet<>();

    //    测试数组

    private static final long[] longs1 = new long[50000];

    private static final Long[] longs2 = new Long[50000];

    /**
     * 命中率
     */
    private static final double HIT_RATE = 0.9;

    /**
     * 忽略缓存
     */
    private static final boolean IGNORE_CACHE = false;

    @Setup
    public void setup() {
        int offset = IGNORE_CACHE ? 128 : 0;
        for (long i = offset; i < 300000 + offset; i++) {
            hashSet.add(i);
            longOpenHashSet.add(i);
        }

        Random random = new Random();
        int hitLen = (int) (longs1.length * HIT_RATE);
        for (int i = offset; i < hitLen + offset; i++) {
            long hit = random.nextInt(300000);

            longs1[i - offset] = hit;
            longs2[i - offset] = hit;
        }
        for (int i = hitLen + offset; i < 50000 + offset; i++) {
            long miss = random.nextLong(300000 + offset, 600000 + offset); // 未命中

            longs1[i - offset] = miss;
            longs2[i - offset] = miss;
        }

        System.out.println("====== Start Experiment: ====== \n" +
                "HIT_RATE = " + HIT_RATE + ", IGNORE_CACHE = " + IGNORE_CACHE);
    }

    @Benchmark
    public void testLongOpenHashSetWithBasic1(Blackhole bh) {
        for (long l : longs1) {
            bh.consume(longOpenHashSet.contains(l));
        }
    }

    @Benchmark
    public void testLongOpenHashSetWithPackage(Blackhole bh) {
        for (Long l : longs2) {
            bh.consume(longOpenHashSet.contains(l));
        }
    }

    @Benchmark
    public void testHashSetWithBasic(Blackhole bh) {
        for (long l : longs1) {
            bh.consume(hashSet.contains(l)); ;
        }
    }

    @Benchmark
    public void testHashSetWithPackage(Blackhole bh) {
        for (Long l : longs2) {
             bh.consume(hashSet.contains(l)); ;
        }
    }

    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(FastutilSetTest.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(opt).run();
    }

}
