package com.ryan;

import com.alibaba.fastjson.JSON;

import java.util.*;


/**
 * @author wenshuiqing
 * @description taishan 数据源模拟
 * @date 2025-07-22 15:55
 */
public class Caterer {

    private static final String DUBBO_TYPES_KEY = "taishan_dubbo_types";
    private static final String DUBBO_ARGS_KEY = "taishan_dubbo_args";
    private static final Random random = new Random();

    @SuppressWarnings("unchecked")
    public static void parseData(Map<String, Object> map) {
        // 构造types
        List<String> types = (List<String>) map.get(DUBBO_TYPES_KEY);
        types.add("com.pdd.api.mungo.contract.request.MungoSetTestRequest");
        // 构造args
        List<Object> args = (List<Object>) map.get(DUBBO_ARGS_KEY);
        Map<String, Object> queryGoodsDTO = new HashMap<>();
        queryGoodsDTO.put("num", random.nextLong());

        int len = random.nextInt(20, 30);
        ArrayList<Long> longArray = new ArrayList<>(len);
        for (int i = 0; i < len; i++) {
            longArray.add(random.nextLong());
        }
        queryGoodsDTO.put("ids", longArray);

        args.add(JSON.toJSONString(queryGoodsDTO));
    }

}
