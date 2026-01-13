package org.test.feignclienttest;

import feign.Logger;
import feign.Request;
import feign.Response;
import feign.Util;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class SimpleFeignLogger extends Logger {

    private static final org.slf4j.Logger log =
            LoggerFactory.getLogger(SimpleFeignLogger.class);

    @Override
    protected void log(String configKey, String format, Object... args) {
        log.info(String.format(format, args));
    }

    @Override
    protected void logRequest(String configKey, Level logLevel, Request request) {
        String body = request.body() != null
                ? new String(request.body(), StandardCharsets.UTF_8)
                : "no-body";

        log(configKey,
                "\n[FEIGN-REQ] %s %s\nBody: %s",
                request.httpMethod(),
                request.url(),
                body
        );
    }

    @Override
    protected Response logAndRebufferResponse(
            String configKey, Level logLevel, Response response, long elapsedTime
    ) throws IOException {

        byte[] bodyData = response.body() != null
                ? Util.toByteArray(response.body().asInputStream())
                : null;

        String body = bodyData != null
                ? new String(bodyData, StandardCharsets.UTF_8)
                : "no-body";

        log(configKey,
                "\n[FEIGN-RES] Status: %d (%d ms)\nBody: %s",
                response.status(),
                elapsedTime,
                body
        );

        // phải rebuffer lại body để app còn đọc tiếp
        return response.toBuilder().body(bodyData).build();
    }
}
