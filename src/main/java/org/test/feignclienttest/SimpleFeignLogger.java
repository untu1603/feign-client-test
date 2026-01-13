package org.test.feignclienttest;

import feign.Logger;
import feign.Request;
import feign.Response;
import feign.Util;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;

public class SimpleFeignLogger extends Logger {

    private static final org.slf4j.Logger log =
            LoggerFactory.getLogger(SimpleFeignLogger.class);

    // log tối đa 5KB body
    private static final int MAX_BODY_LOG = 5 * 1024;

    @Override
    protected void log(String configKey, String format, Object... args) {
        log.info(String.format(format, args));
    }

    @Override
    protected void logRequest(String configKey, Level logLevel, Request request) {

        if (shouldSkipRequestBody(request.headers())) {
            log(configKey,
                    "\n[FEIGN-REQ] %s %s\nBinary or multipart request (body skipped)",
                    request.httpMethod(), request.url());
            return;
        }

        String body = extractBody(request.body());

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

        if (shouldSkipResponseBody(response.headers())) {
            log(configKey,
                    "\n[FEIGN-RES] Status: %d (%d ms)\nDownload/Binary response (body skipped)",
                    response.status(), elapsedTime);
            return response; // KHÔNG đọc body
        }

        byte[] bodyData = response.body() != null
                ? Util.toByteArray(response.body().asInputStream())
                : null;

        String body = extractBody(bodyData);

        if (response.status() >= 400 || logLevel == Level.FULL) {
            log(configKey,
                    "\n[FEIGN-RES] Status: %d (%d ms)\nBody: %s",
                    response.status(),
                    elapsedTime,
                    body
            );
        } else {
            log(configKey,
                    "\n[FEIGN-RES] Status: %d (%d ms)",
                    response.status(), elapsedTime);
        }

        return response.toBuilder().body(bodyData).build();
    }

    private boolean shouldSkipRequestBody(Map<String, Collection<String>> headers) {
        return hasBinaryContent(headers);
    }

    private boolean shouldSkipResponseBody(Map<String, Collection<String>> headers) {
        if (hasHeader(headers, "content-disposition", "attachment")) return true;
        return hasBinaryContent(headers);
    }

    private boolean hasBinaryContent(Map<String, Collection<String>> headers) {
        if (headers == null) return false;

        return headers.entrySet().stream()
                .anyMatch(e -> "content-type".equalsIgnoreCase(e.getKey()) &&
                        e.getValue().stream().anyMatch(v -> {
                            String ct = v.toLowerCase();
                            return ct.contains("multipart/form-data")
                                    || ct.contains("application/octet-stream")
                                    || ct.contains("application/pdf")
                                    || ct.contains("image/")
                                    || ct.contains("video/");
                        })
                );
    }

    private boolean hasHeader(Map<String, Collection<String>> headers, String key, String contains) {
        if (headers == null) return false;

        return headers.entrySet().stream()
                .anyMatch(e ->
                        key.equalsIgnoreCase(e.getKey()) &&
                                e.getValue().stream().anyMatch(v ->
                                        v.toLowerCase().contains(contains.toLowerCase())
                                )
                );
    }

    private String extractBody(byte[] body) {
        if (body == null || body.length == 0) return "no-body";

        int len = Math.min(body.length, MAX_BODY_LOG);
        String text = new String(body, 0, len, StandardCharsets.UTF_8);

        if (body.length > MAX_BODY_LOG) {
            text += "...(truncated)";
        }
        return text;
    }
}
