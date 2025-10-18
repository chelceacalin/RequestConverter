package com.requestConverter.RequestConverter.util;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Getter
@Setter
@Component
public class RequestContext {

    private String username;
    private LocalDateTime localDateTime;

    private static final ThreadLocal<RequestContext> requestContext = ThreadLocal.withInitial(RequestContext::new);

    public static RequestContext getRequestContext() {
        return requestContext.get();
    }

    public static void setRequestContext(RequestContext context) {
        requestContext.set(context);
    }

    public static void clear() {
        requestContext.remove();
    }
}
