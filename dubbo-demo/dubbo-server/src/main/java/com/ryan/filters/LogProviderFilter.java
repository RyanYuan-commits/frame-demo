package com.ryan.filters;

import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcContext;
import org.apache.dubbo.rpc.RpcException;
import org.slf4j.MDC;

import java.util.Map;
import java.util.UUID;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-15 22:21
 **/
@Slf4j
@Activate(group = "provider")
public class LogProviderFilter implements Filter {

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        // 获取入参的跟踪序列号值
        Map<String, Object> attachments = invocation.getObjectAttachments();
        String reqTraceId = attachments != null ? (String) attachments.get(FilterConstant.TRACE_ID) : null;

        // 若 reqTraceId 为空则重新生成一个序列号值，序列号在一段相对长的时间内唯一足够了
        reqTraceId = reqTraceId == null ? generateTraceId() : reqTraceId;

        // 将序列号值设置到上下文对象中
        RpcContext.getServerAttachment().setObjectAttachment(FilterConstant.TRACE_ID, reqTraceId);

        // 并且将序列号设置到日志打印器中，方便在日志中体现出来
        MDC.put(FilterConstant.TRACE_ID, reqTraceId);
        log.info("provider log");

        // 继续后面过滤器的调用
        return invoker.invoke(invocation);
    }

    private String generateTraceId() {
        UUID uuid = UUID.randomUUID();
        return uuid.toString().replace("-", "");
    }

}

