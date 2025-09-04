package com.atguigu.spzx.product.client.fallback;

import com.atguigu.spzx.model.entity.product.ProductSku;
import com.atguigu.spzx.model.vo.common.Result;
import com.atguigu.spzx.product.client.ServiceProductClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ServiceProductClientFallback implements ServiceProductClient {
    @Override
    public Result<ProductSku> getSkuBySkuId(Long skuId) {
        log.error("远程访问product服务-getSkuBySkuId失败，参数: skuId = {}", skuId);
        return Result.error();
    }
}
