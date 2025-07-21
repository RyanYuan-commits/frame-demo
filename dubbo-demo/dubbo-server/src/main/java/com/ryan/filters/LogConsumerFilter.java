package com.ryan.filters;

import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.rpc.Filter;
import org.apache.dubbo.rpc.Invocation;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Result;
import org.apache.dubbo.rpc.RpcContext;
import org.apache.dubbo.rpc.RpcException;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-15 21:48
 **/
@Activate(group = "consumer")
public class LogConsumerFilter implements Filter {

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {
        // 从上下文对象中取出跟踪序列号值
        String existsTraceId = RpcContext.getServerAttachment().getAttachment(FilterConstant.TRACE_ID);

        if (existsTraceId == null) {
            existsTraceId = "no-trace-id";
        }

        // 然后将序列号值设置到请求对象中
        invocation.getObjectAttachments().put(FilterConstant.TRACE_ID, existsTraceId);
        RpcContext.getClientAttachment().setObjectAttachment(FilterConstant.TRACE_ID, existsTraceId);

        // 继续后面过滤器的调用
        return invoker.invoke(invocation);
    }

}
