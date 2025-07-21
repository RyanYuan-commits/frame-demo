package com.ryan;

import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.alibaba.csp.sentinel.slots.block.RuleConstant;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRule;
import com.alibaba.csp.sentinel.slots.block.flow.FlowRuleManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author wenshuiqing
 * @description
 * @creat 2025-07-06 13:56
 **/
public class Main {

    public static void main(String[] args) {
        initFlowRules();
        
        while (true) {
            try (Entry entry = SphU.entry("HelloWorld")) {
                // 被保护的业务逻辑
                System.out.println("deal with req: " + System.currentTimeMillis());
            } catch (BlockException ex) {
                // 处理被限流的情况
                System.out.println("The request has been rate-limited" + System.currentTimeMillis());
            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("interrupted");
                throw new RuntimeException(e);
            }
        }
    }

    public static void initFlowRules() {
        List<FlowRule> rules = new ArrayList<>();
        FlowRule rule = new FlowRule();
        rule.setResource("HelloWorld");
        rule.setGrade(RuleConstant.FLOW_GRADE_QPS);
        // 设置QPS阈值为2
        rule.setCount(2);
        rules.add(rule);
        FlowRuleManager.loadRules(rules);
    }

}
