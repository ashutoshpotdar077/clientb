package com.tfl.clientb.util;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicLong;

public class TrxIdGenerator {

    private static final AtomicLong SEQ = new AtomicLong(1);

    public static String generate() {
        return "TRX-" + LocalDate.now() + "-" +
                String.format("%06d", SEQ.getAndIncrement());
    }
}
