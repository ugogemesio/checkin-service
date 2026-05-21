package uff.gemesio.ugo.checkin_service.util;

import java.util.UUID;

public final class TraceIdUtil {

    private TraceIdUtil() {
    }

    public static String traceId() {
        return UUID.randomUUID().toString();
    }
}
