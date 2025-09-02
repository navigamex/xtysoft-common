package com.xtysoft.common.constance;

public class BaseRedisKey {

    // 新增的转账处理相关 key
    public static final String getTransferProcessingKey() {
        return String.format("transfer:processing");
    }

    public static final String getTransferLockKey(String chainName, String tableName) {
        return String.format("transfer:lock:%s:%s", chainName, tableName);
    }

    public static final String getBlockHeightKey(String chainName) {
        return String.format("block:height:%s", chainName);
    }

    public static final String getBlockProcessingKey(String chainName, long blockNumber) {
        return String.format("block:processing:%s:%d", chainName, blockNumber);
    }

    public static final String getChainConfigKey(String chainName) {
        return String.format("chain:config:%s", chainName);
    }
}
